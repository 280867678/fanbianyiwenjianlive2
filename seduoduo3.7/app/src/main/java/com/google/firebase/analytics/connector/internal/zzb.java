package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnectorImpl;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.events.Subscriber;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzb implements ComponentFactory {

    /* renamed from: a */
    public static final ComponentFactory f26742a = new zzb();

    @Override // com.google.firebase.components.ComponentFactory
    /* renamed from: a */
    public final Object mo15468a(ComponentContainer componentContainer) {
        return AnalyticsConnectorImpl.m16658a((FirebaseApp) componentContainer.mo16564a(FirebaseApp.class), (Context) componentContainer.mo16564a(Context.class), (Subscriber) componentContainer.mo16564a(Subscriber.class));
    }
}
