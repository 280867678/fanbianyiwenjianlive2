package com.xiaomi.push;

import com.xiaomi.mipush.sdk.C16737c;
import java.net.InetSocketAddress;

/* renamed from: com.xiaomi.push.bw */
/* loaded from: classes5.dex */
public final class C16836bw {

    /* renamed from: a */
    private String f52850a;

    /* renamed from: b */
    private int f52851b;

    public C16836bw(String str, int i) {
        this.f52850a = str;
        this.f52851b = i;
    }

    /* renamed from: a */
    public static C16836bw m21239a(String str, int i) {
        String str2;
        int lastIndexOf = str.lastIndexOf(C16737c.f52579I);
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
        return new C16836bw(str2, i);
    }

    /* renamed from: b */
    public static InetSocketAddress m21237b(String str, int i) {
        C16836bw a = m21239a(str, i);
        return new InetSocketAddress(a.m21238b(), a.m21240a());
    }

    /* renamed from: a */
    public int m21240a() {
        return this.f52851b;
    }

    /* renamed from: b */
    public String m21238b() {
        return this.f52850a;
    }

    public String toString() {
        if (this.f52851b <= 0) {
            return this.f52850a;
        }
        return this.f52850a + C16737c.f52579I + this.f52851b;
    }
}
