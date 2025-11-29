package tencent.p466o8;

import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: TextAppearance.java */
/* renamed from: tencent.o8.c */
/* loaded from: classes.dex */
public class C4055c extends TextAppearanceFontCallback {

    /* renamed from: a */
    public final /* synthetic */ TextPaint f16204a;

    /* renamed from: b */
    public final /* synthetic */ TextAppearanceFontCallback f16205b;
    public final /* synthetic */ TextAppearance this$0;

    public C4055c(TextAppearance bVar, TextPaint textPaint, TextAppearanceFontCallback dVar) {
        this.this$0 = bVar;
        this.f16204a = textPaint;
        this.f16205b = dVar;
    }

    @Override // tencent.p466o8.TextAppearanceFontCallback
    /* renamed from: a */
    public void mo5434a(int i) {
        this.f16205b.mo5434a(i);
    }

    @Override // tencent.p466o8.TextAppearanceFontCallback
    /* renamed from: b */
    public void mo5433b(Typeface typeface, boolean z) {
        this.this$0.m5435g(this.f16204a, typeface);
        this.f16205b.mo5433b(typeface, z);
    }
}
