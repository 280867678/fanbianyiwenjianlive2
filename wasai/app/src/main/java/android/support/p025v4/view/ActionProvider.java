package android.support.p025v4.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: android.support.v4.view.c */
/* loaded from: classes.dex */
public abstract class ActionProvider {

    /* renamed from: a */
    private final Context f2430a;

    /* renamed from: b */
    private AbstractC0483a f2431b;

    /* renamed from: c */
    private AbstractC0484b f2432c;

    /* compiled from: ActionProvider.java */
    /* renamed from: android.support.v4.view.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0483a {
        /* renamed from: a */
        void mo21876a(boolean z);
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: android.support.v4.view.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC0484b {
        /* renamed from: a */
        void mo22939a(boolean z);
    }

    /* renamed from: a */
    public abstract View mo22937a();

    /* renamed from: a */
    public void mo22936a(SubMenu subMenu) {
    }

    /* renamed from: b */
    public boolean mo22929b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo22928c() {
        return true;
    }

    /* renamed from: d */
    public boolean mo22935d() {
        return false;
    }

    /* renamed from: e */
    public boolean mo22934e() {
        return false;
    }

    public ActionProvider(Context context) {
        this.f2430a = context;
    }

    /* renamed from: a */
    public View mo22930a(MenuItem menuItem) {
        return mo22937a();
    }

    /* renamed from: a */
    public void m23755a(boolean z) {
        AbstractC0483a aVar = this.f2431b;
        if (aVar != null) {
            aVar.mo21876a(z);
        }
    }

    /* renamed from: a */
    public void m23756a(AbstractC0483a aVar) {
        this.f2431b = aVar;
    }

    /* renamed from: a */
    public void mo22931a(AbstractC0484b bVar) {
        if (!(this.f2432c == null || bVar == null)) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f2432c = bVar;
    }

    /* renamed from: f */
    public void m23754f() {
        this.f2432c = null;
        this.f2431b = null;
    }
}
