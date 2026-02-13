package com.qinghaotech.domain;

import org.springframework.util.Assert;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * 跳转连接二维码
 *
 * @author Jinx
 */
public class UrlQRCodeContent implements QRCodeContent {

    private final URI uri;

    public UrlQRCodeContent(String httpUrl) {
        Assert.hasText(httpUrl, "httpUrl is Empty");

        uri = UriComponentsBuilder.fromHttpUrl(httpUrl)
                .build()
                .toUri();
    }

    @Override
    public String get() {
        return uri.toString();
    }
}
