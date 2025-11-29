package com.bytedance.sdk.openadsdk.h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.h.a.b;
import com.bytedance.sdk.openadsdk.h.a.c;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Set;

/* compiled from: Proxy.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    static volatile b f3239a;

    /* renamed from: b  reason: collision with root package name */
    static volatile c f3240b;

    /* renamed from: d  reason: collision with root package name */
    public static volatile boolean f3242d;

    /* renamed from: f  reason: collision with root package name */
    static volatile boolean f3244f;

    /* renamed from: i  reason: collision with root package name */
    public static volatile Integer f3247i;

    /* renamed from: j  reason: collision with root package name */
    private static volatile com.bytedance.sdk.openadsdk.h.b.c f3248j;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: k  reason: collision with root package name */
    private static volatile Context f3249k;

    /* renamed from: c  reason: collision with root package name */
    public static final boolean f3241c = s.c();

    /* renamed from: e  reason: collision with root package name */
    static volatile boolean f3243e = true;

    /* renamed from: g  reason: collision with root package name */
    static volatile int f3245g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static volatile int f3246h = 3;

    public static Context a() {
        return f3249k;
    }

    public static void b(boolean z) {
        f3244f = z;
    }

    public static b c() {
        return f3239a;
    }

    public static void a(boolean z) {
        f3243e = z;
    }

    public static c b() {
        return f3240b;
    }

    public static void a(int i2) {
        f3245g = i2;
    }

    public static void a(c cVar, Context context) {
        if (cVar == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        f3249k = StubApp.getOrigApplicationContext(context.getApplicationContext());
        if (f3240b == null) {
            b bVar = f3239a;
            if (bVar == null || !bVar.f3162a.getAbsolutePath().equals(cVar.f3164a.getAbsolutePath())) {
                f3240b = cVar;
                f3248j = com.bytedance.sdk.openadsdk.h.b.c.a(context);
                f3240b.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.h.e.1
                    /* renamed from: ًًٌٌٌٌٌٍٍُِِِّْٕٜٟٜٜٟٔٝٙٓٓٞٗٚٔٙٝٗٔٞٔٝٔٓٔ  reason: not valid java name and contains not printable characters */
                    private static String m2193(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 57089));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 21143));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 61974));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًًٌٌٍٍُُُِِِِّْٟٟٟٕٜٛٙٔٔٛٞٛٗٞٚٞٗٝٙٛٔٝٔ  reason: not valid java name and contains not printable characters */
                    private static int m2194(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 351939561;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.bytedance.sdk.openadsdk.h.a.c.a
                    public void a(String str) {
                        if (e.f3241c) {
                            Log.i(m2193("\udf55勖\uf251ﾠ\udf51勅\uf259ﾧ\udf58勈\uf252ﾖ\udf72勼\uf25aﾍ\udf74勔\uf277ﾜ\udf69勲").intern(), m2193("\udf6f勲\uf261\uffdf\udf62勶\uf275ﾗ\udf64劷\uf275ﾍ\udf64勶\uf262ﾚ\udf65劭\uf236").intern() + str);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.h.a.c.a
                    public void a(Set<String> set) {
                        e.f3248j.a(set, 0);
                        if (e.f3241c) {
                            Log.i(m2193("\udf55勖\uf251ﾠ\udf51勅\uf259ﾧ\udf58勈\uf252ﾖ\udf72勼\uf25aﾍ\udf74勔\uf277ﾜ\udf69勲").intern(), m2193("\udf62勶\uf275ﾗ\udf64劷\uf270ﾖ\udf6d勲\uf236ﾍ\udf64勺\uf279ﾉ\udf64勳\uf23a\uffdf").intern() + set);
                        }
                    }
                });
                f a2 = f.a();
                a2.a(cVar);
                a2.a(f3248j);
                d c2 = d.c();
                c2.a(cVar);
                c2.a(f3248j);
                return;
            }
            throw new IllegalArgumentException("DiskLruCache 和 DiskCache 不能使用相同的目录");
        }
    }
}
