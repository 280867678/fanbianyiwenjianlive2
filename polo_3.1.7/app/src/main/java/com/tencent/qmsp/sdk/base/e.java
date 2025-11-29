package com.tencent.qmsp.sdk.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;

/* loaded from: classes2.dex */
public class e implements IVendorCallback {

    /* renamed from: c  reason: collision with root package name */
    public static boolean f6468c = false;

    /* renamed from: d  reason: collision with root package name */
    public static String f6469d = "b2FpZA";

    /* renamed from: e  reason: collision with root package name */
    public static String f6470e = "b2FpZA";

    /* renamed from: f  reason: collision with root package name */
    public static Context f6471f;

    /* renamed from: a  reason: collision with root package name */
    public b f6472a = null;

    /* renamed from: b  reason: collision with root package name */
    public IVendorCallback f6473b = null;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6474a = new int[d.values().length];

        static {
            try {
                f6474a[d.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6474a[d.BLACKSHARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6474a[d.VIVO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6474a[d.HUA_WEI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6474a[d.OPPO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6474a[d.ONEPLUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6474a[d.MOTO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6474a[d.LENOVO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6474a[d.ASUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6474a[d.SAMSUNG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6474a[d.MEIZU.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6474a[d.ALPS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6474a[d.NUBIA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6474a[d.ZTE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6474a[d.FREEMEOS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6474a[d.SSUIOS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public static String a(Context context, String str, int i2) {
        Exception e2;
        String str2 = null;
        if (context == null) {
            return null;
        }
        try {
            if (!(context instanceof Context)) {
                return null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(f6469d, 0);
            String string = sharedPreferences.getString(f6470e, null);
            String str3 = !TextUtils.isEmpty(string) ? new String(Base64.decode(string.getBytes("UTF-8"), 0)) : null;
            if (i2 == 1) {
                try {
                    if (f6468c) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!TextUtils.isEmpty(str)) {
                            str2 = Base64.encodeToString(str.getBytes("UTF-8"), 0);
                        }
                        edit.putString(f6470e, str2);
                        edit.commit();
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    str2 = str3;
                    e2.printStackTrace();
                    return str2;
                }
            }
            return str3;
        } catch (Exception e4) {
            e2 = e4;
        }
    }

    public static void a(Context context) {
        if (context != null) {
            try {
                if (context instanceof Context) {
                    context.getSharedPreferences(f6469d, 0).edit().clear().commit();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(Context context, boolean z, boolean z2) {
        f6468c = z;
        f6471f = context;
        c.a(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(com.tencent.qmsp.sdk.base.IVendorCallback r5) {
        /*
            r4 = this;
            r4.f6473b = r5
            java.lang.String r5 = android.os.Build.MANUFACTURER
            com.tencent.qmsp.sdk.base.d r5 = com.tencent.qmsp.sdk.base.d.a(r5)
            com.tencent.qmsp.sdk.base.d r0 = com.tencent.qmsp.sdk.base.d.UNSUPPORT
            r1 = 0
            r2 = 0
            if (r5 != r0) goto L_0x0014
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.a.f6454a
            return r5
        L_0x0014:
            int[] r0 = com.tencent.qmsp.sdk.base.e.a.f6474a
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
            r4.f6472a = r5
        L_0x005d:
            com.tencent.qmsp.sdk.base.b r5 = r4.f6472a
            if (r5 != 0) goto L_0x006c
            java.lang.String r5 = "vendorInfo == null"
            com.tencent.qmsp.sdk.base.c.b(r5)
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.a.f6455b
            return r5
        L_0x006c:
            java.lang.String r5 = "init"
            com.tencent.qmsp.sdk.base.c.b(r5)
            com.tencent.qmsp.sdk.base.b r5 = r4.f6472a     // Catch: Exception -> 0x00ab
            android.content.Context r0 = com.tencent.qmsp.sdk.base.e.f6471f     // Catch: Exception -> 0x00ab
            r5.a(r0, r4)     // Catch: Exception -> 0x00ab
            com.tencent.qmsp.sdk.base.b r5 = r4.f6472a
            boolean r5 = r5.d()
            if (r5 != 0) goto L_0x008c
            com.tencent.qmsp.sdk.base.b r5 = r4.f6472a     // Catch: Exception -> 0x0086
            r5.c()     // Catch: Exception -> 0x0086
            goto L_0x00aa
        L_0x0086:
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.a.f6456c
            return r5
        L_0x008c:
            java.lang.String r5 = "sync"
            com.tencent.qmsp.sdk.base.c.b(r5)
            com.tencent.qmsp.sdk.base.b r5 = r4.f6472a     // Catch: Exception -> 0x00a7
            boolean r5 = r5.e()     // Catch: Exception -> 0x00a7
            com.tencent.qmsp.sdk.base.b r0 = r4.f6472a     // Catch: Exception -> 0x00a7
            java.lang.String r0 = r0.b()     // Catch: Exception -> 0x00a7
            com.tencent.qmsp.sdk.base.b r3 = r4.f6472a     // Catch: Exception -> 0x00a7
            java.lang.String r3 = r3.a()     // Catch: Exception -> 0x00a7
            r4.onResult(r5, r0, r3)     // Catch: Exception -> 0x00a7
            goto L_0x00aa
        L_0x00a7:
            r4.onResult(r1, r2, r2)
        L_0x00aa:
            return r1
        L_0x00ab:
            r4.onResult(r1, r2, r2)
            int r5 = com.tencent.qmsp.sdk.base.a.f6456c
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.base.e.a(com.tencent.qmsp.sdk.base.IVendorCallback):int");
    }

    @Override // com.tencent.qmsp.sdk.base.IVendorCallback
    public void onResult(boolean z, String str, String str2) {
        c.c("vm onResult " + z);
        if (TextUtils.isEmpty(str2)) {
            str2 = a(f6471f, (String) null, 0);
        } else {
            a(f6471f, str2, 1);
        }
        IVendorCallback iVendorCallback = this.f6473b;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(z, str, str2);
        }
        b bVar = this.f6472a;
        if (bVar != null) {
            bVar.f();
        }
    }
}
