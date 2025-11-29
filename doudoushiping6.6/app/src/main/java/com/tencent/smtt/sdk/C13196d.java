package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.C13266c;
import com.tencent.tinker.android.dex.DexFormat;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes3.dex */
public class C13196d {

    /* renamed from: a */
    static int f46171a = 5;

    /* renamed from: b */
    static int f46172b = 16;

    /* renamed from: c */
    static char[] f46173c = new char[f46172b];

    /* renamed from: d */
    static String f46174d = "dex2oat-cmdline";

    /* renamed from: e */
    static long f46175e = 4096;

    /* renamed from: a */
    public static String m27034a(Context context, String str) throws Exception {
        C13266c cVar = new C13266c(str);
        cVar.m26550a(f46173c);
        boolean z = true;
        if (f46173c[f46171a] != 1) {
            z = false;
        }
        cVar.m26552a(z);
        cVar.m26553a(f46175e);
        return m27032a(new String(m27033a(cVar)));
    }

    /* renamed from: a */
    private static String m27032a(String str) {
        String[] split = str.split(new String(DexFormat.MAGIC_SUFFIX));
        int i = 0;
        while (i < split.length) {
            int i2 = i + 1;
            String str2 = split[i];
            i = i2 + 1;
            String str3 = split[i2];
            if (str2.equals(f46174d)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static char[] m27033a(C13266c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.m26550a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.m26550a(cArr2);
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            if (cArr2[1] <= '4') {
                cVar.m26549b();
                cVar.m26549b();
                cVar.m26549b();
            }
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            cVar.m26549b();
            char[] cArr3 = new char[cVar.m26549b()];
            cVar.m26550a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
