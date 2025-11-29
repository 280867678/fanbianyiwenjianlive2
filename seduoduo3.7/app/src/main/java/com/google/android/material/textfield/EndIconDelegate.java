package com.google.android.material.textfield;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes.dex */
public abstract class EndIconDelegate {

    /* renamed from: a */
    public TextInputLayout f23753a;

    /* renamed from: b */
    public Context f23754b;

    /* renamed from: c */
    public CheckableImageButton f23755c;

    public EndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        this.f23753a = textInputLayout;
        this.f23754b = textInputLayout.getContext();
        this.f23755c = textInputLayout.getEndIconView();
    }

    /* renamed from: a */
    public abstract void mo19626a();

    /* renamed from: a */
    public void mo19674a(boolean z) {
    }

    /* renamed from: a */
    public boolean mo19675a(int i) {
        return true;
    }

    /* renamed from: b */
    public boolean mo19673b() {
        return false;
    }
}
