package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;

/* compiled from: ActionProvider.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f1078d = "ActionProvider(support)";

    /* renamed from: a  reason: collision with root package name */
    private final Context f1079a;

    /* renamed from: b  reason: collision with root package name */
    private a f1080b;

    /* renamed from: c  reason: collision with root package name */
    private AbstractC0030b f1081c;

    /* compiled from: ActionProvider.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public interface a {
        void b(boolean z);
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: androidx.core.view.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0030b {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public b(Context context) {
        this.f1079a = context;
    }

    public Context a() {
        return this.f1079a;
    }

    public void a(SubMenu subMenu) {
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public abstract View d();

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public void g() {
        if (this.f1081c != null && f()) {
            this.f1081c.onActionProviderVisibilityChanged(c());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void h() {
        this.f1081c = null;
        this.f1080b = null;
    }

    public View a(MenuItem menuItem) {
        return d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(boolean z) {
        a aVar = this.f1080b;
        if (aVar != null) {
            aVar.b(z);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(a aVar) {
        this.f1080b = aVar;
    }

    public void a(AbstractC0030b bVar) {
        if (!(this.f1081c == null || bVar == null)) {
            Log.w(f1078d, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f1081c = bVar;
    }
}
