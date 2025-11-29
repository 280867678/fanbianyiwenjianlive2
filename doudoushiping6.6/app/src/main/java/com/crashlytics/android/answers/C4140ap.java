package com.crashlytics.android.answers;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.IdManager;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.answers.ap */
/* loaded from: classes2.dex */
public class C4140ap {

    /* renamed from: a */
    private final Context f12099a;

    /* renamed from: b */
    private final IdManager f12100b;

    /* renamed from: c */
    private final String f12101c;

    /* renamed from: d */
    private final String f12102d;

    public C4140ap(Context context, IdManager idManager, String str, String str2) {
        this.f12099a = context;
        this.f12100b = idManager;
        this.f12101c = str;
        this.f12102d = str2;
    }

    /* renamed from: a */
    public C4138an m56829a() {
        Map<IdManager.DeviceIdentifierType, String> h = this.f12100b.m17852h();
        return new C4138an(this.f12100b.m17857c(), UUID.randomUUID().toString(), this.f12100b.m17860b(), this.f12100b.m17850j(), h.get(IdManager.DeviceIdentifierType.FONT_TOKEN), CommonUtils.m17869n(this.f12099a), this.f12100b.m17856d(), this.f12100b.m17853g(), this.f12101c, this.f12102d);
    }
}
