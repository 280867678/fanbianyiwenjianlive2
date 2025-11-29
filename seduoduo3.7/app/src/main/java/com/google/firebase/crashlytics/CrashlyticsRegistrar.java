package com.google.firebase.crashlytics;

import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    /* renamed from: a */
    public final FirebaseCrashlytics m16555a(ComponentContainer componentContainer) {
        return FirebaseCrashlytics.m16551a((FirebaseApp) componentContainer.mo16564a(FirebaseApp.class), (FirebaseInstallationsApi) componentContainer.mo16564a(FirebaseInstallationsApi.class), (CrashlyticsNativeComponent) componentContainer.mo16564a(CrashlyticsNativeComponent.class), (AnalyticsConnector) componentContainer.mo16564a(AnalyticsConnector.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m16630a(FirebaseCrashlytics.class).m16610a(Dependency.m16577b(FirebaseApp.class)).m16610a(Dependency.m16577b(FirebaseInstallationsApi.class)).m16610a(Dependency.m16579a(AnalyticsConnector.class)).m16610a(Dependency.m16579a(CrashlyticsNativeComponent.class)).m16611a(CrashlyticsRegistrar$$Lambda$1.m16553a(this)).m16608b().m16614a(), LibraryVersionComponent.m15461a("fire-cls", "17.2.1"));
    }
}
