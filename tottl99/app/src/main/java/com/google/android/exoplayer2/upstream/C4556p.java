package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.p */
/* loaded from: classes.dex */
public final class C4556p extends IOException {

    /* renamed from: a */
    public final int f17521a;

    public C4556p(int i) {
        this.f17521a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m19742a(IOException iOException) {
        for (IOException iOException2 = iOException; iOException2 != null; iOException2 = iOException2.getCause()) {
            if ((iOException2 instanceof C4556p) && ((C4556p) iOException2).f17521a == 0) {
                return true;
            }
        }
        return false;
    }
}
