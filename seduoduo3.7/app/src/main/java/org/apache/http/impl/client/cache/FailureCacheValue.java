package org.apache.http.impl.client.cache;

/* loaded from: classes3.dex */
public class FailureCacheValue {

    /* renamed from: a */
    public final long f43556a = System.nanoTime();

    /* renamed from: b */
    public final String f43557b;

    /* renamed from: c */
    public final int f43558c;

    public FailureCacheValue(String str, int i) {
        this.f43557b = str;
        this.f43558c = i;
    }

    /* renamed from: a */
    public long m1217a() {
        return this.f43556a;
    }

    /* renamed from: b */
    public int m1216b() {
        return this.f43558c;
    }

    /* renamed from: c */
    public String m1215c() {
        return this.f43557b;
    }

    public String toString() {
        return "[entry creationTimeInNanos=" + this.f43556a + "; key=" + this.f43557b + "; errorCount=" + this.f43558c + ']';
    }
}
