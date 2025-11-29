package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.AbstractC6409di;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6544hf;

/* renamed from: com.xiaomi.mipush.sdk.be */
/* loaded from: classes2.dex */
public class C6251be implements AbstractC6409di {

    /* renamed from: a */
    private Context f23891a;

    public C6251be(Context context) {
        this.f23891a = context;
    }

    @Override // com.xiaomi.push.AbstractC6409di
    /* renamed from: a */
    public String mo2276a() {
        return C6232ao.m2965a(this.f23891a).m2953f();
    }

    @Override // com.xiaomi.push.AbstractC6409di
    /* renamed from: a */
    public void mo2275a(C6570ie ieVar, EnumC6544hf hfVar, C6557hs hsVar) {
        C6222af.m3023a(this.f23891a).m3013a((C6222af) ieVar, hfVar, hsVar);
    }
}
