package p006b.p007a.p014o;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* renamed from: b.a.o.b */
/* loaded from: classes.dex */
public abstract class AbstractC0876b {

    /* renamed from: a */
    private Object f4766a;

    /* renamed from: b */
    private boolean f4767b;

    /* renamed from: b.a.o.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0877a {
        /* renamed from: a */
        void mo341a(AbstractC0876b abstractC0876b);

        /* renamed from: b */
        boolean mo342b(AbstractC0876b abstractC0876b, Menu menu);

        /* renamed from: c */
        boolean mo343c(AbstractC0876b abstractC0876b, Menu menu);

        /* renamed from: d */
        boolean mo344d(AbstractC0876b abstractC0876b, MenuItem menuItem);
    }

    /* renamed from: c */
    public abstract void mo425c();

    /* renamed from: d */
    public abstract View mo426d();

    /* renamed from: e */
    public abstract Menu mo427e();

    /* renamed from: f */
    public abstract MenuInflater mo428f();

    /* renamed from: g */
    public abstract CharSequence mo429g();

    /* renamed from: h */
    public Object mo5156h() {
        return this.f4766a;
    }

    /* renamed from: i */
    public abstract CharSequence mo430i();

    /* renamed from: j */
    public boolean mo5157j() {
        return this.f4767b;
    }

    /* renamed from: k */
    public abstract void mo431k();

    /* renamed from: l */
    public abstract boolean mo432l();

    /* renamed from: m */
    public abstract void mo433m(View view);

    /* renamed from: n */
    public abstract void mo434n(int i);

    /* renamed from: o */
    public abstract void mo435o(CharSequence charSequence);

    /* renamed from: p */
    public void mo5158p(Object obj) {
        this.f4766a = obj;
    }

    /* renamed from: q */
    public abstract void mo436q(int i);

    /* renamed from: r */
    public abstract void mo437r(CharSequence charSequence);

    /* renamed from: s */
    public void mo438s(boolean z) {
        this.f4767b = z;
    }
}
