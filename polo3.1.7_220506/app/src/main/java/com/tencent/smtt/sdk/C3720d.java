package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C3790c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes2.dex */
public class C3720d {

    /* renamed from: a */
    public static int f11119a = 5;

    /* renamed from: b */
    public static int f11120b = 16;

    /* renamed from: c */
    public static char[] f11121c = new char[f11120b];

    /* renamed from: d */
    public static String f11122d = "dex2oat-cmdline";

    /* renamed from: e */
    public static long f11123e = 4096;

    /* renamed from: a */
    public static String m11773a(Context context, String str) throws Exception {
        C3790c cVar = new C3790c(str);
        cVar.m11289a(f11121c);
        boolean z = true;
        if (f11121c[f11119a] != 1) {
            z = false;
        }
        cVar.m11291a(z);
        cVar.m11292a(f11123e);
        return m11771a(new String(m11772a(cVar)));
    }

    /* renamed from: a */
    public static String m11771a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f11122d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m11772a(C3790c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m11289a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m11289a(cArr2);
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            if (cArr2[1] <= '4') {
                cVar.m11288b();
                cVar.m11288b();
                cVar.m11288b();
            }
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            cVar.m11288b();
            char[] cArr3 = new char[cVar.m11288b()];
            cVar.m11289a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
