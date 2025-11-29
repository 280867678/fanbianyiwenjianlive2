package tencent.p407mb;

import tencent.p177eu.GET;
import tencent.p177eu.Header;
import tencent.p177eu.Headers;
import tencent.p177eu.Streaming;
import tencent.p177eu.Url;
import tencent.p332jt.AbstractC2797k0;
import tencent.p578rr.Observable;

/* renamed from: tencent.mb.a */
/* loaded from: classes.dex */
public interface HttpService {
    @Headers({"Content-type:application/octet-stream"})
    @Streaming
    @GET
    /* renamed from: a */
    Observable<AbstractC2797k0> m7054a(@Header("RANGE") String str, @Url String str2);
}
