package com.google.android.material.resources;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class CancelableFontCallback extends TextAppearanceFontCallback {

    /* renamed from: a */
    public final Typeface f23293a;

    /* renamed from: b */
    public final ApplyFont f23294b;

    /* renamed from: c */
    public boolean f23295c;

    /* loaded from: classes.dex */
    public interface ApplyFont {
        /* renamed from: a */
        void mo20263a(Typeface typeface);
    }

    public CancelableFontCallback(ApplyFont applyFont, Typeface typeface) {
        this.f23293a = typeface;
        this.f23294b = applyFont;
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    /* renamed from: a */
    public void mo20233a(Typeface typeface, boolean z) {
        m20264a(typeface);
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    /* renamed from: a */
    public void mo20234a(int i) {
        m20264a(this.f23293a);
    }

    /* renamed from: a */
    public void m20265a() {
        this.f23295c = true;
    }

    /* renamed from: a */
    public final void m20264a(Typeface typeface) {
        if (!this.f23295c) {
            this.f23294b.mo20263a(typeface);
        }
    }
}
