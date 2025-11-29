package tencent.p466o8;

import android.graphics.Typeface;

/* renamed from: tencent.o8.a */
/* loaded from: classes.dex */
public final class CancelableFontCallback extends TextAppearanceFontCallback {

    /* renamed from: a */
    public final Typeface f16186a;

    /* renamed from: b */
    public final AbstractC4053a f16187b;

    /* renamed from: c */
    public boolean f16188c;

    /* compiled from: CancelableFontCallback.java */
    /* renamed from: tencent.o8.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4053a {
        /* renamed from: a */
        void mo5442a(Typeface typeface);
    }

    public CancelableFontCallback(AbstractC4053a aVar, Typeface typeface) {
        this.f16186a = typeface;
        this.f16187b = aVar;
    }

    @Override // tencent.p466o8.TextAppearanceFontCallback
    /* renamed from: a */
    public void mo5434a(int i) {
        Typeface typeface = this.f16186a;
        if (!this.f16188c) {
            this.f16187b.mo5442a(typeface);
        }
    }

    @Override // tencent.p466o8.TextAppearanceFontCallback
    /* renamed from: b */
    public void mo5433b(Typeface typeface, boolean z) {
        if (!this.f16188c) {
            this.f16187b.mo5442a(typeface);
        }
    }
}
