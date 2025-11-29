package tencent.p266hp;

import com.qq.ssw.v2.nidongde.youshou.api.YouShouContentDetailWorker;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.hp.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2340c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2340c f10404a = new C2340c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YouShouVideoDetailContent youShouVideoDetailContent;
        youShouVideoDetailContent = YouShouContentDetailWorker.m12767loadVideo$lambda0((YouShouResponse) obj);
        return youShouVideoDetailContent;
    }
}
