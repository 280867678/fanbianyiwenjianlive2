package okhttp3;

import java.util.Collections;
import java.util.List;

/* renamed from: okhttp3.n */
/* loaded from: classes2.dex */
public interface CookieJar {

    /* renamed from: a */
    public static final CookieJar f37285a = new CookieJar() { // from class: okhttp3.n.1
        @Override // okhttp3.CookieJar
        /* renamed from: a */
        public void mo1126a(HttpUrl vVar, List<Cookie> list) {
        }

        @Override // okhttp3.CookieJar
        /* renamed from: a */
        public List<Cookie> mo1127a(HttpUrl vVar) {
            return Collections.emptyList();
        }
    };

    /* renamed from: a */
    List<Cookie> mo1127a(HttpUrl vVar);

    /* renamed from: a */
    void mo1126a(HttpUrl vVar, List<Cookie> list);
}
