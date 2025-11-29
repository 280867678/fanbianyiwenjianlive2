package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.C19971ab;
import retrofit2.AbstractC21753d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.i */
/* loaded from: classes3.dex */
public final class C21767i extends AbstractC21753d.AbstractC21754a {

    /* renamed from: a */
    final Executor f67448a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21767i(Executor executor) {
        this.f67448a = executor;
    }

    @Override // retrofit2.AbstractC21753d.AbstractC21754a
    @Nullable
    /* renamed from: a */
    public AbstractC21753d<?, ?> mo369a(Type type, Annotation[] annotationArr, C21807s sVar) {
        if (m373a(type) != AbstractC21751c.class) {
            return null;
        }
        final Type e = C21811u.m236e(type);
        return new AbstractC21753d<Object, AbstractC21751c<?>>() { // from class: retrofit2.i.1
            @Override // retrofit2.AbstractC21753d
            /* renamed from: a */
            public Type mo368a() {
                return e;
            }

            /* renamed from: b */
            public AbstractC21751c<Object> mo367a(AbstractC21751c<Object> cVar) {
                return new C21769a(C21767i.this.f67448a, cVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.i$a */
    /* loaded from: classes.dex */
    public static final class C21769a<T> implements AbstractC21751c<T> {

        /* renamed from: a */
        final Executor f67451a;

        /* renamed from: b */
        final AbstractC21751c<T> f67452b;

        C21769a(Executor executor, AbstractC21751c<T> cVar) {
            this.f67451a = executor;
            this.f67452b = cVar;
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: a */
        public void mo355a(final AbstractC21755e<T> eVar) {
            C21811u.m255a(eVar, "callback == null");
            this.f67452b.mo355a(new AbstractC21755e<T>() { // from class: retrofit2.i.a.1
                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo364a(AbstractC21751c<T> cVar, final C21806r<T> rVar) {
                    C21769a.this.f67451a.execute(new Runnable() { // from class: retrofit2.i.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C21769a.this.f67452b.mo352d()) {
                                eVar.mo365a(C21769a.this, new IOException("Canceled"));
                            } else {
                                eVar.mo364a(C21769a.this, rVar);
                            }
                        }
                    });
                }

                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo365a(AbstractC21751c<T> cVar, final Throwable th) {
                    C21769a.this.f67451a.execute(new Runnable() { // from class: retrofit2.i.a.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            eVar.mo365a(C21769a.this, th);
                        }
                    });
                }
            });
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: b */
        public boolean mo354b() {
            return this.f67452b.mo354b();
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: a */
        public C21806r<T> mo357a() throws IOException {
            return this.f67452b.mo357a();
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: c */
        public void mo353c() {
            this.f67452b.mo353c();
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: d */
        public boolean mo352d() {
            return this.f67452b.mo352d();
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: e */
        public AbstractC21751c<T> clone() {
            return new C21769a(this.f67451a, this.f67452b.mo351e());
        }

        @Override // retrofit2.AbstractC21751c
        /* renamed from: f */
        public C19971ab mo350f() {
            return this.f67452b.mo350f();
        }
    }
}
