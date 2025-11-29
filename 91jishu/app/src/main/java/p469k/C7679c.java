package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p421f.C7145r;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;
import p469k.p472b0.AbstractC7676w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.c */
/* loaded from: classes2.dex */
public final class C7679c extends AbstractC7696h.AbstractC7697a {

    /* renamed from: a */
    private boolean f30431a = true;

    /* renamed from: k.c$a */
    /* loaded from: classes2.dex */
    static final class C7680a implements AbstractC7696h<AbstractC7323f0, AbstractC7323f0> {

        /* renamed from: a */
        static final C7680a f30432a = new C7680a();

        C7680a() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public AbstractC7323f0 mo318a(AbstractC7323f0 abstractC7323f0) {
            try {
                return C7756y.m244a(abstractC7323f0);
            } finally {
                abstractC7323f0.close();
            }
        }
    }

    /* renamed from: k.c$b */
    /* loaded from: classes2.dex */
    static final class C7681b implements AbstractC7696h<AbstractC7313d0, AbstractC7313d0> {

        /* renamed from: a */
        static final C7681b f30433a = new C7681b();

        C7681b() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public AbstractC7313d0 mo318a(AbstractC7313d0 abstractC7313d0) {
            return abstractC7313d0;
        }
    }

    /* renamed from: k.c$c */
    /* loaded from: classes2.dex */
    static final class C7682c implements AbstractC7696h<AbstractC7323f0, AbstractC7323f0> {

        /* renamed from: a */
        static final C7682c f30434a = new C7682c();

        C7682c() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public AbstractC7323f0 mo318a(AbstractC7323f0 abstractC7323f0) {
            return abstractC7323f0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.c$d */
    /* loaded from: classes2.dex */
    public static final class C7683d implements AbstractC7696h<Object, String> {

        /* renamed from: a */
        static final C7683d f30435a = new C7683d();

        C7683d() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public String mo318a(Object obj) {
            return obj.toString();
        }
    }

    /* renamed from: k.c$e */
    /* loaded from: classes2.dex */
    static final class C7684e implements AbstractC7696h<AbstractC7323f0, C7145r> {

        /* renamed from: a */
        static final C7684e f30436a = new C7684e();

        C7684e() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public C7145r mo318a(AbstractC7323f0 abstractC7323f0) {
            abstractC7323f0.close();
            return C7145r.f29143a;
        }
    }

    /* renamed from: k.c$f */
    /* loaded from: classes2.dex */
    static final class C7685f implements AbstractC7696h<AbstractC7323f0, Void> {

        /* renamed from: a */
        static final C7685f f30437a = new C7685f();

        C7685f() {
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public Void mo318a(AbstractC7323f0 abstractC7323f0) {
            abstractC7323f0.close();
            return null;
        }
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    @Nullable
    /* renamed from: c */
    public AbstractC7696h<?, AbstractC7313d0> mo357c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7750u c7750u) {
        if (AbstractC7313d0.class.isAssignableFrom(C7756y.m237h(type))) {
            return C7681b.f30433a;
        }
        return null;
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    @Nullable
    /* renamed from: d */
    public AbstractC7696h<AbstractC7323f0, ?> mo319d(Type type, Annotation[] annotationArr, C7750u c7750u) {
        if (type == AbstractC7323f0.class) {
            return C7756y.m233l(annotationArr, AbstractC7676w.class) ? C7682c.f30434a : C7680a.f30432a;
        } else if (type == Void.class) {
            return C7685f.f30437a;
        } else {
            if (!this.f30431a || type != C7145r.class) {
                return null;
            }
            try {
                return C7684e.f30436a;
            } catch (NoClassDefFoundError unused) {
                this.f30431a = false;
                return null;
            }
        }
    }
}
