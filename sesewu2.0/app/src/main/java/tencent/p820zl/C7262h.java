package tencent.p820zl;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.TMFakeContentDetailWorker;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.zl.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C7262h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7262h f27557a = new C7262h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeVideo tianMeiFakeVideo;
        tianMeiFakeVideo = TMFakeContentDetailWorker.m12703loadVideo$lambda0((TianMeiFakeResponse) obj);
        return tianMeiFakeVideo;
    }
}
