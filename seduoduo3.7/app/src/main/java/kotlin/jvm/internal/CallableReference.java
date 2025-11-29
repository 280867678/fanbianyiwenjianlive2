package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes.dex */
public abstract class CallableReference implements KCallable, Serializable {

    /* renamed from: a */
    public static final Object f40547a = NoReceiver.f40554a;

    /* renamed from: b */
    public transient KCallable f40548b;

    /* renamed from: c */
    public final Object f40549c;

    /* renamed from: d */
    public final Class f40550d;

    /* renamed from: e */
    public final String f40551e;

    /* renamed from: f */
    public final String f40552f;

    /* renamed from: g */
    public final boolean f40553g;

    /* loaded from: classes.dex */
    private static class NoReceiver implements Serializable {

        /* renamed from: a */
        public static final NoReceiver f40554a = new NoReceiver();
    }

    public CallableReference() {
        this(f40547a);
    }

    /* renamed from: e */
    public KCallable m3948e() {
        KCallable kCallable = this.f40548b;
        if (kCallable != null) {
            return kCallable;
        }
        KCallable f = mo3911f();
        this.f40548b = f;
        return f;
    }

    /* renamed from: f */
    public abstract KCallable mo3911f();

    /* renamed from: g */
    public Object m3947g() {
        return this.f40549c;
    }

    public String getName() {
        return this.f40551e;
    }

    /* renamed from: h */
    public KDeclarationContainer mo3914h() {
        Class cls = this.f40550d;
        if (cls == null) {
            return null;
        }
        return this.f40553g ? Reflection.m3900b(cls) : Reflection.m3910a(cls);
    }

    /* renamed from: i */
    public KCallable mo3912i() {
        KCallable e = m3948e();
        if (e != this) {
            return e;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    /* renamed from: j */
    public String mo3946j() {
        return this.f40552f;
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.f40549c = obj;
        this.f40550d = cls;
        this.f40551e = str;
        this.f40552f = str2;
        this.f40553g = z;
    }
}
