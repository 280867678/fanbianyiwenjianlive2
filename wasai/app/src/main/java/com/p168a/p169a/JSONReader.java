package com.p168a.p169a;

import com.p168a.p169a.p172c.DefaultJSONParser;
import java.io.Closeable;

/* renamed from: com.a.a.i */
/* loaded from: classes.dex */
public class JSONReader implements Closeable {

    /* renamed from: a */
    private final DefaultJSONParser f7948a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7948a.close();
    }
}
