package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C4877c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes2.dex */
public class C4809c {

    /* renamed from: a */
    public static int f33487a = 5;

    /* renamed from: b */
    public static int f33488b = 16;

    /* renamed from: c */
    public static char[] f33489c = new char[f33488b];

    /* renamed from: d */
    public static String f33490d = "dex2oat-cmdline";

    /* renamed from: e */
    public static long f33491e = 4096;

    /* renamed from: a */
    public static String m8043a(Context context, String str) throws Exception {
        C4877c cVar = new C4877c(str);
        cVar.m7570a(f33489c);
        boolean z = true;
        if (f33489c[f33487a] != 1) {
            z = false;
        }
        cVar.m7572a(z);
        cVar.m7573a(f33491e);
        return m8041a(new String(m8042a(cVar)));
    }

    /* renamed from: a */
    public static String m8041a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f33490d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m8042a(C4877c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m7570a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m7570a(cArr2);
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            if (cArr2[1] <= '4') {
                cVar.m7569b();
                cVar.m7569b();
                cVar.m7569b();
            }
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            cVar.m7569b();
            char[] cArr3 = new char[cVar.m7569b()];
            cVar.m7570a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
