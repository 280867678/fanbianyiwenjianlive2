package p067e.p475x.p476a.p477a;

import com.youdao.sdk.app.HttpErrorCode;
import java.util.Map;
import p067e.p475x.p476a.p477a.p478j.RunnableC6115c;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.c */
/* loaded from: classes2.dex */
public class C6104c {

    /* renamed from: e.x.a.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6105a {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    /* renamed from: a */
    public static void m827a(String str, Map<String, String> map, AbstractC6105a aVar, int i) {
        try {
            new Thread(new RunnableC6115c(map, str, i, aVar)).start();
        } catch (Exception e) {
            C6137f.m725b("Unspecified error occured in request", e);
            aVar.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
