package com.huawei.hms.support.api.p337a;

import com.huawei.hms.p318e.p319a.IMessageEntity;

/* renamed from: com.huawei.hms.support.api.a.f */
/* loaded from: classes.dex */
public abstract class Result implements IMessageEntity {

    /* renamed from: a */
    private Status f16236a = Status.f16238b;

    /* renamed from: b */
    public Status mo8041b() {
        return this.f16236a;
    }

    /* renamed from: a */
    public void m8045a(Status hVar) {
        if (hVar != null) {
            this.f16236a = hVar;
        }
    }
}
