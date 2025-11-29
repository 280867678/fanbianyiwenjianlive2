package org.apache.http;

/* loaded from: classes3.dex */
public class TruncatedChunkException extends MalformedChunkCodingException {
    public TruncatedChunkException(String str, Object... objArr) {
        super(HttpException.m2115a(String.format(str, objArr)));
    }
}
