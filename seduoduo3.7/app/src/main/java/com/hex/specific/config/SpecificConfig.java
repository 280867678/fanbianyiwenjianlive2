package com.hex.specific.config;

import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.utils.util.ShareUtil;

/* loaded from: classes2.dex */
public class SpecificConfig {

    /* renamed from: a */
    public static String f28508a = "https://sdd110.xyz";

    /* renamed from: b */
    public static String f28509b = "https://sdd119.xyz";

    /* renamed from: c */
    public static String f28510c = "https://sdddh1223.space";

    /* renamed from: d */
    public static String f28511d = "https://sdddh1223.live";

    /* renamed from: e */
    public static String f28512e = "kernel.dat";

    /* renamed from: f */
    public static String f28513f = ShareUtil.f28526c + "/data/%s/files/sdd.zia";

    /* renamed from: g */
    public static String f28514g = "com.aiyouni.sdd";

    /* renamed from: h */
    public static String f28515h = "61c001d0e0f9bb492ba03044";

    /* renamed from: i */
    public static boolean f28516i = true;

    /* renamed from: j */
    public static String f28517j = "sdd";

    /* renamed from: k */
    public static String f28518k = "aaa";

    /* renamed from: a */
    public static String m14985a() {
        return AbstractMovieApplication.getContext().getExternalFilesDir(null).toString() + "/sdd.zia";
    }

    /* renamed from: b */
    public static String m14984b() {
        return AbstractMovieApplication.getContext().getExternalFilesDir(null).toString() + "/.device_sdd";
    }

    /* renamed from: c */
    public static String m14983c() {
        return ShareUtil.f28525b + "/sdd.zia";
    }

    /* renamed from: d */
    public static String m14982d() {
        return ShareUtil.f28525b + "/.device_sdd";
    }

    /* renamed from: e */
    public static String m14981e() {
        return ShareUtil.f28524a + "/sdd.zia";
    }

    /* renamed from: f */
    public static String m14980f() {
        return ShareUtil.f28524a + "/.device_sdd";
    }
}
