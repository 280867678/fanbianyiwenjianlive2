package okhttp3;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public interface CookieJar {

    /* renamed from: a */
    public static final CookieJar f41489a = new CookieJar() { // from class: okhttp3.CookieJar.1
        @Override // okhttp3.CookieJar
        /* renamed from: a */
        public List<Cookie> mo3356a(HttpUrl httpUrl) {
            return Collections.emptyList();
        }

        @Override // okhttp3.CookieJar
        /* renamed from: a */
        public void mo3355a(HttpUrl httpUrl, List<Cookie> list) {
        }
    };

    /* renamed from: a */
    List<Cookie> mo3356a(HttpUrl httpUrl);

    /* renamed from: a */
    void mo3355a(HttpUrl httpUrl, List<Cookie> list);
}
