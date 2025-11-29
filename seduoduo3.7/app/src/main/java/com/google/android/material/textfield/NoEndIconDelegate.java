package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class NoEndIconDelegate extends EndIconDelegate {
    public NoEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public void mo19626a() {
        this.f23753a.setEndIconOnClickListener(null);
        this.f23753a.setEndIconDrawable((Drawable) null);
        this.f23753a.setEndIconContentDescription((CharSequence) null);
    }
}
