package com.huantansheng.easyphotos.models.puzzle.p329i.p330a;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p327g.AbstractC5101d;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC5108a extends AbstractC5101d {

    /* renamed from: k */
    protected int f19945k;

    public AbstractC5108a(int i) {
        if (i >= mo18647w()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberSlantLayout: the most theme count is ");
            sb.append(mo18647w());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo18647w() - 1);
            sb.append(" .");
            Log.e("NumberSlantLayout", sb.toString());
        }
        this.f19945k = i;
    }

    /* renamed from: v */
    public int mo18646v() {
        return this.f19945k;
    }

    /* renamed from: w */
    public abstract int mo18647w();
}
