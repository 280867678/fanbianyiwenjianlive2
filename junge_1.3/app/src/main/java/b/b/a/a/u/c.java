package b.b.a.a.u;

import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: classes.dex */
public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextPaint f2319a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f2320b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f2321c;

    public c(b bVar, TextPaint textPaint, d dVar) {
        this.f2321c = bVar;
        this.f2319a = textPaint;
        this.f2320b = dVar;
    }

    @Override // b.b.a.a.u.d
    public void a(int i) {
        this.f2320b.a(i);
    }

    @Override // b.b.a.a.u.d
    public void b(Typeface typeface, boolean z) {
        this.f2321c.d(this.f2319a, typeface);
        this.f2320b.b(typeface, z);
    }
}
