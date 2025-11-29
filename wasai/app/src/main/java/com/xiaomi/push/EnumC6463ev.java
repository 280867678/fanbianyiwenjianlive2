package com.xiaomi.push;

import android.text.TextUtils;

/* renamed from: com.xiaomi.push.ev */
/* loaded from: classes2.dex */
public enum EnumC6463ev {
    COMMAND_REGISTER("register"),
    COMMAND_UNREGISTER("unregister"),
    COMMAND_SET_ALIAS("set-alias"),
    COMMAND_UNSET_ALIAS("unset-alias"),
    COMMAND_SET_ACCOUNT("set-account"),
    COMMAND_UNSET_ACCOUNT("unset-account"),
    COMMAND_SUBSCRIBE_TOPIC("subscribe-topic"),
    COMMAND_UNSUBSCRIBE_TOPIC("unsubscibe-topic"),
    COMMAND_SET_ACCEPT_TIME("accept-time"),
    COMMAND_CHK_VDEVID("check-vdeviceid");
    

    /* renamed from: a */
    public final String f24478a;

    EnumC6463ev(String str) {
        this.f24478a = str;
    }

    /* renamed from: a */
    public static int m1982a(String str) {
        EnumC6463ev[] values;
        int i = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (EnumC6463ev evVar : values()) {
            if (evVar.f24478a.equals(str)) {
                i = C6450ek.m2041a(evVar);
            }
        }
        return i;
    }
}
