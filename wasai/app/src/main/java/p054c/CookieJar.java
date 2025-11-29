package p054c;

import java.util.Collections;
import java.util.List;

/* renamed from: c.m */
/* loaded from: classes.dex */
public interface CookieJar {

    /* renamed from: a */
    public static final CookieJar f5045a = new CookieJar() { // from class: c.m.1
        @Override // p054c.CookieJar
        /* renamed from: a */
        public void mo21070a(HttpUrl tVar, List<Cookie> list) {
        }

        @Override // p054c.CookieJar
        /* renamed from: a */
        public List<Cookie> mo21071a(HttpUrl tVar) {
            return Collections.emptyList();
        }
    };

    /* renamed from: a */
    List<Cookie> mo21071a(HttpUrl tVar);

    /* renamed from: a */
    void mo21070a(HttpUrl tVar, List<Cookie> list);
}
