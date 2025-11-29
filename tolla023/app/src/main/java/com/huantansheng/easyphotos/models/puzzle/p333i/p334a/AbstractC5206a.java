package com.huantansheng.easyphotos.models.puzzle.p333i.p334a;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p331g.AbstractC5199d;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC5206a extends AbstractC5199d {

    /* renamed from: k */
    protected int f20131k;

    public AbstractC5206a(int i) {
        if (i >= mo9048w()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberSlantLayout: the most theme count is ");
            sb.append(mo9048w());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo9048w() - 1);
            sb.append(" .");
            Log.e("NumberSlantLayout", sb.toString());
        }
        this.f20131k = i;
    }

    /* renamed from: v */
    public int m9050v() {
        return this.f20131k;
    }

    /* renamed from: w */
    public abstract int mo9048w();
}
