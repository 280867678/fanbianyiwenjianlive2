package com.bytedance.sdk.openadsdk.multipro.d;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: SPMultiProviderImpl.java */
/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private Context f3458a;

    private Context c() {
        Context context = this.f3458a;
        return context == null ? n.a() : context;
    }

    /* renamed from: ٌٌٍٍَََُُِّّّّْٜٕٜٟٕٖٕٝٚٙٓٔٞٝٞ٘ٗ٘ٗٞٛٞٓٚٔ  reason: not valid java name and contains not printable characters */
    private static int m2393(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1596794769);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍُُُْْٖٜٜٜٖٖٟٟٗٝٞٚٗٓٝٛٛٚٞٔٚٓٞٞ٘ٙٙٗ٘ٔٚ  reason: not valid java name and contains not printable characters */
    private static String m2394(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42784));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44404));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63125));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    @g0
    public String a() {
        return m2394("Ꝕ괫\uf6e6ﾏ").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.f3458a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        Map<String, ?> b2;
        if (!uri.getPath().split(m2394("꜏").intern())[2].equals(m2394("ꝇ광\uf6e1ﾠꝁ괘\uf6f9").intern()) || (b2 = b.b(c(), uri.getQueryParameter(m2394("ꝓ괄\uf6caﾙꝉ괘\uf6f0ﾠꝎ괕\uf6f8ﾚ").intern()))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{m2394("ꝃ괁\uf6e7ﾌꝏ괆\uf6caﾑꝁ괙\uf6f0").intern(), m2394("ꝃ괁\uf6e7ﾌꝏ괆\uf6caﾋꝙ괄\uf6f0").intern(), m2394("ꝃ괁\uf6e7ﾌꝏ괆\uf6caﾉꝁ괘\uf6e0ﾚ").intern()});
        for (String str3 : b2.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            objArr[2] = b2.get(str3);
            if (objArr[2] instanceof Boolean) {
                objArr[1] = m2394("Ꝃ괛\uf6faﾓꝅ괕\uf6fb").intern();
            } else if (objArr[2] instanceof String) {
                objArr[1] = m2394("ꝓ관\uf6e7ﾖꝎ괓").intern();
            } else if (objArr[2] instanceof Integer) {
                objArr[1] = m2394("ꝉ괚\uf6e1").intern();
            } else if (objArr[2] instanceof Long) {
                objArr[1] = m2394("Ꝍ괛\uf6fbﾘ").intern();
            } else if (objArr[2] instanceof Float) {
                objArr[1] = m2394("Ꝇ괘\uf6faﾞꝔ").intern();
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(@g0 Uri uri) {
        String[] split = uri.getPath().split(m2394("꜏").intern());
        String str = split[2];
        String str2 = split[3];
        boolean equals = str.equals(m2394("ꝃ괛\uf6fbﾋꝁ괝\uf6fb").intern());
        String intern = m2394("ꝓ괄\uf6caﾙꝉ괘\uf6f0ﾠꝎ괕\uf6f8ﾚ").intern();
        if (equals) {
            return b.a(n.a(), uri.getQueryParameter(intern), str2) + "";
        }
        return "" + b.a(c(), uri.getQueryParameter(intern), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(@g0 Uri uri, @h0 ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String[] split = uri.getPath().split(m2394("꜏").intern());
        String str = split[2];
        String str2 = split[3];
        Object obj = contentValues.get(m2394("Ꝗ괕\uf6f9ﾊꝅ").intern());
        if (obj != null) {
            b.a(c(), uri.getQueryParameter(m2394("ꝓ괄\uf6caﾙꝉ괘\uf6f0ﾠꝎ괕\uf6f8ﾚ").intern()), str2, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        String[] split = uri.getPath().split(m2394("꜏").intern());
        boolean equals = split[2].equals(m2394("ꝃ괘\uf6f0ﾞꝎ").intern());
        String intern = m2394("ꝓ괄\uf6caﾙꝉ괘\uf6f0ﾠꝎ괕\uf6f8ﾚ").intern();
        if (equals) {
            b.a(c(), uri.getQueryParameter(intern));
            return 0;
        }
        String str2 = split[2];
        if (b.a(c(), uri.getQueryParameter(intern), str2)) {
            b.b(c(), uri.getQueryParameter(intern), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        a(uri, contentValues);
        return 0;
    }
}
