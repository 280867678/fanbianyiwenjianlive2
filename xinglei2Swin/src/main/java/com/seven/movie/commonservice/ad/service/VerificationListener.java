package com.seven.movie.commonservice.ad.service;

public interface VerificationListener {
    void refreshCode();

    void startup(String str);
}
