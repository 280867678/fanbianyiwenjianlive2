package com.xiaomi.push;

import java.net.InetSocketAddress;

/* renamed from: com.xiaomi.push.cq */
/* loaded from: classes2.dex */
public final class C6384cq {

    /* renamed from: a */
    private int f24193a;

    /* renamed from: a */
    private String f24194a;

    public C6384cq(String str, int i) {
        this.f24194a = str;
        this.f24193a = i;
    }

    /* renamed from: a */
    public static C6384cq m2362a(String str, int i) {
        String str2;
        int lastIndexOf = str.lastIndexOf(":");
        if (lastIndexOf != -1) {
            str2 = str.substring(0, lastIndexOf);
            try {
                int parseInt = Integer.parseInt(str.substring(lastIndexOf + 1));
                if (parseInt > 0) {
                    i = parseInt;
                }
            } catch (NumberFormatException unused) {
            }
        } else {
            str2 = str;
        }
        return new C6384cq(str2, i);
    }

    /* renamed from: a */
    public static InetSocketAddress m2361a(String str, int i) {
        C6384cq a = m2362a(str, i);
        return new InetSocketAddress(a.m2363a(), a.m2364a());
    }

    /* renamed from: a */
    public int m2364a() {
        return this.f24193a;
    }

    /* renamed from: a */
    public String m2363a() {
        return this.f24194a;
    }

    public String toString() {
        if (this.f24193a <= 0) {
            return this.f24194a;
        }
        return this.f24194a + ":" + this.f24193a;
    }
}
