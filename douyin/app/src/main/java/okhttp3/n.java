package okhttp3;

import java.util.Collections;
import java.util.List;

/* compiled from: CookieJar.java */
/* loaded from: classes2.dex */
public interface n {

    /* renamed from: a  reason: collision with root package name */
    public static final n f10530a = new a();

    /* compiled from: CookieJar.java */
    /* loaded from: classes2.dex */
    class a implements n {
        a() {
        }

        @Override // okhttp3.n
        public List<m> a(v vVar) {
            return Collections.emptyList();
        }

        @Override // okhttp3.n
        public void a(v vVar, List<m> list) {
        }
    }

    List<m> a(v vVar);

    void a(v vVar, List<m> list);
}
