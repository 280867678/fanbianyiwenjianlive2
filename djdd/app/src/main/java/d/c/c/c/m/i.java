package d.c.c.c.m;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bytedance.tea.crash.upload.b;

/* compiled from: Net.java */
/* loaded from: classes.dex */
public final class i {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Net.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7641a = new int[b.EnumC0078b.values().length];

        static {
            try {
                f7641a[b.EnumC0078b.f3563e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7641a[b.EnumC0078b.f3561c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7641a[b.EnumC0078b.f3562d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7641a[b.EnumC0078b.f3564f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7641a[b.EnumC0078b.f3560b.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String a(Context context) {
        return a(c(context));
    }

    public static boolean b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isAvailable();
        } catch (Exception unused) {
            return false;
        }
    }

    private static b.EnumC0078b c(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return b.EnumC0078b.f3559a;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return b.EnumC0078b.f3563e;
                }
                if (type != 0) {
                    return b.EnumC0078b.f3560b;
                }
                switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return b.EnumC0078b.f3562d;
                    case 4:
                    case 7:
                    case 11:
                    default:
                        return b.EnumC0078b.f3560b;
                    case 13:
                        return b.EnumC0078b.f3564f;
                }
            }
            return b.EnumC0078b.f3559a;
        } catch (Throwable unused) {
            return b.EnumC0078b.f3560b;
        }
    }

    public static String a(b.EnumC0078b bVar) {
        String str;
        try {
            int i2 = a.f7641a[bVar.ordinal()];
            if (i2 == 1) {
                str = "wifi";
            } else if (i2 == 2) {
                str = "2g";
            } else if (i2 == 3) {
                str = "3g";
            } else if (i2 == 4) {
                str = "4g";
            } else if (i2 != 5) {
                return "";
            } else {
                str = com.duoduo.util.s0.a.key;
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }
}
