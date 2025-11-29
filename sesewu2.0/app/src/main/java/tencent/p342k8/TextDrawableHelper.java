package tencent.p342k8;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import tencent.p466o8.TextAppearance;
import tencent.p466o8.TextAppearanceFontCallback;

/* renamed from: tencent.k8.i */
/* loaded from: classes.dex */
public class TextDrawableHelper {

    /* renamed from: c */
    public float f12716c;

    /* renamed from: e */
    public WeakReference<AbstractC2868b> f12718e;

    /* renamed from: f */
    public TextAppearance f12719f;

    /* renamed from: a */
    public final TextPaint f12714a = new TextPaint(1);

    /* renamed from: b */
    public final TextAppearanceFontCallback f12715b = new C2867a();

    /* renamed from: d */
    public boolean f12717d = true;

    /* compiled from: TextDrawableHelper.java */
    /* renamed from: tencent.k8.i$a */
    /* loaded from: classes.dex */
    public class C2867a extends TextAppearanceFontCallback {
        public C2867a() {
        }

        @Override // tencent.p466o8.TextAppearanceFontCallback
        /* renamed from: a */
        public void mo5434a(int i) {
            TextDrawableHelper iVar = TextDrawableHelper.this;
            iVar.f12717d = true;
            AbstractC2868b bVar = iVar.f12718e.get();
            if (bVar != null) {
                bVar.mo112a();
            }
        }

        @Override // tencent.p466o8.TextAppearanceFontCallback
        /* renamed from: b */
        public void mo5433b(Typeface typeface, boolean z) {
            if (!z) {
                TextDrawableHelper iVar = TextDrawableHelper.this;
                iVar.f12717d = true;
                AbstractC2868b bVar = iVar.f12718e.get();
                if (bVar != null) {
                    bVar.mo112a();
                }
            }
        }
    }

    /* compiled from: TextDrawableHelper.java */
    /* renamed from: tencent.k8.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC2868b {
        /* renamed from: a */
        void mo112a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public TextDrawableHelper(AbstractC2868b bVar) {
        this.f12718e = new WeakReference<>(null);
        this.f12718e = new WeakReference<>(bVar);
    }

    /* renamed from: a */
    public float m7407a(String str) {
        if (!this.f12717d) {
            return this.f12716c;
        }
        float measureText = str == null ? 0.0f : this.f12714a.measureText((CharSequence) str, 0, str.length());
        this.f12716c = measureText;
        this.f12717d = false;
        return measureText;
    }

    /* renamed from: b */
    public void m7406b(TextAppearance bVar, Context context) {
        if (this.f12719f != bVar) {
            this.f12719f = bVar;
            if (bVar != null) {
                bVar.m5436f(context, this.f12714a, this.f12715b);
                AbstractC2868b bVar2 = this.f12718e.get();
                if (bVar2 != null) {
                    this.f12714a.drawableState = bVar2.getState();
                }
                bVar.m5437e(context, this.f12714a, this.f12715b);
                this.f12717d = true;
            }
            AbstractC2868b bVar3 = this.f12718e.get();
            if (bVar3 != null) {
                bVar3.mo112a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }
}
