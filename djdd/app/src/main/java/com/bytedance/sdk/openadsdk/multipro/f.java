package com.bytedance.sdk.openadsdk.multipro;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.a.b;
import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.bytedance.sdk.openadsdk.multipro.d.c;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: TTProviderManager.java */
/* loaded from: classes.dex */
public class f implements a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f3461a;

    /* renamed from: b  reason: collision with root package name */
    private static WeakReference<Context> f3462b;

    /* renamed from: c  reason: collision with root package name */
    private static List<a> f3463c = Collections.synchronizedList(new ArrayList());

    static {
        f3463c.add(new c());
        f3463c.add(new b());
        f3463c.add(new com.bytedance.sdk.openadsdk.multipro.c.b());
        f3463c.add(new a());
        for (a aVar : f3463c) {
            aVar.b();
        }
    }

    private f() {
    }

    public static f b(Context context) {
        if (context != null) {
            f3462b = new WeakReference<>(StubApp.getOrigApplicationContext(context.getApplicationContext()));
        }
        if (f3461a == null) {
            synchronized (f.class) {
                if (f3461a == null) {
                    f3461a = new f();
                }
            }
        }
        return f3461a;
    }

    private boolean c(Uri uri) {
        return true;
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَََِِّّّّْْٟٕٕٟٕٜٓٛٗٝٝ٘ٔٓٙٔٛٝٓٓ  reason: not valid java name and contains not printable characters */
    private static String m2397(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19627));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42860));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَِِِْٜٖٜٕٜٗٚٚٔٝٙٓٞٙٓٔ٘ٝٛٛٓٔٓٙٙٔ  reason: not valid java name and contains not printable characters */
    private static int m2398(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1922889077;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    @g0
    public String a() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        for (a aVar : f3463c) {
            aVar.a(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        try {
            a b2 = b(uri);
            if (b2 != null) {
                return b2.a(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable th) {
            s.a(m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern(), m2397("鍴䲖ꜜﾍ錦䳝꜅ﾛ錬䳙Ꝍﾎ錼䳎ꜞﾆ鍩䳎ꜞﾍ錦䳙ꝑￂ").intern(), th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(@g0 Uri uri) {
        try {
            a b2 = b(uri);
            if (b2 != null) {
                return b2.a(uri);
            }
            return null;
        } catch (Throwable th) {
            s.a(m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern(), m2397("鍴䲖ꜜﾍ錦䳝꜅ﾛ錬䳙Ꝍﾘ錬䳟Ꜹﾆ錹䳎Ꝍﾚ錻䳙꜃ﾍ鍴䲖").intern(), th);
            return null;
        }
    }

    private a b(Uri uri) {
        if (uri == null) {
            return null;
        }
        boolean c2 = c(uri);
        String intern = m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern();
        if (!c2) {
            s.b(intern, m2397("錼䳙꜅\uffdf錠䳘Ꝍﾚ錻䳙꜃ﾍ鍸").intern());
            return null;
        }
        String[] split = uri.getPath().split(m2397("鍦").intern());
        if (split.length < 2) {
            s.b(intern, m2397("錼䳙꜅\uffdf錠䳘Ꝍﾚ錻䳙꜃ﾍ鍻").intern());
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            s.b(intern, m2397("錼䳙꜅\uffdf錠䳘Ꝍﾚ錻䳙꜃ﾍ鍺").intern());
            return null;
        }
        for (a aVar : f3463c) {
            if (str.equals(aVar.a())) {
                return aVar;
            }
        }
        s.b(intern, m2397("錼䳙꜅\uffdf錠䳘Ꝍﾚ錻䳙꜃ﾍ鍽").intern());
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(@g0 Uri uri, @h0 ContentValues contentValues) {
        try {
            a b2 = b(uri);
            if (b2 != null) {
                return b2.a(uri, contentValues);
            }
            return null;
        } catch (Throwable th) {
            s.a(m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern(), m2397("鍴䲖ꜜﾍ錦䳝꜅ﾛ錬䳙Ꝍﾖ錧䳘꜉ﾍ錽䲋꜉ﾍ錻䳄ꜞￂ鍴").intern(), th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        try {
            a b2 = b(uri);
            if (b2 != null) {
                return b2.a(uri, str, strArr);
            }
            return 0;
        } catch (Throwable th) {
            s.a(m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern(), m2397("鍴䲖ꜜﾍ錦䳝꜅ﾛ錬䳙Ꝍﾛ錬䳇꜉ﾋ錬䲋꜉ﾍ錻䳄ꜞￂ鍴").intern(), th);
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        try {
            a b2 = b(uri);
            if (b2 != null) {
                return b2.a(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable th) {
            s.a(m2397("錝䳿Ꜽﾍ錦䳝꜅ﾛ錬䳙꜡ﾞ錧䳊꜋ﾚ錻").intern(), m2397("鍴䲖ꜜﾍ錦䳝꜅ﾛ錬䳙Ꝍﾊ錹䳏꜍ﾋ錬䲋꜉ﾍ錻䳄ꜞￂ鍴").intern(), th);
            return 0;
        }
    }
}
