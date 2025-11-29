package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.xiaomi.push.cx */
/* loaded from: classes2.dex */
public class C16871cx extends AbstractC16870cw {
    public C16871cx(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "23";
    }

    @Override // com.xiaomi.push.AbstractC16870cw
    /* renamed from: b */
    public String mo21082b() {
        return "ram:" + C17000go.m20371b() + C16737c.f52602r + "rom:" + C17000go.m20363d() + "|ramOriginal:" + C17000go.m20360e() + C16737c.f52602r + "romOriginal:" + C17000go.m20358f();
    }

    @Override // com.xiaomi.push.AbstractC16870cw
    /* renamed from: c */
    public EnumC17024hh mo21081c() {
        return EnumC17024hh.Storage;
    }
}
