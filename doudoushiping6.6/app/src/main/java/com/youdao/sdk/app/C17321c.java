package com.youdao.sdk.app;

import com.youdao.sdk.app.other.RunnableC17332c;
import com.youdao.sdk.p449a.C17316h;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.c */
/* loaded from: classes5.dex */
public class C17321c {

    /* renamed from: com.youdao.sdk.app.c$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17322a {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    /* renamed from: a */
    public static void m18763a(String str, Map<String, String> map, AbstractC17322a aVar, int i) {
        try {
            new Thread(new RunnableC17332c(map, str, i, aVar)).start();
        } catch (Exception e) {
            C17316h.m18780f("Unspecified error occured in request", e);
            aVar.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
