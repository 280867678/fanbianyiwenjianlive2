package com.umeng.commonsdk.statistics.p409c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.statistics.p407a.C16114c;

/* renamed from: com.umeng.commonsdk.statistics.c.d */
/* loaded from: classes3.dex */
public class C16170d {

    /* renamed from: a */
    private static Context f50307a;

    /* renamed from: b */
    private String f50308b;

    /* renamed from: c */
    private String f50309c;

    private C16170d() {
        this.f50308b = null;
        this.f50309c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.c.d$a */
    /* loaded from: classes3.dex */
    public static class C16172a {

        /* renamed from: a */
        private static final C16170d f50310a = new C16170d();

        private C16172a() {
        }
    }

    /* renamed from: a */
    public static C16170d m23782a(Context context) {
        if (f50307a == null && context != null) {
            f50307a = context.getApplicationContext();
        }
        return C16172a.f50310a;
    }

    /* renamed from: a */
    public boolean m23781a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("a");
        }
        return false;
    }

    /* renamed from: b */
    public void m23779b(String str) {
        String substring = str.substring(0, str.indexOf(95));
        m23777d(substring);
        m23778c(substring);
    }

    /* renamed from: c */
    private void m23778c(String str) {
        try {
            String replaceAll = str.replaceAll("&=", ConstantUtils.PLACEHOLDER_STR_ONE).replaceAll("&&", ConstantUtils.PLACEHOLDER_STR_ONE).replaceAll("==", "/");
            this.f50308b = replaceAll + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + ConstantUtils.PLACEHOLDER_STR_ONE + C16114c.m23976b(C15963a.m24746b(f50307a));
        } catch (Throwable th) {
            C16030ag.m24421a(f50307a, th);
        }
    }

    /* renamed from: d */
    private void m23777d(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (!TextUtils.isEmpty(str2)) {
                String[] split = str2.split("&=");
                StringBuilder sb = new StringBuilder();
                sb.append(C16041ao.f49869av);
                for (String str3 : split) {
                    if (!TextUtils.isEmpty(str3)) {
                        String substring = str3.substring(0, 2);
                        if (substring.endsWith("=")) {
                            substring = substring.replace("=", "");
                        }
                        sb.append(substring);
                    }
                }
                this.f50309c = sb.toString();
            }
        } catch (Throwable th) {
            C16030ag.m24421a(f50307a, th);
        }
    }

    /* renamed from: a */
    public String m23783a() {
        return this.f50309c;
    }

    /* renamed from: b */
    public String m23780b() {
        return this.f50308b;
    }
}
