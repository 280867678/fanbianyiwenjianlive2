package com.seven.movie.net.app;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.jess.arms.p047di.module.AppModule;

/* compiled from: lambda */
/* renamed from: com.seven.movie.net.app.-$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ  reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class $$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ implements AppModule.GsonConfiguration {
    public static final /* synthetic */ $$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ INSTANCE = new $$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ();

    private /* synthetic */ $$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ() {
    }

    @Override // com.jess.arms.p047di.module.AppModule.GsonConfiguration
    public final void configGson(Context context, GsonBuilder gsonBuilder) {
        gsonBuilder.enableComplexMapKeySerialization();
    }
}
