package retrofit2;

import com.amazonaws.services.p092s3.Headers;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.AbstractC19973ac;
import okhttp3.C20154u;
import okhttp3.C20161y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.n */
/* loaded from: classes3.dex */
public abstract class AbstractC21782n<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo332a(C21802p pVar, @Nullable T t) throws IOException;

    AbstractC21782n() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final AbstractC21782n<Iterable<T>> m340a() {
        return new AbstractC21782n<Iterable<T>>() { // from class: retrofit2.n.1
            @Override // retrofit2.AbstractC21782n
            /* renamed from: a */
            /* bridge */ /* synthetic */ void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
                m338a(pVar, (Iterable) ((Iterable) obj));
            }

            /* renamed from: a */
            void m338a(C21802p pVar, @Nullable Iterable<T> iterable) throws IOException {
                if (iterable != null) {
                    for (T t : iterable) {
                        AbstractC21782n.this.mo332a(pVar, t);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC21782n<Object> m339b() {
        return new AbstractC21782n<Object>() { // from class: retrofit2.n.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // retrofit2.AbstractC21782n
            /* renamed from: a */
            void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        AbstractC21782n.this.mo332a(pVar, Array.get(obj, i));
                    }
                }
            }
        };
    }

    /* renamed from: retrofit2.n$m */
    /* loaded from: classes3.dex */
    static final class C21797m extends AbstractC21782n<Object> {
        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable Object obj) {
            C21811u.m255a(obj, "@Url parameter is null.");
            pVar.m321a(obj);
        }
    }

    /* renamed from: retrofit2.n$d */
    /* loaded from: classes3.dex */
    static final class C21788d<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final String f67490a;

        /* renamed from: b */
        private final AbstractC21763g<T, String> f67491b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21788d(String str, AbstractC21763g<T, String> gVar) {
            this.f67490a = (String) C21811u.m255a(str, "name == null");
            this.f67491b = gVar;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f67491b.convert(t)) != null) {
                pVar.m320a(this.f67490a, convert);
            }
        }
    }

    /* renamed from: retrofit2.n$h */
    /* loaded from: classes3.dex */
    static final class C21792h<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final String f67497a;

        /* renamed from: b */
        private final AbstractC21763g<T, String> f67498b;

        /* renamed from: c */
        private final boolean f67499c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21792h(String str, AbstractC21763g<T, String> gVar, boolean z) {
            this.f67497a = (String) C21811u.m255a(str, "name == null");
            this.f67498b = gVar;
            this.f67499c = z;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) throws IOException {
            if (t != null) {
                pVar.m319a(this.f67497a, this.f67498b.convert(t), this.f67499c);
                return;
            }
            throw new IllegalArgumentException("Path parameter \"" + this.f67497a + "\" value must not be null.");
        }
    }

    /* renamed from: retrofit2.n$i */
    /* loaded from: classes3.dex */
    static final class C21793i<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final String f67500a;

        /* renamed from: b */
        private final AbstractC21763g<T, String> f67501b;

        /* renamed from: c */
        private final boolean f67502c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21793i(String str, AbstractC21763g<T, String> gVar, boolean z) {
            this.f67500a = (String) C21811u.m255a(str, "name == null");
            this.f67501b = gVar;
            this.f67502c = z;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f67501b.convert(t)) != null) {
                pVar.m313b(this.f67500a, convert, this.f67502c);
            }
        }
    }

    /* renamed from: retrofit2.n$k */
    /* loaded from: classes3.dex */
    static final class C21795k<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final AbstractC21763g<T, String> f67505a;

        /* renamed from: b */
        private final boolean f67506b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21795k(AbstractC21763g<T, String> gVar, boolean z) {
            this.f67505a = gVar;
            this.f67506b = z;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) throws IOException {
            if (t != null) {
                pVar.m313b(this.f67505a.convert(t), null, this.f67506b);
            }
        }
    }

    /* renamed from: retrofit2.n$j */
    /* loaded from: classes3.dex */
    static final class C21794j<T> extends AbstractC21782n<Map<String, T>> {

        /* renamed from: a */
        private final AbstractC21763g<T, String> f67503a;

        /* renamed from: b */
        private final boolean f67504b;

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        /* bridge */ /* synthetic */ void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
            m334a(pVar, (Map) ((Map) obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21794j(AbstractC21763g<T, String> gVar, boolean z) {
            this.f67503a = gVar;
            this.f67504b = z;
        }

        /* renamed from: a */
        void m334a(C21802p pVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f67503a.convert(value);
                            if (convert != null) {
                                pVar.m313b(key, convert, this.f67504b);
                            } else {
                                throw new IllegalArgumentException("Query map value '" + value + "' converted to null by " + this.f67503a.getClass().getName() + " for key '" + key + "'.");
                            }
                        } else {
                            throw new IllegalArgumentException("Query map contained null value for key '" + key + "'.");
                        }
                    } else {
                        throw new IllegalArgumentException("Query map contained null key.");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Query map was null.");
        }
    }

    /* renamed from: retrofit2.n$e */
    /* loaded from: classes3.dex */
    static final class C21789e<T> extends AbstractC21782n<Map<String, T>> {

        /* renamed from: a */
        private final AbstractC21763g<T, String> f67492a;

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        /* bridge */ /* synthetic */ void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
            m336a(pVar, (Map) ((Map) obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21789e(AbstractC21763g<T, String> gVar) {
            this.f67492a = gVar;
        }

        /* renamed from: a */
        void m336a(C21802p pVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            pVar.m320a(key, this.f67492a.convert(value));
                        } else {
                            throw new IllegalArgumentException("Header map contained null value for key '" + key + "'.");
                        }
                    } else {
                        throw new IllegalArgumentException("Header map contained null key.");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Header map was null.");
        }
    }

    /* renamed from: retrofit2.n$b */
    /* loaded from: classes3.dex */
    static final class C21786b<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final String f67485a;

        /* renamed from: b */
        private final AbstractC21763g<T, String> f67486b;

        /* renamed from: c */
        private final boolean f67487c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21786b(String str, AbstractC21763g<T, String> gVar, boolean z) {
            this.f67485a = (String) C21811u.m255a(str, "name == null");
            this.f67486b = gVar;
            this.f67487c = z;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f67486b.convert(t)) != null) {
                pVar.m312c(this.f67485a, convert, this.f67487c);
            }
        }
    }

    /* renamed from: retrofit2.n$c */
    /* loaded from: classes3.dex */
    static final class C21787c<T> extends AbstractC21782n<Map<String, T>> {

        /* renamed from: a */
        private final AbstractC21763g<T, String> f67488a;

        /* renamed from: b */
        private final boolean f67489b;

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        /* bridge */ /* synthetic */ void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
            m337a(pVar, (Map) ((Map) obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21787c(AbstractC21763g<T, String> gVar, boolean z) {
            this.f67488a = gVar;
            this.f67489b = z;
        }

        /* renamed from: a */
        void m337a(C21802p pVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f67488a.convert(value);
                            if (convert != null) {
                                pVar.m312c(key, convert, this.f67489b);
                            } else {
                                throw new IllegalArgumentException("Field map value '" + value + "' converted to null by " + this.f67488a.getClass().getName() + " for key '" + key + "'.");
                            }
                        } else {
                            throw new IllegalArgumentException("Field map contained null value for key '" + key + "'.");
                        }
                    } else {
                        throw new IllegalArgumentException("Field map contained null key.");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Field map was null.");
        }
    }

    /* renamed from: retrofit2.n$f */
    /* loaded from: classes3.dex */
    static final class C21790f<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final C20154u f67493a;

        /* renamed from: b */
        private final AbstractC21763g<T, AbstractC19973ac> f67494b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21790f(C20154u uVar, AbstractC21763g<T, AbstractC19973ac> gVar) {
            this.f67493a = uVar;
            this.f67494b = gVar;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) {
            if (t != null) {
                try {
                    pVar.m316a(this.f67493a, this.f67494b.convert(t));
                } catch (IOException e) {
                    throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
                }
            }
        }
    }

    /* renamed from: retrofit2.n$l */
    /* loaded from: classes3.dex */
    static final class C21796l extends AbstractC21782n<C20161y.C20163b> {

        /* renamed from: a */
        static final C21796l f67507a = new C21796l();

        private C21796l() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo332a(C21802p pVar, @Nullable C20161y.C20163b bVar) {
            if (bVar != null) {
                pVar.m315a(bVar);
            }
        }
    }

    /* renamed from: retrofit2.n$g */
    /* loaded from: classes3.dex */
    static final class C21791g<T> extends AbstractC21782n<Map<String, T>> {

        /* renamed from: a */
        private final AbstractC21763g<T, AbstractC19973ac> f67495a;

        /* renamed from: b */
        private final String f67496b;

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        /* bridge */ /* synthetic */ void mo332a(C21802p pVar, @Nullable Object obj) throws IOException {
            m335a(pVar, (Map) ((Map) obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21791g(AbstractC21763g<T, AbstractC19973ac> gVar, String str) {
            this.f67495a = gVar;
            this.f67496b = str;
        }

        /* renamed from: a */
        void m335a(C21802p pVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            pVar.m316a(C20154u.m7745a(Headers.f8278b, "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f67496b), this.f67495a.convert(value));
                        } else {
                            throw new IllegalArgumentException("Part map contained null value for key '" + key + "'.");
                        }
                    } else {
                        throw new IllegalArgumentException("Part map contained null key.");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Part map was null.");
        }
    }

    /* renamed from: retrofit2.n$a */
    /* loaded from: classes3.dex */
    static final class C21785a<T> extends AbstractC21782n<T> {

        /* renamed from: a */
        private final AbstractC21763g<T, AbstractC19973ac> f67484a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21785a(AbstractC21763g<T, AbstractC19973ac> gVar) {
            this.f67484a = gVar;
        }

        @Override // retrofit2.AbstractC21782n
        /* renamed from: a */
        void mo332a(C21802p pVar, @Nullable T t) {
            if (t != null) {
                try {
                    pVar.m317a(this.f67484a.convert(t));
                } catch (IOException e) {
                    throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
                }
            } else {
                throw new IllegalArgumentException("Body parameter value must not be null.");
            }
        }
    }
}
