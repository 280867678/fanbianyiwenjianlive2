package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p332h.AbstractC5204c;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC5215e extends AbstractC5204c {

    /* renamed from: k */
    protected int f20132k;

    public AbstractC5215e(int i) {
        if (i >= mo9044y()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberStraightLayout: the most theme count is ");
            sb.append(mo9044y());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo9044y() - 1);
            sb.append(" .");
            Log.e("NumberStraightLayout", sb.toString());
        }
        this.f20132k = i;
    }

    /* renamed from: x */
    public int m9047x() {
        return this.f20132k;
    }

    /* renamed from: y */
    public abstract int mo9044y();
}
