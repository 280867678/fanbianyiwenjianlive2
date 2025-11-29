package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.stub.StubApp;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class e2 {
    public static int a(Context context, int i2) {
        int a2 = y5.a(context);
        if (-1 == a2) {
            return -1;
        }
        return (i2 * (a2 == 0 ? 13 : 11)) / 10;
    }

    public static int a(a8 a8Var, o6 o6Var) {
        int a2;
        switch (f2.f10202a[o6Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return z3.a(o6Var.a());
            case 11:
                a2 = z3.a(o6Var.a());
                if (a8Var != null) {
                    try {
                        if (a8Var instanceof f7) {
                            String str = ((f7) a8Var).f10218e;
                            if (!TextUtils.isEmpty(str) && z3.a(z3.m6003a(str)) != -1) {
                                a2 = z3.a(z3.m6003a(str));
                                break;
                            }
                        } else if (a8Var instanceof o7) {
                            String str2 = ((o7) a8Var).f10713e;
                            if (!TextUtils.isEmpty(str2)) {
                                if (z3.a(z3.m6003a(str2)) != -1) {
                                    a2 = z3.a(z3.m6003a(str2));
                                }
                                if (y6.UploadTinyData.equals(z3.m6003a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        c.d("PERF_ERROR : parse Notification type error");
                        return a2;
                    }
                }
                break;
            case 12:
                a2 = z3.a(o6Var.a());
                if (a8Var != null) {
                    try {
                        if (a8Var instanceof k7) {
                            String a3 = ((k7) a8Var).a();
                            if (!TextUtils.isEmpty(a3) && g4.a(a3) != -1) {
                                a2 = g4.a(a3);
                                break;
                            }
                        } else if (a8Var instanceof j7) {
                            String a4 = ((j7) a8Var).a();
                            if (!TextUtils.isEmpty(a4) && g4.a(a4) != -1) {
                                return g4.a(a4);
                            }
                        }
                    } catch (Exception unused2) {
                        c.d("PERF_ERROR : parse Command type error");
                        break;
                    }
                }
                break;
            default:
                return -1;
        }
        return a2;
    }

    public static int a(o6 o6Var) {
        return z3.a(o6Var.a());
    }

    public static void a(String str, Context context, int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            int a2 = a(context, i3);
            if (i2 != z3.a(y6.UploadTinyData)) {
                a4.a(StubApp.getOrigApplicationContext(context.getApplicationContext())).a(str, i2, 1L, a2);
            }
        }
    }

    public static void a(String str, Context context, a8 a8Var, o6 o6Var, int i2) {
        a(str, context, a(a8Var, o6Var), i2);
    }

    public static void a(String str, Context context, l7 l7Var, int i2) {
        o6 a2;
        if (context != null && l7Var != null && (a2 = l7Var.m5827a()) != null) {
            int a3 = a(a2);
            if (i2 <= 0) {
                byte[] a4 = z7.a(l7Var);
                i2 = a4 != null ? a4.length : 0;
            }
            a(str, context, a3, i2);
        }
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context != null && bArr != null && bArr.length > 0) {
            l7 l7Var = new l7();
            try {
                z7.a(l7Var, bArr);
                a(str, context, l7Var, bArr.length);
            } catch (f8 unused) {
                c.m5604a("fail to convert bytes to container");
            }
        }
    }
}
