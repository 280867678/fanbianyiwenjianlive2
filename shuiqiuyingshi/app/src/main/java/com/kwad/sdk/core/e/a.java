package com.kwad.sdk.core.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.sdk.core.e.kwai.b;
import com.kwad.sdk.core.e.kwai.c;
import com.kwad.sdk.core.e.kwai.d;
import com.kwad.sdk.core.e.kwai.e;
import com.kwad.sdk.core.e.kwai.h;
import com.kwad.sdk.core.e.kwai.i;
import com.kwad.sdk.core.e.kwai.j;
import com.kwad.sdk.oaid.OADIDSDKHelper;
import com.kwad.sdk.oaid.OADIDSDKHelper25;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.f;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.g;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private static String f3266a = "";

    /* renamed from: b */
    private static boolean f3267b;
    private static boolean c;

    public static String a(Context context) {
        if (!an.i() || TextUtils.isEmpty(an.j())) {
            if (!TextUtils.isEmpty(f3266a)) {
                return f3266a;
            }
            if (an.i() || ((f) ServiceProvider.a(f.class)).a(2048L)) {
                return f3266a;
            }
            b(context);
            return f3266a;
        }
        return an.j();
    }

    static /* synthetic */ void a() {
    }

    private static void b(Context context) {
        if (!TextUtils.isEmpty(f3266a) || context == null) {
            return;
        }
        c(context);
        if (OADIDSDKHelper.isSupport()) {
            OADIDSDKHelper.getOAId(context, new OADIDSDKHelper.a() { // from class: com.kwad.sdk.core.e.a.1
                @Override // com.kwad.sdk.oaid.OADIDSDKHelper.a
                public final void a(String str) {
                    String unused = a.f3266a = str;
                    a.a();
                }
            });
        } else if (!OADIDSDKHelper25.isSupport()) {
        } else {
            OADIDSDKHelper25.getOAId(context, new OADIDSDKHelper25.a() { // from class: com.kwad.sdk.core.e.a.2
                @Override // com.kwad.sdk.oaid.OADIDSDKHelper25.a
                public final void a(String str) {
                    String unused = a.f3266a = str;
                    a.a();
                }
            });
        }
    }

    private static void c(Context context) {
        if (!TextUtils.isEmpty(f3266a) || context == null || f3267b) {
            return;
        }
        f3267b = true;
        if (c) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        g.a(new Runnable() { // from class: com.kwad.sdk.core.e.a.3
            @Override // java.lang.Runnable
            public final void run() {
                String a2;
                j jVar;
                String upperCase = Build.MANUFACTURER.toUpperCase();
                upperCase.hashCode();
                char c2 = 65535;
                switch (upperCase.hashCode()) {
                    case -2053026509:
                        if (upperCase.equals("LENOVO")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -1712043046:
                        if (upperCase.equals("SAMSUNG")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -1706170181:
                        if (upperCase.equals("XIAOMI")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case -1134767290:
                        if (upperCase.equals("BLACKSHARK")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case -602397472:
                        if (upperCase.equals("ONEPLUS")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 89163:
                        if (upperCase.equals("ZTE")) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case 2018896:
                        if (upperCase.equals("ASUS")) {
                            c2 = 6;
                            break;
                        }
                        break;
                    case 2432928:
                        if (upperCase.equals("OPPO")) {
                            c2 = 7;
                            break;
                        }
                        break;
                    case 2555124:
                        if (upperCase.equals("SSUI")) {
                            c2 = '\b';
                            break;
                        }
                        break;
                    case 2634924:
                        if (upperCase.equals("VIVO")) {
                            c2 = '\t';
                            break;
                        }
                        break;
                    case 73239724:
                        if (upperCase.equals("MEIZU")) {
                            c2 = '\n';
                            break;
                        }
                        break;
                    case 74632627:
                        if (upperCase.equals("NUBIA")) {
                            c2 = 11;
                            break;
                        }
                        break;
                    case 630905871:
                        if (upperCase.equals("MOTOLORA")) {
                            c2 = '\f';
                            break;
                        }
                        break;
                    case 976565563:
                        if (upperCase.equals("FERRMEOS")) {
                            c2 = '\r';
                            break;
                        }
                        break;
                    case 2141820391:
                        if (upperCase.equals("HUAWEI")) {
                            c2 = 14;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                    case '\f':
                        a2 = new c(applicationContext).a();
                        String unused = a.f3266a = a2;
                        break;
                    case 1:
                        a2 = new com.kwad.sdk.core.e.kwai.g(applicationContext).a();
                        String unused2 = a.f3266a = a2;
                        break;
                    case 2:
                    case 3:
                        a2 = new i(applicationContext).a();
                        String unused22 = a.f3266a = a2;
                        break;
                    case 4:
                    case 7:
                        a2 = new com.kwad.sdk.core.e.kwai.f(applicationContext).a();
                        String unused222 = a.f3266a = a2;
                        break;
                    case 5:
                    case '\b':
                    case '\r':
                        jVar = new j(applicationContext);
                        a2 = jVar.a();
                        String unused2222 = a.f3266a = a2;
                        break;
                    case 6:
                        a2 = new com.kwad.sdk.core.e.kwai.a(applicationContext).a();
                        String unused22222 = a.f3266a = a2;
                        break;
                    case '\t':
                        a2 = new h(applicationContext).a();
                        String unused222222 = a.f3266a = a2;
                        break;
                    case '\n':
                        a2 = new d(applicationContext).a();
                        String unused2222222 = a.f3266a = a2;
                        break;
                    case 11:
                        a2 = new e(applicationContext).a();
                        String unused22222222 = a.f3266a = a2;
                        break;
                    case 14:
                        a2 = new b(applicationContext).a();
                        String unused222222222 = a.f3266a = a2;
                        break;
                    default:
                        if (a.e() || a.f()) {
                            jVar = new j(applicationContext);
                            a2 = jVar.a();
                            String unused2222222222 = a.f3266a = a2;
                            break;
                        }
                        break;
                }
                com.kwad.sdk.core.d.b.c("OAIDHelper", "manufacturer:" + upperCase + "--OAID:" + a.f3266a);
                if (TextUtils.isEmpty(a.f3266a)) {
                    boolean unused3 = a.c = true;
                }
                a.a();
                boolean unused4 = a.f3267b = false;
            }
        });
    }

    public static boolean e() {
        String a2 = au.a("ro.build.freeme.label");
        return !TextUtils.isEmpty(a2) && a2.equalsIgnoreCase("FREEMEOS");
    }

    public static boolean f() {
        String a2 = au.a("ro.ssui.product");
        return !TextUtils.isEmpty(a2) && !a2.equalsIgnoreCase("unknown");
    }
}
