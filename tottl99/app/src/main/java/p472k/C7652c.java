package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p423f.C7118r;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;
import p472k.p475b0.AbstractC7649w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.c */
/* loaded from: classes2.dex */
public final class C7652c extends AbstractC7669h.AbstractC7670a {

    /* renamed from: a */
    private boolean f27582a = true;

    /* renamed from: k.c$a */
    /* loaded from: classes2.dex */
    static final class C7653a implements AbstractC7669h<AbstractC7296f0, AbstractC7296f0> {

        /* renamed from: a */
        static final C7653a f27583a = new C7653a();

        C7653a() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public AbstractC7296f0 mo21084a(AbstractC7296f0 abstractC7296f0) {
            try {
                return C7729y.m32608a(abstractC7296f0);
            } finally {
                abstractC7296f0.close();
            }
        }
    }

    /* renamed from: k.c$b */
    /* loaded from: classes2.dex */
    static final class C7654b implements AbstractC7669h<AbstractC7286d0, AbstractC7286d0> {

        /* renamed from: a */
        static final C7654b f27584a = new C7654b();

        C7654b() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public AbstractC7286d0 mo21084a(AbstractC7286d0 abstractC7286d0) {
            return abstractC7286d0;
        }
    }

    /* renamed from: k.c$c */
    /* loaded from: classes2.dex */
    static final class C7655c implements AbstractC7669h<AbstractC7296f0, AbstractC7296f0> {

        /* renamed from: a */
        static final C7655c f27585a = new C7655c();

        C7655c() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public AbstractC7296f0 mo21084a(AbstractC7296f0 abstractC7296f0) {
            return abstractC7296f0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.c$d */
    /* loaded from: classes2.dex */
    public static final class C7656d implements AbstractC7669h<Object, String> {

        /* renamed from: a */
        static final C7656d f27586a = new C7656d();

        C7656d() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public String mo21084a(Object obj) {
            return obj.toString();
        }
    }

    /* renamed from: k.c$e */
    /* loaded from: classes2.dex */
    static final class C7657e implements AbstractC7669h<AbstractC7296f0, C7118r> {

        /* renamed from: a */
        static final C7657e f27587a = new C7657e();

        C7657e() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public C7118r mo21084a(AbstractC7296f0 abstractC7296f0) {
            abstractC7296f0.close();
            return C7118r.f26294a;
        }
    }

    /* renamed from: k.c$f */
    /* loaded from: classes2.dex */
    static final class C7658f implements AbstractC7669h<AbstractC7296f0, Void> {

        /* renamed from: a */
        static final C7658f f27588a = new C7658f();

        C7658f() {
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public Void mo21084a(AbstractC7296f0 abstractC7296f0) {
            abstractC7296f0.close();
            return null;
        }
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    @Nullable
    /* renamed from: c */
    public AbstractC7669h<?, AbstractC7286d0> mo21082c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7723u c7723u) {
        if (AbstractC7286d0.class.isAssignableFrom(C7729y.m32615h(type))) {
            return C7654b.f27584a;
        }
        return null;
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    @Nullable
    /* renamed from: d */
    public AbstractC7669h<AbstractC7296f0, ?> mo21083d(Type type, Annotation[] annotationArr, C7723u c7723u) {
        if (type == AbstractC7296f0.class) {
            return C7729y.m32619l(annotationArr, AbstractC7649w.class) ? C7655c.f27585a : C7653a.f27583a;
        } else if (type == Void.class) {
            return C7658f.f27588a;
        } else {
            if (!this.f27582a || type != C7118r.class) {
                return null;
            }
            try {
                return C7657e.f27587a;
            } catch (NoClassDefFoundError unused) {
                this.f27582a = false;
                return null;
            }
        }
    }
}
