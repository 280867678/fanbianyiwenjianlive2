package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.p213a.p214a.C2141iq;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.a.a.jn */
/* loaded from: classes.dex */
public class C2170jn {
    /* renamed from: a */
    public static void m14339a(Context context, LogConfig jfVar, String str, int i, int i2, String str2) {
        jfVar.f10320a = Log.m14822c(context, str);
        jfVar.f10323d = i;
        jfVar.f10321b = i2;
        jfVar.f10322c = str2;
    }

    /* renamed from: a */
    public static LogConfig m14336a(WeakReference<LogConfig> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new LogConfig());
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.InputStream] */
    /* renamed from: a */
    public static byte[] m14338a(C2141iq iqVar, String str, boolean z) {
        Throwable th;
        C2141iq.C2147b bVar;
        byte[] bArr = new byte[0];
        InputStream inputStream = 0;
        try {
            bVar = iqVar.m14479a(str);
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
                inputStream = bVar.m14449a(0);
                if (inputStream == null) {
                    return bArr;
                }
                bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                if (z) {
                    iqVar.m14472c(str);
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
                    SDKLogHandler.m14807c(th, "sui", "rdS");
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
    public static String m14341a() {
        return C2109gm.m14890a(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m14340a(Context context, SDKInfo glVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String g = DeviceInfo.m14996g(context);
            sb.append("\"sim\":\"");
            sb.append(g);
            sb.append("\",\"sdkversion\":\"");
            sb.append(glVar.m14907c());
            sb.append("\",\"product\":\"");
            sb.append(glVar.m14913a());
            sb.append("\",\"ed\":\"");
            sb.append(glVar.m14905e());
            sb.append("\",\"nt\":\"");
            sb.append(DeviceInfo.m14998e(context));
            sb.append("\",\"np\":\"");
            sb.append(DeviceInfo.m15000c(context));
            sb.append("\",\"mnc\":\"");
            sb.append(DeviceInfo.m14999d(context));
            sb.append("\",\"ant\":\"");
            sb.append(DeviceInfo.m14997f(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m14337a(String str, String str2, String str3, int i, String str4, String str5) {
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
