package tencent.p332jt;

import java.util.Collections;
import java.util.List;

/* renamed from: tencent.jt.p */
/* loaded from: classes.dex */
public interface CookieJar {

    /* renamed from: a */
    public static final CookieJar f12271a = new C2801a();

    /* compiled from: CookieJar.java */
    /* renamed from: tencent.jt.p$a */
    /* loaded from: classes.dex */
    public class C2801a implements CookieJar {
        @Override // tencent.p332jt.CookieJar
        /* renamed from: a */
        public List<Cookie> mo7616a(HttpUrl wVar) {
            return Collections.emptyList();
        }

        @Override // tencent.p332jt.CookieJar
        /* renamed from: b */
        public void mo7615b(HttpUrl wVar, List<Cookie> list) {
        }
    }

    /* renamed from: a */
    List<Cookie> mo7616a(HttpUrl wVar);

    /* renamed from: b */
    void mo7615b(HttpUrl wVar, List<Cookie> list);
}
