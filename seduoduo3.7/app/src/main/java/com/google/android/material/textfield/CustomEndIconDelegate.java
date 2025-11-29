package com.google.android.material.textfield;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class CustomEndIconDelegate extends EndIconDelegate {
    public CustomEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public void mo19626a() {
        this.f23753a.setEndIconOnClickListener(null);
        this.f23753a.setEndIconOnLongClickListener(null);
    }
}
