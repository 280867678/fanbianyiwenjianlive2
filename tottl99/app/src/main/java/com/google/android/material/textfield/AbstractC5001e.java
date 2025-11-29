package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.e */
/* loaded from: classes.dex */
public abstract class AbstractC5001e {

    /* renamed from: a */
    TextInputLayout f19460a;

    /* renamed from: b */
    Context f19461b;

    /* renamed from: c */
    CheckableImageButton f19462c;

    public AbstractC5001e(TextInputLayout textInputLayout) {
        this.f19460a = textInputLayout;
        this.f19461b = textInputLayout.getContext();
        this.f19462c = textInputLayout.getEndIconView();
    }

    /* renamed from: a */
    public abstract void mo18244a();

    /* renamed from: b */
    public boolean mo18260b(int i) {
        return true;
    }

    /* renamed from: c */
    public void mo18245c(boolean z) {
    }

    /* renamed from: d */
    public boolean mo18261d() {
        return false;
    }
}
