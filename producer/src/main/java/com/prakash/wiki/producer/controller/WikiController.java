package com.prakash.wiki.producer.controller;

import com.prakash.wiki.producer.stream.WikimediaStreamConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("api/v1/wikimedia")
@RequiredArgsConstructor
public class WikiController {

    private final WikimediaStreamConsumer wikimediaStreamConsumer;

    @GetMapping
    public void startConsuming(){
        wikimediaStreamConsumer.consumeStreamAndPublish();
        log.info("api is hit");
    }
}
