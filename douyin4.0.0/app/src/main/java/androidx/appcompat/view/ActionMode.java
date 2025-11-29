package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.appcompat.view.b */
/* loaded from: classes.dex */
public abstract class ActionMode {

    /* renamed from: a */
    private Object f552a;

    /* renamed from: b */
    private boolean f553b;

    /* compiled from: ActionMode.java */
    /* renamed from: androidx.appcompat.view.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0141a {
        /* renamed from: a */
        void mo43306a(ActionMode bVar);

        /* renamed from: a */
        boolean mo43305a(ActionMode bVar, Menu menu);

        /* renamed from: a */
        boolean mo43304a(ActionMode bVar, MenuItem menuItem);

        /* renamed from: b */
        boolean mo43302b(ActionMode bVar, Menu menu);
    }

    /* renamed from: a */
    public abstract MenuInflater mo43325a();

    /* renamed from: a */
    public abstract void mo43324a(int i);

    /* renamed from: a */
    public abstract void mo43323a(View view);

    /* renamed from: a */
    public abstract void mo43320a(CharSequence charSequence);

    /* renamed from: b */
    public abstract Menu mo43318b();

    /* renamed from: b */
    public abstract void mo43317b(int i);

    /* renamed from: b */
    public abstract void mo43315b(CharSequence charSequence);

    /* renamed from: c */
    public abstract void mo43314c();

    /* renamed from: d */
    public abstract void mo43313d();

    /* renamed from: f */
    public abstract CharSequence mo43312f();

    /* renamed from: g */
    public abstract CharSequence mo43311g();

    /* renamed from: h */
    public boolean mo43310h() {
        return false;
    }

    /* renamed from: i */
    public abstract View mo43309i();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: l */
    public boolean mo43308l() {
        return true;
    }

    /* renamed from: a */
    public void m43333a(Object obj) {
        this.f552a = obj;
    }

    /* renamed from: j */
    public Object m43332j() {
        return this.f552a;
    }

    /* renamed from: a */
    public void mo43319a(boolean z) {
        this.f553b = z;
    }

    /* renamed from: k */
    public boolean m43331k() {
        return this.f553b;
    }
}
