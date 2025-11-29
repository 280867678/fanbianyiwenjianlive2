package tencent.p482oo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.oo.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4204g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4204g f16531a = new C4204g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = XiongMaoAVVideosFragment.f16533o0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((XiongMaoVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
