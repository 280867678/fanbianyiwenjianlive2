package tencent.p090c7;

import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.a0 */
/* loaded from: classes.dex */
public class C1254a0 {

    /* renamed from: d */
    public static final C1254a0 f6590d = new C1254a0(true, null, null);

    /* renamed from: a */
    public final boolean f6591a;
    @Nullable

    /* renamed from: b */
    public final String f6592b;
    @Nullable

    /* renamed from: c */
    public final Throwable f6593c;

    public C1254a0(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.f6591a = z;
        this.f6592b = str;
        this.f6593c = th;
    }

    /* renamed from: b */
    public static C1254a0 m9502b(String str) {
        return new C1254a0(false, str, null);
    }

    /* renamed from: c */
    public static C1254a0 m9501c(String str, Throwable th) {
        return new C1254a0(false, str, th);
    }

    @Nullable
    /* renamed from: a */
    public String mo9488a() {
        return this.f6592b;
    }
}
