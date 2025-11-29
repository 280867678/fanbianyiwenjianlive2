package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.C19193bi;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;
import retrofit2.p609b.AbstractC21749w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.b */
/* loaded from: classes3.dex */
public final class C21720b extends AbstractC21763g.AbstractC21764a {

    /* renamed from: a */
    private boolean f67427a = true;

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    @Nullable
    public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
        if (type == AbstractC19979ae.class) {
            if (C21811u.m241a(annotationArr, (Class<? extends Annotation>) AbstractC21749w.class)) {
                return C21723c.f67430a;
            }
            return C21721a.f67428a;
        } else if (type == Void.class) {
            return C21726f.f67433a;
        } else {
            if (!this.f67427a || type != C19193bi.class) {
                return null;
            }
            try {
                return C21725e.f67432a;
            } catch (NoClassDefFoundError unused) {
                this.f67427a = false;
                return null;
            }
        }
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    @Nullable
    public AbstractC21763g<?, AbstractC19973ac> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C21807s sVar) {
        if (AbstractC19973ac.class.isAssignableFrom(C21811u.m249a(type))) {
            return C21722b.f67429a;
        }
        return null;
    }

    /* renamed from: retrofit2.b$f */
    /* loaded from: classes.dex */
    static final class C21726f implements AbstractC21763g<AbstractC19979ae, Void> {

        /* renamed from: a */
        static final C21726f f67433a = new C21726f();

        C21726f() {
        }

        /* renamed from: a */
        public Void convert(AbstractC19979ae aeVar) {
            aeVar.close();
            return null;
        }
    }

    /* renamed from: retrofit2.b$e */
    /* loaded from: classes.dex */
    static final class C21725e implements AbstractC21763g<AbstractC19979ae, C19193bi> {

        /* renamed from: a */
        static final C21725e f67432a = new C21725e();

        C21725e() {
        }

        /* renamed from: a */
        public C19193bi convert(AbstractC19979ae aeVar) {
            aeVar.close();
            return C19193bi.f59810a;
        }
    }

    /* renamed from: retrofit2.b$b */
    /* loaded from: classes.dex */
    static final class C21722b implements AbstractC21763g<AbstractC19973ac, AbstractC19973ac> {

        /* renamed from: a */
        static final C21722b f67429a = new C21722b();

        /* renamed from: a */
        public AbstractC19973ac convert(AbstractC19973ac acVar) {
            return acVar;
        }

        C21722b() {
        }
    }

    /* renamed from: retrofit2.b$c */
    /* loaded from: classes.dex */
    static final class C21723c implements AbstractC21763g<AbstractC19979ae, AbstractC19979ae> {

        /* renamed from: a */
        static final C21723c f67430a = new C21723c();

        /* renamed from: a */
        public AbstractC19979ae convert(AbstractC19979ae aeVar) {
            return aeVar;
        }

        C21723c() {
        }
    }

    /* renamed from: retrofit2.b$a */
    /* loaded from: classes.dex */
    static final class C21721a implements AbstractC21763g<AbstractC19979ae, AbstractC19979ae> {

        /* renamed from: a */
        static final C21721a f67428a = new C21721a();

        C21721a() {
        }

        /* renamed from: a */
        public AbstractC19979ae convert(AbstractC19979ae aeVar) throws IOException {
            try {
                return C21811u.m243a(aeVar);
            } finally {
                aeVar.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.b$d */
    /* loaded from: classes.dex */
    public static final class C21724d implements AbstractC21763g<Object, String> {

        /* renamed from: a */
        static final C21724d f67431a = new C21724d();

        C21724d() {
        }

        /* renamed from: a */
        public String convert(Object obj) {
            return obj.toString();
        }
    }
}
