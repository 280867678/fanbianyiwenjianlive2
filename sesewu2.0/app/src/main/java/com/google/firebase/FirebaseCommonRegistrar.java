package com.google.firebase;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import tencent.p188f9.C1932c;
import tencent.p188f9.C1933d;
import tencent.p188f9.C1934e;
import tencent.p188f9.C1935f;
import tencent.p188f9.FirebaseApp;
import tencent.p189fa.C1943b;
import tencent.p189fa.DefaultHeartBeatController;
import tencent.p189fa.HeartBeatConsumer;
import tencent.p189fa.HeartBeatController;
import tencent.p189fa.HeartBeatInfo;
import tencent.p312j9.Component;
import tencent.p312j9.ComponentRegistrar;
import tencent.p312j9.Dependency;
import tencent.p437na.C3427a;
import tencent.p437na.LibraryVersion;
import tencent.p437na.UserAgentPublisher;
import tencent.p455ns.KotlinVersion;
import tencent.p682v7.AnimatorSetCompat;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* renamed from: a */
    public static String m11634a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // tencent.p312j9.ComponentRegistrar
    public List<Component<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        Component.C2632b a = Component.m7760a(UserAgentPublisher.class);
        a.m7757a(new Dependency(LibraryVersion.class, 2, 0));
        a.m7754d(C3427a.f14745a);
        arrayList.add(a.m7756b());
        int i = DefaultHeartBeatController.f9179f;
        String str = null;
        Component.C2632b bVar = new Component.C2632b(DefaultHeartBeatController.class, new Class[]{HeartBeatController.class, HeartBeatInfo.class}, null);
        bVar.m7757a(new Dependency(Context.class, 1, 0));
        bVar.m7757a(new Dependency(FirebaseApp.class, 1, 0));
        bVar.m7757a(new Dependency(HeartBeatConsumer.class, 2, 0));
        bVar.m7757a(new Dependency(UserAgentPublisher.class, 1, 1));
        bVar.m7754d(C1943b.f9173a);
        arrayList.add(bVar.m7756b());
        arrayList.add(AnimatorSetCompat.m2320r("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AnimatorSetCompat.m2320r("fire-core", "20.1.0"));
        arrayList.add(AnimatorSetCompat.m2320r("device-name", m11634a(Build.PRODUCT)));
        arrayList.add(AnimatorSetCompat.m2320r("device-model", m11634a(Build.DEVICE)));
        arrayList.add(AnimatorSetCompat.m2320r("device-brand", m11634a(Build.BRAND)));
        arrayList.add(AnimatorSetCompat.m2375F("android-target-sdk", C1933d.f9145a));
        arrayList.add(AnimatorSetCompat.m2375F("android-min-sdk", C1934e.f9146a));
        arrayList.add(AnimatorSetCompat.m2375F("android-platform", C1935f.f9147a));
        arrayList.add(AnimatorSetCompat.m2375F("android-installer", C1932c.f9144a));
        try {
            str = KotlinVersion.f15022e.toString();
        } catch (NoClassDefFoundError unused) {
        }
        if (str != null) {
            arrayList.add(AnimatorSetCompat.m2320r("kotlin", str));
        }
        return arrayList;
    }
}
