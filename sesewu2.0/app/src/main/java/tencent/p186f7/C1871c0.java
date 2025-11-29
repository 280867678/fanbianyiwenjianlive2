package tencent.p186f7;

import android.net.Uri;
import java.util.Arrays;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.c0 */
/* loaded from: classes.dex */
public final class C1871c0 {

    /* renamed from: e */
    public static final Uri f8972e = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a */
    public final String f8973a;

    /* renamed from: b */
    public final String f8974b;

    /* renamed from: c */
    public final int f8975c;

    /* renamed from: d */
    public final boolean f8976d;

    public C1871c0(String str, String str2, int i, boolean z) {
        C5817h0.m2436n(str);
        this.f8973a = str;
        C5817h0.m2436n(str2);
        this.f8974b = str2;
        this.f8975c = i;
        this.f8976d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1871c0)) {
            return false;
        }
        C1871c0 c0Var = (C1871c0) obj;
        return C5817h0.m2515G(this.f8973a, c0Var.f8973a) && C5817h0.m2515G(this.f8974b, c0Var.f8974b) && C5817h0.m2515G(null, null) && this.f8975c == c0Var.f8975c && this.f8976d == c0Var.f8976d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8973a, this.f8974b, null, Integer.valueOf(this.f8975c), Boolean.valueOf(this.f8976d)});
    }

    public final String toString() {
        String str = this.f8973a;
        if (str != null) {
            return str;
        }
        throw null;
    }
}
