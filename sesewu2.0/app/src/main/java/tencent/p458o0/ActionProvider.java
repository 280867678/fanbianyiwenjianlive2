package tencent.p458o0;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuPresenter;
import tencent.p488p.ActionMenuPresenter;
import tencent.p583s1.outline;

/* renamed from: tencent.o0.b */
/* loaded from: classes.dex */
public abstract class ActionProvider {

    /* renamed from: a */
    public AbstractC3586a f15231a;

    /* renamed from: b */
    public AbstractC3587b f15232b;

    /* compiled from: ActionProvider.java */
    /* renamed from: tencent.o0.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3586a {
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: tencent.o0.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3587b {
    }

    public ActionProvider(Context context) {
    }

    /* renamed from: a */
    public boolean mo6601a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo6600b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo6599c();

    /* renamed from: d */
    public View mo6598d(MenuItem menuItem) {
        return mo6599c();
    }

    /* renamed from: e */
    public boolean mo6597e() {
        return false;
    }

    /* renamed from: f */
    public void mo6596f(SubMenu subMenu) {
    }

    /* renamed from: g */
    public boolean mo6595g() {
        return false;
    }

    /* renamed from: h */
    public void mo6594h(AbstractC3587b bVar) {
        if (this.f15232b != null) {
            StringBuilder T = outline.m3646T("setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this ");
            T.append(getClass().getSimpleName());
            T.append(" instance while it is still in use somewhere else?");
            Log.w("ActionProvider(support)", T.toString());
        }
        this.f15232b = bVar;
    }

    /* renamed from: i */
    public void m6593i(boolean z) {
        AbstractC3586a aVar = this.f15231a;
        if (aVar != null) {
            ActionMenuPresenter cVar = (ActionMenuPresenter) aVar;
            if (z) {
                MenuPresenter.AbstractC3581a aVar2 = cVar.f15072e;
                if (aVar2 != null) {
                    aVar2.mo5215b(cVar.f15070c);
                    return;
                }
                return;
            }
            MenuBuilder gVar = cVar.f15070c;
            if (gVar != null) {
                gVar.m6670c(false);
            }
        }
    }
}
