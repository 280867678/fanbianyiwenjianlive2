package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AbstractC0647v;
import p006b.p028g.p037k.C1089h;

/* renamed from: androidx.fragment.app.e */
/* loaded from: classes.dex */
public class C0551e {

    /* renamed from: a */
    private final AbstractC0553g<?> f3081a;

    private C0551e(AbstractC0553g<?> abstractC0553g) {
        this.f3081a = abstractC0553g;
    }

    /* renamed from: b */
    public static C0551e m25325b(AbstractC0553g<?> abstractC0553g) {
        return new C0551e((AbstractC0553g) C1089h.m22895d(abstractC0553g, "callbacks == null"));
    }

    /* renamed from: a */
    public void m25326a(Fragment fragment) {
        AbstractC0553g<?> abstractC0553g = this.f3081a;
        abstractC0553g.f3087e.m25202g(abstractC0553g, abstractC0553g, fragment);
    }

    /* renamed from: c */
    public void m25324c() {
        this.f3081a.f3087e.m25180r();
    }

    /* renamed from: d */
    public void m25323d(Configuration configuration) {
        this.f3081a.f3087e.m25178s(configuration);
    }

    /* renamed from: e */
    public boolean m25322e(MenuItem menuItem) {
        return this.f3081a.f3087e.m25176t(menuItem);
    }

    /* renamed from: f */
    public void m25321f() {
        this.f3081a.f3087e.m25174u();
    }

    /* renamed from: g */
    public boolean m25320g(Menu menu, MenuInflater menuInflater) {
        return this.f3081a.f3087e.m25172v(menu, menuInflater);
    }

    /* renamed from: h */
    public void m25319h() {
        this.f3081a.f3087e.m25170w();
    }

    /* renamed from: i */
    public void m25318i() {
        this.f3081a.f3087e.m25166y();
    }

    /* renamed from: j */
    public void m25317j(boolean z) {
        this.f3081a.f3087e.m25164z(z);
    }

    /* renamed from: k */
    public boolean m25316k(MenuItem menuItem) {
        return this.f3081a.f3087e.m25269A(menuItem);
    }

    /* renamed from: l */
    public void m25315l(Menu menu) {
        this.f3081a.f3087e.m25267B(menu);
    }

    /* renamed from: m */
    public void m25314m() {
        this.f3081a.f3087e.m25263D();
    }

    /* renamed from: n */
    public void m25313n(boolean z) {
        this.f3081a.f3087e.m25261E(z);
    }

    /* renamed from: o */
    public boolean m25312o(Menu menu) {
        return this.f3081a.f3087e.m25259F(menu);
    }

    /* renamed from: p */
    public void m25311p() {
        this.f3081a.f3087e.m25255H();
    }

    /* renamed from: q */
    public void m25310q() {
        this.f3081a.f3087e.m25253I();
    }

    /* renamed from: r */
    public void m25309r() {
        this.f3081a.f3087e.m25249K();
    }

    /* renamed from: s */
    public boolean m25308s() {
        return this.f3081a.f3087e.m25237Q(true);
    }

    /* renamed from: t */
    public Fragment m25307t(String str) {
        return this.f3081a.f3087e.m25219Z(str);
    }

    /* renamed from: u */
    public AbstractC0557j m25306u() {
        return this.f3081a.f3087e;
    }

    /* renamed from: v */
    public void m25305v() {
        this.f3081a.f3087e.m25262D0();
    }

    /* renamed from: w */
    public View m25304w(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3081a.f3087e.m25197i0().onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: x */
    public void m25303x(Parcelable parcelable) {
        AbstractC0553g<?> abstractC0553g = this.f3081a;
        if (abstractC0553g instanceof AbstractC0647v) {
            abstractC0553g.f3087e.m25236Q0(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    /* renamed from: y */
    public Parcelable m25302y() {
        return this.f3081a.f3087e.m25232S0();
    }
}
