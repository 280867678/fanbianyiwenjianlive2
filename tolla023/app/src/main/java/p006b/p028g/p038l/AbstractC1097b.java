package p006b.p028g.p038l;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: b.g.l.b */
/* loaded from: classes.dex */
public abstract class AbstractC1097b {

    /* renamed from: a */
    private final Context f5648a;

    /* renamed from: b */
    private AbstractC1098a f5649b;

    /* renamed from: c */
    private AbstractC1099b f5650c;

    /* renamed from: b.g.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1098a {
        /* renamed from: a */
        void mo22858a(boolean z);
    }

    /* renamed from: b.g.l.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1099b {
        /* renamed from: onActionProviderVisibilityChanged */
        void mo22857xc27331dc(boolean z);
    }

    public AbstractC1097b(Context context) {
        this.f5648a = context;
    }

    /* renamed from: a */
    public boolean mo22869a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo22868b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo22867c();

    /* renamed from: d */
    public View mo22866d(MenuItem menuItem) {
        return mo22867c();
    }

    /* renamed from: e */
    public boolean mo22865e() {
        return false;
    }

    /* renamed from: f */
    public void mo22864f(SubMenu subMenu) {
    }

    /* renamed from: g */
    public boolean mo22863g() {
        return false;
    }

    /* renamed from: h */
    public void m22862h() {
        this.f5650c = null;
        this.f5649b = null;
    }

    /* renamed from: i */
    public void m22861i(AbstractC1098a abstractC1098a) {
        this.f5649b = abstractC1098a;
    }

    /* renamed from: j */
    public void mo22860j(AbstractC1099b abstractC1099b) {
        if (this.f5650c != null && abstractC1099b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f5650c = abstractC1099b;
    }

    /* renamed from: k */
    public void m22859k(boolean z) {
        AbstractC1098a abstractC1098a = this.f5649b;
        if (abstractC1098a != null) {
            abstractC1098a.mo22858a(z);
        }
    }
}
