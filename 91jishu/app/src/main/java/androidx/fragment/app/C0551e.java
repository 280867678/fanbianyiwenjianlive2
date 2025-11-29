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
import p006b.p028g.p037k.C1081h;

/* renamed from: androidx.fragment.app.e */
/* loaded from: classes.dex */
public class C0551e {

    /* renamed from: a */
    private final AbstractC0553g<?> f3081a;

    private C0551e(AbstractC0553g<?> abstractC0553g) {
        this.f3081a = abstractC0553g;
    }

    /* renamed from: b */
    public static C0551e m24290b(AbstractC0553g<?> abstractC0553g) {
        return new C0551e((AbstractC0553g) C1081h.m21850d(abstractC0553g, "callbacks == null"));
    }

    /* renamed from: a */
    public void m24291a(Fragment fragment) {
        AbstractC0553g<?> abstractC0553g = this.f3081a;
        abstractC0553g.f3087e.m24167g(abstractC0553g, abstractC0553g, fragment);
    }

    /* renamed from: c */
    public void m24289c() {
        this.f3081a.f3087e.m24145r();
    }

    /* renamed from: d */
    public void m24288d(Configuration configuration) {
        this.f3081a.f3087e.m24143s(configuration);
    }

    /* renamed from: e */
    public boolean m24287e(MenuItem menuItem) {
        return this.f3081a.f3087e.m24141t(menuItem);
    }

    /* renamed from: f */
    public void m24286f() {
        this.f3081a.f3087e.m24139u();
    }

    /* renamed from: g */
    public boolean m24285g(Menu menu, MenuInflater menuInflater) {
        return this.f3081a.f3087e.m24137v(menu, menuInflater);
    }

    /* renamed from: h */
    public void m24284h() {
        this.f3081a.f3087e.m24135w();
    }

    /* renamed from: i */
    public void m24283i() {
        this.f3081a.f3087e.m24131y();
    }

    /* renamed from: j */
    public void m24282j(boolean z) {
        this.f3081a.f3087e.m24129z(z);
    }

    /* renamed from: k */
    public boolean m24281k(MenuItem menuItem) {
        return this.f3081a.f3087e.m24234A(menuItem);
    }

    /* renamed from: l */
    public void m24280l(Menu menu) {
        this.f3081a.f3087e.m24232B(menu);
    }

    /* renamed from: m */
    public void m24279m() {
        this.f3081a.f3087e.m24228D();
    }

    /* renamed from: n */
    public void m24278n(boolean z) {
        this.f3081a.f3087e.m24226E(z);
    }

    /* renamed from: o */
    public boolean m24277o(Menu menu) {
        return this.f3081a.f3087e.m24224F(menu);
    }

    /* renamed from: p */
    public void m24276p() {
        this.f3081a.f3087e.m24220H();
    }

    /* renamed from: q */
    public void m24275q() {
        this.f3081a.f3087e.m24218I();
    }

    /* renamed from: r */
    public void m24274r() {
        this.f3081a.f3087e.m24214K();
    }

    /* renamed from: s */
    public boolean m24273s() {
        return this.f3081a.f3087e.m24202Q(true);
    }

    /* renamed from: t */
    public Fragment m24272t(String str) {
        return this.f3081a.f3087e.m24184Z(str);
    }

    /* renamed from: u */
    public AbstractC0557j m24271u() {
        return this.f3081a.f3087e;
    }

    /* renamed from: v */
    public void m24270v() {
        this.f3081a.f3087e.m24227D0();
    }

    /* renamed from: w */
    public View m24269w(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3081a.f3087e.m24162i0().onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: x */
    public void m24268x(Parcelable parcelable) {
        AbstractC0553g<?> abstractC0553g = this.f3081a;
        if (abstractC0553g instanceof AbstractC0647v) {
            abstractC0553g.f3087e.m24201Q0(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    /* renamed from: y */
    public Parcelable m24267y() {
        return this.f3081a.f3087e.m24197S0();
    }
}
