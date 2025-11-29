package org.apache.http.impl.client;

/* loaded from: classes3.dex */
public class SystemClock implements Clock {
    @Override // org.apache.http.impl.client.Clock
    /* renamed from: a */
    public long mo1424a() {
        return System.currentTimeMillis();
    }
}
