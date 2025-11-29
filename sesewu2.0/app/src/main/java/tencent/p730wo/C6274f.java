package tencent.p730wo;

import com.qq.ssw.v2.nidongde.yabo.api.YaBoContentDetailWorker;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.wo.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C6274f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6274f f23879a = new C6274f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YaBoVideo yaBoVideo;
        yaBoVideo = YaBoContentDetailWorker.m12743loadVideo$lambda0((YaBoResponse) obj);
        return yaBoVideo;
    }
}
