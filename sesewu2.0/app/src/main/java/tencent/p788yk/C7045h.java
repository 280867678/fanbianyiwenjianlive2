package tencent.p788yk;

import com.qq.ssw.v2.nidongde.riye.api.RiYeContentDetailWorker;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoDetail;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.yk.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C7045h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7045h f26580a = new C7045h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeVideoDetail riYeVideoDetail;
        riYeVideoDetail = RiYeContentDetailWorker.m12681loadVideo$lambda0((RiYeResponse) obj);
        return riYeVideoDetail;
    }
}
