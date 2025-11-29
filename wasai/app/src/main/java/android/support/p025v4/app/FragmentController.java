package android.support.p025v4.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* renamed from: android.support.v4.app.h */
/* loaded from: classes.dex */
public class FragmentController {

    /* renamed from: a */
    private final FragmentHostCallback<?> f1664a;

    /* renamed from: a */
    public static FragmentController m24788a(FragmentHostCallback<?> iVar) {
        return new FragmentController(iVar);
    }

    private FragmentController(FragmentHostCallback<?> iVar) {
        this.f1664a = iVar;
    }

    /* renamed from: a */
    public FragmentManager m24792a() {
        return this.f1664a.m24749k();
    }

    /* renamed from: a */
    public Fragment m24783a(String str) {
        return this.f1664a.f1666b.m24675b(str);
    }

    /* renamed from: a */
    public void m24789a(Fragment fVar) {
        LayoutInflater$Factory2C0264k kVar = this.f1664a.f1666b;
        FragmentHostCallback<?> iVar = this.f1664a;
        kVar.m24707a(iVar, iVar, fVar);
    }

    /* renamed from: a */
    public View m24784a(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f1664a.f1666b.onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: b */
    public void m24781b() {
        this.f1664a.f1666b.m24636n();
    }

    /* renamed from: c */
    public Parcelable m24777c() {
        return this.f1664a.f1666b.m24638m();
    }

    /* renamed from: a */
    public void m24790a(Parcelable parcelable, FragmentManagerNonConfig lVar) {
        this.f1664a.f1666b.m24718a(parcelable, lVar);
    }

    /* renamed from: d */
    public FragmentManagerNonConfig m24776d() {
        return this.f1664a.f1666b.m24642k();
    }

    /* renamed from: e */
    public void m24775e() {
        this.f1664a.f1666b.m24634o();
    }

    /* renamed from: f */
    public void m24774f() {
        this.f1664a.f1666b.m24632p();
    }

    /* renamed from: g */
    public void m24773g() {
        this.f1664a.f1666b.m24630q();
    }

    /* renamed from: h */
    public void m24772h() {
        this.f1664a.f1666b.m24628r();
    }

    /* renamed from: i */
    public void m24771i() {
        this.f1664a.f1666b.m24627s();
    }

    /* renamed from: j */
    public void m24770j() {
        this.f1664a.f1666b.m24626t();
    }

    /* renamed from: k */
    public void m24769k() {
        this.f1664a.f1666b.m24624v();
    }

    /* renamed from: a */
    public void m24782a(boolean z) {
        this.f1664a.f1666b.m24689a(z);
    }

    /* renamed from: b */
    public void m24778b(boolean z) {
        this.f1664a.f1666b.m24672b(z);
    }

    /* renamed from: a */
    public void m24791a(Configuration configuration) {
        this.f1664a.f1666b.m24721a(configuration);
    }

    /* renamed from: l */
    public void m24768l() {
        this.f1664a.f1666b.m24623w();
    }

    /* renamed from: a */
    public boolean m24786a(Menu menu, MenuInflater menuInflater) {
        return this.f1664a.f1666b.m24701a(menu, menuInflater);
    }

    /* renamed from: a */
    public boolean m24787a(Menu menu) {
        return this.f1664a.f1666b.m24702a(menu);
    }

    /* renamed from: a */
    public boolean m24785a(MenuItem menuItem) {
        return this.f1664a.f1666b.m24700a(menuItem);
    }

    /* renamed from: b */
    public boolean m24779b(MenuItem menuItem) {
        return this.f1664a.f1666b.m24677b(menuItem);
    }

    /* renamed from: b */
    public void m24780b(Menu menu) {
        this.f1664a.f1666b.m24678b(menu);
    }

    /* renamed from: m */
    public boolean m24767m() {
        return this.f1664a.f1666b.m24649h();
    }
}
