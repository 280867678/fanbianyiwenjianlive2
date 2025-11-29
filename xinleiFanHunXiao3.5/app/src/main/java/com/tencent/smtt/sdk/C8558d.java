package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C8628c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes9.dex */
public class C8558d {

    /* renamed from: a */
    static int f3714a = 5;

    /* renamed from: b */
    static int f3715b = 16;

    /* renamed from: c */
    static char[] f3716c = new char[f3715b];

    /* renamed from: d */
    static String f3717d = "dex2oat-cmdline";

    /* renamed from: e */
    static long f3718e = 4096;

    /* renamed from: a */
    public static String m833a(Context context, String str) throws Exception {
        C8628c cVar = new C8628c(str);
        cVar.m349a(f3716c);
        boolean z = true;
        if (f3716c[f3714a] != 1) {
            z = false;
        }
        cVar.m351a(z);
        cVar.m352a(f3718e);
        return m831a(new String(m832a(cVar)));
    }

    /* renamed from: a */
    private static String m831a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f3717d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m832a(C8628c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m349a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m349a(cArr2);
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            if (cArr2[1] <= '4') {
                cVar.m348b();
                cVar.m348b();
                cVar.m348b();
            }
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            cVar.m348b();
            char[] cArr3 = new char[cVar.m348b()];
            cVar.m349a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
