package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.m0.v.m */
/* loaded from: classes.dex */
public final class TrackEncryptionBox {

    /* renamed from: a */
    public final boolean f14352a;
    @Nullable

    /* renamed from: b */
    public final String f14353b;

    /* renamed from: c */
    public final TrackOutput.C4411a f14354c;

    /* renamed from: d */
    public final int f14355d;

    /* renamed from: e */
    public final byte[] f14356e;

    public TrackEncryptionBox(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2 = true;
        Assertions.m6343a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f14352a = z;
        this.f14353b = str;
        this.f14355d = i;
        this.f14356e = bArr2;
        this.f14354c = new TrackOutput.C4411a(m8055a(str), bArr, i2, i3);
    }

    /* renamed from: a */
    public static int m8055a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return 1;
        }
        if (c == 2 || c == 3) {
            return 2;
        }
        C4646o.m6182d("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
        return 1;
    }
}
