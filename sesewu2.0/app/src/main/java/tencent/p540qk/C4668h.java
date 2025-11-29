package tencent.p540qk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import java.util.ArrayList;
import java.util.List;

import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.qk.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C4668h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4668h f18229a = new C4668h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        ReGouDSPVideoFragment.C4676a aVar = ReGouDSPVideoFragment.f18249w0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((ReGouDSPVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
