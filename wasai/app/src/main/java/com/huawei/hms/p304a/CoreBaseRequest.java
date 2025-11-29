package com.huawei.hms.p304a;

import android.os.Parcelable;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;

/* renamed from: com.huawei.hms.a.d */
/* loaded from: classes.dex */
class CoreBaseRequest implements IMessageEntity {
    @Packed

    /* renamed from: a */
    private String f15338a;
    @Packed

    /* renamed from: b */
    private String f15339b;
    @Packed

    /* renamed from: c */
    private Parcelable f15340c;

    /* renamed from: a */
    public void m9335a(String str) {
        this.f15339b = str;
    }

    /* renamed from: a */
    public void m9336a(Parcelable parcelable) {
        this.f15340c = parcelable;
    }

    /* renamed from: b */
    public void m9334b(String str) {
        this.f15338a = str;
    }
}
