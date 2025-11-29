package e.t.a.h.f.k.n.a.a.a.b.a.r;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.r.a;
import e.t.a.h.f.k.n.a.a.a.b.a.r.j.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ViewCacheStuffer.java */
/* loaded from: classes2.dex */
public abstract class j<VH extends a> extends b {

    /* renamed from: d  reason: collision with root package name */
    public SparseArray<List<VH>> f13446d = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    public final int f13444b = -1;

    /* renamed from: c  reason: collision with root package name */
    public final int f13445c = -1;

    /* compiled from: ViewCacheStuffer.java */
    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final View f13447a;

        public a(View view) {
            if (view != null) {
                this.f13447a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public void a(int i2, int i3) {
            this.f13447a.measure(i2, i3);
        }

        public int b() {
            return this.f13447a.getMeasuredWidth();
        }

        public int a() {
            return this.f13447a.getMeasuredHeight();
        }

        public void a(int i2, int i3, int i4, int i5) {
            this.f13447a.layout(i2, i3, i4, i5);
        }

        public void a(Canvas canvas, a.C0148a aVar) {
            this.f13447a.draw(canvas);
        }
    }

    public int a(int i2, d dVar) {
        return 0;
    }

    public abstract VH a(int i2);

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.b
    public void a() {
    }

    public abstract void a(int i2, VH vh, d dVar, a.C0148a aVar, TextPaint textPaint);

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.b
    public void a(d dVar, TextPaint textPaint, boolean z) {
        int a2 = a(dVar.r, dVar);
        List<VH> list = this.f13446d.get(a2);
        if (list == null) {
            list = new ArrayList<>();
            list.add(a(a2));
            list.add(a(a2));
            list.add(a(a2));
            this.f13446d.put(a2, list);
        }
        VH vh = list.get(0);
        a(a2, vh, dVar, null, textPaint);
        vh.a(View.MeasureSpec.makeMeasureSpec(this.f13444b, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f13445c, Integer.MIN_VALUE));
        vh.a(0, 0, vh.b(), vh.a());
        dVar.o = vh.b();
        dVar.p = vh.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.b
    public void a(d dVar) {
        super.a(dVar);
        dVar.f13355e = null;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.b
    public void a(d dVar, Canvas canvas, float f2, float f3, boolean z, a.C0148a aVar) {
        VH vh;
        int a2 = a(dVar.r, dVar);
        List<VH> list = this.f13446d.get(a2);
        boolean z2 = true;
        if (list != null) {
            vh = list.get(z ? 1 : 2);
        } else {
            vh = null;
        }
        if (vh != null) {
            aVar.a(z);
            TextPaint a3 = aVar.a(dVar, z);
            aVar.a(dVar, a3, false);
            a(a2, vh, dVar, aVar, a3);
            vh.a(View.MeasureSpec.makeMeasureSpec(Math.round(dVar.o), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(Math.round(dVar.p), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            if (!z) {
                canvas.save();
                canvas.translate(f2, f3);
            } else {
                z2 = false;
            }
            if (dVar.j != 0) {
                Paint b2 = aVar.b(dVar);
                float f4 = (dVar.p + f3) - aVar.f13402h;
                canvas.drawLine(f2, f4, f2 + dVar.o, f4, b2);
            }
            if (dVar.l != 0) {
                canvas.drawRect(f2, f3, f2 + dVar.o, f3 + dVar.p, aVar.a(dVar));
            }
            vh.a(0, 0, (int) dVar.o, (int) dVar.p);
            vh.a(canvas, aVar);
            if (z2) {
                canvas.restore();
            }
        }
    }
}
