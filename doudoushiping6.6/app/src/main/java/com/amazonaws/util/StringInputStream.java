package com.amazonaws.util;

import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public class StringInputStream extends ByteArrayInputStream {

    /* renamed from: a */
    private final String f9200a;

    public StringInputStream(String str) throws UnsupportedEncodingException {
        super(str.getBytes(StringUtils.f9201a));
        this.f9200a = str;
    }

    /* renamed from: a */
    public String m61908a() {
        return this.f9200a;
    }
}
