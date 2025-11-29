package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̙̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22894 extends AbstractC22849 implements AbstractC22814 {

    /* renamed from: ̗̖̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private WeakReference<View> f69550;

    /* renamed from: ̗̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22883 f69551;

    /* renamed from: ̗̖̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private AbstractC22848 f69552;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private final C22807 f69553;

    /* renamed from: ̗̖̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    private final Context f69554;

    /* renamed from: ̖ */
    public void m68816(SubMenuC22769 r1) {
    }

    /* renamed from: ̖ */
    public void m68815(C22807 r1, boolean z) {
    }

    public C22894(C22883 r1, Context context, AbstractC22848 r3) {
        this.f69551 = r1;
        this.f69554 = context;
        this.f69552 = r3;
        this.f69553 = new C22807(context).m73202(1);
        this.f69553.mo69059(this);
    }

    @Override // cd.AbstractC22849
    public MenuInflater getMenuInflater() {
        return new C22857(this.f69554);
    }

    @Override // cd.AbstractC22849
    public Menu getMenu() {
        return this.f69553;
    }

    @Override // cd.AbstractC22849
    public void finish() {
        if (this.f69551.f69509 == this) {
            if (!C22883.m68825(this.f69551.f69499, this.f69551.f69505, false)) {
                C22883 r0 = this.f69551;
                r0.f69518 = this;
                r0.f69506 = this.f69552;
            } else {
                this.f69552.mo68779(this);
            }
            this.f69552 = null;
            this.f69551.m73361(false);
            this.f69551.f69496.̗̖̖̖̙̖();
            this.f69551.f69507.mo72949().sendAccessibilityEvent(32);
            this.f69551.f69523.setHideOnContentScrollEnabled(this.f69551.f69503);
            this.f69551.f69509 = null;
        }
    }

    @Override // cd.AbstractC22849
    public void invalidate() {
        if (this.f69551.f69509 == this) {
            this.f69553.m73212();
            try {
                this.f69552.mo68782(this, this.f69553);
            } finally {
                this.f69553.m73217();
            }
        }
    }

    /* renamed from: ̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73379() {
        this.f69553.m73212();
        try {
            return this.f69552.mo68781(this, this.f69553);
        } finally {
            this.f69553.m73217();
        }
    }

    @Override // cd.AbstractC22849
    public void setCustomView(View view) {
        this.f69551.f69496.setCustomView(view);
        this.f69550 = new WeakReference<>(view);
    }

    @Override // cd.AbstractC22849
    public void setSubtitle(CharSequence charSequence) {
        this.f69551.f69496.setSubtitle(charSequence);
    }

    @Override // cd.AbstractC22849
    public void setTitle(CharSequence charSequence) {
        this.f69551.f69496.setTitle(charSequence);
    }

    @Override // cd.AbstractC22849
    public void setTitle(int i) {
        setTitle(this.f69551.mContext.getResources().getString(i));
    }

    @Override // cd.AbstractC22849
    public void setSubtitle(int i) {
        setSubtitle(this.f69551.mContext.getResources().getString(i));
    }

    @Override // cd.AbstractC22849
    public CharSequence getTitle() {
        return this.f69551.f69496.getTitle();
    }

    @Override // cd.AbstractC22849
    public CharSequence getSubtitle() {
        return this.f69551.f69496.getSubtitle();
    }

    @Override // cd.AbstractC22849
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.f69551.f69496.setTitleOptional(z);
    }

    @Override // cd.AbstractC22849
    public boolean isTitleOptional() {
        return this.f69551.f69496.isTitleOptional();
    }

    @Override // cd.AbstractC22849
    public View getCustomView() {
        WeakReference<View> weakReference = this.f69550;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public boolean mo68812(C22807 r1, MenuItem menuItem) {
        AbstractC22848 r12 = this.f69552;
        if (r12 != null) {
            return r12.mo68780(this, menuItem);
        }
        return false;
    }

    /* renamed from: ̗ */
    public boolean m68814(SubMenuC22769 r4) {
        if (this.f69552 == null) {
            return false;
        }
        if (!r4.hasVisibleItems()) {
            return true;
        }
        new C22752(this.f69551.getThemedContext(), r4).show();
        return true;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public void mo68813(C22807 r1) {
        if (this.f69552 != null) {
            invalidate();
            this.f69551.f69496.showOverflowMenu();
        }
    }
}
