package tencent.p090c7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.z */
/* loaded from: classes.dex */
public final class C1279z extends C1254a0 {

    /* renamed from: e */
    public final Callable<String> f6636e;

    public /* synthetic */ C1279z(Callable callable) {
        super(false, null, null);
        this.f6636e = callable;
    }

    @Override // tencent.p090c7.C1254a0
    /* renamed from: a */
    public final String mo9488a() {
        try {
            return this.f6636e.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
