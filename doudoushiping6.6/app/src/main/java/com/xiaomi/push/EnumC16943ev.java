package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.AbstractC16744j;

/* renamed from: com.xiaomi.push.ev */
/* loaded from: classes3.dex */
public enum EnumC16943ev {
    COMMAND_REGISTER(AbstractC16744j.f52627a),
    COMMAND_UNREGISTER(AbstractC16744j.f52628b),
    COMMAND_SET_ALIAS(AbstractC16744j.f52629c),
    COMMAND_UNSET_ALIAS(AbstractC16744j.f52630d),
    COMMAND_SET_ACCOUNT(AbstractC16744j.f52631e),
    COMMAND_UNSET_ACCOUNT(AbstractC16744j.f52632f),
    COMMAND_SUBSCRIBE_TOPIC(AbstractC16744j.f52633g),
    COMMAND_UNSUBSCRIBE_TOPIC(AbstractC16744j.f52634h),
    COMMAND_SET_ACCEPT_TIME(AbstractC16744j.f52635i),
    COMMAND_CHK_VDEVID("check-vdeviceid");
    

    /* renamed from: a */
    public final String f53232a;

    EnumC16943ev(String str) {
        this.f53232a = str;
    }

    /* renamed from: a */
    public static int m20631a(String str) {
        EnumC16943ev[] values;
        int i = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (EnumC16943ev evVar : values()) {
            if (evVar.f53232a.equals(str)) {
                i = C16903dq.m20805a(evVar);
            }
        }
        return i;
    }
}
