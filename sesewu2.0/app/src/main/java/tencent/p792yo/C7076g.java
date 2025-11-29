package tencent.p792yo;

import com.qq.ssw.v2.nidongde.yaojing.api.YJContentDetailWorker;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideoDetailResponse;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.yo.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C7076g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7076g f26633a = new C7076g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YJVideoDetailResponse yJVideoDetailResponse;
        yJVideoDetailResponse = YJContentDetailWorker.m12751loadVideo$lambda0((YJResponse) obj);
        return yJVideoDetailResponse;
    }
}
