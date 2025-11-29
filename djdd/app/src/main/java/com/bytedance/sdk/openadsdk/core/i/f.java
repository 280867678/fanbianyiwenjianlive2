package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.c;
import com.bytedance.sdk.openadsdk.utils.d;
import com.bytedance.sdk.openadsdk.utils.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProcessPushHelper.java */
/* loaded from: classes.dex */
public class f implements Runnable {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b  reason: collision with root package name */
    private static volatile f f2247b;

    /* renamed from: a  reason: collision with root package name */
    private final Executor f2248a = Executors.newSingleThreadExecutor();

    private f() {
    }

    public static f a() {
        if (f2247b == null) {
            synchronized (i.class) {
                if (f2247b == null) {
                    f2247b = new f();
                }
            }
        }
        return f2247b;
    }

    private JSONObject c() {
        c a2 = d.a(n.a());
        if (a2 == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m1411("⍓惇\uf820ﾖ⍋惓\uf830ﾚ").intern(), a2.f3496a);
            jSONObject.put(m1411("⍓惉\uf83aﾘ⍖惒\uf821ﾛ⍚").intern(), a2.f3497b);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean d() {
        return TextUtils.isEmpty(h.b().d());
    }

    /* renamed from: ًًًًًًٌٍٍََُِّْْٖٕٜٕٜٟٜٟٕٖٗٗٔٗٔٝٚٙٓ٘ٛٔٚٗ  reason: not valid java name and contains not printable characters */
    private static String m1411(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9023));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24742));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63572));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍَََُّّّّْْْٕٖٜٕٟٕ٘ٛٙٛٝٚٗٚٞٓٚٞٙٝٚٗٗٞٙٙٝ  reason: not valid java name and contains not printable characters */
    private static int m1412(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1816606285);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        Executor executor = this.f2248a;
        if (executor != null) {
            executor.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String intern = m1411("⍌惖\uf80bﾏ⍊惕\uf83cﾠ⍋惏\uf839ﾚ").intern();
        if (!d()) {
            try {
                wait(1000L);
            } catch (Exception unused) {
            }
            List<g> J = n.h().J();
            if (J != null) {
                for (int i2 = 0; i2 < J.size(); i2++) {
                    g gVar = J.get(i2);
                    if (gVar != null) {
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!(gVar.f2250b == null || gVar.f2251c == null || currentTimeMillis - a.a(intern, gVar.f2251c, 0L) <= gVar.f2252d * 1000)) {
                                a.a(intern, gVar.f2251c, Long.valueOf(currentTimeMillis));
                                Intent intent = new Intent();
                                intent.setAction(gVar.f2249a);
                                intent.setPackage(gVar.f2251c);
                                n.a().startService(intent);
                                a(gVar, 1);
                            }
                        } catch (Throwable unused2) {
                            a(gVar, 0);
                        }
                    }
                }
            }
        }
    }

    private String b(g gVar, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1411("⍈惍\uf80bﾌ⍋惇\uf820ﾊ⍌").intern(), i2);
            jSONObject.put(m1411("⍞惖\uf824ﾠ⍖惂").intern(), h.b().d());
            jSONObject.put(m1411("⍏惇\uf837ﾔ⍞惁\uf831ﾠ⍑惇\uf839ﾚ").intern(), af.d());
            jSONObject.put(m1411("⍘惃\uf83b").intern(), c());
            jSONObject.put(m1411("⍞惂\uf80bﾌ⍛惍\uf80bﾉ⍚惔\uf827ﾖ⍐惈").intern(), m1411("⌍悈\uf863\uffd1⌊悈\uf860").intern());
            jSONObject.put(m1411("⍐惕").intern(), 1);
            String intern = m1411("⍐惕\uf80bﾉ⍚惔\uf827ﾖ⍐惈").intern();
            jSONObject.put(intern, Build.VERSION.RELEASE + "");
            jSONObject.put(m1411("⍖惖").intern(), i.a(true));
            jSONObject.put(m1411("⍊惇").intern(), af.a());
            jSONObject.put(m1411("⍉惃\uf83aﾛ⍐惔").intern(), Build.MANUFACTURER);
            jSONObject.put(m1411("⍒惉\uf830ﾚ⍓").intern(), Build.MODEL);
            jSONObject.put(m1411("⍞惂\uf80bﾏ⍞情\uf83fﾞ⍘惃\uf80bﾑ⍞惋\uf831").intern(), gVar.f2251c);
            jSONObject.put(m1411("⍞情\uf820ﾖ⍐惈").intern(), gVar.f2249a);
            jSONObject.put(m1411("⍌惃\uf826ﾉ⍖情\uf831").intern(), gVar.f2250b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    public void a(g gVar, int i2) {
        com.bytedance.sdk.openadsdk.f.a.d dVar = new com.bytedance.sdk.openadsdk.f.a.d();
        dVar.b(b(gVar, i2));
        dVar.a(m1411("⍈惍\uf80bﾌ⍋惇\uf820ﾊ⍌").intern());
        dVar.e(m1411("⌍悈\uf863\uffd1⌊悈\uf860").intern());
        dVar.c(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.f.a.a().m(dVar);
    }
}
