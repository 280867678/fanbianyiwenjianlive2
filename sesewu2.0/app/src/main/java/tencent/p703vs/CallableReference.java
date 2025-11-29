package tencent.p703vs;

import java.io.Serializable;
import java.util.Objects;
import tencent.p796ys.KCallable;
import tencent.p796ys.KDeclarationContainer;

/* renamed from: tencent.vs.b */
/* loaded from: classes.dex */
public abstract class CallableReference implements KCallable, Serializable {

    /* renamed from: a */
    public transient KCallable f22768a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    public final Object receiver;
    private final String signature;

    /* compiled from: CallableReference.java */
    /* renamed from: tencent.vs.b$a */
    /* loaded from: classes.dex */
    public static class C5963a implements Serializable {

        /* renamed from: a */
        public static final C5963a f22769a = new C5963a();

        private Object readResolve() {
            return f22769a;
        }
    }

    public CallableReference() {
        this.receiver = C5963a.f22769a;
        this.owner = null;
        this.name = null;
        this.signature = null;
        this.isTopLevel = false;
    }

    /* renamed from: e */
    public String m2162e() {
        return this.name;
    }

    /* renamed from: f */
    public KDeclarationContainer m2161f() {
        KDeclarationContainer cVar;
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            Objects.requireNonNull(Reflection.f22777a);
            cVar = new PackageReference(cls, "");
        } else {
            Objects.requireNonNull(Reflection.f22777a);
            cVar = new ClassReference(cls);
        }
        return cVar;
    }

    /* renamed from: g */
    public String m2160g() {
        return this.signature;
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
