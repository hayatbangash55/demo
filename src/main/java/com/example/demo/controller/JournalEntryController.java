package com.example.demo.controller;

import com.example.demo.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@RequestMapping
//@RestController
//public class JournalEntryController {
//    private Map<Long, JournalEntry> journalEntryMap = new HashMap<>();
//
//    @GetMapping("/getAllRecords")
//    public List<JournalEntry> getAllData(){
//        return new ArrayList<>(journalEntryMap.values());
//    }
//
//    @GetMapping("/getSingleRecord/{id}")
//    public JournalEntry getSingleRecord(@PathVariable Long id){
//        return journalEntryMap.get(id);
//    }
//
//    @PostMapping("/postRecord")
//    public postRecord(JournalEntry value){
//        return journalEntryMap.put(value.getId(), );
//    }
//}

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntryMap = new HashMap();

    @GetMapping("/getSingleRecord/{id}")
    public JournalEntry getSingleRecord(@PathVariable Long id) {
        return journalEntryMap.get(id);
    }

    @GetMapping("/getAllRecord")
    public List<JournalEntry> getAllRecord() {
        return new ArrayList<>(journalEntryMap.values());
    }

    @PostMapping("/postRecord")
    public boolean postRecord(@RequestBody JournalEntry value) {
        journalEntryMap.put(value.getId(), value);
        return true;
    }

    @DeleteMapping("/delete/{id}")
    public JournalEntry delete(@PathVariable Long id) {
        return journalEntryMap.remove(id);
    }

    @PutMapping("/update/{id}")
    public JournalEntry update(@PathVariable Long id, @RequestBody JournalEntry value) {
        return journalEntryMap.put(id, value);
    }

}
