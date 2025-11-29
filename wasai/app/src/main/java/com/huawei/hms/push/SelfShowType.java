package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;

/* renamed from: com.huawei.hms.push.m */
/* loaded from: classes.dex */
public class SelfShowType {

    /* renamed from: a */
    private static final String[] f16178a = {SocialConstants.PARAM_URL, "app", "cosa", "rp"};

    /* renamed from: b */
    private Context f16179b;

    /* renamed from: c */
    private PushSelfShowMessage f16180c;

    public SelfShowType(Context context, PushSelfShowMessage nVar) {
        this.f16179b = context;
        this.f16180c = nVar;
    }

    /* renamed from: a */
    public static boolean m8157a(String str) {
        for (String str2 : f16178a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m8158a() {
        PushSelfShowMessage nVar;
        HMSLog.m7979a("PushSelfShowLog", "enter launchNotify()");
        if (this.f16179b == null || (nVar = this.f16180c) == null) {
            HMSLog.m7979a("PushSelfShowLog", "launchNotify  context or msg is null");
        } else if ("app".equals(nVar.m8131j())) {
            m8156b();
        } else if ("cosa".equals(this.f16180c.m8131j())) {
            m8152e();
        } else if ("rp".equals(this.f16180c.m8131j())) {
            HMSLog.m7976c("PushSelfShowLog", this.f16180c.m8131j() + " not support rich message.");
        } else if (SocialConstants.PARAM_URL.equals(this.f16180c.m8131j())) {
            HMSLog.m7976c("PushSelfShowLog", this.f16180c.m8131j() + " not support URL.");
        } else {
            HMSLog.m7979a("PushSelfShowLog", this.f16180c.m8131j() + " is not exist in hShowType");
        }
    }

    /* renamed from: b */
    private void m8156b() {
        try {
            HMSLog.m7977b("PushSelfShowLog", "enter launchApp, appPackageName =" + this.f16180c.m8126m() + ",and msg.intentUri is " + this.f16180c.m8137g());
            if (C3432t.m8077c(this.f16179b, this.f16180c.m8126m())) {
                m8152e();
            } else {
                m8154c();
            }
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "launchApp error:" + e.toString());
        }
    }

    /* renamed from: b */
    private String m8155b(String str) {
        int i;
        try {
            int indexOf = str.indexOf(63);
            if (indexOf == -1) {
                return str;
            }
            String[] split = str.substring(indexOf + 1).split(ContainerUtils.FIELD_DELIMITER);
            ArrayList arrayList = new ArrayList();
            for (String str2 : split) {
                if (!str2.startsWith("h_w_hiapp_referrer") && !str2.startsWith("h_w_gp_referrer")) {
                    arrayList.add(str2);
                }
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append((String) arrayList.get(i2));
                if (i2 < arrayList.size() - 1) {
                    sb.append(ContainerUtils.FIELD_DELIMITER);
                }
            }
            String substring = arrayList.size() == 0 ? str.substring(0, indexOf) : str.substring(0, i) + sb.toString();
            HMSLog.m7979a("PushSelfShowLog", "after delete referrer, the new IntentUri is:" + substring);
            return substring;
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "delete referrer exception" + e.toString());
            return str;
        }
    }

