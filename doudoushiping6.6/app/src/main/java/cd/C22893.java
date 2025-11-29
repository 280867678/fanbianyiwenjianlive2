package cd;

import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̙̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22893 extends AbstractC23042 {
    private CharSequence mText;

    /* renamed from: ̗̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22883 f69543;

    /* renamed from: ̗̖̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69544;

    /* renamed from: ̗̖̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC23041 f69545;

    /* renamed from: ̗̖̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private View f69546;

    /* renamed from: ̗̖̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    private Object f69547;

    /* renamed from: ̗̙̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private int f69548 = -1;

    /* renamed from: ̙̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    private Drawable f69549;

    public C22893(C22883 r1) {
        this.f69543 = r1;
    }

    @Override // cd.AbstractC23042
    public Object getTag() {
        return this.f69547;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̖̗ */
    public AbstractC23042 mo68676(Object obj) {
        this.f69547 = obj;
        return this;
    }

    /* renamed from: ̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    public AbstractC23041 m73377() {
        return this.f69545;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗ */
    public AbstractC23042 mo68675(AbstractC23041 r1) {
        this.f69545 = r1;
        return this;
    }

    @Override // cd.AbstractC23042
    public View getCustomView() {
        return this.f69546;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̙̖ */
    public AbstractC23042 mo68673(View view) {
        this.f69546 = view;
        if (this.f69548 >= 0) {
            this.f69543.f69510.̗̙̖̙̗(this.f69548);
        }
        return this;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗̗̗̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 mo73374(int i) {
        return mo68673(LayoutInflater.from(this.f69543.getThemedContext()).inflate(i, (ViewGroup) null));
    }

    @Override // cd.AbstractC23042
    public Drawable getIcon() {
        return this.f69549;
    }

    @Override // cd.AbstractC23042
    public int getPosition() {
        return this.f69548;
    }

    /* renamed from: ̙̙̖̖  reason: not valid java name and contains not printable characters */
    public void m73378(int i) {
        this.f69548 = i;
    }

    @Override // cd.AbstractC23042
    public CharSequence getText() {
        return this.mText;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̖ */
    public AbstractC23042 mo68678(Drawable drawable) {
        this.f69549 = drawable;
        if (this.f69548 >= 0) {
            this.f69543.f69510.̗̙̖̙̗(this.f69548);
        }
        return this;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗̗̗̙  reason: not valid java name and contains not printable characters */
    public AbstractC23042 mo73376(int i) {
        return mo68678(C22835.getDrawable(this.f69543.mContext, i));
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗ */
    public AbstractC23042 mo68674(CharSequence charSequence) {
        this.mText = charSequence;
        if (this.f69548 >= 0) {
            this.f69543.f69510.̗̙̖̙̗(this.f69548);
        }
        return this;
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗̗̗̗  reason: not valid java name and contains not printable characters */
    public AbstractC23042 mo73375(int i) {
        return mo68674(this.f69543.mContext.getResources().getText(i));
    }

    @Override // cd.AbstractC23042
    public void select() {
        this.f69543.m68824(this);
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̗̗̖̗  reason: not valid java name and contains not printable characters */
    public AbstractC23042 mo73373(int i) {
        return mo68677(this.f69543.mContext.getResources().getText(i));
    }

    @Override // cd.AbstractC23042
    /* renamed from: ̖ */
    public AbstractC23042 mo68677(CharSequence charSequence) {
        this.f69544 = charSequence;
        if (this.f69548 >= 0) {
            this.f69543.f69510.̗̙̖̙̗(this.f69548);
        }
        return this;
    }

    @Override // cd.AbstractC23042
    public CharSequence getContentDescription() {
        return this.f69544;
    }
}
