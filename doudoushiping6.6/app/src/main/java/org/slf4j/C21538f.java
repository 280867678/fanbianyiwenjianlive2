package org.slf4j;

import org.slf4j.helpers.C21541b;
import org.slf4j.helpers.C21548i;
import org.slf4j.impl.C21554d;

/* renamed from: org.slf4j.f */
/* loaded from: classes.dex */
public class C21538f {

    /* renamed from: a */
    static AbstractC21528b f66721a;

    private C21538f() {
    }

    /* renamed from: b */
    private static AbstractC21528b m1072b() throws NoClassDefFoundError {
        try {
            return C21554d.m1004a().mo1003b();
        } catch (NoSuchMethodError unused) {
            return C21554d.f66756a.mo1003b();
        }
    }

    static {
        try {
            f66721a = m1072b();
        } catch (Exception e) {
            C21548i.m1022a("Unexpected failure while binding MarkerFactory", e);
        } catch (NoClassDefFoundError unused) {
            f66721a = new C21541b();
        }
    }

    /* renamed from: a */
    public static Marker m1073a(String str) {
        return f66721a.mo1068a(str);
    }

    /* renamed from: b */
    public static Marker m1071b(String str) {
        return f66721a.mo1065d(str);
    }

    /* renamed from: a */
    public static AbstractC21528b m1074a() {
        return f66721a;
    }
}
