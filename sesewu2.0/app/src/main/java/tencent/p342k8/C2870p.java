package tencent.p342k8;

import android.view.View;
import tencent.p458o0.OnApplyWindowInsetsListener;
import tencent.p458o0.WindowInsetsCompat;

/* compiled from: ViewUtils.java */
/* renamed from: tencent.k8.p */
/* loaded from: classes.dex */
public final class C2870p implements OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final /* synthetic */ AbstractC2872r f12728a;

    /* renamed from: b */
    public final /* synthetic */ C2873s f12729b;

    public C2870p(AbstractC2872r rVar, C2873s sVar) {
        this.f12728a = rVar;
        this.f12729b = sVar;
    }

    @Override // tencent.p458o0.OnApplyWindowInsetsListener
    /* renamed from: a */
    public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
        return this.f12728a.mo7194a(view, b0Var, new C2873s(this.f12729b));
    }
}
