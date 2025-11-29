package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.analytics.a.a;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.o;
import com.google.firebase.d;
import com.google.firebase.o.f;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
@Keep
@KeepForSdk
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements i {
    @Override // com.google.firebase.components.i
    @Keep
    @KeepForSdk
    @SuppressLint({"MissingPermission"})
    public List<e<?>> getComponents() {
        return Arrays.asList(e.a(a.class).a(o.c(d.class)).a(o.c(Context.class)).a(o.c(com.google.firebase.i.d.class)).a(b.f7007a).c().b(), f.a("fire-analytics", "17.2.0"));
    }
}
