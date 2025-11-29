package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p327h.AbstractC5131c;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC5142e extends AbstractC5131c {

    /* renamed from: k */
    protected int f19959k;

    public AbstractC5142e(int i) {
        if (i >= mo8134y()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberStraightLayout: the most theme count is ");
            sb.append(mo8134y());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo8134y() - 1);
            sb.append(" .");
            Log.e("NumberStraightLayout", sb.toString());
        }
        this.f19959k = i;
    }

    /* renamed from: x */
    public int m8137x() {
        return this.f19959k;
    }

    /* renamed from: y */
    public abstract int mo8134y();
}
