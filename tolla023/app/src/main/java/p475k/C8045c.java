package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p426f.C7487r;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;
import p475k.p478b0.AbstractC8042w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.c */
/* loaded from: classes2.dex */
public final class C8045c extends AbstractC8062h.AbstractC8063a {

    /* renamed from: a */
    private boolean f31303a = true;

    /* renamed from: k.c$a */
    /* loaded from: classes2.dex */
    static final class C8046a implements AbstractC8062h<AbstractC7666f0, AbstractC7666f0> {

        /* renamed from: a */
        static final C8046a f31304a = new C8046a();

        C8046a() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public AbstractC7666f0 mo350a(AbstractC7666f0 abstractC7666f0) {
            try {
                return C8122y.m276a(abstractC7666f0);
            } finally {
                abstractC7666f0.close();
            }
        }
    }

    /* renamed from: k.c$b */
    /* loaded from: classes2.dex */
    static final class C8047b implements AbstractC8062h<AbstractC7656d0, AbstractC7656d0> {

        /* renamed from: a */
        static final C8047b f31305a = new C8047b();

        C8047b() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public AbstractC7656d0 mo350a(AbstractC7656d0 abstractC7656d0) {
            return abstractC7656d0;
        }
    }

    /* renamed from: k.c$c */
    /* loaded from: classes2.dex */
    static final class C8048c implements AbstractC8062h<AbstractC7666f0, AbstractC7666f0> {

        /* renamed from: a */
        static final C8048c f31306a = new C8048c();

        C8048c() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public AbstractC7666f0 mo350a(AbstractC7666f0 abstractC7666f0) {
            return abstractC7666f0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.c$d */
    /* loaded from: classes2.dex */
    public static final class C8049d implements AbstractC8062h<Object, String> {

        /* renamed from: a */
        static final C8049d f31307a = new C8049d();

        C8049d() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public String mo350a(Object obj) {
            return obj.toString();
        }
    }

    /* renamed from: k.c$e */
    /* loaded from: classes2.dex */
    static final class C8050e implements AbstractC8062h<AbstractC7666f0, C7487r> {

        /* renamed from: a */
        static final C8050e f31308a = new C8050e();

        C8050e() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public C7487r mo350a(AbstractC7666f0 abstractC7666f0) {
            abstractC7666f0.close();
            return C7487r.f29901a;
        }
    }

    /* renamed from: k.c$f */
    /* loaded from: classes2.dex */
    static final class C8051f implements AbstractC8062h<AbstractC7666f0, Void> {

        /* renamed from: a */
        static final C8051f f31309a = new C8051f();

        C8051f() {
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public Void mo350a(AbstractC7666f0 abstractC7666f0) {
            abstractC7666f0.close();
            return null;
        }
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    @Nullable
    /* renamed from: c */
    public AbstractC8062h<?, AbstractC7656d0> mo389c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C8116u c8116u) {
        if (AbstractC7656d0.class.isAssignableFrom(C8122y.m269h(type))) {
            return C8047b.f31305a;
        }
        return null;
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    @Nullable
    /* renamed from: d */
    public AbstractC8062h<AbstractC7666f0, ?> mo351d(Type type, Annotation[] annotationArr, C8116u c8116u) {
        if (type == AbstractC7666f0.class) {
            return C8122y.m265l(annotationArr, AbstractC8042w.class) ? C8048c.f31306a : C8046a.f31304a;
        } else if (type == Void.class) {
            return C8051f.f31309a;
        } else {
            if (!this.f31303a || type != C7487r.class) {
                return null;
            }
            try {
                return C8050e.f31308a;
            } catch (NoClassDefFoundError unused) {
                this.f31303a = false;
                return null;
            }
        }
    }
}
