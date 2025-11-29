package e.x.a.a;

import com.youdao.sdk.app.HttpErrorCode;
import e.x.a.b.f;
import java.util.Map;

/* loaded from: classes2.dex */
public class c {

    /* loaded from: classes2.dex */
    public interface a {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    public static void a(String str, Map<String, String> map, a aVar, int i2) {
        try {
            new Thread(new e.x.a.a.j.c(map, str, i2, aVar)).start();
        } catch (Exception e2) {
            f.b("Unspecified error occured in request", e2);
            aVar.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
