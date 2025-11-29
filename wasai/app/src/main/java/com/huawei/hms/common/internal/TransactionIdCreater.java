package com.huawei.hms.common.internal;

import com.huawei.hms.p331i.StringUtil;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.huawei.hms.common.internal.o */
/* loaded from: classes.dex */
public class TransactionIdCreater {
    /* renamed from: a */
    public static String m9043a(String str, String str2) {
        return StringUtil.m8233a(str, 9, '0') + StringUtil.m8233a(str2, 6, '0') + new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.ENGLISH).format(new Date()) + String.format(Locale.ENGLISH, "%06d", Integer.valueOf(new SecureRandom().nextInt(1000000)));
    }
}
