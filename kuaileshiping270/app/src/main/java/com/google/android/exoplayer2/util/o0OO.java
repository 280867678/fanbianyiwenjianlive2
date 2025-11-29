package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class o0OO {
    public final List<o0OoO00O> OooO00o;
    public PointF OooO0O0;
    public boolean OooO0OO;

    public o0OO(PointF pointF, boolean z, List<o0OoO00O> list) {
        this.OooO0O0 = pointF;
        this.OooO0OO = z;
        this.OooO00o = new ArrayList(list);
    }

    public List<o0OoO00O> OooO00o() {
        return this.OooO00o;
    }

    public PointF OooO0O0() {
        return this.OooO0O0;
    }

    public void OooO0OO(o0OO o0oo, o0OO o0oo2, @FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new PointF();
        }
        this.OooO0OO = o0oo.OooO0Oo() || o0oo2.OooO0Oo();
        if (o0oo.OooO00o().size() != o0oo2.OooO00o().size()) {
            oO0OO0O.OooO0OO("Curves must have the same number of control points. Shape 1: " + o0oo.OooO00o().size() + "\tShape 2: " + o0oo2.OooO00o().size());
        }
        int min = Math.min(o0oo.OooO00o().size(), o0oo2.OooO00o().size());
        if (this.OooO00o.size() < min) {
            for (int size = this.OooO00o.size(); size < min; size++) {
                this.OooO00o.add(new o0OoO00O());
            }
        } else if (this.OooO00o.size() > min) {
            for (int size2 = this.OooO00o.size() - 1; size2 >= min; size2--) {
                List<o0OoO00O> list = this.OooO00o;
                list.remove(list.size() - 1);
            }
        }
        PointF OooO0O0 = o0oo.OooO0O0();
        PointF OooO0O02 = o0oo2.OooO0O0();
        OooO0o0(oO0oO000.OooOO0O(OooO0O0.x, OooO0O02.x, f), oO0oO000.OooOO0O(OooO0O0.y, OooO0O02.y, f));
        for (int size3 = this.OooO00o.size() - 1; size3 >= 0; size3--) {
            o0OoO00O o0ooo00o = o0oo.OooO00o().get(size3);
            o0OoO00O o0ooo00o2 = o0oo2.OooO00o().get(size3);
            PointF OooO00o = o0ooo00o.OooO00o();
            PointF OooO0O03 = o0ooo00o.OooO0O0();
            PointF OooO0OO = o0ooo00o.OooO0OO();
            PointF OooO00o2 = o0ooo00o2.OooO00o();
            PointF OooO0O04 = o0ooo00o2.OooO0O0();
            PointF OooO0OO2 = o0ooo00o2.OooO0OO();
            this.OooO00o.get(size3).OooO0Oo(oO0oO000.OooOO0O(OooO00o.x, OooO00o2.x, f), oO0oO000.OooOO0O(OooO00o.y, OooO00o2.y, f));
            this.OooO00o.get(size3).OooO0o0(oO0oO000.OooOO0O(OooO0O03.x, OooO0O04.x, f), oO0oO000.OooOO0O(OooO0O03.y, OooO0O04.y, f));
            this.OooO00o.get(size3).OooO0o(oO0oO000.OooOO0O(OooO0OO.x, OooO0OO2.x, f), oO0oO000.OooOO0O(OooO0OO.y, OooO0OO2.y, f));
        }
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public final void OooO0o0(float f, float f2) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new PointF();
        }
        this.OooO0O0.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.OooO00o.size() + "closed=" + this.OooO0OO + '}';
    }

    public o0OO() {
        this.OooO00o = new ArrayList();
    }
}
