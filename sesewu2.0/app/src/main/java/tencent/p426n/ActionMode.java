package tencent.p426n;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* renamed from: tencent.n.a */
/* loaded from: classes.dex */
public abstract class ActionMode {

    /* renamed from: a */
    public Object f14075a;

    /* renamed from: b */
    public boolean f14076b;

    /* compiled from: ActionMode.java */
    /* renamed from: tencent.n.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3324a {
        /* renamed from: a */
        boolean mo6924a(ActionMode aVar, Menu menu);

        /* renamed from: b */
        void mo6923b(ActionMode aVar);

        /* renamed from: c */
        boolean mo6922c(ActionMode aVar, MenuItem menuItem);

        /* renamed from: d */
        boolean mo6921d(ActionMode aVar, Menu menu);
    }

    /* renamed from: c */
    public abstract void mo6938c();

    /* renamed from: d */
    public abstract View mo6937d();

    /* renamed from: e */
    public abstract Menu mo6936e();

    /* renamed from: f */
    public abstract MenuInflater mo6935f();

    /* renamed from: g */
    public abstract CharSequence mo6934g();

    /* renamed from: h */
    public abstract CharSequence mo6933h();

    /* renamed from: i */
    public abstract void mo6932i();

    /* renamed from: j */
    public abstract boolean mo6931j();

    /* renamed from: k */
    public abstract void mo6930k(View view);

    /* renamed from: l */
    public abstract void mo6929l(int i);

    /* renamed from: m */
    public abstract void mo6928m(CharSequence charSequence);

    /* renamed from: n */
    public abstract void mo6927n(int i);

    /* renamed from: o */
    public abstract void mo6926o(CharSequence charSequence);

    /* renamed from: p */
    public abstract void mo6925p(boolean z);
}
