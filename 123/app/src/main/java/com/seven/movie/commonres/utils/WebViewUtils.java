package com.seven.movie.commonres.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Date;

/* loaded from: classes10.dex */
public class WebViewUtils {
    public static void startWebViewActivity(Context context, String str, String str2) {
        if (str.contains("http") || str.contains("https")) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(HLWurlUtils.getUrl(str))));
        } else {
            Toast.makeText(context, str2, 0).show();
        }
    }

    public static void startNoInvitationCodeWebViewActivity(Context context, String str, String str2) {
        String str3;
        if (str.contains("http") || str.contains("https")) {
            SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
            if (str.contains("?")) {
                str3 = str + "&a=" + ClientIdentity.getDefault().getChannel() + "&b=" + sessionBrand.getId() + "&time=" + new Date().getTime();
            } else {
                str3 = str + "?a=" + ClientIdentity.getDefault().getChannel() + "&b=" + sessionBrand.getId() + "&time=" + new Date().getTime();
            }
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str3)));
            return;
        }
        Toast.makeText(context, str2, 0).show();
    }

    public static void startNoParamsWebViewActivity(Context context, String str, String str2) {
        String urlDecode = urlDecode(str);
        if (urlDecode.contains("http") || urlDecode.contains("https")) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(urlDecode)));
        } else if (!TextUtils.isEmpty(str2)) {
            Toast.makeText(context, str2, 0).show();
        }
    }

    public static String urlDecode(String str) {
        return urlDecode(str, "UTF-8");
    }

    public static String urlDecode(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
