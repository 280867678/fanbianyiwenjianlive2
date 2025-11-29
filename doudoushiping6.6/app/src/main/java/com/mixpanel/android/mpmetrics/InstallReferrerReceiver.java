package com.mixpanel.android.mpmetrics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.mixpanel.android.util.C8435f;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
/* loaded from: classes4.dex */
public class InstallReferrerReceiver extends BroadcastReceiver {

    /* renamed from: f */
    private static final String f26761f = "MixpanelAPI.InstRfrRcvr";

    /* renamed from: a */
    private final Pattern f26762a = Pattern.compile("(^|&)utm_source=([^&#=]*)([#&]|$)");

    /* renamed from: b */
    private final Pattern f26763b = Pattern.compile("(^|&)utm_medium=([^&#=]*)([#&]|$)");

    /* renamed from: c */
    private final Pattern f26764c = Pattern.compile("(^|&)utm_campaign=([^&#=]*)([#&]|$)");

    /* renamed from: d */
    private final Pattern f26765d = Pattern.compile("(^|&)utm_content=([^&#=]*)([#&]|$)");

    /* renamed from: e */
    private final Pattern f26766e = Pattern.compile("(^|&)utm_term=([^&#=]*)([#&]|$)");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String string;
        Bundle extras = intent.getExtras();
        if (extras != null && (string = extras.getString(AopConstants.REFERRER)) != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(AopConstants.REFERRER, string);
            String a = m43028a(this.f26762a.matcher(string));
            if (a != null) {
                hashMap.put("utm_source", a);
            }
            String a2 = m43028a(this.f26763b.matcher(string));
            if (a2 != null) {
                hashMap.put("utm_medium", a2);
            }
            String a3 = m43028a(this.f26764c.matcher(string));
            if (a3 != null) {
                hashMap.put("utm_campaign", a3);
            }
            String a4 = m43028a(this.f26765d.matcher(string));
            if (a4 != null) {
                hashMap.put("utm_content", a4);
            }
            String a5 = m43028a(this.f26766e.matcher(string));
            if (a5 != null) {
                hashMap.put("utm_term", a5);
            }
            C8395p.m42555a(context, "com.mixpanel.android.mpmetrics.ReferralInfo", hashMap);
        }
    }

    /* renamed from: a */
    private String m43028a(Matcher matcher) {
        String group;
        if (!matcher.find() || (group = matcher.group(2)) == null) {
            return null;
        }
        try {
            return URLDecoder.decode(group, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C8435f.m42385e(f26761f, "Could not decode a parameter into UTF-8");
            return null;
        }
    }
}
