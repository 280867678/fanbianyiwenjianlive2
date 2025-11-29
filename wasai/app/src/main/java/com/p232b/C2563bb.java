package com.p232b;

import android.content.Context;
import com.p232b.C2526aj;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* compiled from: Utils.java */
/* renamed from: com.b.bb */
/* loaded from: classes.dex */
public final class C2563bb {
    /* renamed from: a */
    public static C2549au m12416a(WeakReference<C2549au> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new C2549au());
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public static String m12418a(Context context, C2651dn dnVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String g = C2641dh.m11814g(context);
            sb.append("\"sim\":\"");
            sb.append(g);
            sb.append("\",\"sdkversion\":\"");
            sb.append(dnVar.m11748c());
            sb.append("\",\"product\":\"");
            sb.append(dnVar.m11754a());
            sb.append("\",\"ed\":\"");
            sb.append(dnVar.m11747d());
            sb.append("\",\"nt\":\"");
            sb.append(C2641dh.m11816e(context));
            sb.append("\",\"np\":\"");
            sb.append(C2641dh.m11818c(context));
            sb.append("\",\"mnc\":\"");
            sb.append(C2641dh.m11817d(context));
            sb.append("\",\"ant\":\"");
            sb.append(C2641dh.m11815f(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m12419a(Context context, C2549au auVar, String str, int i, int i2, String str2) {
        auVar.f12518a = C2661i.m11684c(context, str);
        auVar.f12521d = i;
        auVar.f12519b = i2;
        auVar.f12520c = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.InputStream] */
    /* renamed from: a */
    public static byte[] m12417a(C2526aj ajVar, String str) {
        Throwable th;
        C2526aj.C2532b bVar;
        byte[] bArr = new byte[0];
        InputStream inputStream = 0;
        try {
            bVar = ajVar.m12518a(str);
            if (bVar == null) {
                if (bVar != null) {
                    try {
                        bVar.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                return bArr;
            }
            try {
                inputStream = bVar.m12489a();
                if (inputStream == null) {
                    return bArr;
                }
                bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
                if (bVar != null) {
                    try {
                        bVar.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                return bArr;
            } catch (Throwable th5) {
                th = th5;
                try {
                    C2664k.m11672b(th, "sui", "rdS");
                    if (inputStream != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    return bArr;
                } finally {
                    if (inputStream != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                        }
                    }
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th9) {
                            th9.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th10) {
            th = th10;
            bVar = inputStream;
        }
    }
}
