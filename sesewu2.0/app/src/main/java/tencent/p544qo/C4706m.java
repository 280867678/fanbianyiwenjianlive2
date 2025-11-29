package tencent.p544qo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.util.ArrayList;
import java.util.List;

import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qo.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C4706m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4706m f18380a = new C4706m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        XiongMaoDSPVideoFragment.C4710a aVar = XiongMaoDSPVideoFragment.f18394t0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((XiongMaoVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
