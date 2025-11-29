package com.efs.sdk.base.core.p303a;

import android.text.TextUtils;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsConstant;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p314c.C4204a;
import com.efs.sdk.base.core.util.p314c.C4205b;
import com.umeng.analytics.pro.C6817am;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: com.efs.sdk.base.core.a.c */
/* loaded from: classes.dex */
public final class C4126c {

    /* renamed from: a */
    String f15322a;

    /* renamed from: b */
    String f15323b;

    /* renamed from: c */
    String f15324c;

    /* renamed from: d */
    public String f15325d;

    /* renamed from: e */
    public int f15326e;

    /* renamed from: f */
    public String f15327f;

    /* renamed from: g */
    public byte f15328g;

    /* renamed from: h */
    public String f15329h;

    /* renamed from: i */
    String f15330i;

    /* renamed from: j */
    String f15331j;

    /* renamed from: k */
    String f15332k;

    /* renamed from: l */
    String f15333l;

    /* renamed from: m */
    public long f15334m = 0;

    /* renamed from: a */
    public static C4126c m13595a() {
        C4126c c4126c = new C4126c();
        c4126c.f15322a = ControllerCenter.getGlobalEnvStruct().getAppid();
        c4126c.f15323b = ControllerCenter.getGlobalEnvStruct().getSecret();
        c4126c.f15333l = ControllerCenter.getGlobalEnvStruct().getUid();
        c4126c.f15331j = BuildConfig.VERSION_NAME;
        c4126c.f15324c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
        c4126c.f15330i = String.valueOf(C4157c.m13547a().f15399d.f15389a);
        c4126c.f15332k = EfsConstant.UM_SDK_VERSION;
        return c4126c;
    }

    /* renamed from: b */
    public final String m13594b() {
        C4122a.m13604a();
        String valueOf = String.valueOf(C4122a.m13600b() / 1000);
        String m13428a = C4205b.m13428a(C4204a.m13432a(this.f15333l + valueOf, this.f15323b));
        TreeMap treeMap = new TreeMap();
        treeMap.put("app", this.f15322a);
        treeMap.put("sd", m13428a);
        if (!TextUtils.isEmpty(this.f15325d)) {
            treeMap.put("cp", this.f15325d);
        }
        if (this.f15328g != 0) {
            treeMap.put("de", String.valueOf(this.f15326e));
            treeMap.put("type", this.f15329h);
            String str = this.f15327f;
            if (TextUtils.isEmpty(str)) {
                C4122a.m13604a();
                long m13600b = C4122a.m13600b();
                str = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", Long.valueOf(m13600b), Integer.valueOf(new Random(m13600b).nextInt(10000)));
            }
            treeMap.put("seq", str);
        }
        treeMap.put("cver", this.f15330i);
        treeMap.put(C6817am.f26980x, "android");
        treeMap.put("sver", this.f15330i);
        treeMap.put("tm", valueOf);
        treeMap.put("ver", this.f15324c);
        treeMap.put("um_sdk_ver", this.f15332k);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            sb2.append(str2);
            sb.append(str2);
            sb.append("&");
        }
        String m13429a = C4205b.m13429a(sb2.toString() + this.f15323b);
        sb.append("sign=");
        sb.append(m13429a);
        Log.m13490d("efs.config", sb.toString());
        return C4205b.m13427b(sb.toString());
    }
}
