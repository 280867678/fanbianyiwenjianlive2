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
    private static final String f5416a = "ActionProvider(support)";

    /* renamed from: b */
    private final Context f5417b;

    /* renamed from: c */
    private AbstractC0624a f5418c;

    /* renamed from: d */
    private AbstractC0625b f5419d;

    /* compiled from: ActionProvider.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.core.view.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0624a {
        /* renamed from: d */
        void mo38471d(boolean z);
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: androidx.core.view.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0625b {
        /* renamed from: a */
        void mo38467a(boolean z);
    }

    /* renamed from: a */
    public abstract View mo38486a();

    /* renamed from: a */
    public void mo38484a(SubMenu subMenu) {
    }

    /* renamed from: b */
    public boolean mo38480b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo38479c() {
        return false;
    }

    /* renamed from: d */
    public boolean mo38478d() {
        return false;
    }

    /* renamed from: e */
    public boolean mo38477e() {
        return true;
    }

    public ActionProvider(Context context) {
        this.f5417b = context;
    }

    /* renamed from: g */
    public Context m38475g() {
        return this.f5417b;
    }

    /* renamed from: a */
    public View mo38485a(MenuItem menuItem) {
        return mo38486a();
    }

    /* renamed from: f */
    public void mo38476f() {
        if (this.f5419d != null && mo38478d()) {
            this.f5419d.mo38467a(mo38477e());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m38481a(boolean z) {
        AbstractC0624a aVar = this.f5418c;
        if (aVar != null) {
            aVar.mo38471d(z);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m38483a(AbstractC0624a aVar) {
        this.f5418c = aVar;
    }

    /* renamed from: a */
    public void mo38482a(AbstractC0625b bVar) {
        if (!(this.f5419d == null || bVar == null)) {
            Log.w(f5416a, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f5419d = bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: h */
    public void m38474h() {
        this.f5419d = null;
        this.f5418c = null;
    }
}
