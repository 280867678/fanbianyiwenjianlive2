package com.amap.api.p215b.p216a;

import android.content.Context;
import com.amap.api.p215b.p216a.C2265bc;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.b.a.bw */
/* loaded from: classes.dex */
public class C2304bw {
    /* renamed from: a */
    public static void m13354a(Context context, C2294bq bqVar, String str, int i, int i2, String str2) {
        bqVar.f11175a = C2223ac.m13678c(context, str);
        bqVar.f11178d = i;
        bqVar.f11176b = i2;
        bqVar.f11177c = str2;
    }

    /* renamed from: a */
    public static C2294bq m13350a(WeakReference<C2294bq> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new C2294bq());
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.InputStream] */
    /* renamed from: a */
    public static byte[] m13352a(C2265bc bcVar, String str, boolean z) {
        Throwable th;
        C2265bc.C2271b bVar;
        byte[] bArr = new byte[0];
        InputStream inputStream = 0;
        try {
            bVar = bcVar.m13479a(str);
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
                inputStream = bVar.m13451a(0);
                if (inputStream == null) {
                    return bArr;
                }
                bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                if (z) {
                    bcVar.m13472c(str);
                }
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
                    C2226ae.m13664c(th, "sui", "rdS");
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

    /* renamed from: a */
    public static String m13355a() {
        return C2369s.m13093a(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m13353a(Context context, C2366r rVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String g = C2357m.m13180g(context);
            sb.append("\"sim\":\"");
            sb.append(g);
            sb.append("\",\"sdkversion\":\"");
            sb.append(rVar.m13110c());
            sb.append("\",\"product\":\"");
            sb.append(rVar.m13116a());
            sb.append("\",\"ed\":\"");
            sb.append(rVar.m13109d());
            sb.append("\",\"nt\":\"");
            sb.append(C2357m.m13182e(context));
            sb.append("\",\"np\":\"");
            sb.append(C2357m.m13184c(context));
            sb.append("\",\"mnc\":\"");
            sb.append(C2357m.m13183d(context));
            sb.append("\",\"ant\":\"");
            sb.append(C2357m.m13181f(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m13351a(String str, String str2, String str3, int i, String str4, String str5) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        stringBuffer.append(",");
        stringBuffer.append("\"timestamp\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str5);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}
