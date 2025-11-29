package com.efs.sdk.base.core.p298a;

import android.text.TextUtils;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsConstant;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p309c.C4131a;
import com.efs.sdk.base.core.util.p309c.C4132b;
import com.umeng.analytics.pro.C6475am;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: com.efs.sdk.base.core.a.c */
/* loaded from: classes.dex */
public final class C4053c {

    /* renamed from: a */
    String f15149a;

    /* renamed from: b */
    String f15150b;

    /* renamed from: c */
    String f15151c;

    /* renamed from: d */
    public String f15152d;

    /* renamed from: e */
    public int f15153e;

    /* renamed from: f */
    public String f15154f;

    /* renamed from: g */
    public byte f15155g;

    /* renamed from: h */
    public String f15156h;

    /* renamed from: i */
    String f15157i;

    /* renamed from: j */
    String f15158j;

    /* renamed from: k */
    String f15159k;

    /* renamed from: l */
    String f15160l;

    /* renamed from: m */
    public long f15161m = 0;

    /* renamed from: a */
    public static C4053c m12684a() {
        C4053c c4053c = new C4053c();
        c4053c.f15149a = ControllerCenter.getGlobalEnvStruct().getAppid();
        c4053c.f15150b = ControllerCenter.getGlobalEnvStruct().getSecret();
        c4053c.f15160l = ControllerCenter.getGlobalEnvStruct().getUid();
        c4053c.f15158j = BuildConfig.VERSION_NAME;
        c4053c.f15151c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
        c4053c.f15157i = String.valueOf(C4084c.m12636a().f15226d.f15216a);
        c4053c.f15159k = EfsConstant.UM_SDK_VERSION;
        return c4053c;
    }

    /* renamed from: b */
    public final String m12683b() {
        C4049a.m12693a();
        String valueOf = String.valueOf(C4049a.m12689b() / 1000);
        String m12517a = C4132b.m12517a(C4131a.m12521a(this.f15160l + valueOf, this.f15150b));
        TreeMap treeMap = new TreeMap();
        treeMap.put("app", this.f15149a);
        treeMap.put("sd", m12517a);
        if (!TextUtils.isEmpty(this.f15152d)) {
            treeMap.put("cp", this.f15152d);
        }
        if (this.f15155g != 0) {
            treeMap.put("de", String.valueOf(this.f15153e));
            treeMap.put("type", this.f15156h);
            String str = this.f15154f;
            if (TextUtils.isEmpty(str)) {
                C4049a.m12693a();
                long m12689b = C4049a.m12689b();
                str = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", Long.valueOf(m12689b), Integer.valueOf(new Random(m12689b).nextInt(10000)));
            }
            treeMap.put("seq", str);
        }
        treeMap.put("cver", this.f15157i);
        treeMap.put(C6475am.f26222x, "android");
        treeMap.put("sver", this.f15157i);
        treeMap.put("tm", valueOf);
        treeMap.put("ver", this.f15151c);
        treeMap.put("um_sdk_ver", this.f15159k);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            sb2.append(str2);
            sb.append(str2);
            sb.append("&");
        }
        String m12518a = C4132b.m12518a(sb2.toString() + this.f15150b);
        sb.append("sign=");
        sb.append(m12518a);
        Log.m12579d("efs.config", sb.toString());
        return C4132b.m12516b(sb.toString());
    }
}
