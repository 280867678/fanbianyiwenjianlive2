package tencent.p595sd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.sd.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5279f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5279f f20226a = new C5279f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = C5294v.f20236r0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((AVFVideo) obj2).getVideoUrl() != null) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
