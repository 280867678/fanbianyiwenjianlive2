package razerdp.basepopup;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import razerdp.p605b.C21625b;

/* renamed from: razerdp.basepopup.n */
/* loaded from: classes.dex */
public class C21668n {

    /* renamed from: c */
    private WeakReference<Context> f67283c;

    /* renamed from: e */
    private AbstractC21669a f67285e;

    /* renamed from: a */
    int f67281a = -2;

    /* renamed from: b */
    int f67282b = -2;

    /* renamed from: d */
    private C21670o f67284d = C21670o.m610a();

    /* renamed from: razerdp.basepopup.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC21669a {
        /* renamed from: a */
        void m611a(C21625b bVar, C21670o oVar);
    }

    private C21668n(Context context) {
        this.f67283c = new WeakReference<>(context);
    }

    /* renamed from: a */
    public static C21668n m623a(Context context) {
        return new C21668n(context);
    }

    /* renamed from: a */
    public C21668n m625a(int i) {
        this.f67284d.m582f(i);
        return this;
    }

    /* renamed from: b */
    public C21668n m618b(int i) {
        this.f67281a = i;
        return this;
    }

    /* renamed from: c */
    public C21668n m616c(int i) {
        this.f67282b = i;
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public C21668n m626a() {
        return m618b(-2).m616c(-2);
    }

    /* renamed from: a */
    public C21668n m621a(AbstractC21669a aVar) {
        this.f67285e = aVar;
        return this;
    }

    /* renamed from: b */
    public final <C extends C21670o> C m619b() {
        return (C) this.f67284d;
    }

    /* renamed from: c */
    public AbstractC21669a m617c() {
        return this.f67285e;
    }

    /* renamed from: a */
    public <C extends C21670o> C21668n m620a(C c) {
        if (c == null) {
            return this;
        }
        C21670o oVar = this.f67284d;
        if (c != oVar) {
            c.m582f(oVar.f67301v);
        }
        this.f67284d = c;
        return this;
    }

    /* renamed from: d */
    public C21625b m615d() {
        return new C21625b(m612f(), this.f67284d, this.f67285e, this.f67281a, this.f67282b);
    }

    /* renamed from: e */
    public C21625b m613e() {
        return m622a((View) null);
    }

    /* renamed from: d */
    public C21625b m614d(int i) {
        C21625b d = m615d();
        d.showPopupWindow(i);
        return d;
    }

    /* renamed from: a */
    public C21625b m622a(View view) {
        C21625b d = m615d();
        d.showPopupWindow(view);
        return d;
    }

    /* renamed from: a */
    public C21625b m624a(int i, int i2) {
        C21625b d = m615d();
        d.showPopupWindow(i, i2);
        return d;
    }

    /* renamed from: f */
    private Context m612f() {
        WeakReference<Context> weakReference = this.f67283c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
