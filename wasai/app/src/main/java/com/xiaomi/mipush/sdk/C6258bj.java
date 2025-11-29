package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* renamed from: com.xiaomi.mipush.sdk.bj */
/* loaded from: classes2.dex */
class C6258bj {

    /* renamed from: a */
    int f23897a = 0;

    /* renamed from: b */
    String f23898b = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6258bj)) {
            return false;
        }
        C6258bj bjVar = (C6258bj) obj;
        return !TextUtils.isEmpty(bjVar.f23898b) && bjVar.f23898b.equals(this.f23898b);
    }
}
