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
    private Object f554a;

    /* renamed from: b */
    private boolean f555b;

    /* compiled from: ActionMode.java */
    /* renamed from: androidx.appcompat.view.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0137a {
        /* renamed from: a */
        void mo38382a(ActionMode bVar);

        /* renamed from: a */
        boolean mo38381a(ActionMode bVar, Menu menu);

        /* renamed from: a */
        boolean mo38380a(ActionMode bVar, MenuItem menuItem);

        /* renamed from: b */
        boolean mo38378b(ActionMode bVar, Menu menu);
    }

    /* renamed from: a */
    public abstract MenuInflater mo38401a();

    /* renamed from: a */
    public abstract void mo38400a(int i);

    /* renamed from: a */
    public abstract void mo38399a(View view);

    /* renamed from: a */
    public abstract void mo38396a(CharSequence charSequence);

    /* renamed from: b */
    public abstract Menu mo38394b();

    /* renamed from: b */
    public abstract void mo38393b(int i);

    /* renamed from: b */
    public abstract void mo38391b(CharSequence charSequence);

    /* renamed from: c */
    public abstract void mo38390c();

    /* renamed from: d */
    public abstract void mo38389d();

    /* renamed from: f */
    public abstract CharSequence mo38388f();

    /* renamed from: g */
    public abstract CharSequence mo38387g();

    /* renamed from: h */
    public boolean mo38386h() {
        return false;
    }

    /* renamed from: i */
    public abstract View mo38385i();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: l */
    public boolean mo38384l() {
        return true;
    }

    /* renamed from: a */
    public void m38409a(Object obj) {
        this.f554a = obj;
    }

    /* renamed from: j */
    public Object m38408j() {
        return this.f554a;
    }

    /* renamed from: a */
    public void mo38395a(boolean z) {
        this.f555b = z;
    }

    /* renamed from: k */
    public boolean m38407k() {
        return this.f555b;
    }
}
