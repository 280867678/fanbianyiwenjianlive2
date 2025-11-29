package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.p */
/* loaded from: classes.dex */
public final class C4578p extends IOException {

    /* renamed from: a */
    public final int f17534a;

    public C4578p(int i) {
        this.f17534a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m11027a(IOException iOException) {
        for (IOException iOException2 = iOException; iOException2 != null; iOException2 = iOException2.getCause()) {
            if ((iOException2 instanceof C4578p) && ((C4578p) iOException2).f17534a == 0) {
                return true;
            }
        }
        return false;
    }
}
