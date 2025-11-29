package tencent.p472oe;

import com.qq.ssw.v2.nidongde.daxiaojie.api.DXJContentDetailWorker;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetail;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetailResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.oe.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C4113c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4113c f16394a = new C4113c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        DXJVideoDetail dXJVideoDetail;
        dXJVideoDetail = DXJContentDetailWorker.m12577search$lambda4((DXJVideoDetailResponse) obj);
        return dXJVideoDetail;
    }
}
