package com.huantansheng.easyphotos.models.puzzle.p328i.p329a;

import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.p326g.AbstractC5126d;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC5133a extends AbstractC5126d {

    /* renamed from: k */
    protected int f19958k;

    public AbstractC5133a(int i) {
        if (i >= mo8138w()) {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberSlantLayout: the most theme count is ");
            sb.append(mo8138w());
            sb.append(" ,you should let theme from 0 to ");
            sb.append(mo8138w() - 1);
            sb.append(" .");
            Log.e("NumberSlantLayout", sb.toString());
        }
        this.f19958k = i;
    }

    /* renamed from: v */
    public int m8140v() {
        return this.f19958k;
    }

    /* renamed from: w */
    public abstract int mo8138w();
}
