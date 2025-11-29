package com.p168a.p169a;

import com.p168a.p169a.p174d.SerializeWriter;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* renamed from: com.a.a.k */
/* loaded from: classes.dex */
public class JSONWriter implements Closeable, Flushable {

    /* renamed from: a */
    private SerializeWriter f7949a;

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f7949a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7949a.close();
    }
}
