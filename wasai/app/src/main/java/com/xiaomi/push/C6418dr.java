package com.xiaomi.push;

import android.content.Context;
import com.tencent.connect.common.Constants;

/* renamed from: com.xiaomi.push.dr */
/* loaded from: classes2.dex */
public class C6418dr extends AbstractC6417dq {
    public C6418dr(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.AbstractC6417dq, com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public EnumC6546hh mo26299a() {
        return EnumC6546hh.Storage;
    }

    @Override // com.xiaomi.push.AbstractC6417dq, com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a  reason: collision with other method in class */
    public String mo26299a() {
        return Constants.VIA_REPORT_TYPE_SHARE_TO_TROOPBAR;
    }

    @Override // com.xiaomi.push.AbstractC6417dq
    /* renamed from: b */
    public String mo2252b() {
        return "ram:" + C6565i.m1368a() + ",rom:" + C6565i.m1355b() + "|ramOriginal:" + C6565i.m1349c() + ",romOriginal:" + C6565i.m1345d();
    }
}
