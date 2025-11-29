package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import tencent.p081bu.Converter;
import tencent.p177eu.Streaming;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p455ns.Unit;

/* renamed from: tencent.bu.c */
/* loaded from: classes.dex */
public final class BuiltInConverters extends Converter.AbstractC1183a {

    /* renamed from: a */
    public boolean f6257a = true;

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$a */
    /* loaded from: classes.dex */
    public static final class C1168a implements Converter<AbstractC2797k0, AbstractC2797k0> {

        /* renamed from: a */
        public static final C1168a f6258a = new C1168a();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public AbstractC2797k0 mo2205a(AbstractC2797k0 k0Var) {
            AbstractC2797k0 k0Var2 = k0Var;
            try {
                return Utils.m9601a(k0Var2);
            } finally {
                k0Var2.close();
            }
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$b */
    /* loaded from: classes.dex */
    public static final class C1169b implements Converter<AbstractC2790h0, AbstractC2790h0> {

        /* renamed from: a */
        public static final C1169b f6259a = new C1169b();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public AbstractC2790h0 mo2205a(AbstractC2790h0 h0Var) {
            return h0Var;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$c */
    /* loaded from: classes.dex */
    public static final class C1170c implements Converter<AbstractC2797k0, AbstractC2797k0> {

        /* renamed from: a */
        public static final C1170c f6260a = new C1170c();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public AbstractC2797k0 mo2205a(AbstractC2797k0 k0Var) {
            return k0Var;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$d */
    /* loaded from: classes.dex */
    public static final class C1171d implements Converter<Object, String> {

        /* renamed from: a */
        public static final C1171d f6261a = new C1171d();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public String mo2205a(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$e */
    /* loaded from: classes.dex */
    public static final class C1172e implements Converter<AbstractC2797k0, Unit> {

        /* renamed from: a */
        public static final C1172e f6262a = new C1172e();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public Unit mo2205a(AbstractC2797k0 k0Var) {
            k0Var.close();
            return Unit.f15028a;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* renamed from: tencent.bu.c$f */
    /* loaded from: classes.dex */
    public static final class C1173f implements Converter<AbstractC2797k0, Void> {

        /* renamed from: a */
        public static final C1173f f6263a = new C1173f();

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public Void mo2205a(AbstractC2797k0 k0Var) {
            k0Var.close();
            return null;
        }
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    @Nullable
    /* renamed from: a */
    public Converter<?, AbstractC2790h0> mo2207a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit b0Var) {
        if (AbstractC2790h0.class.isAssignableFrom(Utils.m9596f(type))) {
            return C1169b.f6259a;
        }
        return null;
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    @Nullable
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        if (type == AbstractC2797k0.class) {
            if (Utils.m9593i(annotationArr, Streaming.class)) {
                return C1170c.f6260a;
            }
            return C1168a.f6258a;
        } else if (type == Void.class) {
            return C1173f.f6263a;
        } else {
            if (!this.f6257a || type != Unit.class) {
                return null;
            }
            try {
                return C1172e.f6262a;
            } catch (NoClassDefFoundError unused) {
                this.f6257a = false;
                return null;
            }
        }
    }
}
