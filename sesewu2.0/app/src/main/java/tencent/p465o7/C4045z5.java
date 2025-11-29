package tencent.p465o7;

import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.z5 */
/* loaded from: classes.dex */
public final class C4045z5 {

    /* renamed from: a */
    public final Uri f16170a;

    /* renamed from: b */
    public final boolean f16171b;

    /* renamed from: c */
    public final boolean f16172c;

    public C4045z5(String str, Uri uri, boolean z, boolean z2) {
        this.f16170a = uri;
        this.f16171b = z;
        this.f16172c = z2;
    }

    /* renamed from: a */
    public final C4045z5 m5484a() {
        return new C4045z5(null, this.f16170a, this.f16171b, true);
    }

    /* renamed from: b */
    public final AbstractC3688b6 m5483b(String str, long j) {
        return new C3987v5(this, str, Long.valueOf(j));
    }

    /* renamed from: c */
    public final AbstractC3688b6 m5482c(String str, boolean z) {
        return new C4002w5(this, str, Boolean.valueOf(z));
    }
}
