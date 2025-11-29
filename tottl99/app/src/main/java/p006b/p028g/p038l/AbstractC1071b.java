package p006b.p028g.p038l;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: b.g.l.b */
/* loaded from: classes.dex */
public abstract class AbstractC1071b {

    /* renamed from: a */
    private final Context f5657a;

    /* renamed from: b */
    private AbstractC1072a f5658b;

    /* renamed from: c */
    private AbstractC1073b f5659c;

    /* renamed from: b.g.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1072a {
        /* renamed from: a */
        void mo1656a(boolean z);
    }

    /* renamed from: b.g.l.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1073b {
        /* renamed from: onActionProviderVisibilityChanged */
        void mo32994xc27331dc(boolean z);
    }

    public AbstractC1071b(Context context) {
        this.f5657a = context;
    }

    /* renamed from: a */
    public boolean mo799a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo803b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo800c();

    /* renamed from: d */
    public View mo804d(MenuItem menuItem) {
        return mo800c();
    }

    /* renamed from: e */
    public boolean mo801e() {
        return false;
    }

    /* renamed from: f */
    public void mo802f(SubMenu subMenu) {
    }

    /* renamed from: g */
    public boolean mo805g() {
        return false;
    }

    /* renamed from: h */
    public void mo5940h() {
        this.f5659c = null;
        this.f5658b = null;
    }

    /* renamed from: i */
    public void mo5941i(AbstractC1072a abstractC1072a) {
        this.f5658b = abstractC1072a;
    }

    /* renamed from: j */
    public void mo806j(AbstractC1073b abstractC1073b) {
        if (this.f5659c != null && abstractC1073b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f5659c = abstractC1073b;
    }

    /* renamed from: k */
    public void mo5942k(boolean z) {
        AbstractC1072a abstractC1072a = this.f5658b;
        if (abstractC1072a != null) {
            abstractC1072a.mo1656a(z);
        }
    }
}
