package com.tencent.qmsp.sdk.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;

/* renamed from: com.tencent.qmsp.sdk.base.e */
/* loaded from: classes2.dex */
public class C3505e implements IVendorCallback {

    /* renamed from: c */
    public static boolean f10460c = false;

    /* renamed from: d */
    public static String f10461d = "b2FpZA";

    /* renamed from: e */
    public static String f10462e = "b2FpZA";

    /* renamed from: f */
    public static Context f10463f;

    /* renamed from: a */
    public AbstractC3502b f10464a = null;

    /* renamed from: b */
    public IVendorCallback f10465b = null;

    /* renamed from: com.tencent.qmsp.sdk.base.e$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3506a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10466a = new int[EnumC3504d.values().length];

        static {
            try {
                f10466a[EnumC3504d.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10466a[EnumC3504d.BLACKSHARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10466a[EnumC3504d.VIVO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10466a[EnumC3504d.HUA_WEI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10466a[EnumC3504d.OPPO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10466a[EnumC3504d.ONEPLUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10466a[EnumC3504d.MOTO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10466a[EnumC3504d.LENOVO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10466a[EnumC3504d.ASUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10466a[EnumC3504d.SAMSUNG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10466a[EnumC3504d.MEIZU.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10466a[EnumC3504d.ALPS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10466a[EnumC3504d.NUBIA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10466a[EnumC3504d.ZTE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10466a[EnumC3504d.FREEMEOS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10466a[EnumC3504d.SSUIOS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: a */
    public static String m12331a(Context context, String str, int i) {
        Exception e;
        String str2 = null;
        if (context == null) {
            return null;
        }
        try {
            if (!(context instanceof Context)) {
                return null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(f10461d, 0);
            String string = sharedPreferences.getString(f10462e, null);
            String str3 = !TextUtils.isEmpty(string) ? new String(Base64.decode(string.getBytes("UTF-8"), 0)) : null;
            if (i == 1) {
                try {
                    if (f10460c) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!TextUtils.isEmpty(str)) {
                            str2 = Base64.encodeToString(str.getBytes("UTF-8"), 0);
                        }
                        edit.putString(f10462e, str2);
                        edit.commit();
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                    e.printStackTrace();
                    return str2;
                }
            }
            return str3;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    public static void m12332a(Context context) {
        if (context != null) {
            try {
                if (context instanceof Context) {
                    context.getSharedPreferences(f10461d, 0).edit().clear().commit();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m12330a(Context context, boolean z, boolean z2) {
        f10460c = z;
        f10463f = context;
        C3503c.m12336a(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m12329a(com.tencent.qmsp.sdk.base.IVendorCallback r5) {
        /*
            r4 = this;
            r4.f10465b = r5
            java.lang.String r5 = android.os.Build.MANUFACTURER
            com.tencent.qmsp.sdk.base.d r5 = com.tencent.qmsp.sdk.base.EnumC3504d.m12333a(r5)
            com.tencent.qmsp.sdk.base.d r0 = com.tencent.qmsp.sdk.base.EnumC3504d.UNSUPPORT
            r1 = 0
            r2 = 0
            if (r5 != r0) goto L_0x0014
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.C3501a.f10436a
            return r5
        L_0x0014:
            int[] r0 = com.tencent.qmsp.sdk.base.C3505e.C3506a.f10466a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            switch(r5) {
                case 1: goto L_0x0056;
                case 2: goto L_0x0056;
                case 3: goto L_0x0050;
                case 4: goto L_0x004a;
                case 5: goto L_0x0044;
                case 6: goto L_0x0044;
                case 7: goto L_0x003e;
                case 8: goto L_0x003e;
                case 9: goto L_0x0038;
                case 10: goto L_0x0032;
                case 11: goto L_0x002c;
                case 12: goto L_0x002c;
                case 13: goto L_0x0026;
                case 14: goto L_0x0020;
                case 15: goto L_0x0020;
                case 16: goto L_0x0020;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x005d
        L_0x0020:
            com.tencent.qmsp.sdk.g.d.e r5 = new com.tencent.qmsp.sdk.g.d.e
            r5.<init>()
            goto L_0x005b
        L_0x0026:
            com.tencent.qmsp.sdk.g.f.a r5 = new com.tencent.qmsp.sdk.g.f.a
            r5.<init>()
            goto L_0x005b
        L_0x002c:
            com.tencent.qmsp.sdk.g.e.f r5 = new com.tencent.qmsp.sdk.g.e.f
            r5.<init>()
            goto L_0x005b
        L_0x0032:
            com.tencent.qmsp.sdk.g.h.c r5 = new com.tencent.qmsp.sdk.g.h.c
            r5.<init>()
            goto L_0x005b
        L_0x0038:
            com.tencent.qmsp.sdk.g.a.c r5 = new com.tencent.qmsp.sdk.g.a.c
            r5.<init>()
            goto L_0x005b
        L_0x003e:
            com.tencent.qmsp.sdk.g.c.b r5 = new com.tencent.qmsp.sdk.g.c.b
            r5.<init>()
            goto L_0x005b
        L_0x0044:
            com.tencent.qmsp.sdk.g.g.c r5 = new com.tencent.qmsp.sdk.g.g.c
            r5.<init>()
            goto L_0x005b
        L_0x004a:
            com.tencent.qmsp.sdk.g.b.c r5 = new com.tencent.qmsp.sdk.g.b.c
            r5.<init>()
            goto L_0x005b
        L_0x0050:
            com.tencent.qmsp.sdk.g.i.b r5 = new com.tencent.qmsp.sdk.g.i.b
            r5.<init>()
            goto L_0x005b
        L_0x0056:
            com.tencent.qmsp.sdk.g.j.a r5 = new com.tencent.qmsp.sdk.g.j.a
            r5.<init>()
        L_0x005b:
            r4.f10464a = r5
        L_0x005d:
            com.tencent.qmsp.sdk.base.b r5 = r4.f10464a
            if (r5 != 0) goto L_0x006c
            java.lang.String r5 = "vendorInfo == null"
            com.tencent.qmsp.sdk.base.C3503c.m12335b(r5)
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.C3501a.f10437b
            return r5
        L_0x006c:
            java.lang.String r5 = "init"
            com.tencent.qmsp.sdk.base.C3503c.m12335b(r5)
            com.tencent.qmsp.sdk.base.b r5 = r4.f10464a     // Catch: Exception -> 0x00ab
            android.content.Context r0 = com.tencent.qmsp.sdk.base.C3505e.f10463f     // Catch: Exception -> 0x00ab
            r5.mo12008a(r0, r4)     // Catch: Exception -> 0x00ab
            com.tencent.qmsp.sdk.base.b r5 = r4.f10464a
            boolean r5 = r5.mo12004d()
            if (r5 != 0) goto L_0x008c
            com.tencent.qmsp.sdk.base.b r5 = r4.f10464a     // Catch: Exception -> 0x0086
            r5.mo12005c()     // Catch: Exception -> 0x0086
            goto L_0x00aa
        L_0x0086:
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.C3501a.f10438c
            return r5
        L_0x008c:
            java.lang.String r5 = "sync"
            com.tencent.qmsp.sdk.base.C3503c.m12335b(r5)
            com.tencent.qmsp.sdk.base.b r5 = r4.f10464a     // Catch: Exception -> 0x00a7
            boolean r5 = r5.mo12003e()     // Catch: Exception -> 0x00a7
            com.tencent.qmsp.sdk.base.b r0 = r4.f10464a     // Catch: Exception -> 0x00a7
            java.lang.String r0 = r0.mo12006b()     // Catch: Exception -> 0x00a7
            com.tencent.qmsp.sdk.base.b r3 = r4.f10464a     // Catch: Exception -> 0x00a7
            java.lang.String r3 = r3.mo12009a()     // Catch: Exception -> 0x00a7
            r4.onResult(r5, r0, r3)     // Catch: Exception -> 0x00a7
            goto L_0x00aa
        L_0x00a7:
            r4.onResult(r1, r2, r2)
        L_0x00aa:
            return r1
        L_0x00ab:
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.C3501a.f10438c
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.base.C3505e.m12329a(com.tencent.qmsp.sdk.base.IVendorCallback):int");
    }

    @Override // com.tencent.qmsp.sdk.base.IVendorCallback
    public void onResult(boolean z, String str, String str2) {
        C3503c.m12334c("vm onResult " + z);
        if (TextUtils.isEmpty(str2)) {
            str2 = m12331a(f10463f, (String) null, 0);
        } else {
            m12331a(f10463f, str2, 1);
        }
        IVendorCallback iVendorCallback = this.f10465b;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(z, str, str2);
        }
        AbstractC3502b bVar = this.f10464a;
        if (bVar != null) {
            bVar.mo12002f();
        }
    }
}
