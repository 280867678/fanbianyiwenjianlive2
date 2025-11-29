package tencent.p631ti;

import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.ti.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5500c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5500c f20789a = new C5500c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        MaoMiDSPVideoFragment.C5508a aVar = MaoMiDSPVideoFragment.f20809v0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((MaoMiDSPVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
