package com.google.firebase.installations;

import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import tencent.p188f9.FirebaseApp;
import tencent.p189fa.HeartBeatConsumer;
import tencent.p189fa.HeartBeatConsumerComponent;
import tencent.p189fa.HeartBeatController;
import tencent.p251ha.C2245c;
import tencent.p251ha.FirebaseInstallationsApi;
import tencent.p312j9.C2618a;
import tencent.p312j9.Component;
import tencent.p312j9.ComponentRegistrar;
import tencent.p312j9.Dependency;
import tencent.p682v7.AnimatorSetCompat;

@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    @Override // tencent.p312j9.ComponentRegistrar
    public List<Component<?>> getComponents() {
        Component.C2632b a = Component.m7760a(FirebaseInstallationsApi.class);
        a.m7757a(new Dependency(FirebaseApp.class, 1, 0));
        a.m7757a(new Dependency(HeartBeatController.class, 0, 1));
        a.m7754d(C2245c.f10173a);
        HeartBeatConsumerComponent iVar = new HeartBeatConsumerComponent();
        Component.C2632b a2 = Component.m7760a(HeartBeatConsumer.class);
        a2.f11714d = 1;
        a2.m7754d(new C2618a(iVar));
        return Arrays.asList(a.m7756b(), a2.m7756b(), AnimatorSetCompat.m2320r("fire-installations", "17.0.1"));
    }
}
