package com.dhh.websocket;

import io.reactivex.AbstractC18590z;
import java.util.concurrent.TimeUnit;
import okio.ByteString;

/* renamed from: com.dhh.websocket.c */
/* loaded from: classes2.dex */
public final class C4500c {
    /* renamed from: a */
    public static void m55533a(C4497b bVar) {
        C4501d a = C4501d.m55526a();
        a.m55515a(bVar.f13136c, bVar.f13137d);
        a.m55517a(bVar.f13138e);
        a.m55525a(bVar.f13134a, bVar.f13135b);
        if (bVar.f13139f != null && bVar.f13140g != null) {
            a.m55518a(bVar.f13139f, bVar.f13140g);
        }
    }

    /* renamed from: a */
    public static AbstractC18590z<C4523g> m55532a(String str) {
        return C4501d.m55526a().m55522a(str);
    }

    /* renamed from: a */
    public static AbstractC18590z<C4523g> m55531a(String str, long j, TimeUnit timeUnit) {
        return C4501d.m55526a().m55521a(str, j, timeUnit);
    }

    /* renamed from: a */
    public static void m55530a(String str, String str2) {
        C4501d.m55526a().m55520a(str, str2);
    }

    /* renamed from: a */
    public static void m55529a(String str, ByteString byteString) {
        C4501d.m55526a().m55519a(str, byteString);
    }

    /* renamed from: b */
    public static void m55528b(String str, String str2) {
        C4501d.m55526a().m55512b(str, str2);
    }

    /* renamed from: b */
    public static void m55527b(String str, ByteString byteString) {
        C4501d.m55526a().m55511b(str, byteString);
    }
}
