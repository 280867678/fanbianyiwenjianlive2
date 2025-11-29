package com.hex.wanshiwu.util;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.hex.entity.AgentLastver;
import com.hex.entity.Report;
import com.hex.entity.UserLogin;
import com.hex.wanshiwu.base.ContainerActivityWithNavbar;
import com.hex.wanshiwu.module.webview.dto.WebArgs;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.swift.sandhook.xposedcompat.methodgen.HookerDexMaker;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes2.dex */
public class RouterUtil {

    /* renamed from: a */
    public static String f28737a = null;

    /* renamed from: b */
    public static String f28738b = "test";

    /* renamed from: c */
    public static Report f28739c;

    /* renamed from: d */
    public static AgentLastver f28740d;

    /* renamed from: e */
    public static UserLogin f28741e;

    /* loaded from: classes2.dex */
    public static class RouterConst {
    }

    /* renamed from: a */
    public static boolean m14685a(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() >= System.currentTimeMillis();
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static long m14683b(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: c */
    public static boolean m14682c() {
        return true;
    }

    /* renamed from: d */
    public static boolean m14681d() {
        return false;
    }

    /* renamed from: b */
    public static boolean m14684b() {
        return m14690a() - System.currentTimeMillis() <= ((long) ((SPRepo.m9034S().m9063C() * 60) * 1000));
    }

    /* renamed from: a */
    public static long m14690a() {
        UserLogin userLogin = f28741e;
        if (userLogin != null) {
            return m14683b(userLogin.expired);
        }
        Report report = f28739c;
        if (report != null) {
            return m14683b(report.expired);
        }
        return m14683b(SPRepo.m9034S().m9005i());
    }

    /* renamed from: a */
    public static void m14687a(Context context, String str) {
        m14686a(context, str, "");
    }

    /* renamed from: a */
    public static void m14686a(Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(HookerDexMaker.PARAMS_FIELD_NAME_ARGS, new WebArgs(true, str, true, str2));
        ContainerActivityWithNavbar.startDetailFragment(context, bundle);
    }

    /* renamed from: a */
    public static void m14689a(Context context, Uri uri) {
        if (uri != null) {
            if (uri.toString().contains(".com") && !uri.toString().contains("http")) {
                m14687a(context, "http://" + uri.toString());
            } else if (uri.getScheme().equals("http") || uri.getScheme().equals("https") || uri.getScheme().equals(".com")) {
                m14687a(context, uri.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m14688a(Context context, Uri uri, String str) {
        if (uri != null) {
            m14686a(context, uri.toString(), str);
        }
    }
}
