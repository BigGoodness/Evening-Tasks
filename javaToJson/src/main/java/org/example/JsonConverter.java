package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.data.Transaction;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonConverter {
    public static String serialize(Transaction transaction) throws TransactionSerializationException {
        try{
            ObjectMapper objectMappper = new ObjectMapper();
           String json = objectMappper.writeValueAsString(transaction);
            return json;
        } catch (JsonProcessingException ex){
            throw new TransactionSerializationException(String
                    .format("failed to serialize transaction with message:  %s.", ex.getMessage()));
        }
    }

    public static Transaction deserialize(String json) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.readValue(json, Transaction.class);
            return null;
        } catch(IOException ex){
            throw new JsonToTransactionDeserializationFailedException(ex.getMessage());
        }
    }

    public static List<Transaction> deserialize(Path path) {
        try(InputStream inputStream = Files.newInputStream(path);){
            ObjectMapper objectMapper = new ObjectMapper();
            List<Transaction> transactions = objectMapper.readValue(inputStream, new TypeReference<>() {});
            System.out.println(transactions);
            return transactions;
        }catch (IOException ex){
            throw new JsonToTransactionDeserializationFailedException(ex.getMessage());
        }
    }
}
