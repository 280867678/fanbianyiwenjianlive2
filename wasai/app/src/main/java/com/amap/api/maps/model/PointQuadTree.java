package com.amap.api.maps.model;

import com.amap.api.p213a.p214a.Bounds;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.amap.api.maps.model.a */
/* loaded from: classes.dex */
class PointQuadTree {

    /* renamed from: a */
    private final Bounds f12201a;

    /* renamed from: b */
    private final int f12202b;

    /* renamed from: c */
    private List<WeightedLatLng> f12203c;

    /* renamed from: d */
    private List<PointQuadTree> f12204d;

    /* JADX INFO: Access modifiers changed from: protected */
    public PointQuadTree(Bounds dqVar) {
        this(dqVar, 0);
    }

    private PointQuadTree(double d, double d2, double d3, double d4, int i) {
        this(new Bounds(d, d2, d3, d4), i);
    }

    private PointQuadTree(Bounds dqVar, int i) {
        this.f12204d = null;
        this.f12201a = dqVar;
        this.f12202b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m12712a(WeightedLatLng weightedLatLng) {
        DPoint point = weightedLatLng.getPoint();
        if (this.f12201a.m15569a(point.f12347x, point.f12348y)) {
            m12715a(point.f12347x, point.f12348y, weightedLatLng);
        }
    }

    /* renamed from: a */
    private void m12715a(double d, double d2, WeightedLatLng weightedLatLng) {
        if (this.f12204d == null) {
            if (this.f12203c == null) {
                this.f12203c = new ArrayList();
            }
            this.f12203c.add(weightedLatLng);
            if (this.f12203c.size() > 50 && this.f12202b < 40) {
                m12716a();
            }
        } else if (d2 < this.f12201a.f9355f) {
            if (d < this.f12201a.f9354e) {
                this.f12204d.get(0).m12715a(d, d2, weightedLatLng);
            } else {
                this.f12204d.get(1).m12715a(d, d2, weightedLatLng);
            }
        } else if (d < this.f12201a.f9354e) {
            this.f12204d.get(2).m12715a(d, d2, weightedLatLng);
        } else {
            this.f12204d.get(3).m12715a(d, d2, weightedLatLng);
        }
    }

    /* renamed from: a */
    private void m12716a() {
        this.f12204d = new ArrayList(4);
        this.f12204d.add(new PointQuadTree(this.f12201a.f9350a, this.f12201a.f9354e, this.f12201a.f9351b, this.f12201a.f9355f, this.f12202b + 1));
        this.f12204d.add(new PointQuadTree(this.f12201a.f9354e, this.f12201a.f9352c, this.f12201a.f9351b, this.f12201a.f9355f, this.f12202b + 1));
        this.f12204d.add(new PointQuadTree(this.f12201a.f9350a, this.f12201a.f9354e, this.f12201a.f9355f, this.f12201a.f9353d, this.f12202b + 1));
        this.f12204d.add(new PointQuadTree(this.f12201a.f9354e, this.f12201a.f9352c, this.f12201a.f9355f, this.f12201a.f9353d, this.f12202b + 1));
        List<WeightedLatLng> list = this.f12203c;
        this.f12203c = null;
        for (WeightedLatLng weightedLatLng : list) {
            m12715a(weightedLatLng.getPoint().f12347x, weightedLatLng.getPoint().f12348y, weightedLatLng);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Collection<WeightedLatLng> m12714a(Bounds dqVar) {
        ArrayList arrayList = new ArrayList();
        m12713a(dqVar, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    private void m12713a(Bounds dqVar, Collection<WeightedLatLng> collection) {
        if (this.f12201a.m15567a(dqVar)) {
            List<PointQuadTree> list = this.f12204d;
            if (list != null) {
                for (PointQuadTree aVar : list) {
                    aVar.m12713a(dqVar, collection);
                }
            } else if (this.f12203c != null) {
                if (dqVar.m15565b(this.f12201a)) {
                    collection.addAll(this.f12203c);
                    return;
                }
                for (WeightedLatLng weightedLatLng : this.f12203c) {
                    if (dqVar.m15566a(weightedLatLng.getPoint())) {
                        collection.add(weightedLatLng);
                    }
                }
            }
        }
    }
}
