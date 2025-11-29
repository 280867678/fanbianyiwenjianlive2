package com.hex.wanshiwu.v2.nidongde.engine.xingfubao;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler */
/* loaded from: classes2.dex */
public class XFBHandler {

    /* renamed from: a */
    public static Platform f29686a;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C42701 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29687a = new int[Platform.values().length];

        static {
            try {
                f29687a[Platform.XingFuBao_QingQingCao_HUA_JIAO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29687a[Platform.XingFuBao_JiaLi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29687a[Platform.XingFuBao_FanHao_NAN_GUA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29687a[Platform.XingFuBao_XiangXue_QIE_ZI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29687a[Platform.XingFuBao_LaJiao_QiuKui.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29687a[Platform.XingFuBao_ShaYu_SiGua.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29687a[Platform.XingFuBao_SaoFu_LaoYa.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static String m13745a(String str, int i) {
        if (f29686a == null) {
            FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
            a.m16549a("XFB fetchHomeRequestUrl获取类型出错 category 为" + str + "使用默认值SiGua");
            return m13744a("sigua", str, i, 0);
        }
        switch (C42701.f29687a[f29686a.ordinal()]) {
            case 1:
                return m13744a("huajiao", str, i, 0);
            case 2:
                return m13744a("jiali", str, i, 1);
            case 3:
                return m13744a("nangua", str, i, 1);
            case 4:
                return m13744a("qiezi", str, i, 0);
            case 5:
                return m13744a("qiukui", str, i, 1);
            case 6:
                return m13744a("sigua", str, i, 0);
            case 7:
                return m13744a("laoya", str, i, 0);
            default:
                return "";
        }
    }

    /* renamed from: b */
    public static String m13743b(String str, int i) {
        String encode = URLEncoder.encode(str);
        if (f29686a == null) {
            FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
            a.m16549a("性福宝fetchSearchRequestUrl获取类型出错 category 为 page 为 " + i + "使用默认值丝瓜");
            return m13742b("sigua", encode, i, 1);
        }
        switch (C42701.f29687a[f29686a.ordinal()]) {
            case 1:
                return m13742b("huajiao", encode, i, 1);
            case 2:
                return m13742b("jiali", encode, i, 1);
            case 3:
                return m13742b("nangua", encode, i, 1);
            case 4:
                return m13742b("qiezi", encode, i, 1);
            case 5:
                return m13742b("qiukui", encode, i, 1);
            case 6:
                return m13742b("sigua", encode, i, 1);
            case 7:
                return m13742b("laoya", encode, i, 1);
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static String m13744a(String str, String str2, int i, int i2) {
        return AppConst.XFBConfig.f28937a + "/" + str + ".php?t=" + str2 + "&p=" + i + "&sj=" + i2;
    }

    /* renamed from: a */
    public static Map<String, String> m13746a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/x-www-form-urlencoded");
        hashMap.put("User-Agent", "Mozilla/5.0 (compatible; MSIE 9.0; Windows NT 6.1; Trident/5.0; BOIE9;ZHCN)");
        hashMap.put("Referer", str);
        return hashMap;
    }

    /* renamed from: b */
    public static String m13742b(String str, String str2, int i, int i2) {
        return AppConst.XFBConfig.f28937a + "/" + str + ".php?w=" + str2 + "&p=" + i + "&sj=" + i2;
    }
}
