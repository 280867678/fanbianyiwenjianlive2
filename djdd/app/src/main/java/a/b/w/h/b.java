package a.b.w.h;

import a.b.a.o0;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* compiled from: ActionMode.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private Object f850a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f851b;

    /* compiled from: ActionMode.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(b bVar);

        boolean a(b bVar, Menu menu);

        boolean a(b bVar, MenuItem menuItem);

        boolean b(b bVar, Menu menu);
    }

    public abstract void a();

    public abstract void a(int i2);

    public abstract void a(View view);

    public abstract void a(CharSequence charSequence);

    public void a(Object obj) {
        this.f850a = obj;
    }

    public abstract View b();

    public abstract void b(int i2);

    public abstract void b(CharSequence charSequence);

    public abstract Menu c();

    public abstract MenuInflater d();

    public abstract CharSequence e();

    public Object f() {
        return this.f850a;
    }

    public abstract CharSequence g();

    public boolean h() {
        return this.f851b;
    }

    public abstract void i();

    public boolean j() {
        return false;
    }

    @o0({o0.a.LIBRARY_GROUP})
    public boolean k() {
        return true;
    }

    public void a(boolean z) {
        this.f851b = z;
    }
}
