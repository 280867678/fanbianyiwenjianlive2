package com.tencent.qmsp.sdk.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.qmsp.sdk.p046g.p047a.C3580c;
import com.tencent.qmsp.sdk.p046g.p048b.C3586c;
import com.tencent.qmsp.sdk.p046g.p049c.C3594b;
import com.tencent.qmsp.sdk.p046g.p050d.C3605e;
import com.tencent.qmsp.sdk.p046g.p051e.C3611f;
import com.tencent.qmsp.sdk.p046g.p052f.C3612a;
import com.tencent.qmsp.sdk.p046g.p053g.C3616c;
import com.tencent.qmsp.sdk.p046g.p054h.C3629c;
import com.tencent.qmsp.sdk.p046g.p055i.C3631b;
import com.tencent.qmsp.sdk.p046g.p056j.C3632a;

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
    */
    public int m12329a(IVendorCallback iVendorCallback) {
        AbstractC3502b bVar;
        this.f10465b = iVendorCallback;
        EnumC3504d a = EnumC3504d.m12333a(Build.MANUFACTURER);
        if (a != EnumC3504d.UNSUPPORT) {
            switch (C3506a.f10466a[a.ordinal()]) {
                case 1:
                case 2:
                    bVar = new C3632a();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                        C3503c.m12335b("vendorInfo == null");
                        onResult(false, null, null);
                        return C3501a.f10437b;
                    }
                    C3503c.m12335b("init");
                    try {
                        this.f10464a.mo12008a(f10463f, this);
                        if (!this.f10464a.mo12004d()) {
                            try {
                                this.f10464a.mo12005c();
                            } catch (Exception unused) {
                                onResult(false, null, null);
                                return C3501a.f10438c;
                            }
                        } else {
                            C3503c.m12335b("sync");
                            try {
                                onResult(this.f10464a.mo12003e(), this.f10464a.mo12006b(), this.f10464a.mo12009a());
                            } catch (Exception unused2) {
                                onResult(false, null, null);
                            }
                        }
                        return 0;
                    } catch (Exception unused3) {
                        onResult(false, null, null);
                        return C3501a.f10438c;
                    }
                case 3:
                    bVar = new C3631b();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 4:
                    bVar = new C3586c();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 5:
                case 6:
                    bVar = new C3616c();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 7:
                case 8:
                    bVar = new C3594b();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 9:
                    bVar = new C3580c();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 10:
                    bVar = new C3629c();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 11:
                case 12:
                    bVar = new C3611f();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 13:
                    bVar = new C3612a();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                case 14:
                case 15:
                case 16:
                    bVar = new C3605e();
                    this.f10464a = bVar;
                    if (this.f10464a == null) {
                    }
                    break;
                default:
                    if (this.f10464a == null) {
                    }
                    break;
            }
        } else {
            onResult(false, null, null);
            return C3501a.f10436a;
        }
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
