package com.p262mh.webappStart.util;

import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import java.io.File;

/* renamed from: com.mh.webappStart.util.m */
/* loaded from: classes4.dex */
public class C8261m {
    /* renamed from: a */
    public static String m43321a(String str) {
        return WebApplication.getInstance().getTempRoot() + File.separator + "dm_" + C8266o.m43306a() + str;
    }

    /* renamed from: b */
    public static String m43320b(String str) {
        return WebApplication.getInstance().getTempRoot() + File.separator + "dm_" + C8266o.m43306a() + new File(str).getName();
    }

    /* renamed from: a */
    public static String m43322a(IWebFragmentController iWebFragmentController, String str) {
        return "tmp:///" + str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), "");
    }
}
