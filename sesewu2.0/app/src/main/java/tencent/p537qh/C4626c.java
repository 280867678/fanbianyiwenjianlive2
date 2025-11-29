package tencent.p537qh;

import com.qq.ssw.v2.nidongde.lutube.api.LTContentDetailWorker;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoDetail;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qh.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C4626c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4626c f18168a = new C4626c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTVideoDetail lTVideoDetail;
        lTVideoDetail = LTContentDetailWorker.m12612internalBuildVideoDetailRequest$lambda0((LTResponse) obj);
        return lTVideoDetail;
    }
}
