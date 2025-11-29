package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* renamed from: com.xiaomi.mipush.sdk.bm */
/* loaded from: classes3.dex */
class C16733bm {

    /* renamed from: a */
    int f52564a = 0;

    /* renamed from: b */
    String f52565b = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C16733bm)) {
            return false;
        }
        C16733bm bmVar = (C16733bm) obj;
        return !TextUtils.isEmpty(bmVar.f52565b) && bmVar.f52565b.equals(this.f52565b);
    }
}
