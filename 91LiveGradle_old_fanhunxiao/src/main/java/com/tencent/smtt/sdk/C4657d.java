package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C4727c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.d */
public class C4657d {

    /* renamed from: a */
    static int f2464a = 5;

    /* renamed from: b */
    static int f2465b = 16;

    /* renamed from: c */
    static char[] f2466c = new char[f2465b];

    /* renamed from: d */
    static String f2467d = "dex2oat-cmdline";

    /* renamed from: e */
    static long f2468e = 4096;

    /* renamed from: a */
    public static String m2532a(Context context, String str) throws Exception {
        C4727c cVar = new C4727c(str);
        cVar.mo52596a(f2466c);
        boolean z = true;
        if (f2466c[f2464a] != 1) {
            z = false;
        }
        cVar.mo52599a(z);
        cVar.mo52598a(f2468e);
        return m2533a(new String(m2534a(cVar)));
    }

    /* renamed from: a */
    private static String m2533a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            int i3 = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f2467d)) {
                return str3;
            }
            i = i3;
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m2534a(C4727c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.mo52596a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.mo52596a(cArr2);
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            if (cArr2[1] <= '4') {
                cVar.mo52600b();
                cVar.mo52600b();
                cVar.mo52600b();
            }
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            cVar.mo52600b();
            char[] cArr3 = new char[cVar.mo52600b()];
            cVar.mo52596a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
