package com.huawei.hms.p304a;

import android.app.PendingIntent;
import android.content.Intent;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;

/* renamed from: com.huawei.hms.a.e */
/* loaded from: classes.dex */
public class CoreBaseResponse implements IMessageEntity {
    @Packed

    /* renamed from: a */
    public PendingIntent f15341a;
    @Packed

    /* renamed from: b */
    public Intent f15342b;
    @Packed

    /* renamed from: c */
    private String f15343c;
    @Packed

    /* renamed from: d */
    private String f15344d;

    /* renamed from: a */
    public Intent m9333a() {
        return this.f15342b;
    }

    /* renamed from: b */
    public PendingIntent m9332b() {
        return this.f15341a;
    }

    /* renamed from: c */
    public String m9331c() {
        return this.f15343c;
    }

    /* renamed from: d */
    public String m9330d() {
        return this.f15344d;
    }
}
