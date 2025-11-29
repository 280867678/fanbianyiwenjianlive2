package com.huawei.hms.p321f;

import android.content.Context;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.ClientSettings;
import java.util.Arrays;

/* renamed from: com.huawei.hms.f.l */
/* loaded from: classes.dex */
public class PushClientBuilder extends AbstractClientBuilder<PushClient, Object> {
    /* renamed from: b */
    public PushClient mo8987a(Context context, ClientSettings dVar, BaseHmsClient.AbstractC3254b bVar, BaseHmsClient.AbstractC3253a aVar) {
        dVar.m9135a(Arrays.asList("HuaweiPush.API", "Core.API"));
        return new PushClient(context, dVar, bVar, aVar);
    }
}
