package com.amap.api.p213a.p214a;

import com.amap.api.maps.model.MultiPointItem;
import com.autonavi.amap.mapcore.IPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.amap.api.a.a.af */
/* loaded from: classes.dex */
public class QuadTree2 {

    /* renamed from: a */
    private final IBounds f8606a;

    /* renamed from: b */
    private final int f8607b;

    /* renamed from: c */
    private int f8608c;

    /* renamed from: d */
    private List<MultiPointItem> f8609d;

    /* renamed from: e */
    private List<QuadTree2> f8610e;

    /* renamed from: a */
    private int m16190a(int i) {
        switch (i) {
            case 0:
                return 50;
            case 1:
                return 30;
            case 2:
                return 20;
            case 3:
                return 20;
            case 4:
            case 5:
                return 10;
            case 6:
                return 5;
            default:
                return 5;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public QuadTree2(IBounds acVar) {
        this(acVar, 0);
    }

    private QuadTree2(int i, int i2, int i3, int i4, int i5) {
        this(new IBounds(i, i2, i3, i4), i5);
    }

    private QuadTree2(IBounds acVar, int i) {
        this.f8608c = 30;
        this.f8610e = null;
        this.f8606a = acVar;
        this.f8607b = i;
        this.f8608c = m16190a(this.f8607b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m16186a(MultiPointItem multiPointItem) {
        IPoint iPoint = multiPointItem.getIPoint();
        if (this.f8606a.m16215a(iPoint.x, iPoint.y)) {
            m16189a(iPoint.x, iPoint.y, multiPointItem);
        }
    }

    /* renamed from: a */
    private void m16189a(int i, int i2, MultiPointItem multiPointItem) {
        if (this.f8609d == null) {
            this.f8609d = new ArrayList();
        }
        if (this.f8609d.size() <= this.f8608c || this.f8607b >= 40) {
            this.f8609d.add(multiPointItem);
            return;
        }
        if (this.f8610e == null) {
            m16185b();
        }
        if (this.f8610e == null) {
            return;
        }
        if (i2 < this.f8606a.f8564f) {
            if (i < this.f8606a.f8563e) {
                this.f8610e.get(0).m16189a(i, i2, multiPointItem);
            } else {
                this.f8610e.get(1).m16189a(i, i2, multiPointItem);
            }
        } else if (i < this.f8606a.f8563e) {
            this.f8610e.get(2).m16189a(i, i2, multiPointItem);
        } else {
            this.f8610e.get(3).m16189a(i, i2, multiPointItem);
        }
    }

    /* renamed from: b */
    private void m16185b() {
        this.f8610e = new ArrayList(4);
        this.f8610e.add(new QuadTree2(this.f8606a.f8559a, this.f8606a.f8563e, this.f8606a.f8560b, this.f8606a.f8564f, this.f8607b + 1));
        this.f8610e.add(new QuadTree2(this.f8606a.f8563e, this.f8606a.f8561c, this.f8606a.f8560b, this.f8606a.f8564f, this.f8607b + 1));
        this.f8610e.add(new QuadTree2(this.f8606a.f8559a, this.f8606a.f8563e, this.f8606a.f8564f, this.f8606a.f8562d, this.f8607b + 1));
        this.f8610e.add(new QuadTree2(this.f8606a.f8563e, this.f8606a.f8561c, this.f8606a.f8564f, this.f8606a.f8562d, this.f8607b + 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m16191a() {
        this.f8610e = null;
        List<MultiPointItem> list = this.f8609d;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m16188a(IBounds acVar, Collection<MultiPointItem> collection, double d) {
        m16187a(acVar, collection, 1.0f, d);
    }

    /* renamed from: a */
    private void m16187a(IBounds acVar, Collection<MultiPointItem> collection, float f, double d) {
        if (this.f8606a.m16213a(acVar)) {
            List<MultiPointItem> list = this.f8609d;
            if (list != null) {
                int size = (int) (list.size() * f);
                for (int i = 0; i < size; i++) {
                    MultiPointItem multiPointItem = this.f8609d.get(i);
                    if (acVar.m16212a(multiPointItem.getIPoint())) {
                        collection.add(multiPointItem);
                    }
                }
            }
            if (d > 0.0d) {
                double d2 = ((this.f8606a.f8562d - this.f8606a.f8560b) * (this.f8606a.f8561c - this.f8606a.f8559a)) / d;
                if (d2 >= 0.7f) {
                    f = d2 > 1.0d ? 1.0f : (float) ((((4.8188d * d2) * d2) - (d2 * 4.9339d)) + 1.1093d);
                } else {
                    return;
                }
            }
            List<QuadTree2> list2 = this.f8610e;
            if (list2 != null) {
                for (QuadTree2 afVar : list2) {
                    afVar.m16187a(acVar, collection, f, d);
                }
            }
        }
    }
}
