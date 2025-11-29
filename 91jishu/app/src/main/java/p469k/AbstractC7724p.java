package p469k;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import p446h.AbstractC7313d0;
import p446h.C7550v;
import p446h.C7562z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.p */
/* loaded from: classes2.dex */
public abstract class AbstractC7724p<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$a */
    /* loaded from: classes2.dex */
    public class C7725a extends AbstractC7724p<Iterable<T>> {
        C7725a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            for (T t : iterable) {
                AbstractC7724p.this.mo307a(c7745r, t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$b */
    /* loaded from: classes2.dex */
    public class C7726b extends AbstractC7724p<Object> {
        C7726b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                AbstractC7724p.this.mo307a(c7745r, Array.get(obj, i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$c */
    /* loaded from: classes2.dex */
    public static final class C7727c<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final Method f30497a;

        /* renamed from: b */
        private final int f30498b;

        /* renamed from: c */
        private final AbstractC7696h<T, AbstractC7313d0> f30499c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7727c(Method method, int i, AbstractC7696h<T, AbstractC7313d0> abstractC7696h) {
            this.f30497a = method;
            this.f30498b = i;
            this.f30499c = abstractC7696h;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            if (t != null) {
                try {
                    c7745r.m287l(this.f30499c.mo318a(t));
                    return;
                } catch (IOException e) {
                    Method method = this.f30497a;
                    int i = this.f30498b;
                    throw C7756y.m229p(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            }
            throw C7756y.m230o(this.f30497a, this.f30498b, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$d */
    /* loaded from: classes2.dex */
    public static final class C7728d<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final String f30500a;

        /* renamed from: b */
        private final AbstractC7696h<T, String> f30501b;

        /* renamed from: c */
        private final boolean f30502c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7728d(String str, AbstractC7696h<T, String> abstractC7696h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f30500a = str;
            this.f30501b = abstractC7696h;
            this.f30502c = z;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            String mo318a;
            if (t == null || (mo318a = this.f30501b.mo318a(t)) == null) {
                return;
            }
            c7745r.m298a(this.f30500a, mo318a, this.f30502c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$e */
    /* loaded from: classes2.dex */
    public static final class C7729e<T> extends AbstractC7724p<Map<String, T>> {

        /* renamed from: a */
        private final Method f30503a;

        /* renamed from: b */
        private final int f30504b;

        /* renamed from: c */
        private final AbstractC7696h<T, String> f30505c;

        /* renamed from: d */
        private final boolean f30506d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7729e(Method method, int i, AbstractC7696h<T, String> abstractC7696h, boolean z) {
            this.f30503a = method;
            this.f30504b = i;
            this.f30505c = abstractC7696h;
            this.f30506d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7756y.m230o(this.f30503a, this.f30504b, "Field map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f30503a;
                        int i = this.f30504b;
                        throw C7756y.m230o(method, i, "Field map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo318a = this.f30505c.mo318a(value);
                    if (mo318a == null) {
                        Method method2 = this.f30503a;
                        int i2 = this.f30504b;
                        throw C7756y.m230o(method2, i2, "Field map value '" + value + "' converted to null by " + this.f30505c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c7745r.m298a(key, mo318a, this.f30506d);
                }
                return;
            }
            throw C7756y.m230o(this.f30503a, this.f30504b, "Field map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$f */
    /* loaded from: classes2.dex */
    public static final class C7730f<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final String f30507a;

        /* renamed from: b */
        private final AbstractC7696h<T, String> f30508b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7730f(String str, AbstractC7696h<T, String> abstractC7696h) {
            Objects.requireNonNull(str, "name == null");
            this.f30507a = str;
            this.f30508b = abstractC7696h;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            String mo318a;
            if (t == null || (mo318a = this.f30508b.mo318a(t)) == null) {
                return;
            }
            c7745r.m297b(this.f30507a, mo318a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$g */
    /* loaded from: classes2.dex */
    public static final class C7731g<T> extends AbstractC7724p<Map<String, T>> {

        /* renamed from: a */
        private final Method f30509a;

        /* renamed from: b */
        private final int f30510b;

        /* renamed from: c */
        private final AbstractC7696h<T, String> f30511c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7731g(Method method, int i, AbstractC7696h<T, String> abstractC7696h) {
            this.f30509a = method;
            this.f30510b = i;
            this.f30511c = abstractC7696h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7756y.m230o(this.f30509a, this.f30510b, "Header map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f30509a;
                        int i = this.f30510b;
                        throw C7756y.m230o(method, i, "Header map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c7745r.m297b(key, this.f30511c.mo318a(value));
                }
                return;
            }
            throw C7756y.m230o(this.f30509a, this.f30510b, "Header map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$h */
    /* loaded from: classes2.dex */
    public static final class C7732h extends AbstractC7724p<C7550v> {

        /* renamed from: a */
        private final Method f30512a;

        /* renamed from: b */
        private final int f30513b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7732h(Method method, int i) {
            this.f30512a = method;
            this.f30513b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable C7550v c7550v) {
            if (c7550v != null) {
                c7745r.m296c(c7550v);
                return;
            }
            throw C7756y.m230o(this.f30512a, this.f30513b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$i */
    /* loaded from: classes2.dex */
    public static final class C7733i<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final Method f30514a;

        /* renamed from: b */
        private final int f30515b;

        /* renamed from: c */
        private final C7550v f30516c;

        /* renamed from: d */
        private final AbstractC7696h<T, AbstractC7313d0> f30517d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7733i(Method method, int i, C7550v c7550v, AbstractC7696h<T, AbstractC7313d0> abstractC7696h) {
            this.f30514a = method;
            this.f30515b = i;
            this.f30516c = c7550v;
            this.f30517d = abstractC7696h;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                c7745r.m295d(this.f30516c, this.f30517d.mo318a(t));
            } catch (IOException e) {
                Method method = this.f30514a;
                int i = this.f30515b;
                throw C7756y.m230o(method, i, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$j */
    /* loaded from: classes2.dex */
    public static final class C7734j<T> extends AbstractC7724p<Map<String, T>> {

        /* renamed from: a */
        private final Method f30518a;

        /* renamed from: b */
        private final int f30519b;

        /* renamed from: c */
        private final AbstractC7696h<T, AbstractC7313d0> f30520c;

        /* renamed from: d */
        private final String f30521d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7734j(Method method, int i, AbstractC7696h<T, AbstractC7313d0> abstractC7696h, String str) {
            this.f30518a = method;
            this.f30519b = i;
            this.f30520c = abstractC7696h;
            this.f30521d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7756y.m230o(this.f30518a, this.f30519b, "Part map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f30518a;
                        int i = this.f30519b;
                        throw C7756y.m230o(method, i, "Part map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c7745r.m295d(C7550v.m798e("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f30521d), this.f30520c.mo318a(value));
                }
                return;
            }
            throw C7756y.m230o(this.f30518a, this.f30519b, "Part map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$k */
    /* loaded from: classes2.dex */
    public static final class C7735k<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final Method f30522a;

        /* renamed from: b */
        private final int f30523b;

        /* renamed from: c */
        private final String f30524c;

        /* renamed from: d */
        private final AbstractC7696h<T, String> f30525d;

        /* renamed from: e */
        private final boolean f30526e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7735k(Method method, int i, String str, AbstractC7696h<T, String> abstractC7696h, boolean z) {
            this.f30522a = method;
            this.f30523b = i;
            Objects.requireNonNull(str, "name == null");
            this.f30524c = str;
            this.f30525d = abstractC7696h;
            this.f30526e = z;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            if (t != null) {
                c7745r.m293f(this.f30524c, this.f30525d.mo318a(t), this.f30526e);
                return;
            }
            Method method = this.f30522a;
            int i = this.f30523b;
            throw C7756y.m230o(method, i, "Path parameter \"" + this.f30524c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$l */
    /* loaded from: classes2.dex */
    public static final class C7736l<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final String f30527a;

        /* renamed from: b */
        private final AbstractC7696h<T, String> f30528b;

        /* renamed from: c */
        private final boolean f30529c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7736l(String str, AbstractC7696h<T, String> abstractC7696h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f30527a = str;
            this.f30528b = abstractC7696h;
            this.f30529c = z;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            String mo318a;
            if (t == null || (mo318a = this.f30528b.mo318a(t)) == null) {
                return;
            }
            c7745r.m292g(this.f30527a, mo318a, this.f30529c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$m */
    /* loaded from: classes2.dex */
    public static final class C7737m<T> extends AbstractC7724p<Map<String, T>> {

        /* renamed from: a */
        private final Method f30530a;

        /* renamed from: b */
        private final int f30531b;

        /* renamed from: c */
        private final AbstractC7696h<T, String> f30532c;

        /* renamed from: d */
        private final boolean f30533d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7737m(Method method, int i, AbstractC7696h<T, String> abstractC7696h, boolean z) {
            this.f30530a = method;
            this.f30531b = i;
            this.f30532c = abstractC7696h;
            this.f30533d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7756y.m230o(this.f30530a, this.f30531b, "Query map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f30530a;
                        int i = this.f30531b;
                        throw C7756y.m230o(method, i, "Query map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo318a = this.f30532c.mo318a(value);
                    if (mo318a == null) {
                        Method method2 = this.f30530a;
                        int i2 = this.f30531b;
                        throw C7756y.m230o(method2, i2, "Query map value '" + value + "' converted to null by " + this.f30532c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c7745r.m292g(key, mo318a, this.f30533d);
                }
                return;
            }
            throw C7756y.m230o(this.f30530a, this.f30531b, "Query map was null", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$n */
    /* loaded from: classes2.dex */
    public static final class C7738n<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        private final AbstractC7696h<T, String> f30534a;

        /* renamed from: b */
        private final boolean f30535b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7738n(AbstractC7696h<T, String> abstractC7696h, boolean z) {
            this.f30534a = abstractC7696h;
            this.f30535b = z;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            if (t == null) {
                return;
            }
            c7745r.m292g(this.f30534a.mo318a(t), null, this.f30535b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$o */
    /* loaded from: classes2.dex */
    public static final class C7739o extends AbstractC7724p<C7562z.C7565c> {

        /* renamed from: a */
        static final C7739o f30536a = new C7739o();

        private C7739o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p469k.AbstractC7724p
        /* renamed from: d */
        public void mo307a(C7745r c7745r, @Nullable C7562z.C7565c c7565c) {
            if (c7565c != null) {
                c7745r.m294e(c7565c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$p */
    /* loaded from: classes2.dex */
    public static final class C7740p extends AbstractC7724p<Object> {

        /* renamed from: a */
        private final Method f30537a;

        /* renamed from: b */
        private final int f30538b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7740p(Method method, int i) {
            this.f30537a = method;
            this.f30538b = i;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable Object obj) {
            if (obj != null) {
                c7745r.m286m(obj);
                return;
            }
            throw C7756y.m230o(this.f30537a, this.f30538b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$q */
    /* loaded from: classes2.dex */
    public static final class C7741q<T> extends AbstractC7724p<T> {

        /* renamed from: a */
        final Class<T> f30539a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7741q(Class<T> cls) {
            this.f30539a = cls;
        }

        @Override // p469k.AbstractC7724p
        /* renamed from: a */
        void mo307a(C7745r c7745r, @Nullable T t) {
            c7745r.m291h(this.f30539a, t);
        }
    }

    AbstractC7724p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo307a(C7745r c7745r, @Nullable T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC7724p<Object> m316b() {
        return new C7726b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final AbstractC7724p<Iterable<T>> m315c() {
        return new C7725a();
    }
}
