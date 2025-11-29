package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.AndroidDisplayer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer.AbstractC5869a;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.j */
/* loaded from: classes2.dex */
public abstract class ViewCacheStuffer<VH extends AbstractC5869a> extends BaseCacheStuffer {

    /* renamed from: d */
    public SparseArray<List<VH>> f19492d = new SparseArray<>();

    /* renamed from: b */
    public final int f19490b = -1;

    /* renamed from: c */
    public final int f19491c = -1;

    /* compiled from: ViewCacheStuffer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.j$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5869a {

        /* renamed from: a */
        public final View f19493a;

        public AbstractC5869a(View view) {
            if (view != null) {
                this.f19493a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        /* renamed from: a */
        public void mo2300a(int i, int i2) {
            this.f19493a.measure(i, i2);
        }

        /* renamed from: b */
        public int m2297b() {
            return this.f19493a.getMeasuredWidth();
        }

        /* renamed from: a */
        public int m2301a() {
            return this.f19493a.getMeasuredHeight();
        }

        /* renamed from: a */
        public void mo2299a(int i, int i2, int i3, int i4) {
            this.f19493a.layout(i, i2, i3, i4);
        }

        /* renamed from: a */
        public void m2298a(Canvas canvas, AndroidDisplayer.C5867a aVar) {
            this.f19493a.draw(canvas);
        }
    }

    /* renamed from: a */
    public int mo2306a(int i, BaseDanmaku dVar) {
        return 0;
    }

    /* renamed from: a */
    public abstract VH mo2307a(int i);

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2308a() {
    }

    /* renamed from: a */
    public abstract void mo2305a(int i, VH vh, BaseDanmaku dVar, AndroidDisplayer.C5867a aVar, TextPaint textPaint);

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2302a(BaseDanmaku dVar, TextPaint textPaint, boolean z) {
        int a = mo2306a(dVar.f19339r, dVar);
        List<VH> list = this.f19492d.get(a);
        if (list == null) {
            list = new ArrayList<>();
            list.add(mo2307a(a));
            list.add(mo2307a(a));
            list.add(mo2307a(a));
            this.f19492d.put(a, list);
        }
        VH vh = list.get(0);
        mo2305a(a, vh, dVar, null, textPaint);
        vh.mo2300a(View.MeasureSpec.makeMeasureSpec(this.f19490b, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f19491c, Integer.MIN_VALUE));
        vh.mo2299a(0, 0, vh.m2297b(), vh.m2301a());
        dVar.f19336o = vh.m2297b();
        dVar.f19337p = vh.m2301a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2304a(BaseDanmaku dVar) {
        super.mo2304a(dVar);
        dVar.f19326e = null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2303a(BaseDanmaku dVar, Canvas canvas, float f, float f2, boolean z, AndroidDisplayer.C5867a aVar) {
        VH vh;
        int a = mo2306a(dVar.f19339r, dVar);
        List<VH> list = this.f19492d.get(a);
        boolean z2 = true;
        if (list != null) {
            vh = list.get(z ? 1 : 2);
        } else {
            vh = null;
        }
        if (vh != null) {
            aVar.m2367a(z);
            TextPaint a2 = aVar.m2369a(dVar, z);
            aVar.m2370a(dVar, a2, false);
            mo2305a(a, vh, dVar, aVar, a2);
            vh.mo2300a(View.MeasureSpec.makeMeasureSpec(Math.round(dVar.f19336o), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(Math.round(dVar.f19337p), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            if (!z) {
                canvas.save();
                canvas.translate(f, f2);
            } else {
                z2 = false;
            }
            if (dVar.f19331j != 0) {
                Paint b = aVar.m2365b(dVar);
                float f3 = (dVar.f19337p + f2) - aVar.f19428h;
                canvas.drawLine(f, f3, f + dVar.f19336o, f3, b);
            }
            if (dVar.f19333l != 0) {
                canvas.drawRect(f, f2, f + dVar.f19336o, f2 + dVar.f19337p, aVar.m2372a(dVar));
            }
            vh.mo2299a(0, 0, (int) dVar.f19336o, (int) dVar.f19337p);
            vh.m2298a(canvas, aVar);
            if (z2) {
                canvas.restore();
            }
        }
    }
}
