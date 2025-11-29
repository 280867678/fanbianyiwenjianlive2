package p475k;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import p451h.AbstractC7656d0;
import p451h.C7914v;
import p451h.C7926z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.p */
/* loaded from: classes2.dex */
public abstract class AbstractC8090p<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$a */
    /* loaded from: classes2.dex */
    public class C8091a extends AbstractC8090p<Iterable<T>> {
        C8091a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            for (T t : iterable) {
                AbstractC8090p.this.mo339a(c8111r, t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$b */
    /* loaded from: classes2.dex */
    public class C8092b extends AbstractC8090p<Object> {
        C8092b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                AbstractC8090p.this.mo339a(c8111r, Array.get(obj, i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$c */
    /* loaded from: classes2.dex */
    public static final class C8093c<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final Method f31369a;

        /* renamed from: b */
        private final int f31370b;

        /* renamed from: c */
        private final AbstractC8062h<T, AbstractC7656d0> f31371c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8093c(Method method, int i, AbstractC8062h<T, AbstractC7656d0> abstractC8062h) {
            this.f31369a = method;
            this.f31370b = i;
            this.f31371c = abstractC8062h;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            if (t != null) {
                try {
                    c8111r.m319l(this.f31371c.mo350a(t));
                    return;
                } catch (IOException e) {
                    Method method = this.f31369a;
                    int i = this.f31370b;
                    throw C8122y.m261p(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            }
            throw C8122y.m262o(this.f31369a, this.f31370b, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$d */
    /* loaded from: classes2.dex */
    public static final class C8094d<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final String f31372a;

        /* renamed from: b */
        private final AbstractC8062h<T, String> f31373b;

        /* renamed from: c */
        private final boolean f31374c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8094d(String str, AbstractC8062h<T, String> abstractC8062h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f31372a = str;
            this.f31373b = abstractC8062h;
            this.f31374c = z;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            String mo350a;
            if (t == null || (mo350a = this.f31373b.mo350a(t)) == null) {
                return;
            }
            c8111r.m330a(this.f31372a, mo350a, this.f31374c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$e */
    /* loaded from: classes2.dex */
    public static final class C8095e<T> extends AbstractC8090p<Map<String, T>> {

        /* renamed from: a */
        private final Method f31375a;

        /* renamed from: b */
        private final int f31376b;

        /* renamed from: c */
        private final AbstractC8062h<T, String> f31377c;

        /* renamed from: d */
        private final boolean f31378d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8095e(Method method, int i, AbstractC8062h<T, String> abstractC8062h, boolean z) {
            this.f31375a = method;
            this.f31376b = i;
            this.f31377c = abstractC8062h;
            this.f31378d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C8122y.m262o(this.f31375a, this.f31376b, "Field map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f31375a;
                        int i = this.f31376b;
                        throw C8122y.m262o(method, i, "Field map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo350a = this.f31377c.mo350a(value);
                    if (mo350a == null) {
                        Method method2 = this.f31375a;
                        int i2 = this.f31376b;
                        throw C8122y.m262o(method2, i2, "Field map value '" + value + "' converted to null by " + this.f31377c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c8111r.m330a(key, mo350a, this.f31378d);
                }
                return;
            }
            throw C8122y.m262o(this.f31375a, this.f31376b, "Field map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$f */
    /* loaded from: classes2.dex */
    public static final class C8096f<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final String f31379a;

        /* renamed from: b */
        private final AbstractC8062h<T, String> f31380b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8096f(String str, AbstractC8062h<T, String> abstractC8062h) {
            Objects.requireNonNull(str, "name == null");
            this.f31379a = str;
            this.f31380b = abstractC8062h;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            String mo350a;
            if (t == null || (mo350a = this.f31380b.mo350a(t)) == null) {
                return;
            }
            c8111r.m329b(this.f31379a, mo350a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$g */
    /* loaded from: classes2.dex */
    public static final class C8097g<T> extends AbstractC8090p<Map<String, T>> {

        /* renamed from: a */
        private final Method f31381a;

        /* renamed from: b */
        private final int f31382b;

        /* renamed from: c */
        private final AbstractC8062h<T, String> f31383c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8097g(Method method, int i, AbstractC8062h<T, String> abstractC8062h) {
            this.f31381a = method;
            this.f31382b = i;
            this.f31383c = abstractC8062h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C8122y.m262o(this.f31381a, this.f31382b, "Header map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f31381a;
                        int i = this.f31382b;
                        throw C8122y.m262o(method, i, "Header map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c8111r.m329b(key, this.f31383c.mo350a(value));
                }
                return;
            }
            throw C8122y.m262o(this.f31381a, this.f31382b, "Header map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$h */
    /* loaded from: classes2.dex */
    public static final class C8098h extends AbstractC8090p<C7914v> {

        /* renamed from: a */
        private final Method f31384a;

        /* renamed from: b */
        private final int f31385b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8098h(Method method, int i) {
            this.f31384a = method;
            this.f31385b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable C7914v c7914v) {
            if (c7914v != null) {
                c8111r.m328c(c7914v);
                return;
            }
            throw C8122y.m262o(this.f31384a, this.f31385b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$i */
    /* loaded from: classes2.dex */
    public static final class C8099i<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final Method f31386a;

        /* renamed from: b */
        private final int f31387b;

        /* renamed from: c */
        private final C7914v f31388c;

        /* renamed from: d */
        private final AbstractC8062h<T, AbstractC7656d0> f31389d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8099i(Method method, int i, C7914v c7914v, AbstractC8062h<T, AbstractC7656d0> abstractC8062h) {
            this.f31386a = method;
            this.f31387b = i;
            this.f31388c = c7914v;
            this.f31389d = abstractC8062h;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                c8111r.m327d(this.f31388c, this.f31389d.mo350a(t));
            } catch (IOException e) {
                Method method = this.f31386a;
                int i = this.f31387b;
                throw C8122y.m262o(method, i, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$j */
    /* loaded from: classes2.dex */
    public static final class C8100j<T> extends AbstractC8090p<Map<String, T>> {

        /* renamed from: a */
        private final Method f31390a;

        /* renamed from: b */
        private final int f31391b;

        /* renamed from: c */
        private final AbstractC8062h<T, AbstractC7656d0> f31392c;

        /* renamed from: d */
        private final String f31393d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8100j(Method method, int i, AbstractC8062h<T, AbstractC7656d0> abstractC8062h, String str) {
            this.f31390a = method;
            this.f31391b = i;
            this.f31392c = abstractC8062h;
            this.f31393d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C8122y.m262o(this.f31390a, this.f31391b, "Part map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f31390a;
                        int i = this.f31391b;
                        throw C8122y.m262o(method, i, "Part map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c8111r.m327d(C7914v.m846e("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f31393d), this.f31392c.mo350a(value));
                }
                return;
            }
            throw C8122y.m262o(this.f31390a, this.f31391b, "Part map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$k */
    /* loaded from: classes2.dex */
    public static final class C8101k<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final Method f31394a;

        /* renamed from: b */
        private final int f31395b;

        /* renamed from: c */
        private final String f31396c;

        /* renamed from: d */
        private final AbstractC8062h<T, String> f31397d;

        /* renamed from: e */
        private final boolean f31398e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8101k(Method method, int i, String str, AbstractC8062h<T, String> abstractC8062h, boolean z) {
            this.f31394a = method;
            this.f31395b = i;
            Objects.requireNonNull(str, "name == null");
            this.f31396c = str;
            this.f31397d = abstractC8062h;
            this.f31398e = z;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            if (t != null) {
                c8111r.m325f(this.f31396c, this.f31397d.mo350a(t), this.f31398e);
                return;
            }
            Method method = this.f31394a;
            int i = this.f31395b;
            throw C8122y.m262o(method, i, "Path parameter \"" + this.f31396c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$l */
    /* loaded from: classes2.dex */
    public static final class C8102l<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final String f31399a;

        /* renamed from: b */
        private final AbstractC8062h<T, String> f31400b;

        /* renamed from: c */
        private final boolean f31401c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8102l(String str, AbstractC8062h<T, String> abstractC8062h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f31399a = str;
            this.f31400b = abstractC8062h;
            this.f31401c = z;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            String mo350a;
            if (t == null || (mo350a = this.f31400b.mo350a(t)) == null) {
                return;
            }
            c8111r.m324g(this.f31399a, mo350a, this.f31401c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$m */
    /* loaded from: classes2.dex */
    public static final class C8103m<T> extends AbstractC8090p<Map<String, T>> {

        /* renamed from: a */
        private final Method f31402a;

        /* renamed from: b */
        private final int f31403b;

        /* renamed from: c */
        private final AbstractC8062h<T, String> f31404c;

        /* renamed from: d */
        private final boolean f31405d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8103m(Method method, int i, AbstractC8062h<T, String> abstractC8062h, boolean z) {
            this.f31402a = method;
            this.f31403b = i;
            this.f31404c = abstractC8062h;
            this.f31405d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C8122y.m262o(this.f31402a, this.f31403b, "Query map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f31402a;
                        int i = this.f31403b;
                        throw C8122y.m262o(method, i, "Query map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo350a = this.f31404c.mo350a(value);
                    if (mo350a == null) {
                        Method method2 = this.f31402a;
                        int i2 = this.f31403b;
                        throw C8122y.m262o(method2, i2, "Query map value '" + value + "' converted to null by " + this.f31404c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c8111r.m324g(key, mo350a, this.f31405d);
                }
                return;
            }
            throw C8122y.m262o(this.f31402a, this.f31403b, "Query map was null", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$n */
    /* loaded from: classes2.dex */
    public static final class C8104n<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        private final AbstractC8062h<T, String> f31406a;

        /* renamed from: b */
        private final boolean f31407b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8104n(AbstractC8062h<T, String> abstractC8062h, boolean z) {
            this.f31406a = abstractC8062h;
            this.f31407b = z;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            if (t == null) {
                return;
            }
            c8111r.m324g(this.f31406a.mo350a(t), null, this.f31407b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$o */
    /* loaded from: classes2.dex */
    public static final class C8105o extends AbstractC8090p<C7926z.C7929c> {

        /* renamed from: a */
        static final C8105o f31408a = new C8105o();

        private C8105o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p475k.AbstractC8090p
        /* renamed from: d */
        public void mo339a(C8111r c8111r, @Nullable C7926z.C7929c c7929c) {
            if (c7929c != null) {
                c8111r.m326e(c7929c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$p */
    /* loaded from: classes2.dex */
    public static final class C8106p extends AbstractC8090p<Object> {

        /* renamed from: a */
        private final Method f31409a;

        /* renamed from: b */
        private final int f31410b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8106p(Method method, int i) {
            this.f31409a = method;
            this.f31410b = i;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable Object obj) {
            if (obj != null) {
                c8111r.m318m(obj);
                return;
            }
            throw C8122y.m262o(this.f31409a, this.f31410b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$q */
    /* loaded from: classes2.dex */
    public static final class C8107q<T> extends AbstractC8090p<T> {

        /* renamed from: a */
        final Class<T> f31411a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C8107q(Class<T> cls) {
            this.f31411a = cls;
        }

        @Override // p475k.AbstractC8090p
        /* renamed from: a */
        void mo339a(C8111r c8111r, @Nullable T t) {
            c8111r.m323h(this.f31411a, t);
        }
    }

    AbstractC8090p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo339a(C8111r c8111r, @Nullable T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC8090p<Object> m348b() {
        return new C8092b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final AbstractC8090p<Iterable<T>> m347c() {
        return new C8091a();
    }
}
