package tencent.p714w8;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: tencent.w8.m */
/* loaded from: classes.dex */
public abstract class EndIconDelegate {

    /* renamed from: a */
    public TextInputLayout f23631a;

    /* renamed from: b */
    public Context f23632b;

    /* renamed from: c */
    public CheckableImageButton f23633c;

    public EndIconDelegate(TextInputLayout textInputLayout) {
        this.f23631a = textInputLayout;
        this.f23632b = textInputLayout.getContext();
        this.f23633c = textInputLayout.getEndIconView();
    }

    /* renamed from: a */
    public abstract void mo1804a();

    /* renamed from: b */
    public boolean mo1819b(int i) {
        return true;
    }

    /* renamed from: c */
    public void mo1818c(boolean z) {
    }

    /* renamed from: d */
    public boolean mo1817d() {
        return false;
    }
}
