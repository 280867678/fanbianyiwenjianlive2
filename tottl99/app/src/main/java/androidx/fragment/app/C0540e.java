package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AbstractC0634v;
import p006b.p028g.p037k.C1063h;

/* renamed from: androidx.fragment.app.e */
/* loaded from: classes.dex */
public class C0540e {

    /* renamed from: a */
    private final AbstractC0542g<?> f3080a;

    private C0540e(AbstractC0542g<?> abstractC0542g) {
        this.f3080a = abstractC0542g;
    }

    /* renamed from: b */
    public static C0540e m2876b(AbstractC0542g<?> abstractC0542g) {
        return new C0540e((AbstractC0542g) C1063h.m5966d(abstractC0542g, "callbacks == null"));
    }

    /* renamed from: a */
    public void mo3266a(Fragment fragment) {
        AbstractC0542g<?> abstractC0542g = this.f3080a;
        abstractC0542g.f3086e.mo3355g(abstractC0542g, abstractC0542g, fragment);
    }

    /* renamed from: c */
    public void mo3267c() {
        this.f3080a.f3086e.mo3371r();
    }

    /* renamed from: d */
    public void mo3268d(Configuration configuration) {
        this.f3080a.f3086e.mo3372s(configuration);
    }

    /* renamed from: e */
    public boolean mo3269e(MenuItem menuItem) {
        return this.f3080a.f3086e.mo3373t(menuItem);
    }

    /* renamed from: f */
    public void mo3270f() {
        this.f3080a.f3086e.mo3376u();
    }

    /* renamed from: g */
    public boolean mo3271g(Menu menu, MenuInflater menuInflater) {
        return this.f3080a.f3086e.mo3378v(menu, menuInflater);
    }

    /* renamed from: h */
    public void mo3272h() {
        this.f3080a.f3086e.mo3380w();
    }

    /* renamed from: i */
    public void mo3273i() {
        this.f3080a.f3086e.mo3383y();
    }

    /* renamed from: j */
    public void mo3274j(boolean z) {
        this.f3080a.f3086e.mo3384z(z);
    }

    /* renamed from: k */
    public boolean mo3275k(MenuItem menuItem) {
        return this.f3080a.f3086e.mo3310A(menuItem);
    }

    /* renamed from: l */
    public void mo3276l(Menu menu) {
        this.f3080a.f3086e.mo3312B(menu);
    }

    /* renamed from: m */
    public void mo3277m() {
        this.f3080a.f3086e.mo3315D();
    }

    /* renamed from: n */
    public void mo3278n(boolean z) {
        this.f3080a.f3086e.mo3317E(z);
    }

    /* renamed from: o */
    public boolean mo3279o(Menu menu) {
        return this.f3080a.f3086e.mo3319F(menu);
    }

    /* renamed from: p */
    public void mo3280p() {
        this.f3080a.f3086e.mo3323H();
    }

    /* renamed from: q */
    public void mo3281q() {
        this.f3080a.f3086e.mo3324I();
    }

    /* renamed from: r */
    public void mo3282r() {
        this.f3080a.f3086e.mo3326K();
    }

    /* renamed from: s */
    public boolean mo3283s() {
        return this.f3080a.f3086e.mo3333Q(true);
    }

    /* renamed from: t */
    public Fragment mo3284t(String str) {
        return this.f3080a.f3086e.mo3346Z(str);
    }

    /* renamed from: u */
    public AbstractC0546j mo3285u() {
        return this.f3080a.f3086e;
    }

    /* renamed from: v */
    public void mo3286v() {
        this.f3080a.f3086e.mo3316D0();
    }

    /* renamed from: w */
    public View mo3287w(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3080a.f3086e.mo3360i0().onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: x */
    public void mo3288x(Parcelable parcelable) {
        AbstractC0542g<?> abstractC0542g = this.f3080a;
        if (abstractC0542g instanceof AbstractC0634v) {
            abstractC0542g.f3086e.mo3334Q0(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    /* renamed from: y */
    public Parcelable mo3289y() {
        return this.f3080a.f3086e.mo3336S0();
    }
}
