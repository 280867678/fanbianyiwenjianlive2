package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public abstract class ActionProvider {

    /* renamed from: a */
    public final Context f3537a;

    /* renamed from: b */
    public SubUiVisibilityListener f3538b;

    /* renamed from: c */
    public VisibilityListener f3539c;

    /* loaded from: classes.dex */
    public interface SubUiVisibilityListener {
        /* renamed from: b */
        void mo39759b(boolean z);
    }

    /* loaded from: classes.dex */
    public interface VisibilityListener {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public ActionProvider(Context context) {
        this.f3537a = context;
    }

    /* renamed from: a */
    public View mo39769a(MenuItem menuItem) {
        return mo39763c();
    }

    /* renamed from: a */
    public void mo39768a(SubMenu subMenu) {
    }

    /* renamed from: a */
    public boolean mo39770a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo39764b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo39763c();

    /* renamed from: d */
    public boolean mo39762d() {
        return false;
    }

    /* renamed from: e */
    public boolean mo39761e() {
        return false;
    }

    /* renamed from: f */
    public void m39760f() {
        this.f3539c = null;
        this.f3538b = null;
    }

    /* renamed from: a */
    public void m39765a(boolean z) {
        SubUiVisibilityListener subUiVisibilityListener = this.f3538b;
        if (subUiVisibilityListener != null) {
            subUiVisibilityListener.mo39759b(z);
        }
    }

    /* renamed from: a */
    public void m39767a(SubUiVisibilityListener subUiVisibilityListener) {
        this.f3538b = subUiVisibilityListener;
    }

    /* renamed from: a */
    public void mo39766a(VisibilityListener visibilityListener) {
        if (!(this.f3539c == null || visibilityListener == null)) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3539c = visibilityListener;
    }
}
