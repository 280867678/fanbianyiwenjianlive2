package com.bytedance.tea.crash.upload;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.c.c.m.d;
import d.c.c.c.m.h;
import d.c.c.c.o;
import org.json.JSONObject;

/* compiled from: CrashUploadManager.java */
/* loaded from: classes.dex */
public class a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f3550b;

    /* renamed from: a  reason: collision with root package name */
    private volatile Context f3551a;

    private a(@g0 Context context) {
        this.f3551a = context;
    }

    public static a a() {
        if (f3550b == null) {
            f3550b = new a(o.d());
        }
        return f3550b;
    }

    /* renamed from: ًًًٍٍٍُُُُِّّْْْٖٕٜٜٜٜٜٟٜٔٛٚٛٚٞٗٞٔٔٝٗٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m2539(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1632348404;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍَُُّّّْْٜٟٕٕٖٕٟٟ٘ٝٔٓٓٙٓٗٞٞٚٗ٘ٙٗٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2540(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59064));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50888));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54862));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String a2 = b.a(o.a().a());
                String a3 = d.a(h.a(this.f3551a), h.b(), a2, jSONObject, b.b());
                jSONObject.put(m2540("\ue6cd울혢ﾐ\ue6d9욬협ﾌ\ue6db욭혠ﾚ").intern(), m2540("\ue6dc욡혼ﾚ\ue6db욼").intern());
                if (b.b(a2, jSONObject.toString()).a()) {
                    d.a(a3);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @h0
    public String a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                return d.a(h.a(this.f3551a), h.a(), b.a(o.a().a()), jSONObject, b.a());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
