package org.apache.http;

import java.io.IOException;

/* loaded from: classes3.dex */
public class NoHttpResponseException extends IOException {
    public NoHttpResponseException(String str) {
        super(HttpException.m2115a(str));
    }
}
