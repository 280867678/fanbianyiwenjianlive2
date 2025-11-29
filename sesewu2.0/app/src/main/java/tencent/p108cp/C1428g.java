package tencent.p108cp;

import com.qq.ssw.v2.nidongde.yingtao.api.YTContentDetailWorker;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.cp.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1428g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1428g f7024a = new C1428g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YTVideo yTVideo;
        yTVideo = YTContentDetailWorker.m12759loadVideo$lambda0((YTResponse) obj);
        return yTVideo;
    }
}
