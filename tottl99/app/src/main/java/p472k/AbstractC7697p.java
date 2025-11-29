package p472k;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import p448h.AbstractC7286d0;
import p448h.C7523v;
import p448h.C7535z;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.p */
/* loaded from: classes2.dex */
public abstract class AbstractC7697p<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$a */
    /* loaded from: classes2.dex */
    public class C7698a extends AbstractC7697p<Iterable<T>> {
        C7698a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            for (T t : iterable) {
                AbstractC7697p.this.mo26316a(c7718r, t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$b */
    /* loaded from: classes2.dex */
    public class C7699b extends AbstractC7697p<Object> {
        C7699b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                AbstractC7697p.this.mo26316a(c7718r, Array.get(obj, i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$c */
    /* loaded from: classes2.dex */
    public static final class C7700c<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final Method f27648a;

        /* renamed from: b */
        private final int f27649b;

        /* renamed from: c */
        private final AbstractC7669h<T, AbstractC7286d0> f27650c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7700c(Method method, int i, AbstractC7669h<T, AbstractC7286d0> abstractC7669h) {
            this.f27648a = method;
            this.f27649b = i;
            this.f27650c = abstractC7669h;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            if (t != null) {
                try {
                    c7718r.mo26342l(this.f27650c.mo21084a(t));
                    return;
                } catch (IOException e) {
                    Method method = this.f27648a;
                    int i = this.f27649b;
                    throw C7729y.m32623p(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            }
            throw C7729y.m32622o(this.f27648a, this.f27649b, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$d */
    /* loaded from: classes2.dex */
    public static final class C7701d<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final String f27651a;

        /* renamed from: b */
        private final AbstractC7669h<T, String> f27652b;

        /* renamed from: c */
        private final boolean f27653c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7701d(String str, AbstractC7669h<T, String> abstractC7669h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f27651a = str;
            this.f27652b = abstractC7669h;
            this.f27653c = z;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            String mo21084a;
            if (t == null || (mo21084a = this.f27652b.mo21084a(t)) == null) {
                return;
            }
            c7718r.mo26333a(this.f27651a, mo21084a, this.f27653c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$e */
    /* loaded from: classes2.dex */
    public static final class C7702e<T> extends AbstractC7697p<Map<String, T>> {

        /* renamed from: a */
        private final Method f27654a;

        /* renamed from: b */
        private final int f27655b;

        /* renamed from: c */
        private final AbstractC7669h<T, String> f27656c;

        /* renamed from: d */
        private final boolean f27657d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7702e(Method method, int i, AbstractC7669h<T, String> abstractC7669h, boolean z) {
            this.f27654a = method;
            this.f27655b = i;
            this.f27656c = abstractC7669h;
            this.f27657d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7729y.m32622o(this.f27654a, this.f27655b, "Field map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f27654a;
                        int i = this.f27655b;
                        throw C7729y.m32622o(method, i, "Field map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo21084a = this.f27656c.mo21084a(value);
                    if (mo21084a == null) {
                        Method method2 = this.f27654a;
                        int i2 = this.f27655b;
                        throw C7729y.m32622o(method2, i2, "Field map value '" + value + "' converted to null by " + this.f27656c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c7718r.mo26333a(key, mo21084a, this.f27657d);
                }
                return;
            }
            throw C7729y.m32622o(this.f27654a, this.f27655b, "Field map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$f */
    /* loaded from: classes2.dex */
    public static final class C7703f<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final String f27658a;

        /* renamed from: b */
        private final AbstractC7669h<T, String> f27659b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7703f(String str, AbstractC7669h<T, String> abstractC7669h) {
            Objects.requireNonNull(str, "name == null");
            this.f27658a = str;
            this.f27659b = abstractC7669h;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            String mo21084a;
            if (t == null || (mo21084a = this.f27659b.mo21084a(t)) == null) {
                return;
            }
            c7718r.mo26334b(this.f27658a, mo21084a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$g */
    /* loaded from: classes2.dex */
    public static final class C7704g<T> extends AbstractC7697p<Map<String, T>> {

        /* renamed from: a */
        private final Method f27660a;

        /* renamed from: b */
        private final int f27661b;

        /* renamed from: c */
        private final AbstractC7669h<T, String> f27662c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7704g(Method method, int i, AbstractC7669h<T, String> abstractC7669h) {
            this.f27660a = method;
            this.f27661b = i;
            this.f27662c = abstractC7669h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7729y.m32622o(this.f27660a, this.f27661b, "Header map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f27660a;
                        int i = this.f27661b;
                        throw C7729y.m32622o(method, i, "Header map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c7718r.mo26334b(key, this.f27662c.mo21084a(value));
                }
                return;
            }
            throw C7729y.m32622o(this.f27660a, this.f27661b, "Header map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$h */
    /* loaded from: classes2.dex */
    public static final class C7705h extends AbstractC7697p<C7523v> {

        /* renamed from: a */
        private final Method f27663a;

        /* renamed from: b */
        private final int f27664b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7705h(Method method, int i) {
            this.f27663a = method;
            this.f27664b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable C7523v c7523v) {
            if (c7523v != null) {
                c7718r.mo26335c(c7523v);
                return;
            }
            throw C7729y.m32622o(this.f27663a, this.f27664b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$i */
    /* loaded from: classes2.dex */
    public static final class C7706i<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final Method f27665a;

        /* renamed from: b */
        private final int f27666b;

        /* renamed from: c */
        private final C7523v f27667c;

        /* renamed from: d */
        private final AbstractC7669h<T, AbstractC7286d0> f27668d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7706i(Method method, int i, C7523v c7523v, AbstractC7669h<T, AbstractC7286d0> abstractC7669h) {
            this.f27665a = method;
            this.f27666b = i;
            this.f27667c = c7523v;
            this.f27668d = abstractC7669h;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                c7718r.mo26336d(this.f27667c, this.f27668d.mo21084a(t));
            } catch (IOException e) {
                Method method = this.f27665a;
                int i = this.f27666b;
                throw C7729y.m32622o(method, i, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$j */
    /* loaded from: classes2.dex */
    public static final class C7707j<T> extends AbstractC7697p<Map<String, T>> {

        /* renamed from: a */
        private final Method f27669a;

        /* renamed from: b */
        private final int f27670b;

        /* renamed from: c */
        private final AbstractC7669h<T, AbstractC7286d0> f27671c;

        /* renamed from: d */
        private final String f27672d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7707j(Method method, int i, AbstractC7669h<T, AbstractC7286d0> abstractC7669h, String str) {
            this.f27669a = method;
            this.f27670b = i;
            this.f27671c = abstractC7669h;
            this.f27672d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7729y.m32622o(this.f27669a, this.f27670b, "Part map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f27669a;
                        int i = this.f27670b;
                        throw C7729y.m32622o(method, i, "Part map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    c7718r.mo26336d(C7523v.m31872e("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f27672d), this.f27671c.mo21084a(value));
                }
                return;
            }
            throw C7729y.m32622o(this.f27669a, this.f27670b, "Part map was null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$k */
    /* loaded from: classes2.dex */
    public static final class C7708k<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final Method f27673a;

        /* renamed from: b */
        private final int f27674b;

        /* renamed from: c */
        private final String f27675c;

        /* renamed from: d */
        private final AbstractC7669h<T, String> f27676d;

        /* renamed from: e */
        private final boolean f27677e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7708k(Method method, int i, String str, AbstractC7669h<T, String> abstractC7669h, boolean z) {
            this.f27673a = method;
            this.f27674b = i;
            Objects.requireNonNull(str, "name == null");
            this.f27675c = str;
            this.f27676d = abstractC7669h;
            this.f27677e = z;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            if (t != null) {
                c7718r.mo26338f(this.f27675c, this.f27676d.mo21084a(t), this.f27677e);
                return;
            }
            Method method = this.f27673a;
            int i = this.f27674b;
            throw C7729y.m32622o(method, i, "Path parameter \"" + this.f27675c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$l */
    /* loaded from: classes2.dex */
    public static final class C7709l<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final String f27678a;

        /* renamed from: b */
        private final AbstractC7669h<T, String> f27679b;

        /* renamed from: c */
        private final boolean f27680c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7709l(String str, AbstractC7669h<T, String> abstractC7669h, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f27678a = str;
            this.f27679b = abstractC7669h;
            this.f27680c = z;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            String mo21084a;
            if (t == null || (mo21084a = this.f27679b.mo21084a(t)) == null) {
                return;
            }
            c7718r.mo26339g(this.f27678a, mo21084a, this.f27680c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$m */
    /* loaded from: classes2.dex */
    public static final class C7710m<T> extends AbstractC7697p<Map<String, T>> {

        /* renamed from: a */
        private final Method f27681a;

        /* renamed from: b */
        private final int f27682b;

        /* renamed from: c */
        private final AbstractC7669h<T, String> f27683c;

        /* renamed from: d */
        private final boolean f27684d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7710m(Method method, int i, AbstractC7669h<T, String> abstractC7669h, boolean z) {
            this.f27681a = method;
            this.f27682b = i;
            this.f27683c = abstractC7669h;
            this.f27684d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        throw C7729y.m32622o(this.f27681a, this.f27682b, "Query map contained null key.", new Object[0]);
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        Method method = this.f27681a;
                        int i = this.f27682b;
                        throw C7729y.m32622o(method, i, "Query map contained null value for key '" + key + "'.", new Object[0]);
                    }
                    String mo21084a = this.f27683c.mo21084a(value);
                    if (mo21084a == null) {
                        Method method2 = this.f27681a;
                        int i2 = this.f27682b;
                        throw C7729y.m32622o(method2, i2, "Query map value '" + value + "' converted to null by " + this.f27683c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                    }
                    c7718r.mo26339g(key, mo21084a, this.f27684d);
                }
                return;
            }
            throw C7729y.m32622o(this.f27681a, this.f27682b, "Query map was null", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$n */
    /* loaded from: classes2.dex */
    public static final class C7711n<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        private final AbstractC7669h<T, String> f27685a;

        /* renamed from: b */
        private final boolean f27686b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7711n(AbstractC7669h<T, String> abstractC7669h, boolean z) {
            this.f27685a = abstractC7669h;
            this.f27686b = z;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            if (t == null) {
                return;
            }
            c7718r.mo26339g(this.f27685a.mo21084a(t), null, this.f27686b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$o */
    /* loaded from: classes2.dex */
    public static final class C7712o extends AbstractC7697p<C7535z.C7538c> {

        /* renamed from: a */
        static final C7712o f27687a = new C7712o();

        private C7712o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p472k.AbstractC7697p
        /* renamed from: d */
        public void mo26316a(C7718r c7718r, @Nullable C7535z.C7538c c7538c) {
            if (c7538c != null) {
                c7718r.mo26337e(c7538c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$p */
    /* loaded from: classes2.dex */
    public static final class C7713p extends AbstractC7697p<Object> {

        /* renamed from: a */
        private final Method f27688a;

        /* renamed from: b */
        private final int f27689b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7713p(Method method, int i) {
            this.f27688a = method;
            this.f27689b = i;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable Object obj) {
            if (obj != null) {
                c7718r.mo26343m(obj);
                return;
            }
            throw C7729y.m32622o(this.f27688a, this.f27689b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.p$q */
    /* loaded from: classes2.dex */
    public static final class C7714q<T> extends AbstractC7697p<T> {

        /* renamed from: a */
        final Class<T> f27690a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7714q(Class<T> cls) {
            this.f27690a = cls;
        }

        @Override // p472k.AbstractC7697p
        /* renamed from: a */
        void mo26316a(C7718r c7718r, @Nullable T t) {
            c7718r.mo26340h(this.f27690a, t);
        }
    }

    AbstractC7697p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo26316a(C7718r c7718r, @Nullable T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC7697p<Object> mo26317b() {
        return new C7699b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final AbstractC7697p<Iterable<T>> mo26318c() {
        return new C7698a();
    }
}
