package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C2680c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.f */
/* loaded from: classes4.dex */
public class C2607f {

    /* renamed from: a */
    public static int f1694a = 5;

    /* renamed from: b */
    public static int f1695b = 16;

    /* renamed from: c */
    public static char[] f1696c = new char[16];

    /* renamed from: d */
    public static String f1697d = "dex2oat-cmdline";

    /* renamed from: e */
    public static long f1698e = 4096;

    /* renamed from: a */
    public static String m664a(Context context, String str) throws Exception {
        C2680c cVar = new C2680c(str);
        cVar.m163a(f1696c);
        boolean z = true;
        if (f1696c[f1694a] != 1) {
            z = false;
        }
        cVar.m165a(z);
        cVar.m166a(f1698e);
        return m662a(new String(m663a(cVar)));
    }

    /* renamed from: a */
    public static String m662a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f1697d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m663a(C2680c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m163a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m163a(cArr2);
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            if (cArr2[1] <= '4') {
                cVar.m162b();
                cVar.m162b();
                cVar.m162b();
            }
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            cVar.m162b();
            char[] cArr3 = new char[cVar.m162b()];
            cVar.m163a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
