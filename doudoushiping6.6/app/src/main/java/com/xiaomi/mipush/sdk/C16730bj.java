package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.AbstractC16862co;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;

/* renamed from: com.xiaomi.mipush.sdk.bj */
/* loaded from: classes3.dex */
public class C16730bj implements AbstractC16862co {

    /* renamed from: a */
    private Context f52562a;

    public C16730bj(Context context) {
        this.f52562a = context;
    }

    @Override // com.xiaomi.push.AbstractC16862co
    /* renamed from: a */
    public String mo21107a() {
        return C16712au.m21784a(this.f52562a).m21769f();
    }

    @Override // com.xiaomi.push.AbstractC16862co
    /* renamed from: a */
    public void mo21106a(C17048ie ieVar, EnumC17022hf hfVar, C17035hs hsVar) {
        C16702al.m21843a(this.f52562a).m21833a((C16702al) ieVar, hfVar, hsVar);
    }
}
