package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    public static /* synthetic */ FirebaseInstallationsApi lambda$getComponents$0(ComponentContainer componentContainer) {
        return new FirebaseInstallations((FirebaseApp) componentContainer.mo16564a(FirebaseApp.class), (UserAgentPublisher) componentContainer.mo16564a(UserAgentPublisher.class), (HeartBeatInfo) componentContainer.mo16564a(HeartBeatInfo.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m16630a(FirebaseInstallationsApi.class).m16610a(Dependency.m16577b(FirebaseApp.class)).m16610a(Dependency.m16577b(HeartBeatInfo.class)).m16610a(Dependency.m16577b(UserAgentPublisher.class)).m16611a(FirebaseInstallationsRegistrar$$Lambda$1.m15573a()).m16614a(), LibraryVersionComponent.m15461a("fire-installations", "16.3.3"));
    }
}
