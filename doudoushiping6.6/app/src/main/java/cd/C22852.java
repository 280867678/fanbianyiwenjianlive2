package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportMenu;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22852 extends ActionMode {
    final Context mContext;

    /* renamed from: ̗̖̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    final AbstractC22849 f69319;

    public C22852(Context context, AbstractC22849 r2) {
        this.mContext = context;
        this.f69319 = r2;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f69319.getTag();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f69319.setTag(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f69319.setTitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f69319.setSubtitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f69319.invalidate();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f69319.finish();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return C22761.m69108(this.mContext, (SupportMenu) this.f69319.getMenu());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f69319.getTitle();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f69319.setTitle(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f69319.getSubtitle();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f69319.setSubtitle(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f69319.getCustomView();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f69319.setCustomView(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f69319.getMenuInflater();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f69319.getTitleOptionalHint();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f69319.setTitleOptionalHint(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f69319.isTitleOptional();
    }
}
