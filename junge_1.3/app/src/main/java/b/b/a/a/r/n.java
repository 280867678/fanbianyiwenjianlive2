package b.b.a.a.r;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import b.b.a.a.u.c;
import b.b.a.a.u.d;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class n {

    /* renamed from: c  reason: collision with root package name */
    public float f2288c;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference<b> f2290e;

    /* renamed from: f  reason: collision with root package name */
    public b.b.a.a.u.b f2291f;

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f2286a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    public final d f2287b = new a();

    /* renamed from: d  reason: collision with root package name */
    public boolean f2289d = true;

    /* loaded from: classes.dex */
    public class a extends d {
        public a() {
        }

        @Override // b.b.a.a.u.d
        public void a(int i) {
            n nVar = n.this;
            nVar.f2289d = true;
            b bVar = nVar.f2290e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // b.b.a.a.u.d
        public void b(Typeface typeface, boolean z) {
            if (!z) {
                n nVar = n.this;
                nVar.f2289d = true;
                b bVar = nVar.f2290e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public n(b bVar) {
        this.f2290e = new WeakReference<>(null);
        this.f2290e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.f2289d) {
            return this.f2288c;
        }
        float measureText = str == null ? 0.0f : this.f2286a.measureText((CharSequence) str, 0, str.length());
        this.f2288c = measureText;
        this.f2289d = false;
        return measureText;
    }

    public void b(b.b.a.a.u.b bVar, Context context) {
        if (this.f2291f != bVar) {
            this.f2291f = bVar;
            if (bVar != null) {
                TextPaint textPaint = this.f2286a;
                d dVar = this.f2287b;
                bVar.a();
                bVar.d(textPaint, bVar.l);
                bVar.b(context, new c(bVar, textPaint, dVar));
                b bVar2 = this.f2290e.get();
                if (bVar2 != null) {
                    this.f2286a.drawableState = bVar2.getState();
                }
                bVar.c(context, this.f2286a, this.f2287b);
                this.f2289d = true;
            }
            b bVar3 = this.f2290e.get();
            if (bVar3 != null) {
                bVar3.a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }
}
