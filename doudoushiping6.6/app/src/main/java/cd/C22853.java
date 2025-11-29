package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.p022v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22853 extends AbstractC22849 implements AbstractC22814 {
    private Context mContext;

    /* renamed from: ̗̖̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    private ActionBarContextView f69320;

    /* renamed from: ̗̖̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69321;

    /* renamed from: ̗̖̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private WeakReference<View> f69322;

    /* renamed from: ̗̖̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private AbstractC22848 f69323;

    /* renamed from: ̗̖̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69324;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private C22807 f69325;

    /* renamed from: ̖ */
    public void m68932(SubMenuC22769 r1) {
    }

    /* renamed from: ̖ */
    public void m68931(C22807 r1, boolean z) {
    }

    public C22853(Context context, ActionBarContextView actionBarContextView, AbstractC22848 r3, boolean z) {
        this.mContext = context;
        this.f69320 = actionBarContextView;
        this.f69323 = r3;
        this.f69325 = new C22807(actionBarContextView.getContext()).m73202(1);
        this.f69325.mo69059(this);
        this.f69324 = z;
    }

    @Override // cd.AbstractC22849
    public void setTitle(CharSequence charSequence) {
        this.f69320.setTitle(charSequence);
    }

    @Override // cd.AbstractC22849
    public void setSubtitle(CharSequence charSequence) {
        this.f69320.setSubtitle(charSequence);
    }

    @Override // cd.AbstractC22849
    public void setTitle(int i) {
        setTitle(this.mContext.getString(i));
    }

    @Override // cd.AbstractC22849
    public void setSubtitle(int i) {
        setSubtitle(this.mContext.getString(i));
    }

    @Override // cd.AbstractC22849
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.f69320.setTitleOptional(z);
    }

    @Override // cd.AbstractC22849
    public boolean isTitleOptional() {
        return this.f69320.isTitleOptional();
    }

    @Override // cd.AbstractC22849
    public void setCustomView(View view) {
        this.f69320.setCustomView(view);
        this.f69322 = view != null ? new WeakReference<>(view) : null;
    }

    @Override // cd.AbstractC22849
    public void invalidate() {
        this.f69323.mo68782(this, this.f69325);
    }

    @Override // cd.AbstractC22849
    public void finish() {
        if (!this.f69321) {
            this.f69321 = true;
            this.f69320.sendAccessibilityEvent(32);
            this.f69323.mo68779(this);
        }
    }

    @Override // cd.AbstractC22849
    public Menu getMenu() {
        return this.f69325;
    }

    @Override // cd.AbstractC22849
    public CharSequence getTitle() {
        return this.f69320.getTitle();
    }

    @Override // cd.AbstractC22849
    public CharSequence getSubtitle() {
        return this.f69320.getSubtitle();
    }

    @Override // cd.AbstractC22849
    public View getCustomView() {
        WeakReference<View> weakReference = this.f69322;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // cd.AbstractC22849
    public MenuInflater getMenuInflater() {
        return new C22857(this.f69320.getContext());
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public boolean mo68812(C22807 r1, MenuItem menuItem) {
        return this.f69323.mo68780(this, menuItem);
    }

    /* renamed from: ̗ */
    public boolean m68930(SubMenuC22769 r4) {
        if (!r4.hasVisibleItems()) {
            return true;
        }
        new C22752(this.f69320.getContext(), r4).show();
        return true;
    }

    @Override // cd.AbstractC22814
    /* renamed from: ̗ */
    public void mo68813(C22807 r1) {
        invalidate();
        this.f69320.showOverflowMenu();
    }

    @Override // cd.AbstractC22849
    /* renamed from: ̙̖̗̗̙ */
    public boolean mo73293() {
        return this.f69324;
    }
}
