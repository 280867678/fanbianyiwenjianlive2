package cd;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

@AbstractC22935(17)
/* renamed from: cd.̗̖̖̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22693 extends C22687 {

    /* renamed from: ̗̗̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private C22553 f68701;

    /* renamed from: ̗̗̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private C22553 f68702;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22693(TextView textView) {
        super(textView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // cd.C22687
    /* renamed from: ̗ */
    public void mo69190(AttributeSet attributeSet, int i) {
        super.mo69190(attributeSet, i);
        Context context = this.f68663.getContext();
        C22666 r1 = C22666.m73003();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C22830.AppCompatTextHelper, i, 0);
        if (obtainStyledAttributes.hasValue(C22830.AppCompatTextHelper_android_drawableStart)) {
            this.f68701 = m69208(context, r1, obtainStyledAttributes.getResourceId(C22830.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (obtainStyledAttributes.hasValue(C22830.AppCompatTextHelper_android_drawableEnd)) {
            this.f68702 = m69208(context, r1, obtainStyledAttributes.getResourceId(C22830.AppCompatTextHelper_android_drawableEnd, 0));
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // cd.C22687
    /* renamed from: ̗̙̖̗̙̖ */
    public void mo73047() {
        super.mo73047();
        if (this.f68701 != null || this.f68702 != null) {
            Drawable[] compoundDrawablesRelative = this.f68663.getCompoundDrawablesRelative();
            m69207(compoundDrawablesRelative[0], this.f68701);
            m69207(compoundDrawablesRelative[2], this.f68702);
        }
    }
}
