package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C4397c;
import com.google.firebase.analytics.connector.AbstractC4379a;
import com.google.firebase.components.AbstractC4417i;
import com.google.firebase.components.C4405b;
import com.google.firebase.components.C4426o;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p237g.C4444f;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public class AnalyticsConnectorRegistrar implements AbstractC4417i {
    @Override // com.google.firebase.components.AbstractC4417i
    @Keep
    @KeepForSdk
    @SuppressLint({"MissingPermission"})
    public List<C4405b<?>> getComponents() {
        return Arrays.asList(C4405b.m16776a(AbstractC4379a.class).m16756a(C4426o.m16718b(C4397c.class)).m16756a(C4426o.m16718b(Context.class)).m16756a(C4426o.m16718b(AbstractC4373d.class)).m16757a(C4389b.f24990a).m16754b().m16752c(), C4444f.m16679a("fire-analytics", "17.2.0"));
    }
}
