package com.xiaomi.push;

/* renamed from: com.xiaomi.push.f */
/* loaded from: classes2.dex */
public final class C6468f {

    /* renamed from: a */
    static final int f24567a = m1941a(1, 3);

    /* renamed from: b */
    static final int f24568b = m1941a(1, 4);

    /* renamed from: c */
    static final int f24569c = m1941a(2, 0);

    /* renamed from: d */
    static final int f24570d = m1941a(3, 2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m1942a(int i) {
        return i & 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m1941a(int i, int i2) {
        return (i << 3) | i2;
    }

    /* renamed from: b */
    public static int m1940b(int i) {
        return i >>> 3;
    }
}
