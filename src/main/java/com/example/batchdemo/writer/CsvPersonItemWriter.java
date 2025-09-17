package com.example.batchdemo.writer;


import com.example.batchdemo.model.Person;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.DisposableBean;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class CsvPersonItemWriter implements ItemWriter<Person>, DisposableBean {
    private final String outputPath;
    private PrintWriter writer;

    public CsvPersonItemWriter(String outputPath) {
        this.outputPath = outputPath;
        try {
            this.writer = new PrintWriter(new FileWriter(outputPath, false)); // overwrite each run
            // header
            writer.println("firstName,lastName,age");
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to create writer for " + outputPath, e);
        }
    }

    // Spring Batch 5 signature: accepts Chunk<? extends T>
    @Override
    public void write(Chunk<? extends Person> chunk) throws Exception {
        List<? extends Person> items = chunk.getItems();
        for (Person p : items) {
            writer.println(p.toString());
        }
        writer.flush();
    }

    // clean up the writer when Spring destroys the bean
    @Override
    public void destroy() throws Exception {
        if (writer != null) {
            writer.close();
        }
    }
}
