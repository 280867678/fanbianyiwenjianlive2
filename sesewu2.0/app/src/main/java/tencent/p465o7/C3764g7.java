package tencent.p465o7;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.g7 */
/* loaded from: classes.dex */
public final class C3764g7 {

    /* renamed from: b */
    public static volatile C3764g7 f15666b;

    /* renamed from: c */
    public static volatile C3764g7 f15667c;

    /* renamed from: d */
    public static final C3764g7 f15668d = new C3764g7(true);

    /* renamed from: a */
    public final Map f15669a;

    public C3764g7() {
        this.f15669a = new HashMap();
    }

    /* renamed from: a */
    public static C3764g7 m6183a() {
        C3764g7 g7Var = f15666b;
        if (g7Var == null) {
            synchronized (C3764g7.class) {
                g7Var = f15666b;
                if (g7Var == null) {
                    g7Var = f15668d;
                    f15666b = g7Var;
                }
            }
        }
        return g7Var;
    }

    public C3764g7(boolean z) {
        this.f15669a = Collections.emptyMap();
    }
}
