package com.kwad.sdk.crash.report.upload;

import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.o;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d {
    public static void a(final File file, boolean z, final CountDownLatch countDownLatch) {
        com.kwad.sdk.core.d.b.a("ExceptionCollector", "upload()" + Thread.currentThread());
        final f fVar = new f();
        fVar.e = ao.e();
        HashMap hashMap = new HashMap();
        hashMap.put("mLogUUID", com.kwad.sdk.crash.utils.f.a(file.getName()));
        fVar.g = new JSONObject(hashMap).toString();
        fVar.i = o.e(file.getName());
        fVar.k = file;
        new l<c, GetUploadTokenResult>() { // from class: com.kwad.sdk.crash.report.upload.d.1
            private static GetUploadTokenResult a(String str) {
                JSONObject jSONObject = new JSONObject(str);
                GetUploadTokenResult getUploadTokenResult = new GetUploadTokenResult();
                getUploadTokenResult.parseJson(jSONObject);
                return getUploadTokenResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public c mo2341createRequest() {
                return new c(ao.e(), f.this.c, "zip");
            }

            @Override // com.kwad.sdk.core.network.l
            public final boolean isPostByJson() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final /* synthetic */ GetUploadTokenResult mo2342parseData(String str) {
                return a(str);
            }
        }.request(new m<c, GetUploadTokenResult>() { // from class: com.kwad.sdk.crash.report.upload.d.2
            private static void a(c cVar, int i, String str) {
                com.kwad.sdk.core.d.b.a("ExceptionCollector", "onError errorCode=" + i + "errorMsg=" + str + "url=" + cVar.getUrl());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onSuccess(c cVar, GetUploadTokenResult getUploadTokenResult) {
                com.kwad.sdk.core.d.b.a("ExceptionCollector", "onSuccess url=" + cVar.getUrl() + " ---{" + getUploadTokenResult.uploadToken);
                if (!getUploadTokenResult.isResultOk()) {
                    return;
                }
                f.this.j = getUploadTokenResult.uploadToken;
                b.a(file, f.this, new a() { // from class: com.kwad.sdk.crash.report.upload.d.2.1
                    @Override // com.kwad.sdk.crash.report.upload.a
                    public final void a() {
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                    }

                    @Override // com.kwad.sdk.crash.report.upload.a
                    public final void b() {
                        com.kwad.sdk.core.d.b.a("ExceptionCollector", "uploadLogFile onSuccess " + Thread.currentThread() + " delete file:" + file.getPath());
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                        if (r4) {
                            o.d(file.getPath());
                        }
                    }
                });
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onError(g gVar, int i, String str) {
                a((c) gVar, i, str);
            }
        });
    }
}
