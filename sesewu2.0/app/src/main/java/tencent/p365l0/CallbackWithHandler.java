package tencent.p365l0;

import android.graphics.Typeface;
import tencent.p210g0.ResourcesCompat;
import tencent.p241h0.TypefaceCompat;

/* renamed from: tencent.l0.a */
/* loaded from: classes.dex */
public class CallbackWithHandler implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3012m f12987a;

    /* renamed from: b */
    public final /* synthetic */ Typeface f12988b;

    public CallbackWithHandler(C3004c cVar, C3012m mVar, Typeface typeface) {
        this.f12987a = mVar;
        this.f12988b = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3012m mVar = this.f12987a;
        Typeface typeface = this.f12988b;
        ResourcesCompat eVar = ((TypefaceCompat.C2219a) mVar).f10036a;
        if (eVar != null) {
            eVar.mo5132e(typeface);
        }
    }
}
