package com.huawei.updatesdk.p353a.p354a.p355a;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: com.huawei.updatesdk.a.a.a.a */
/* loaded from: classes.dex */
public final class C3478a {

    /* renamed from: a */
    private static final C3478a f16395a = new C3478a();

    /* renamed from: b */
    private final Queue<byte[]> f16396b = new ArrayDeque(0);

    private C3478a() {
    }

    /* renamed from: a */
    public static C3478a m7800a() {
        return f16395a;
    }

    /* renamed from: a */
    public void m7799a(byte[] bArr) {
        if (bArr.length == 65536) {
            synchronized (this.f16396b) {
                if (this.f16396b.size() < 32 && !this.f16396b.offer(bArr)) {
                    C3484a.m7781a("ByteArrayPool", "releaseBytes false");
                }
            }
        }
    }

    /* renamed from: b */
    public byte[] m7798b() {
        byte[] poll;
        synchronized (this.f16396b) {
            poll = this.f16396b.poll();
        }
        return poll == null ? new byte[65536] : poll;
    }
}
