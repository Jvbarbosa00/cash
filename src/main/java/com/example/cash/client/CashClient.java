package com.example.cash.client;

import com.example.cash.model.dto.Root;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "${cash.api.url}", value = "CashApi")
public interface CashClient {
    @GetMapping("/{moedaVar}")
    Root getRootConversions(@PathVariable("moedaVar") String moedaVar);
}
