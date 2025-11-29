package p006b.p028g.p038l;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: b.g.l.b */
/* loaded from: classes.dex */
public abstract class AbstractC1089b {

    /* renamed from: a */
    private final Context f5663a;

    /* renamed from: b */
    private AbstractC1090a f5664b;

    /* renamed from: c */
    private AbstractC1091b f5665c;

    /* renamed from: b.g.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1090a {
        /* renamed from: a */
        void mo21813a(boolean z);
    }

    /* renamed from: b.g.l.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1091b {
        /* renamed from: onActionProviderVisibilityChanged */
        void mo21812xc27331dc(boolean z);
    }

    public AbstractC1089b(Context context) {
        this.f5663a = context;
    }

    /* renamed from: a */
    public boolean mo21824a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo21823b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo21822c();

    /* renamed from: d */
    public View mo21821d(MenuItem menuItem) {
        return mo21822c();
    }

    /* renamed from: e */
    public boolean mo21820e() {
        return false;
    }

    /* renamed from: f */
    public void mo21819f(SubMenu subMenu) {
    }

    /* renamed from: g */
    public boolean mo21818g() {
        return false;
    }

    /* renamed from: h */
    public void m21817h() {
        this.f5665c = null;
        this.f5664b = null;
    }

    /* renamed from: i */
    public void m21816i(AbstractC1090a abstractC1090a) {
        this.f5664b = abstractC1090a;
    }

    /* renamed from: j */
    public void mo21815j(AbstractC1091b abstractC1091b) {
        if (this.f5665c != null && abstractC1091b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f5665c = abstractC1091b;
    }

    /* renamed from: k */
    public void m21814k(boolean z) {
        AbstractC1090a abstractC1090a = this.f5664b;
        if (abstractC1090a != null) {
            abstractC1090a.mo21813a(z);
        }
    }
}
