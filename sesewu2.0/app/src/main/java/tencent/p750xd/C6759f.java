package tencent.p750xd;

import com.qq.ssw.v2.nidongde.bale.api.BLContentDetailWorker;
import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.xd.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C6759f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6759f f25408a = new C6759f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLVideo bLVideo;
        bLVideo = BLContentDetailWorker.m12562loadVideo$lambda0((BLResponse) obj);
        return bLVideo;
    }
}
