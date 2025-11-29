package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C8622c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes12.dex */
public class C8552d {

    /* renamed from: a */
    static int f3716a = 5;

    /* renamed from: b */
    static int f3717b = 16;

    /* renamed from: c */
    static char[] f3718c = new char[f3717b];

    /* renamed from: d */
    static String f3719d = "dex2oat-cmdline";

    /* renamed from: e */
    static long f3720e = 4096;

    /* renamed from: a */
    public static String m960a(Context context, String str) throws Exception {
        C8622c cVar = new C8622c(str);
        cVar.m476a(f3718c);
        boolean z = true;
        if (f3718c[f3716a] != 1) {
            z = false;
        }
        cVar.m478a(z);
        cVar.m479a(f3720e);
        return m958a(new String(m959a(cVar)));
    }

    /* renamed from: a */
    private static String m958a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f3719d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m959a(C8622c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m476a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m476a(cArr2);
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            if (cArr2[1] <= '4') {
                cVar.m475b();
                cVar.m475b();
                cVar.m475b();
            }
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            cVar.m475b();
            char[] cArr3 = new char[cVar.m475b()];
            cVar.m476a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
