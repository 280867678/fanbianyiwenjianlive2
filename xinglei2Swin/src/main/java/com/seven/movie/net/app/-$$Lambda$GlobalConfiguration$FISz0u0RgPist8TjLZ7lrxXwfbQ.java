package com.seven.movie.net.app;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.jess.arms.di.module.AppModule.GsonConfiguration;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ implements GsonConfiguration {
    public static final /* synthetic */ -$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ INSTANCE = new -$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ();

    private /* synthetic */ -$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ() {
    }

    public final void configGson(Context context, GsonBuilder gsonBuilder) {
        gsonBuilder.enableComplexMapKeySerialization();
    }
}
