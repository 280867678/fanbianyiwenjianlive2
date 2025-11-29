package com.google.android.exoplayer2.upstream.p218a;

/* renamed from: com.google.android.exoplayer2.upstream.a.d */
/* loaded from: classes4.dex */
final class C6749d {
    private C6749d() {
    }

    /* renamed from: a */
    public static long m48054a(String str) {
        long j = 0;
        if (str == null) {
            return 0L;
        }
        for (int i = 0; i < str.length(); i++) {
            long charAt = j ^ str.charAt(i);
            j = charAt + (charAt << 1) + (charAt << 4) + (charAt << 5) + (charAt << 7) + (charAt << 8) + (charAt << 40);
        }
        return j;
    }
}
