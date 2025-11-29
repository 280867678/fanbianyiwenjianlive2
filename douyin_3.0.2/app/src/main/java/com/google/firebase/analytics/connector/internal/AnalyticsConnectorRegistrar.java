package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C4034c;
import com.google.firebase.analytics.connector.AbstractC4016a;
import com.google.firebase.components.AbstractC4054i;
import com.google.firebase.components.C4042b;
import com.google.firebase.components.C4063o;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p217g.C4081f;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
@Keep
@KeepForSdk
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements AbstractC4054i {
    @Override // com.google.firebase.components.AbstractC4054i
    @Keep
    @KeepForSdk
    @SuppressLint({"MissingPermission"})
    public List<C4042b<?>> getComponents() {
        return Arrays.asList(C4042b.m14191a(AbstractC4016a.class).m14171a(C4063o.m14133b(C4034c.class)).m14171a(C4063o.m14133b(Context.class)).m14171a(C4063o.m14133b(AbstractC4010d.class)).m14172a(C4026b.f22964a).m14169b().m14167c(), C4081f.m14094a("fire-analytics", "17.2.0"));
    }
}
