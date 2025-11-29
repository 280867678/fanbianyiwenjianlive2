package com.efs.sdk.base.core.p299a;

import android.text.TextUtils;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsConstant;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p310c.C4110a;
import com.efs.sdk.base.core.util.p310c.C4111b;
import com.umeng.analytics.pro.C6448am;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: com.efs.sdk.base.core.a.c */
/* loaded from: classes.dex */
public final class C4032c {

    /* renamed from: a */
    String f15138a;

    /* renamed from: b */
    String f15139b;

    /* renamed from: c */
    String f15140c;

    /* renamed from: d */
    public String f15141d;

    /* renamed from: e */
    public int f15142e;

    /* renamed from: f */
    public String f15143f;

    /* renamed from: g */
    public byte f15144g;

    /* renamed from: h */
    public String f15145h;

    /* renamed from: i */
    String f15146i;

    /* renamed from: j */
    String f15147j;

    /* renamed from: k */
    String f15148k;

    /* renamed from: l */
    String f15149l;

    /* renamed from: m */
    public long f15150m = 0;

    /* renamed from: a */
    public static C4032c m17731a() {
        C4032c c4032c = new C4032c();
        c4032c.f15138a = ControllerCenter.getGlobalEnvStruct().getAppid();
        c4032c.f15139b = ControllerCenter.getGlobalEnvStruct().getSecret();
        c4032c.f15149l = ControllerCenter.getGlobalEnvStruct().getUid();
        c4032c.f15147j = BuildConfig.VERSION_NAME;
        c4032c.f15140c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
        c4032c.f15146i = String.valueOf(C4063c.m17791a().f15215d.f15205a);
        c4032c.f15148k = EfsConstant.UM_SDK_VERSION;
        return c4032c;
    }

    /* renamed from: b */
    public final String mo14413b() {
        C4028a.m17721a();
        String valueOf = String.valueOf(C4028a.m17724b() / 1000);
        String m17919a = C4111b.m17919a(C4110a.m17915a(this.f15149l + valueOf, this.f15139b));
        TreeMap treeMap = new TreeMap();
        treeMap.put("app", this.f15138a);
        treeMap.put("sd", m17919a);
        if (!TextUtils.isEmpty(this.f15141d)) {
            treeMap.put("cp", this.f15141d);
        }
        if (this.f15144g != 0) {
            treeMap.put("de", String.valueOf(this.f15142e));
            treeMap.put("type", this.f15145h);
            String str = this.f15143f;
            if (TextUtils.isEmpty(str)) {
                C4028a.m17721a();
                long m17724b = C4028a.m17724b();
                str = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", Long.valueOf(m17724b), Integer.valueOf(new Random(m17724b).nextInt(10000)));
            }
            treeMap.put("seq", str);
        }
        treeMap.put("cver", this.f15146i);
        treeMap.put(C6448am.f24061x, "android");
        treeMap.put("sver", this.f15146i);
        treeMap.put("tm", valueOf);
        treeMap.put("ver", this.f15140c);
        treeMap.put("um_sdk_ver", this.f15148k);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            sb2.append(str2);
            sb.append(str2);
            sb.append("&");
        }
        String m17918a = C4111b.m17918a(sb2.toString() + this.f15139b);
        sb.append("sign=");
        sb.append(m17918a);
        Log.m17856d("efs.config", sb.toString());
        return C4111b.m17920b(sb.toString());
    }
}
