package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;

/* renamed from: com.kuaishou.weapon.p0.ʻˆ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0068 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f17;

    public C0068(Context context) {
        this.f17 = context;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String m1461(String str) {
        String substring;
        try {
            String str2 = new String(C0217.m2288("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2));
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (str2.length() >= 16) {
                if (str2.length() > 16) {
                    substring = str2.substring(0, 16);
                }
                return new String(AbstractC0072.m1477(C0078.m1503(C0211.m2252(str2.substring(0, 16), str2.substring(0, 16), C0217.m2288(str.getBytes(), 2)), str2.substring(0, 16))));
            }
            int length = str2.length();
            StringBuilder sb = new StringBuilder(str2);
            for (int i = 0; i < 16 - length; i++) {
                sb.append("0");
            }
            substring = sb.toString();
            str2 = substring;
            return new String(AbstractC0072.m1477(C0078.m1503(C0211.m2252(str2.substring(0, 16), str2.substring(0, 16), C0217.m2288(str.getBytes(), 2)), str2.substring(0, 16))));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1462(String str) {
        try {
            return m1463(str, new String(C0217.m2288("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1463(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (str2.length() < 16) {
                int length = str2.length();
                StringBuilder sb = new StringBuilder(str2);
                for (int i = 0; i < 16 - length; i++) {
                    sb.append("0");
                }
                str2 = sb.toString();
            } else if (str2.length() > 16) {
                str2 = str2.substring(0, 16);
            }
            byte[] m2288 = C0217.m2288(str.getBytes(), 2);
            return new String(AbstractC0072.m1477(Engine.loadSuccess ? Engine.getInstance(this.f17).dr(Engine.getInstance(this.f17).dc(m2288, str2.substring(0, 16).getBytes()), str2.getBytes()) : C0078.m1503(C0211.m2252(str2.substring(0, 16), str2.substring(0, 16), m2288), str2.substring(0, 16))));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1464(String str) {
        try {
            return m1465(str, new String(C0217.m2288("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1465(String str, String str2) {
        byte[] bArr;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str2.length() < 16) {
            int length = str2.length();
            StringBuilder sb = new StringBuilder(str2);
            for (int i = 0; i < 16 - length; i++) {
                sb.append("0");
            }
            str2 = sb.toString();
        } else if (str2.length() > 16) {
            str2 = str2.substring(0, 16);
        }
        byte[] m1475 = AbstractC0072.m1475(str.getBytes());
        if (Engine.loadSuccess) {
            bArr = Engine.getInstance(this.f17).ac(Engine.getInstance(this.f17).ar(m1475, str2.getBytes()), str2.substring(0, 16).getBytes());
        } else {
            try {
                bArr = C0211.m2254(str2.substring(0, 16), str2.substring(0, 16), C0078.m1505(m1475, str2));
            } catch (Throwable unused) {
                bArr = null;
            }
        }
        if (bArr != null && bArr.length > 0) {
            return C0217.m2293(bArr, 2);
        }
        return null;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m1466(String str, String str2) {
        try {
            return m1465(str, new String(C0217.m2288(str2.getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }
}
