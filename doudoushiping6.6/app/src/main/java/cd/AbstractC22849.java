package cd;

import android.support.annotation.RestrictTo;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* renamed from: cd.̗̗̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22849 {

    /* renamed from: ̗̖̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69315;

    /* renamed from: ̗̖̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    private Object f69316;

    public abstract void finish();

    public abstract View getCustomView();

    public abstract Menu getMenu();

    public abstract MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public abstract CharSequence getTitle();

    public abstract void invalidate();

    public boolean isTitleOptional() {
        return false;
    }

    public abstract void setCustomView(View view);

    public abstract void setSubtitle(int i);

    public abstract void setSubtitle(CharSequence charSequence);

    public abstract void setTitle(int i);

    public abstract void setTitle(CharSequence charSequence);

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̙̖̗̗̙  reason: not valid java name and contains not printable characters */
    public boolean mo73293() {
        return true;
    }

    public void setTag(Object obj) {
        this.f69316 = obj;
    }

    public Object getTag() {
        return this.f69316;
    }

    public void setTitleOptionalHint(boolean z) {
        this.f69315 = z;
    }

    public boolean getTitleOptionalHint() {
        return this.f69315;
    }
}
