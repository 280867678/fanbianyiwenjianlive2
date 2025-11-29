package tencent.p350kg;

import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import tencent.p226gg.KSApi;
import tencent.p474og.KSHandler;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.kg.j */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC2920j implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC2920j f12839a = new CallableC2920j();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = KSLaunchFragment.f12842h0;
        String encode = EncryptUtil.encode(KSHandler.m5328e().toString());
        C5964j.m2154d(encode, "data");
        KSRequest kSRequest = new KSRequest(encode, 0L, false, 6, null);
        Objects.requireNonNull(KSApi.f9886a);
        KSApi iVar = KSApi.C2158a.f9888b;
        C5964j.m2155c(iVar);
        iVar.m8428a(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3713b();
        JSONObject e = KSHandler.m5328e();
        e.put("uid", "-1");
        e.put("ver", "3");
        String encode2 = EncryptUtil.encode(e.toString());
        C5964j.m2154d(encode2, "data");
        KSRequest kSRequest2 = new KSRequest(encode2, 0L, false, 6, null);
        KSApi iVar2 = KSApi.C2158a.f9888b;
        C5964j.m2155c(iVar2);
        return iVar2.m8426c(kSRequest2.getTimestamp(), kSRequest2.getData(), kSRequest2.getSign(), "v1").m3713b();
    }
}
