package com.google.android.exoplayer2.extractor.mp4;

import android.support.annotation.Nullable;
import android.util.Log;
import com.google.android.exoplayer2.util.o;
import java.util.UUID;

/* compiled from: PsshAtomUtil.java */
/* loaded from: classes.dex */
public final class g {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PsshAtomUtil.java */
    /* loaded from: classes.dex */
    public static class a {
        private final UUID a;
        private final int b;

        public a(UUID uuid, int i, byte[] bArr) {
            this.a = uuid;
            this.b = i;
        }
    }

    @Nullable
    private static a a(byte[] bArr) {
        o oVar = new o(bArr);
        if (oVar.d() < 32) {
            return null;
        }
        oVar.e(0);
        if (oVar.g() != oVar.a() + 4 || oVar.g() != com.google.android.exoplayer2.extractor.mp4.a.V) {
            return null;
        }
        int c = com.google.android.exoplayer2.extractor.mp4.a.c(oVar.g());
        if (c > 1) {
            Log.w("PsshAtomUtil", "Unsupported pssh version: " + c);
            return null;
        }
        UUID uuid = new UUID(oVar.o(), oVar.o());
        if (c == 1) {
            oVar.f(oVar.w() * 16);
        }
        int w = oVar.w();
        if (w != oVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[w];
        oVar.a(bArr2, 0, w);
        return new a(uuid, c, bArr2);
    }

    @Nullable
    public static UUID b(byte[] bArr) {
        a a2 = a(bArr);
        if (a2 == null) {
            return null;
        }
        return a2.a;
    }

    public static int c(byte[] bArr) {
        a a2 = a(bArr);
        if (a2 == null) {
            return -1;
        }
        return a2.b;
    }
}
