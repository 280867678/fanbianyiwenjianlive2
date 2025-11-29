package android.support.p036v7.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* renamed from: android.support.v7.view.b */
/* loaded from: classes.dex */
public abstract class ActionMode {

    /* renamed from: a */
    private Object f3036a;

    /* renamed from: b */
    private boolean f3037b;

    /* compiled from: ActionMode.java */
    /* renamed from: android.support.v7.view.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0592a {
        /* renamed from: a */
        void mo23083a(ActionMode bVar);

        /* renamed from: a */
        boolean mo23082a(ActionMode bVar, Menu menu);

        /* renamed from: a */
        boolean mo23081a(ActionMode bVar, MenuItem menuItem);

        /* renamed from: b */
        boolean mo23078b(ActionMode bVar, Menu menu);
    }

    /* renamed from: a */
    public abstract MenuInflater mo23097a();

    /* renamed from: a */
    public abstract void mo23096a(int i);

    /* renamed from: a */
    public abstract void mo23095a(View view);

    /* renamed from: a */
    public abstract void mo23094a(CharSequence charSequence);

    /* renamed from: b */
    public abstract Menu mo23092b();

    /* renamed from: b */
    public abstract void mo23091b(int i);

    /* renamed from: b */
    public abstract void mo23090b(CharSequence charSequence);

    /* renamed from: c */
    public abstract void mo23089c();

    /* renamed from: d */
    public abstract void mo23088d();

    /* renamed from: f */
    public abstract CharSequence mo23087f();

    /* renamed from: g */
    public abstract CharSequence mo23086g();

    /* renamed from: h */
    public boolean mo23085h() {
        return false;
    }

    /* renamed from: i */
    public abstract View mo23084i();

    /* renamed from: a */
    public void m23104a(Object obj) {
        this.f3036a = obj;
    }

    /* renamed from: j */
    public Object m23103j() {
        return this.f3036a;
    }

    /* renamed from: a */
    public void mo23093a(boolean z) {
        this.f3037b = z;
    }

    /* renamed from: k */
    public boolean m23102k() {
        return this.f3037b;
    }
}
