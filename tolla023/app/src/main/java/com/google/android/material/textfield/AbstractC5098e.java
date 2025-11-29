package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.e */
/* loaded from: classes.dex */
public abstract class AbstractC5098e {

    /* renamed from: a */
    TextInputLayout f19646a;

    /* renamed from: b */
    Context f19647b;

    /* renamed from: c */
    CheckableImageButton f19648c;

    public AbstractC5098e(TextInputLayout textInputLayout) {
        this.f19646a = textInputLayout;
        this.f19647b = textInputLayout.getContext();
        this.f19648c = textInputLayout.getEndIconView();
    }

    /* renamed from: a */
    public abstract void mo9555a();

    /* renamed from: b */
    public boolean mo9599b(int i) {
        return true;
    }

    /* renamed from: c */
    public void mo9598c(boolean z) {
    }

    /* renamed from: d */
    public boolean mo9597d() {
        return false;
    }
}
