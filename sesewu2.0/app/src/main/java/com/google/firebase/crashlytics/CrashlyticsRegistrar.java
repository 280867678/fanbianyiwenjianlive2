package com.google.firebase.crashlytics;

import java.util.Arrays;
import java.util.List;
import tencent.p188f9.FirebaseApp;
import tencent.p219g9.AbstractC2142a;
import tencent.p251ha.FirebaseInstallationsApi;
import tencent.p312j9.Component;
import tencent.p312j9.ComponentFactory;
import tencent.p312j9.ComponentRegistrar;
import tencent.p312j9.Dependency;
import tencent.p343k9.C2879i;
import tencent.p374l9.CrashlyticsNativeComponent;
import tencent.p682v7.AnimatorSetCompat;

/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    @Override // tencent.p312j9.ComponentRegistrar
    public List<Component<?>> getComponents() {
        Component.C2632b a = Component.m7760a(C2879i.class);
        a.m7757a(new Dependency(FirebaseApp.class, 1, 0));
        a.m7757a(new Dependency(FirebaseInstallationsApi.class, 1, 0));
        a.m7757a(new Dependency(CrashlyticsNativeComponent.class, 0, 2));
        a.m7757a(new Dependency(AbstractC2142a.class, 0, 2));
        a.m7754d(new ComponentFactory() { // from class: tencent.k9.d
            /* JADX WARN: Removed duplicated region for block: B:56:0x02a6  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x02ae  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0308  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x03fd A[Catch: Exception -> 0x0411, TRY_LEAVE, TryCatch #4 {Exception -> 0x0411, blocks: (B:65:0x0372, B:67:0x03ac, B:68:0x03b1, B:70:0x03d4, B:75:0x03e3, B:77:0x03f1, B:83:0x03fd), top: B:114:0x0372 }] */
            /* JADX WARN: Removed duplicated region for block: B:94:0x0438  */
            @Override // tencent.p312j9.ComponentFactory
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object mo6791a(tencent.p312j9.ComponentContainer r31) {
                /*
                    Method dump skipped, instructions count: 1109
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p343k9.C2877d.mo6791a(tencent.j9.o):java.lang.Object");
            }
        });
        a.m7755c();
        return Arrays.asList(a.m7756b(), AnimatorSetCompat.m2320r("fire-cls", "18.2.9"));
    }
}
