package com.huawei.hms.aaid.p307a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.p321f.SecretUtil;
import com.huawei.p290a.p291a.p292a.p293a.p294a.C3154a;

/* renamed from: com.huawei.hms.aaid.a.a */
/* loaded from: classes.dex */
public class PushEncrypter {
    /* renamed from: a */
    public static String m9325a(Context context, String str) {
        return TextUtils.isEmpty(str) ? "" : C3154a.m9568a(str, SecretUtil.m9003a(context));
    }

    /* renamed from: b */
    public static String m9324b(Context context, String str) {
        return TextUtils.isEmpty(str) ? "" : C3154a.m9563b(str, SecretUtil.m9003a(context));
    }
}
