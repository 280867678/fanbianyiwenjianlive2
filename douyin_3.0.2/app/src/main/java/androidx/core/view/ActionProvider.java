package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.b */
/* loaded from: classes.dex */
public abstract class ActionProvider {

    /* renamed from: a */
    private static final String f3993a = "ActionProvider(support)";

    /* renamed from: b */
    private final Context f3994b;

    /* renamed from: c */
    private AbstractC0491a f3995c;

    /* renamed from: d */
    private AbstractC0492b f3996d;

    /* compiled from: ActionProvider.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.core.view.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0491a {
        /* renamed from: d */
        void mo34754d(boolean z);
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: androidx.core.view.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0492b {
        /* renamed from: a */
        void mo34750a(boolean z);
    }

    /* renamed from: a */
    public abstract View mo34769a();

    /* renamed from: a */
    public void mo34767a(SubMenu subMenu) {
    }

    /* renamed from: b */
    public boolean mo34763b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo34762c() {
        return false;
    }

    /* renamed from: d */
    public boolean mo34761d() {
        return false;
    }

    /* renamed from: e */
    public boolean mo34760e() {
        return true;
    }

    public ActionProvider(Context context) {
        this.f3994b = context;
    }

    /* renamed from: g */
    public Context m34758g() {
        return this.f3994b;
    }

    /* renamed from: a */
    public View mo34768a(MenuItem menuItem) {
        return mo34769a();
    }

    /* renamed from: f */
    public void mo34759f() {
        if (this.f3996d != null && mo34761d()) {
            this.f3996d.mo34750a(mo34760e());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m34764a(boolean z) {
        AbstractC0491a aVar = this.f3995c;
        if (aVar != null) {
            aVar.mo34754d(z);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m34766a(AbstractC0491a aVar) {
        this.f3995c = aVar;
    }

    /* renamed from: a */
    public void mo34765a(AbstractC0492b bVar) {
        if (!(this.f3996d == null || bVar == null)) {
            Log.w(f3993a, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3996d = bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: h */
    public void m34757h() {
        this.f3996d = null;
        this.f3995c = null;
    }
}
