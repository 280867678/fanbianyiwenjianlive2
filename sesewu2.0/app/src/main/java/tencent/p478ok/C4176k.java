package tencent.p478ok;

import com.qq.ssw.v2.nidongde.regou.api.ReGouContentDetailWorker;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouVideoPlayUrlResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.ok.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C4176k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4176k f16488a = new C4176k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouVideoPlayUrlResponse reGouVideoPlayUrlResponse;
        reGouVideoPlayUrlResponse = ReGouContentDetailWorker.m12673loadVideo$lambda0((ReGouBaseResponse) obj);
        return reGouVideoPlayUrlResponse;
    }
}
