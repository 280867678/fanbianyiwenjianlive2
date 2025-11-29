package tencent.p538qi;

import com.qq.ssw.v2.nidongde.maomi.api.MMContentDetailWorker;
import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideoDetailResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qi.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C4644b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4644b f18190a = new C4644b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MMVideoDetailResponse mMVideoDetailResponse;
        mMVideoDetailResponse = MMContentDetailWorker.m12633loadVideo$lambda0((MMResponse) obj);
        return mMVideoDetailResponse;
    }
}
