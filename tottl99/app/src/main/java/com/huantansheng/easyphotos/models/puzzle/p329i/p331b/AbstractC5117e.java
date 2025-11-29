package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p328h.AbstractC5106c;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC5117e extends AbstractC5106c {

    /* renamed from: k */
    protected int f19946k;

    public AbstractC5117e(int i) {
        if (i >= mo18648y()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberStraightLayout: the most theme count is ");
            sb.append(mo18648y());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo18648y() - 1);
            sb.append(" .");
            Log.e("NumberStraightLayout", sb.toString());
        }
        this.f19946k = i;
    }

    /* renamed from: x */
    public int mo18649x() {
        return this.f19946k;
    }

    /* renamed from: y */
    public abstract int mo18648y();
}
