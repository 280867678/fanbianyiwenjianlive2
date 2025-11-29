package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p157ea.Subscriber;
import tencent.p188f9.DataCollectionDefaultChange;
import tencent.p188f9.FirebaseApp;
import tencent.p219g9.AbstractC2142a;
import tencent.p219g9.C2145b;
import tencent.p219g9.C2147c;
import tencent.p219g9.ExecutorC2148d;
import tencent.p250h9.C2237a;
import tencent.p312j9.Component;
import tencent.p312j9.ComponentContainer;
import tencent.p312j9.ComponentRegistrar;
import tencent.p312j9.Dependency;
import tencent.p465o7.C3879o2;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
@Keep
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static AbstractC2142a lambda$getComponents$0(ComponentContainer oVar) {
        FirebaseApp hVar = (FirebaseApp) oVar.mo7753a(FirebaseApp.class);
        Context context = (Context) oVar.mo7753a(Context.class);
        Subscriber dVar = (Subscriber) oVar.mo7753a(Subscriber.class);
        Objects.requireNonNull(hVar, "null reference");
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(dVar, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (C2145b.f9868c == null) {
            synchronized (C2145b.class) {
                if (C2145b.f9868c == null) {
                    Bundle bundle = new Bundle(1);
                    if (hVar.m8602g()) {
                        dVar.mo7742a(DataCollectionDefaultChange.class, ExecutorC2148d.f9872a, C2147c.f9871a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", hVar.m8603f());
                    }
                    C2145b.f9868c = new C2145b(C3879o2.m5818d(context, null, null, null, bundle).f15973d);
                }
            }
        }
        return C2145b.f9868c;
    }

    @Override // tencent.p312j9.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<Component<?>> getComponents() {
        Component.C2632b a = Component.m7760a(AbstractC2142a.class);
        a.m7757a(new Dependency(FirebaseApp.class, 1, 0));
        a.m7757a(new Dependency(Context.class, 1, 0));
        a.m7757a(new Dependency(Subscriber.class, 1, 0));
        a.m7754d(C2237a.f10154a);
        a.m7755c();
        return Arrays.asList(a.m7756b(), AnimatorSetCompat.m2320r("fire-analytics", "20.1.2"));
    }
}
