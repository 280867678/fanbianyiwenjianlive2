package com.kwad.sdk.core.config;

import android.text.TextUtils;
import java.net.URI;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f3167a = {"gifshow.com", "kuaishou.com", "static.yximgs.com"};

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String host = new URI(str).getHost();
            if (b(host)) {
                return true;
            }
            return c(host);
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f3167a) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : d.g()) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }
}
