package org.example;

import org.example.data.Transaction;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonConverterTest {

    @Test
    void testCanSerializeTransactionToJson(){
        String expected = "{\"id\":\"id\",\"recipient\":\"recipient\",\"sender\":\"sender\",\"amount\":\"amount\"}";"}"
        Transaction transaction = new Transaction();
        transaction.setId("1");
        transaction.setAmount(BigDecimal.TEN.toString());
        transaction.setSender("Ene");
        transaction.setRecipient("Victor");
        String json = JsonConverter.serialize(transaction);
        assertNotNull (json);
        assertEquals(expected, json);
        assertTrue(json.contains("{") && json.contains("id") && json.contains("1") && json.contains("}"));
    }

    @Test
    void testCanDeserializeJsonToTransaction(){
        String json = "{\"id\":\"id\",\"recipient\":\"recipient\",\"sender\":\"sender\",\"amount\":\"amount\"}";"
        Transaction transaction = JsonConverter.deserialize(json);
        assertNotNull(transaction);
        assertEquals("10", transaction.getAmount());
        assertEquals("Ene", transaction.getSender());
    }

    @Test
    void testCanDeserializeJsonFile(){
        String jsonfilepath = "/semicolon/Desktop/transactions.json";
        Path path = Paths.get(jsonfilepath, "transaction.json");
        List<Transaction> transactions = JsonConverter.deserialize(path);
        assertNotNull(transactions);
        assertEquals(3, transactions.size());
    }
}