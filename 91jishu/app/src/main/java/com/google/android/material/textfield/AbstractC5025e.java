package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.e */
/* loaded from: classes.dex */
public abstract class AbstractC5025e {

    /* renamed from: a */
    TextInputLayout f19473a;

    /* renamed from: b */
    Context f19474b;

    /* renamed from: c */
    CheckableImageButton f19475c;

    public AbstractC5025e(TextInputLayout textInputLayout) {
        this.f19473a = textInputLayout;
        this.f19474b = textInputLayout.getContext();
        this.f19475c = textInputLayout.getEndIconView();
    }

    /* renamed from: a */
    public abstract void mo8645a();

    /* renamed from: b */
    public boolean mo8689b(int i) {
        return true;
    }

    /* renamed from: c */
    public void mo8688c(boolean z) {
    }

    /* renamed from: d */
    public boolean mo8687d() {
        return false;
    }
}
