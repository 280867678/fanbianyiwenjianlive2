package e.a.a.d.b.s;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import e.a.a.d.b.d;
import e.a.a.d.b.s.a;
import e.a.a.d.b.s.l.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ViewCacheStuffer.java */
/* loaded from: classes.dex */
public abstract class l<VH extends a> extends b {
    public static final int CACHE_VIEW_TYPE = -3;
    public static final int DRAW_VIEW_TYPE = -3;
    public static final int INVALID_TYPE = -1;
    public static final int MEASURE_VIEW_TYPE = -2;

    /* renamed from: d  reason: collision with root package name */
    private SparseArray<List<VH>> f11328d = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private final int f11326b = -1;

    /* renamed from: c  reason: collision with root package name */
    private final int f11327c = -1;

    /* compiled from: ViewCacheStuffer.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        protected final View f11329a;

        public a(View view) {
            if (view != null) {
                this.f11329a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public void a(int i2, int i3) {
            this.f11329a.measure(i2, i3);
        }

        public int b() {
            return this.f11329a.getMeasuredWidth();
        }

        public int a() {
            return this.f11329a.getMeasuredHeight();
        }

        public void a(int i2, int i3, int i4, int i5) {
            this.f11329a.layout(i2, i3, i4, i5);
        }

        public void a(Canvas canvas, a.C0318a aVar) {
            this.f11329a.draw(canvas);
        }
    }

    public int a(int i2, d dVar) {
        return 0;
    }

    public abstract VH a(int i2);

    @Override // e.a.a.d.b.s.b
    public void a() {
    }

    public abstract void a(int i2, VH vh, d dVar, a.C0318a aVar, TextPaint textPaint);

    @Override // e.a.a.d.b.s.b
    public void a(d dVar, TextPaint textPaint, boolean z) {
        int a2 = a(dVar.s, dVar);
        List<VH> list = this.f11328d.get(a2);
        if (list == null) {
            list = new ArrayList<>();
            list.add(a(a2));
            list.add(a(a2));
            list.add(a(a2));
            this.f11328d.put(a2, list);
        }
        VH vh = list.get(0);
        a(a2, vh, dVar, null, textPaint);
        vh.a(View.MeasureSpec.makeMeasureSpec(this.f11326b, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f11327c, Integer.MIN_VALUE));
        vh.a(0, 0, vh.b(), vh.a());
        dVar.p = vh.b();
        dVar.q = vh.a();
    }

    @Override // e.a.a.d.b.s.b
    public void b(d dVar) {
        super.b(dVar);
        dVar.f11214f = null;
    }

    @Override // e.a.a.d.b.s.b
    public void a(d dVar, Canvas canvas, float f2, float f3, boolean z, a.C0318a aVar) {
        VH vh;
        int a2 = a(dVar.s, dVar);
        List<VH> list = this.f11328d.get(a2);
        boolean z2 = true;
        if (list != null) {
            vh = list.get(z ? 1 : 2);
        } else {
            vh = null;
        }
        if (vh != null) {
            aVar.a(z);
            TextPaint a3 = aVar.a(dVar, z);
            aVar.a(dVar, (Paint) a3, false);
            a(a2, vh, dVar, aVar, a3);
            vh.a(View.MeasureSpec.makeMeasureSpec(Math.round(dVar.p), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(dVar.q), 1073741824));
            if (!z) {
                canvas.save();
                canvas.translate(f2, f3);
            } else {
                z2 = false;
            }
            if (dVar.f11219k != 0) {
                Paint b2 = aVar.b(dVar);
                float f4 = (dVar.q + f3) - aVar.f11266h;
                canvas.drawLine(f2, f4, f2 + dVar.p, f4, b2);
            }
            if (dVar.m != 0) {
                canvas.drawRect(f2, f3, f2 + dVar.p, f3 + dVar.q, aVar.a(dVar));
            }
            vh.a(0, 0, (int) dVar.p, (int) dVar.q);
            vh.a(canvas, aVar);
            if (z2) {
                canvas.restore();
            }
        }
    }
}
