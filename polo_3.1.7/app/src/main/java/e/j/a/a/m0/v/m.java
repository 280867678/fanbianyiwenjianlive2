package e.j.a.a.m0.v;

import android.support.annotation.Nullable;
import e.j.a.a.m0.q;
import e.j.a.a.w0.e;
import e.j.a.a.w0.o;

/* compiled from: TrackEncryptionBox.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9452a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f9453b;

    /* renamed from: c  reason: collision with root package name */
    public final q.a f9454c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9455d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f9456e;

    public m(boolean z, @Nullable String str, int i2, byte[] bArr, int i3, int i4, @Nullable byte[] bArr2) {
        boolean z2 = true;
        e.a((bArr2 != null ? false : z2) ^ (i2 == 0));
        this.f9452a = z;
        this.f9453b = str;
        this.f9455d = i2;
        this.f9456e = bArr2;
        this.f9454c = new q.a(a(str), bArr, i3, i4);
    }

    public static int a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c2 = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c2 = 1;
                    break;
                }
                break;
        }
        if (c2 == 0 || c2 == 1) {
            return 1;
        }
        if (c2 == 2 || c2 == 3) {
            return 2;
        }
        o.d("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
        return 1;
    }
}
