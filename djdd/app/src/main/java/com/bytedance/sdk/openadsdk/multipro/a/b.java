package com.bytedance.sdk.openadsdk.multipro.a;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.a;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DBMultiProviderImpl.java */
/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3362b = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Context f3363a;

    private boolean b(Uri uri) {
        boolean z = uri == null || TextUtils.isEmpty(uri.getPath());
        if (z) {
            s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("睾ꔽ熨ﾗ眦ꕣ熠\uffdf眶ꕲ熢\uffdf眪ꕳ燫ﾑ眶ꕬ熧ￂ睾").intern());
        }
        return z;
    }

    private Context c() {
        Context context = this.f3363a;
        return context == null ? n.a() : context;
    }

    /* renamed from: ًًٌٍٍٍََُُِّّّّّْْٕٜٕٟٖٚٚٗٙٝٔ٘ٛٚٝٙٚٙٙٞٗٗ  reason: not valid java name and contains not printable characters */
    private static String m2295(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30531));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42240));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29131));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌَُُِِِّْْْْْٖٟٜٜٕٔٚٙٔٔٔٚ٘ٓٝٞٞٙٛٚٞٓ٘  reason: not valid java name and contains not printable characters */
    private static int m2296(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1697944974);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    @g0
    public String a() {
        return m2295("眷ꕟ熯ﾝ").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.f3363a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("眲ꕵ熮ﾍ眺ꔺ燫").intern() + String.valueOf(uri));
        synchronized (f3362b) {
            if (b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split(m2295("睬").intern());
            if (split != null && split.length >= 4) {
                String str3 = split[2];
                String str4 = split[3];
                if (!m2295("眷ꕴ熤ﾏ眦ꕮ熸ﾛ眨ꔮ熯ﾝ").intern().equals(str3)) {
                    return null;
                }
                return e.a(c()).a().a(str4, strArr, str, strArr2, null, null, str2);
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(@g0 Uri uri) {
        s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("眤ꕥ熿ﾫ眺ꕰ熮ￅ督").intern() + String.valueOf(uri));
        synchronized (f3362b) {
            if (b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split(m2295("睬").intern());
            if (split != null && split.length >= 5) {
                String str = split[2];
                String str2 = split[3];
                String str3 = split[4];
                if (m2295("眷ꕴ熤ﾏ眦ꕮ熸ﾛ眨ꔮ熯ﾝ").intern().equals(str)) {
                    if (m2295("眦ꕸ熮ﾜ眐ꕑ熇").intern().equals(str3)) {
                        e.a(c()).a().a(uri.getQueryParameter(m2295("眰ꕱ熧").intern()));
                    } else if (m2295("眷ꕲ熪ﾑ眰ꕡ熨ﾋ眪ꕯ熥ﾽ眦ꕧ熢ﾑ").intern().equals(str3)) {
                        e.a(c()).a().a();
                    } else if (m2295("眷ꕲ熪ﾑ眰ꕡ熨ﾋ眪ꕯ熥ﾬ眦ꕴ熘ﾊ眠ꕣ熮ﾌ眰").intern().equals(str3)) {
                        e.a(c()).a().b();
                    } else if (m2295("眷ꕲ熪ﾑ眰ꕡ熨ﾋ眪ꕯ熥ﾺ眭ꕤ").intern().equals(str3)) {
                        e.a(c()).a().c();
                    }
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(@g0 Uri uri, @h0 ContentValues contentValues) {
        s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("眪ꕮ熸ﾚ眱ꕴ燱\uffdf").intern() + String.valueOf(uri));
        synchronized (f3362b) {
            if (b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split(m2295("睬").intern());
            if (split != null && split.length >= 4) {
                String str = split[2];
                String str2 = split[3];
                if (m2295("眷ꕴ熤ﾏ眦ꕮ熸ﾛ眨ꔮ熯ﾝ").intern().equals(str)) {
                    e.a(c()).a().a(str2, (String) null, contentValues);
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("眧ꕥ熧ﾚ眷ꕥ燱\uffdf").intern() + String.valueOf(uri));
        synchronized (f3362b) {
            if (b(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split(m2295("睬").intern());
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if (!m2295("眷ꕴ熤ﾏ眦ꕮ熸ﾛ眨ꔮ熯ﾝ").intern().equals(str2)) {
                    return 0;
                }
                return e.a(c()).a().a(str3, str, strArr);
            }
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        s.b(m2295("眇ꕂ熆ﾊ眯ꕴ熢ﾯ眱ꕯ熽ﾖ眧ꕥ熹ﾶ眮ꕰ熧").intern(), m2295("眶ꕰ熯ﾞ眷ꕥ燱\uffdf").intern() + String.valueOf(uri));
        synchronized (f3362b) {
            if (b(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split(m2295("睬").intern());
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if (!m2295("眷ꕴ熤ﾏ眦ꕮ熸ﾛ眨ꔮ熯ﾝ").intern().equals(str2)) {
                    return 0;
                }
                return e.a(c()).a().a(str3, contentValues, str, strArr);
            }
            return 0;
        }
    }
}
