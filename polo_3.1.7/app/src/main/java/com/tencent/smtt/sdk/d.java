package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.c;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f7039a = 5;

    /* renamed from: b  reason: collision with root package name */
    public static int f7040b = 16;

    /* renamed from: c  reason: collision with root package name */
    public static char[] f7041c = new char[f7040b];

    /* renamed from: d  reason: collision with root package name */
    public static String f7042d = "dex2oat-cmdline";

    /* renamed from: e  reason: collision with root package name */
    public static long f7043e = 4096;

    public static String a(Context context, String str) throws Exception {
        c cVar = new c(str);
        cVar.a(f7041c);
        boolean z = true;
        if (f7041c[f7039a] != 1) {
            z = false;
        }
        cVar.a(z);
        cVar.a(f7043e);
        return a(new String(a(cVar)));
    }

    public static String a(String str) {
        String[] split = str.split(new String("\u0000"));
        int i2 = 0;
        while (i2 < split.length) {
            int i3 = i2 + 1;
            String str2 = split[i2];
            i2 = i3 + 1;
            String str3 = split[i3];
            if (str2.equals(f7042d)) {
                return str3;
            }
        }
        return "";
    }

    public static char[] a(c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.a(cArr);
        if (cArr[0] == 'o' && cArr[1] == 'a' && cArr[2] == 't') {
            cVar.a(cArr2);
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            if (cArr2[1] <= '4') {
                cVar.b();
                cVar.b();
                cVar.b();
            }
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            cVar.b();
            char[] cArr3 = new char[cVar.b()];
            cVar.a(cArr3);
            return cArr3;
        }
        throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
    }
}
