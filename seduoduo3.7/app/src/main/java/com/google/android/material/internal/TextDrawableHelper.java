package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class TextDrawableHelper {

    /* renamed from: c */
    public float f23097c;
    @Nullable

    /* renamed from: f */
    public TextAppearance f23100f;

    /* renamed from: a */
    public final TextPaint f23095a = new TextPaint(1);

    /* renamed from: b */
    public final TextAppearanceFontCallback f23096b = new TextAppearanceFontCallback() { // from class: com.google.android.material.internal.TextDrawableHelper.1
        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        /* renamed from: a */
        public void mo20233a(@NonNull Typeface typeface, boolean z) {
            if (!z) {
                TextDrawableHelper.this.f23098d = true;
                TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f23099e.get();
                if (textDrawableDelegate != null) {
                    textDrawableDelegate.mo19410a();
                }
            }
        }

        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        /* renamed from: a */
        public void mo20234a(int i) {
            TextDrawableHelper.this.f23098d = true;
            TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f23099e.get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.mo19410a();
            }
        }
    };

    /* renamed from: d */
    public boolean f23098d = true;
    @Nullable

    /* renamed from: e */
    public WeakReference<TextDrawableDelegate> f23099e = new WeakReference<>(null);

    /* loaded from: classes.dex */
    public interface TextDrawableDelegate {
        /* renamed from: a */
        void mo19410a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public TextDrawableHelper(@Nullable TextDrawableDelegate textDrawableDelegate) {
        m20513a(textDrawableDelegate);
    }

    @NonNull
    /* renamed from: b */
    public TextPaint m20506b() {
        return this.f23095a;
    }

    /* renamed from: a */
    public void m20513a(@Nullable TextDrawableDelegate textDrawableDelegate) {
        this.f23099e = new WeakReference<>(textDrawableDelegate);
    }

    /* renamed from: a */
    public void m20507a(boolean z) {
        this.f23098d = z;
    }

    /* renamed from: a */
    public float m20508a(String str) {
        if (!this.f23098d) {
            return this.f23097c;
        }
        this.f23097c = m20509a((CharSequence) str);
        this.f23098d = false;
        return this.f23097c;
    }

    /* renamed from: a */
    public final float m20509a(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f23095a.measureText(charSequence, 0, charSequence.length());
    }

    @Nullable
    /* renamed from: a */
    public TextAppearance m20515a() {
        return this.f23100f;
    }

    /* renamed from: a */
    public void m20510a(@Nullable TextAppearance textAppearance, Context context) {
        if (this.f23100f != textAppearance) {
            this.f23100f = textAppearance;
            if (textAppearance != null) {
                textAppearance.m20238c(context, this.f23095a, this.f23096b);
                TextDrawableDelegate textDrawableDelegate = this.f23099e.get();
                if (textDrawableDelegate != null) {
                    this.f23095a.drawableState = textDrawableDelegate.getState();
                }
                textAppearance.m20239b(context, this.f23095a, this.f23096b);
                this.f23098d = true;
            }
            TextDrawableDelegate textDrawableDelegate2 = this.f23099e.get();
            if (textDrawableDelegate2 != null) {
                textDrawableDelegate2.mo19410a();
                textDrawableDelegate2.onStateChange(textDrawableDelegate2.getState());
            }
        }
    }

    /* renamed from: a */
    public void m20514a(Context context) {
        this.f23100f.m20239b(context, this.f23095a, this.f23096b);
    }
}
