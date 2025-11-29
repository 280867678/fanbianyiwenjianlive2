package tencent.p662ui;

import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.ui.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5608e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5608e f21473a = new C5608e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List list = (List) obj;
        int i = MaoMiDSPVideoListFragment.f21478r0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (Object obj2 : list) {
            if (((MaoMiDSPVideo) obj2).getCanPlay()) {
                Y.add(obj2);
            }
        }
        return Y;
    }
}
