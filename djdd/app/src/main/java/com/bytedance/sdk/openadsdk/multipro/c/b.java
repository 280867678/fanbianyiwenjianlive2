package com.bytedance.sdk.openadsdk.multipro.c;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.a;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: FrequentCallProviderImpl.java */
/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private Context f3455a;

    public static boolean a(String str) {
        if (n.a() == null) {
            return false;
        }
        try {
            ContentResolver e2 = e();
            if (e2 != null) {
                return m2388("ﯶᡉ\uf730ﾚ").intern().equals(e2.getType(Uri.parse(f() + m2388("ﯡᡓ\uf720ﾜﯩ\u187d\uf737ﾚﯳᡎ\uf720ﾑﯡᡂ").intern() + m2388("﮽ᡉ\uf72cﾋ﮿").intern() + String.valueOf(str))));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean c() {
        if (n.a() == null) {
            return false;
        }
        try {
            ContentResolver e2 = e();
            if (e2 != null) {
                return m2388("ﯶᡉ\uf730ﾚ").intern().equals(e2.getType(Uri.parse(f() + m2388("ﯫᡈ\uf716ﾖﯮᡞ\uf72bﾋ").intern())));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String d() {
        if (n.a() == null) {
            return null;
        }
        try {
            ContentResolver e2 = e();
            if (e2 != null) {
                return e2.getType(Uri.parse(f() + m2388("ﯯᡚ\uf73dﾭﯫᡏ").intern()));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static ContentResolver e() {
        try {
            if (n.a() != null) {
                return n.a().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String f() {
        StringBuilder sb = new StringBuilder();
        sb.append(e.f3460b);
        String intern = m2388("ﮭ").intern();
        sb.append(intern);
        sb.append(m2388("ﯶᡤ\uf723ﾍﯧᡊ\uf730ﾚﯬᡏ").intern());
        sb.append(intern);
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍََُُّّْٟٜٟٔٓٙ٘ٔٛٙ٘ٚٔٛٓٙٓ٘ٔ٘ٙٝٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2387(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1018179366;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍََُُِِّّّْٕٖٜٕٜٜٟٟٜٕٖٚٙ٘ٙٗٛٛٓٙٛٗٚٔٝٓٛٗٝ  reason: not valid java name and contains not printable characters */
    private static String m2388(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64386));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6203));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63301));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(@g0 Uri uri, @h0 ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    @g0
    public String a() {
        return m2388("ﯶᡤ\uf723ﾍﯧᡊ\uf730ﾚﯬᡏ").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.f3455a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(@g0 Uri uri) {
        s.b(m2388("\ufbc4ᡉ\uf720ﾎﯷᡞ\uf72bﾋ﯁ᡚ\uf729ﾓ\ufbd2ᡉ\uf72aﾉﯫᡟ\uf720ﾍ\ufbcbᡖ\uf735ﾓ").intern(), m2388("ﯥᡞ\uf731\uffdfﯶᡂ\uf735ﾚﮢᡎ\uf737ﾖ﮸\u181b").intern() + String.valueOf(uri));
        String str = uri.getPath().split(m2388("ﮭ").intern())[2];
        boolean equals = m2388("ﯡᡓ\uf720ﾜﯩ\u187d\uf737ﾚﯳᡎ\uf720ﾑﯡᡂ").intern().equals(str);
        String intern = m2388("ﯶᡉ\uf730ﾚ").intern();
        String intern2 = m2388("ﯤᡚ\uf729ﾌﯧ").intern();
        if (equals) {
            return com.bytedance.sdk.openadsdk.core.c.a.a().a(uri.getQueryParameter(m2388("ﯰᡒ\uf731").intern())) ? intern : intern2;
        } else if (m2388("ﯫᡈ\uf716ﾖﯮᡞ\uf72bﾋ").intern().equals(str)) {
            return com.bytedance.sdk.openadsdk.core.c.a.a().b() ? intern : intern2;
        } else {
            if (m2388("ﯯᡚ\uf73dﾭﯫᡏ").intern().equals(str)) {
                return com.bytedance.sdk.openadsdk.core.c.a.a().c();
            }
            return null;
        }
    }
}