    /* renamed from: c */
    private void m8154c() {
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.f16180c.m8137g())) {
                sb.append("&referrer=");
                sb.append(Uri.encode(m8155b(this.f16180c.m8137g())));
            }
            String str = "market://details?id=" + this.f16180c.m8126m() + ((Object) sb);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.setPackage("com.huawei.appmarket");
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(str));
            intent2.setPackage("com.android.vending");
            if (C3432t.m8081a(this.f16179b, "com.android.vending", intent2).booleanValue()) {
                intent2.setFlags(402653184);
                HMSLog.m7977b("PushSelfShowLog", "open google play store's app detail, IntentUrl is:" + intent2.toURI());
                this.f16179b.startActivity(intent2);
            } else if (C3432t.m8081a(this.f16179b, "com.huawei.appmarket", intent).booleanValue()) {
                intent.setFlags(402653184);
                HMSLog.m7977b("PushSelfShowLog", "open HiApp's app detail, IntentUrl is:" + intent.toURI());
                this.f16179b.startActivity(intent);
            } else {
                HMSLog.m7977b("PushSelfShowLog", "open app detail by browser.");
                m8153d();
            }
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "open market app detail failed,exception:" + e);
        }
    }

    /* renamed from: d */
    private void m8153d() {
        String str = "";
        String str2 = "";
        try {
            Uri parse = Uri.parse(Uri.decode(this.f16180c.m8137g()));
            try {
                str = parse.getQueryParameter("h_w_hiapp_referrer");
            } catch (Exception unused) {
                HMSLog.m7977b("PushSelfShowLog", "parse h_w_hiapp_referrer faied");
            }
            try {
                str2 = parse.getQueryParameter("h_w_gp_referrer");
            } catch (Exception unused2) {
                HMSLog.m7977b("PushSelfShowLog", "parse h_w_hiapp_referrer faied");
            }
        } catch (Exception e) {
            HMSLog.m7976c("PushSelfShowLog", "parse intentUri error" + e.toString());
        }
        String str3 = null;
        if (!C3419n.m8220b() || !C3419n.m8228a()) {
            HMSLog.m7977b("PushSelfShowLog", "not EMUI system or not in China, open google play web, referrer: " + str2);
            String decode = Uri.decode(str2);
            if (URLUtil.isValidUrl(decode)) {
                str3 = decode;
            } else {
                ResourceLoaderUtil.m8241a(this.f16179b);
                str3 = ResourceLoaderUtil.m8236d("hms_push_google") + this.f16180c.m8126m();
            }
        } else {
            HMSLog.m7977b("PushSelfShowLog", "It is China device, open Huawei market web, referrer: " + str);
            String decode2 = Uri.decode(str);
            if (URLUtil.isValidUrl(decode2)) {
                str3 = decode2;
            } else {
                Context context = this.f16179b;
                if (context != null) {
                    ResourceLoaderUtil.m8241a(context);
                    str3 = ResourceLoaderUtil.m8236d("hms_push_vmall");
                }
            }
        }
        HMSLog.m7977b("PushSelfShowLog", "open the URL by browser: " + str3);
        C3432t.m8076d(this.f16179b, str3);
    }

    /* renamed from: e */
    private void m8152e() {
        HMSLog.m7977b("PushSelfShowLog", "run into launchCosaApp ");
        try {
            HMSLog.m7977b("PushSelfShowLog", "enter launchExistApp cosa, appPackageName =" + this.f16180c.m8126m() + ",and msg.intentUri is " + this.f16180c.m8137g());
            Intent b = C3432t.m8078b(this.f16179b, this.f16180c.m8126m());
            boolean z = false;
            if (this.f16180c.m8137g() != null) {
                try {
                    Intent parseUri = Intent.parseUri(this.f16180c.m8137g(), 0);
                    HMSLog.m7977b("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0)," + parseUri.getAction());
                    z = C3432t.m8081a(this.f16179b, this.f16180c.m8126m(), parseUri).booleanValue();
                    if (z) {
                        b = parseUri;
                    }
                } catch (Exception e) {
                    HMSLog.m7976c("PushSelfShowLog", "intentUri error" + e.toString());
                }
            } else {
                if (this.f16180c.m8125n() != null) {
                    Intent intent = new Intent(this.f16180c.m8125n());
                    if (C3432t.m8081a(this.f16179b, this.f16180c.m8126m(), intent).booleanValue()) {
                        b = intent;
                    }
                }
                b.setPackage(this.f16180c.m8126m());
            }
            if (b == null) {
                HMSLog.m7977b("PushSelfShowLog", "launchCosaApp,intent == null");
            } else if (!C3432t.m8084a(this.f16179b, b)) {
                HMSLog.m7976c("PushSelfShowLog", "no permission to start Activity");
            } else {
                if (z) {
                    b.addFlags(268435456);
                } else {
                    b.setFlags(805437440);
                }
                HMSLog.m7977b("PushSelfShowLog", "start " + b.toURI());
                this.f16179b.startActivity(b);
            }
        } catch (Exception e2) {
            HMSLog.m7975d("PushSelfShowLog", "launch Cosa App exception" + e2.toString());
        }
    }
}
