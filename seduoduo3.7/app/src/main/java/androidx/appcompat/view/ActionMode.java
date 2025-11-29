package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public abstract class ActionMode {

    /* renamed from: a */
    public Object f497a;

    /* renamed from: b */
    public boolean f498b;

    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void mo42371a(ActionMode actionMode);

        /* renamed from: a */
        boolean mo42370a(ActionMode actionMode, Menu menu);

        /* renamed from: a */
        boolean mo42369a(ActionMode actionMode, MenuItem menuItem);

        /* renamed from: b */
        boolean mo42367b(ActionMode actionMode, Menu menu);
    }

    /* renamed from: a */
    public abstract void mo42386a();

    /* renamed from: a */
    public abstract void mo42385a(int i);

    /* renamed from: a */
    public abstract void mo42384a(View view);

    /* renamed from: a */
    public abstract void mo42383a(CharSequence charSequence);

    /* renamed from: a */
    public void m42394a(Object obj) {
        this.f497a = obj;
    }

    /* renamed from: b */
    public abstract View mo42381b();

    /* renamed from: b */
    public abstract void mo42380b(int i);

    /* renamed from: b */
    public abstract void mo42379b(CharSequence charSequence);

    /* renamed from: c */
    public abstract Menu mo42378c();

    /* renamed from: d */
    public abstract MenuInflater mo42377d();

    /* renamed from: e */
    public abstract CharSequence mo42376e();

    /* renamed from: f */
    public Object m42393f() {
        return this.f497a;
    }

    /* renamed from: g */
    public abstract CharSequence mo42375g();

    /* renamed from: h */
    public boolean m42392h() {
        return this.f498b;
    }

    /* renamed from: i */
    public abstract void mo42374i();

    /* renamed from: j */
    public boolean mo42373j() {
        return false;
    }

    /* renamed from: a */
    public void mo42382a(boolean z) {
        this.f498b = z;
    }
}
