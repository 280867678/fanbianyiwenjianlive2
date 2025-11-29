package com.bytedance.embed_device_register;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_device_register.g;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: c  reason: collision with root package name */
    private static final String f1277c = i.class.getSimpleName() + m566("鶗").intern();

    /* renamed from: d  reason: collision with root package name */
    private static volatile i f1278d;

    /* renamed from: a  reason: collision with root package name */
    private c f1279a;

    /* renamed from: b  reason: collision with root package name */
    private g.c f1280b;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SharedPreferences f1281a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f1282b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f1283c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.embed_device_register.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0057a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h f1285a;

            RunnableC0057a(h hVar) {
                this.f1285a = hVar;
            }

            /* renamed from: ٍَُُِِّّّْْْٕٜٖٜٟٕٟٜٟٜٛٙٚٞٝٞٔٗٙٔٛٚٞٞٞٞٚٙ  reason: not valid java name and contains not printable characters */
            private static String m569(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34092));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55526));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 3456));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٍَُُُِّْْٜٕٖٕٖٟٕٕٜٖٖٕٛٙٛٔٗٓ٘ٙٛٝ٘ٓٗ٘ٚٚ  reason: not valid java name and contains not printable characters */
            private static int m570(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1352584522);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.f1279a = (c) this.f1285a.f1276a;
                com.bytedance.embed_device_register.c.a(m569("蕸\ud894\u0de1ﾜ蕇\ud883ෲﾻ蕞").intern(), i.f1277c + m569("蕙\ud896\u0de4ﾞ蕘\ud883ය\uffdf").intern() + i.this.f1279a.a());
                if (i.this.f1280b != null) {
                    i.this.f1280b.a(i.this.f1279a);
                }
            }
        }

        a(SharedPreferences sharedPreferences, h hVar, Context context) {
            this.f1281a = sharedPreferences;
            this.f1282b = hVar;
            this.f1283c = context;
        }

        private void a(h<c> hVar) {
            if (hVar.f1276a != null) {
                d.a(new RunnableC0057a(hVar));
            }
        }

        /* renamed from: ًًٌٌٌَُُِّّّْْْْٜٟٖٕٜٖٚٗٗ٘ٛ٘ٝٝٛٝٙٝٞٝٝٛٚٔ  reason: not valid java name and contains not printable characters */
        private static String m567(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27257));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60964));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 65211));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍَُِّْٕٖٕٟٕٜٟٕٟٛ٘ٓٔ٘ٗ٘ٓٗ٘ٓٙٞ٘ٛٗٝٝ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m568(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2083691057;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.embed_device_register.i$c] */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, com.bytedance.embed_device_register.i$c] */
        /* JADX WARN: Unknown variable types count: 2 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r14 = this;
                android.content.SharedPreferences r0 = r14.f1281a
                java.lang.String r1 = ""
                java.lang.String r2 = "樖\uee45ﻒﾛ樦\uee5cﻒﾞ樖\uee49ﻒﾠ樋\uee41ﻊﾶ樝"
                java.lang.String r2 = m567(r2)
                java.lang.String r2 = r2.intern()
                java.lang.String r0 = r0.getString(r2, r1)
                boolean r3 = android.text.TextUtils.isEmpty(r0)
                if (r3 == 0) goto L_0x002d
                java.util.UUID r0 = java.util.UUID.randomUUID()
                java.lang.String r0 = r0.toString()
                android.content.SharedPreferences r3 = r14.f1281a
                android.content.SharedPreferences$Editor r3 = r3.edit()
                android.content.SharedPreferences$Editor r2 = r3.putString(r2, r0)
                r2.apply()
            L_0x002d:
                r8 = r0
                android.content.SharedPreferences r0 = r14.f1281a
                r2 = 0
                java.lang.String r3 = "樖\uee45ﻒﾛ樦\uee5cﻒﾞ樖\uee49ﻒﾠ樈\uee51ﻞﾍ樀\uee7cﻒﾞ樖\uee49ﻒﾫ樐\uee49ﻞﾌ"
                java.lang.String r3 = m567(r3)
                java.lang.String r3 = r3.intern()
                int r0 = r0.getInt(r3, r2)
                android.content.SharedPreferences r2 = r14.f1281a
                java.lang.String r13 = "樖\uee45ﻒﾛ樦\uee5cﻒﾞ樖\uee49ﻒﾠ樕\uee45ﻈﾋ横\uee51ﻘﾜ樜\uee57ﻈﾮ樌\uee41ﻉﾆ樶\uee45ﻒﾛ"
                java.lang.String r13 = m567(r13)
                java.lang.String r13 = r13.intern()
                java.lang.String r1 = r2.getString(r13, r1)
                com.bytedance.embed_device_register.i$c r1 = com.bytedance.embed_device_register.i.c.a(r1)
                java.lang.String r2 = "樭\uee56ﻚﾜ樒\uee41ﻉﾻ樋"
                java.lang.String r2 = m567(r2)
                java.lang.String r2 = r2.intern()
                if (r1 == 0) goto L_0x0093
                boolean r4 = r1.c()
                if (r4 == 0) goto L_0x0093
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = com.bytedance.embed_device_register.i.b()
                r4.append(r5)
                java.lang.String r5 = "樟\uee56ﻔﾒ樳\uee57ﻔﾑ橗\uee4dﻈﾰ樘\uee4dﻟﾩ樘\uee48ﻒﾛ橑\uee0dﺆﾋ樋\uee51ﻞￓ橙\uee4bﻚﾖ樝\uee19"
                java.lang.String r5 = m567(r5)
                java.lang.String r5 = r5.intern()
                r4.append(r5)
                java.lang.String r5 = r1.a()
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                com.bytedance.embed_device_register.c.a(r2, r4)
                com.bytedance.embed_device_register.h r4 = r14.f1282b
                r4.f1276a = r1
                r14.a(r4)
            L_0x0093:
                long r4 = android.os.SystemClock.elapsedRealtime()
                com.bytedance.embed_device_register.i$b r1 = new com.bytedance.embed_device_register.i$b
                android.content.Context r6 = r14.f1283c
                r1.<init>(r6)
                long r6 = android.os.SystemClock.elapsedRealtime()
                long r11 = r6 - r4
                android.content.SharedPreferences r4 = r14.f1281a
                android.content.SharedPreferences$Editor r4 = r4.edit()
                int r0 = r0 + 1
                android.content.SharedPreferences$Editor r0 = r4.putInt(r3, r0)
                r0.apply()
                java.lang.String r0 = r1.f1294b
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L_0x0109
                long r9 = java.lang.System.currentTimeMillis()
                com.bytedance.embed_device_register.i$c r0 = new com.bytedance.embed_device_register.i$c
                java.lang.String r4 = r1.f1293a
                java.lang.String r5 = r1.f1294b
                java.lang.String r6 = r1.f1295c
                java.lang.String r7 = r1.f1296d
                r3 = r0
                r3.<init>(r4, r5, r6, r7, r8, r9, r11)
                android.content.SharedPreferences r1 = r14.f1281a
                android.content.SharedPreferences$Editor r1 = r1.edit()
                java.lang.String r3 = r0.a()
                android.content.SharedPreferences$Editor r1 = r1.putString(r13, r3)
                r1.apply()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r3 = com.bytedance.embed_device_register.i.b()
                r1.append(r3)
                java.lang.String r3 = "樊\uee45ﻍﾚ樶\uee45ﻒﾛ橄"
                java.lang.String r3 = m567(r3)
                java.lang.String r3 = r3.intern()
                r1.append(r3)
                java.lang.String r3 = r0.a()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                com.bytedance.embed_device_register.c.a(r2, r1)
                com.bytedance.embed_device_register.h r1 = r14.f1282b
                r1.f1276a = r0
            L_0x0109:
                com.bytedance.embed_device_register.h r0 = r14.f1282b
                r14.a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embed_device_register.i.a.run():void");
        }
    }

    @SuppressLint({"PrivateApi"})
    /* loaded from: classes.dex */
    static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static Object f1287e;

        /* renamed from: f  reason: collision with root package name */
        private static Class<?> f1288f;

        /* renamed from: g  reason: collision with root package name */
        private static Method f1289g;

        /* renamed from: h  reason: collision with root package name */
        private static Method f1290h;

        /* renamed from: i  reason: collision with root package name */
        private static Method f1291i;

        /* renamed from: j  reason: collision with root package name */
        private static Method f1292j;

        /* renamed from: a  reason: collision with root package name */
        final String f1293a;

        /* renamed from: b  reason: collision with root package name */
        final String f1294b;

        /* renamed from: c  reason: collision with root package name */
        final String f1295c;

        /* renamed from: d  reason: collision with root package name */
        final String f1296d;

        static {
            try {
                f1288f = Class.forName(m571("ဢ帧\uf264\uffd1ဠ带\uf26dﾍီ帡\uf26d\uffd1ဨ帬\uf227ﾖာ常\uf265\uffd1ဈ帬\uf259ﾍီ帾\uf260ﾛဤ帺\uf240ﾒေ帤").intern());
                f1287e = f1288f.newInstance();
                f1289g = f1288f.getMethod(m571("ဦ席\uf27dﾪစ币\uf24d").intern(), Context.class);
                f1290h = f1288f.getMethod(m571("ဦ席\uf27dﾰက币\uf24d").intern(), Context.class);
                f1291i = f1288f.getMethod(m571("ဦ席\uf27dﾩက币\uf24d").intern(), Context.class);
                f1292j = f1288f.getMethod(m571("ဦ席\uf27dﾾက币\uf24d").intern(), Context.class);
                String intern = m571("ပ帺\uf268ﾜဪ席\uf27bﾻဳ").intern();
                com.bytedance.embed_device_register.c.a(intern, i.f1277c + m571("ီ帩\uf260ﾛၼ").intern() + f1290h + m571("ၡ帽\uf26dﾖဥ幵").intern() + f1289g);
            } catch (Exception e2) {
                com.bytedance.embed_device_register.c.b(i.f1277c + m571("ဈ帬\uf26cﾑဵ帡\uf26fﾖဤ帺\uf244ﾞု帩\uf26eﾚဳ").intern(), m571("ဳ席\uf26fﾓဤ師\uf27d\uffdfဤ帰\uf26aﾚေ帼\uf260ﾐု幩").intern(), e2);
            }
        }

        b(Context context) {
            this.f1293a = a(context, f1289g);
            this.f1294b = a(context, f1290h);
            this.f1295c = a(context, f1291i);
            this.f1296d = a(context, f1292j);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static boolean a() {
            return (f1288f == null || f1287e == null) ? false : true;
        }

        /* renamed from: ًًًٌٌٍٍَُُُِْْْْٖٖٕٕٟٖٜٝٞٝٙٗٚٚٙٝٔٗ٘ٝٚٗٝٛ  reason: not valid java name and contains not printable characters */
        private static String m571(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4161));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24136));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61961));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍٍََّّْْْٜٜٟٖٖٖٙٝٛ٘ٗٞٔٙٚٛٚٗٔٗٗٞٔٛٛ  reason: not valid java name and contains not printable characters */
        private static int m572(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1392746451);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        private static String a(Context context, Method method) {
            Object obj = f1287e;
            if (obj == null || method == null) {
                return null;
            }
            try {
                Object invoke = method.invoke(obj, context);
                if (invoke != null) {
                    return (String) invoke;
                }
                return null;
            } catch (Exception e2) {
                com.bytedance.embed_device_register.c.b(i.f1277c + m571("ဈ帬\uf26cﾑဵ帡\uf26fﾖဤ帺\uf244ﾞု帩\uf26eﾚဳ").intern(), m571("ဨ带\uf27fﾐဪ席\uf229ﾚ္師\uf26cﾏဵ帡\uf266ﾑၠ").intern(), e2);
                return null;
            }
        }
    }

    private i(Context context, SharedPreferences sharedPreferences) {
        if (context != null && b.a()) {
            d.a(new a(sharedPreferences, new h(), StubApp.getOrigApplicationContext(context.getApplicationContext())));
        }
    }

    /* renamed from: ًٌٍٍٍٍََُُُُِّّْٖٕٖٜٖٟٟٜٜٟٗٛٗٗٓٔٙٗٓٝٙٗٓ٘  reason: not valid java name and contains not printable characters */
    private static int m565(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1734628922;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَّْٖٕٟٕٕٕٕٖٜٕٕٞٛٝٝٛٔٔ٘ٙٚٔٔٔٞٛٞٞٓٚٚٝ  reason: not valid java name and contains not printable characters */
    private static String m566(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40372));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26300));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34681));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(Context context, SharedPreferences sharedPreferences) {
        com.bytedance.embed_device_register.c.a(m566("鷠曎蜘ﾜ鷟曙蜋ﾻ鷆").intern(), f1277c + m566("鷝曒蜐ﾋ鶎暜").intern());
        b(context, sharedPreferences);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i b(Context context, SharedPreferences sharedPreferences) {
        if (f1278d == null) {
            synchronized (i.class) {
                if (f1278d == null) {
                    f1278d = new i(context, sharedPreferences);
                }
            }
        }
        return f1278d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g.c cVar) {
        this.f1280b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public c a() {
        return this.f1279a;
    }

    /* loaded from: classes.dex */
    static final class c {

        /* renamed from: a  reason: collision with root package name */
        final String f1297a;

        /* renamed from: b  reason: collision with root package name */
        final String f1298b;

        /* renamed from: c  reason: collision with root package name */
        final String f1299c;

        /* renamed from: d  reason: collision with root package name */
        final String f1300d;

        /* renamed from: e  reason: collision with root package name */
        final String f1301e;

        /* renamed from: f  reason: collision with root package name */
        final long f1302f;

        /* renamed from: g  reason: collision with root package name */
        private final long f1303g;

        c(String str, String str2, String str3, String str4, String str5, long j2, long j3) {
            this.f1297a = str;
            this.f1298b = str2;
            this.f1299c = str3;
            this.f1300d = str4;
            this.f1301e = str5;
            this.f1302f = j2;
            this.f1303g = j3;
        }

        @Nullable
        static c a(@Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new c(jSONObject.optString(m574("홑诇➣ﾛ").intern(), ""), jSONObject.optString(m574("홋诂➣ﾛ").intern(), ""), jSONObject.optString(m574("홒诂➣ﾛ").intern(), ""), jSONObject.optString(m574("홅诂➣ﾛ").intern(), ""), jSONObject.optString(m574("홖识➻ﾠ홍诇").intern(), ""), jSONObject.optLong(m574("홈诂➹ﾋ홻诐➿ﾜ홇识➹ﾌ홻诒➿ﾚ홖诚➕ﾐ홅诊➮ﾠ홐诊➧ﾚ").intern(), -1L), jSONObject.optLong(m574("홐诂➡ﾚ홻诎➹").intern(), -1L));
            } catch (JSONException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        /* renamed from: ٌٍٍٍٍٍَََِّّْْٜٕٜٜٟٖٜ٘ٛٚٙٚ٘ٞٔٞٞٔٚٞٓٝٚٝٛٚ  reason: not valid java name and contains not printable characters */
        private static int m573(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2135812664;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍَُِِّّّّٖٟٖٟٟٜٓٓٙٔ٘ٚٞٝٛٙٞٙٚٚٝٚٝٚٝ  reason: not valid java name and contains not printable characters */
        private static String m574(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54820));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35747));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10186));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Map<String, String> b() {
            HashMap hashMap = new HashMap();
            d.a(hashMap, m574("홍诇").intern(), this.f1298b);
            d.a(hashMap, m574("홑诇➣ﾛ").intern(), this.f1297a);
            d.a(hashMap, m574("홐诂➡ﾚ홻诎➹").intern(), String.valueOf(this.f1303g));
            d.a(hashMap, m574("홖识➻ﾠ홍诇").intern(), this.f1301e);
            return hashMap;
        }

        boolean c() {
            return !TextUtils.isEmpty(this.f1298b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m574("홑诇➣ﾛ").intern(), this.f1297a);
                jSONObject.put(m574("홋诂➣ﾛ").intern(), this.f1298b);
                jSONObject.put(m574("홒诂➣ﾛ").intern(), this.f1299c);
                jSONObject.put(m574("홅诂➣ﾛ").intern(), this.f1300d);
                jSONObject.put(m574("홖识➻ﾠ홍诇").intern(), this.f1301e);
                jSONObject.put(m574("홈诂➹ﾋ홻诐➿ﾜ홇识➹ﾌ홻诒➿ﾚ홖诚➕ﾐ홅诊➮ﾠ홐诊➧ﾚ").intern(), this.f1302f);
                jSONObject.put(m574("홐诂➡ﾚ홻诎➹").intern(), this.f1303g);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject.toString();
        }
    }
}
