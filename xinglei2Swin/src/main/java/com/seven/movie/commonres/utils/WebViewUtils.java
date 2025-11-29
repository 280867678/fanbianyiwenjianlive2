package com.seven.movie.commonres.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.net.URLDecoder;
import java.util.Date;

public class WebViewUtils {
    public static void startWebViewActivity(Context context, String str, String str2) {
        if (!str.contains("http")) {
            if (!str.contains("https")) {
                Toast.makeText(context, str2, null).show();
                return;
            }
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(HLWurlUtils.getUrl(str))));
    }

    public static void startNoInvitationCodeWebViewActivity(Context context, String str, String str2) {
        if (!str.contains("http")) {
            if (!str.contains("https")) {
                Toast.makeText(context, str2, null).show();
                return;
            }
        }
        str2 = SessionManager.getDefault().getSessionBrand();
        String str3 = "&time=";
        String str4 = "&b=";
        StringBuilder stringBuilder;
        if (str.contains("?")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("&a=");
            stringBuilder.append(ClientIdentity.getDefault().getChannel());
            stringBuilder.append(str4);
            stringBuilder.append(str2.getId());
            stringBuilder.append(str3);
            stringBuilder.append(new Date().getTime());
            str = stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("?a=");
            stringBuilder.append(ClientIdentity.getDefault().getChannel());
            stringBuilder.append(str4);
            stringBuilder.append(str2.getId());
            stringBuilder.append(str3);
            stringBuilder.append(new Date().getTime());
            str = stringBuilder.toString();
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public static void startNoParamsWebViewActivity(Context context, String str, String str2) {
        str = urlDecode(str);
        if (!str.contains("http")) {
            if (!str.contains("https")) {
                if (TextUtils.isEmpty(str2) == null) {
                    Toast.makeText(context, str2, null).show();
                    return;
                }
                return;
            }
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public static String urlDecode(String str) {
        return urlDecode(str, "UTF-8");
    }

    public static String urlDecode(String str, String str2) {
        if (str != null) {
            if (str.length() != 0) {
                try {
                    return URLDecoder.decode(str, str2);
                } catch (String str3) {
                    throw new AssertionError(str3);
                }
            }
        }
        return "";
    }
}
