package tencent.p577rq;

import android.graphics.PointF;
import android.view.View;
import tencent.p608sq.SmartUtil;

/* renamed from: tencent.rq.a */
/* loaded from: classes.dex */
public class SimpleBoundaryDecider {

    /* renamed from: a */
    public PointF f20051a;

    /* renamed from: b */
    public SimpleBoundaryDecider f20052b;

    /* renamed from: c */
    public boolean f20053c = true;

    /* renamed from: a */
    public boolean m3734a(View view) {
        SimpleBoundaryDecider aVar = this.f20052b;
        if (aVar != null) {
            return aVar.m3734a(view);
        }
        return SmartUtil.m3444a(view, this.f20051a, this.f20053c);
    }

    /* renamed from: b */
    public boolean m3733b(View view) {
        SimpleBoundaryDecider aVar = this.f20052b;
        if (aVar != null) {
            return aVar.m3733b(view);
        }
        return SmartUtil.m3443b(view, this.f20051a);
    }
}
