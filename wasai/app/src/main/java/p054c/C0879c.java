package p054c;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import p054c.p055a.p056a.DiskLruCache;
import p054c.p055a.p056a.InternalCache;

/* compiled from: Cache.java */
/* renamed from: c.c */
/* loaded from: classes.dex */
public final class C0879c implements Closeable, Flushable {

    /* renamed from: a */
    final InternalCache f4863a;

    /* renamed from: b */
    final DiskLruCache f4864b;

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f4864b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4864b.close();
    }
}
