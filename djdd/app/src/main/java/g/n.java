package g;

import java.util.Collections;
import java.util.List;

/* compiled from: CookieJar.java */
/* loaded from: classes.dex */
public interface n {
    public static final n NO_COOKIES = new a();

    /* compiled from: CookieJar.java */
    /* loaded from: classes.dex */
    class a implements n {
        a() {
        }

        @Override // g.n
        public List<m> a(v vVar) {
            return Collections.emptyList();
        }

        @Override // g.n
        public void a(v vVar, List<m> list) {
        }
    }

    List<m> a(v vVar);

    void a(v vVar, List<m> list);
}
