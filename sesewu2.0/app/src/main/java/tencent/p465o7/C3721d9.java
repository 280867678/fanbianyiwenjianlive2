package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.d9 */
/* loaded from: classes.dex */
public final class C3721d9 {

    /* renamed from: c */
    public static final C3721d9 f15614c = new C3721d9();

    /* renamed from: b */
    public final ConcurrentMap f15616b = new ConcurrentHashMap();

    /* renamed from: a */
    public final AbstractC3781h9 f15615a = new C3885o8();

    /* renamed from: a */
    public final AbstractC3766g9 m6298a(Class cls) {
        C4048z8 z8Var;
        Class cls2;
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(cls, "messageType");
        AbstractC3766g9 g9Var = (AbstractC3766g9) this.f15616b.get(cls);
        if (g9Var == null) {
            C3885o8 o8Var = (C3885o8) this.f15615a;
            Objects.requireNonNull(o8Var);
            Class cls3 = C3796i9.f15716a;
            if (AbstractC3974u7.class.isAssignableFrom(cls) || (cls2 = C3796i9.f15716a) == null || cls2.isAssignableFrom(cls)) {
                AbstractC3960t8 a = o8Var.f15986a.mo5660a(cls);
                if (a.mo5685d()) {
                    if (AbstractC3974u7.class.isAssignableFrom(cls)) {
                        AbstractC3976u9 u9Var = C3796i9.f15719d;
                        AbstractC3779h7 h7Var = C3809j7.f15737a;
                        z8Var = new C4048z8(u9Var, C3809j7.f15737a, a.mo5686c());
                    } else {
                        AbstractC3976u9 u9Var2 = C3796i9.f15717b;
                        AbstractC3779h7 h7Var2 = C3809j7.f15738b;
                        if (h7Var2 != null) {
                            z8Var = new C4048z8(u9Var2, h7Var2, a.mo5686c());
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                    g9Var = z8Var;
                } else {
                    boolean z = false;
                    if (AbstractC3974u7.class.isAssignableFrom(cls)) {
                        if (a.mo5684e() == 1) {
                            z = true;
                        }
                        if (z) {
                            C3676a9 a9Var = C3691b9.f15532b;
                            AbstractC3810j8 j8Var = AbstractC3810j8.f15740b;
                            AbstractC3976u9 u9Var3 = C3796i9.f15719d;
                            AbstractC3779h7 h7Var3 = C3809j7.f15737a;
                            g9Var = C4034y8.m5543C(a, a9Var, j8Var, u9Var3, C3809j7.f15737a, C3945s8.f16066b);
                        } else {
                            g9Var = C4034y8.m5543C(a, C3691b9.f15532b, AbstractC3810j8.f15740b, C3796i9.f15719d, null, C3945s8.f16066b);
                        }
                    } else {
                        if (a.mo5684e() == 1) {
                            z = true;
                        }
                        if (z) {
                            C3676a9 a9Var2 = C3691b9.f15531a;
                            AbstractC3810j8 j8Var2 = AbstractC3810j8.f15739a;
                            AbstractC3976u9 u9Var4 = C3796i9.f15717b;
                            AbstractC3779h7 h7Var4 = C3809j7.f15738b;
                            if (h7Var4 != null) {
                                g9Var = C4034y8.m5543C(a, a9Var2, j8Var2, u9Var4, h7Var4, C3945s8.f16065a);
                            } else {
                                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                            }
                        } else {
                            g9Var = C4034y8.m5543C(a, C3691b9.f15531a, AbstractC3810j8.f15739a, C3796i9.f15718c, null, C3945s8.f16065a);
                        }
                    }
                }
                AbstractC3766g9 g9Var2 = (AbstractC3766g9) this.f15616b.putIfAbsent(cls, g9Var);
                if (g9Var2 != null) {
                    return g9Var2;
                }
            } else {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
        }
        return g9Var;
    }
}
