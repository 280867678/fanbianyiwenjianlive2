package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embed_device_register.e;
import com.bytedance.embed_device_register.i;
import com.bytedance.embedapplog.IOaidObserver;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static IOaidObserver f1268c;

    /* renamed from: a  reason: collision with root package name */
    private static final String f1266a = g.class.getSimpleName() + m554("횤").intern();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, String> f1267b = null;

    /* renamed from: d  reason: collision with root package name */
    private static final f f1269d = new a();

    /* loaded from: classes.dex */
    static class a implements f {
        a() {
        }

        /* renamed from: ًٌٌٌٍٍٍََُِّّْٟٜٕٖٜٟٖٟٙٚٝ٘ٔٔٗٓٓٚ٘ٚٙ٘ٞٙٝٝ  reason: not valid java name and contains not printable characters */
        private static String m555(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13691));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64093));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7570));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌََََََُِِّّّْْْٜٕٕٟٜٜٖٟٖٟٙٚٚٔٔٗٗٛٞٗ  reason: not valid java name and contains not printable characters */
        private static int m556(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1451561224;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.embed_device_register.f
        public void a(Map<String, String> map) {
            Map unused = g.f1267b = map;
            g.b(new IOaidObserver.Oaid(map.get(m555("㔒塀").intern())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements c<e.c> {

        /* renamed from: a  reason: collision with root package name */
        private final h<e.c> f1270a;

        /* renamed from: b  reason: collision with root package name */
        private final CountDownLatch f1271b;

        /* renamed from: c  reason: collision with root package name */
        private final f f1272c;

        b(h<e.c> hVar, CountDownLatch countDownLatch, f fVar) {
            this.f1270a = hVar;
            this.f1271b = countDownLatch;
            this.f1272c = fVar;
        }

        /* renamed from: ًًًًٌٍٍٍٍُُُّّّْٕٟٕٖٟٜٟٖٜٝٗٚٔٝٛٗٚٔٛٓٝٚ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m557(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25475));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44454));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19457));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍَُّْْْٖٖٖٜٟٜٕٜٛٗٞٚٓٝٙٞٓٔٚٗٙ٘ٚٔٞٛٙ٘ٔٝ  reason: not valid java name and contains not printable characters */
        private static int m558(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1215246991;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(e.c cVar) {
            Map<String, String> a2;
            this.f1270a.f1276a = cVar;
            if (!(cVar == 0 || (a2 = cVar.a()) == null)) {
                this.f1272c.a(a2);
            }
            this.f1271b.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface c<T> {
        /* renamed from: ًًٌٌٌٍٍٍٍَََِِِّّّّْْٜٕٕٜٟٜٟٕٛ٘ٚٙٙ٘٘ٚ٘ٚٚ  reason: not valid java name and contains not printable characters */
        private static int m559(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1299279525;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍُُِِْٖٕٖٕٟٜٖٖٟٖٟٟٔٓٓٚ٘ٓٗٙٞٚٛٙٚٓٞٗ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m560(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59947));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34402));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3657));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d implements c<i.c> {

        /* renamed from: a  reason: collision with root package name */
        private final h<i.c> f1273a;

        /* renamed from: b  reason: collision with root package name */
        private final CountDownLatch f1274b;

        /* renamed from: c  reason: collision with root package name */
        private final f f1275c;

        d(h<i.c> hVar, CountDownLatch countDownLatch, f fVar) {
            this.f1273a = hVar;
            this.f1274b = countDownLatch;
            this.f1275c = fVar;
        }

        /* renamed from: ًٌٍٍِِِْْٜٖٖٕٟٖٕٟٔٔٝٚٗٞٝٓٓٛٙ٘ٛٚٚٝٓٗٔٙ٘ٛٗ  reason: not valid java name and contains not printable characters */
        private static int m561(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 585267895;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌَََُِِِّٕٜٖٕٜٖٜٖٜٟٜٚٔٝٛٚ٘ٗٞٙٞٚٙٛٔٔٔٙٛ  reason: not valid java name and contains not printable characters */
        private static String m562(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42275));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19388));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37886));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(i.c cVar) {
            Map<String, String> b2;
            this.f1273a.f1276a = cVar;
            if (!(cVar == 0 || (b2 = cVar.b()) == null)) {
                this.f1275c.a(b2);
            }
            this.f1274b.countDown();
        }
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @WorkerThread
    public static Map<String, String> b(Context context, SharedPreferences sharedPreferences) {
        Map<String, String> map;
        i.c d2 = d(context, sharedPreferences);
        if (d2 != null) {
            map = d2.b();
        } else {
            e.c c2 = c(context, sharedPreferences);
            map = c2 != null ? c2.a() : null;
        }
        com.bytedance.embed_device_register.c.a(m554("훓䁞氍ﾜ훬䁉氞ﾻ훵").intern(), m554("훈䁍氅ﾛ횤䁋氉ﾋ훈䁍氅ﾛ횧䁞氉ﾌ훲䁀氘ￂ").intern() + map);
        f1267b = map;
        return map;
    }

    @Nullable
    @WorkerThread
    private static e.c c(Context context, SharedPreferences sharedPreferences) {
        String intern = m554("훓䁞氍ﾜ훬䁉氞ﾻ훵").intern();
        com.bytedance.embed_device_register.c.a(intern, f1266a + m554("훠䁉氘ﾷ훲䁍氛ﾚ훮䁣氍ﾖ훣䀖汌").intern());
        String str = null;
        if (context == null || sharedPreferences == null || !e.a(context)) {
            return null;
        }
        e b2 = e.b(context, sharedPreferences);
        e.c a2 = b2.a();
        if (a2 != null) {
            com.bytedance.embed_device_register.c.a(intern, f1266a + m554("훠䁉氘ﾷ훲䁍氛ﾚ훮䁣氍ﾖ훣䀖汌ﾍ훢䁘氙ﾍ훩䀌氏ﾞ훤䁄氉ￂ").intern() + a2.b());
            return a2;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        h hVar = new h();
        b2.a(new b(hVar, countDownLatch, f1269d));
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f1266a);
        sb.append(m554("훠䁉氘ﾷ훲䁍氛ﾚ훮䁣氍ﾖ훣䀖汌ﾍ훢䁘氙ﾍ훩䀌氛ﾞ훮䁘氉ﾛ횺").intern());
        T t = hVar.f1276a;
        if (t != 0) {
            str = ((e.c) t).b();
        }
        sb.append(str);
        com.bytedance.embed_device_register.c.a(intern, sb.toString());
        return (e.c) hVar.f1276a;
    }

    @Nullable
    @WorkerThread
    private static i.c d(Context context, SharedPreferences sharedPreferences) {
        String intern = m554("훓䁞氍ﾜ훬䁉氞ﾻ훵").intern();
        com.bytedance.embed_device_register.c.a(intern, f1266a + m554("훠䁉氘ﾧ훪䁣氍ﾖ훣䀖汌").intern());
        String str = null;
        if (context == null || sharedPreferences == null || !i.b.a()) {
            return null;
        }
        i b2 = i.b(context, sharedPreferences);
        i.c a2 = b2.a();
        if (a2 != null) {
            com.bytedance.embed_device_register.c.a(intern, f1266a + m554("훠䁉氘ﾧ훪䁣氍ﾖ훣䀖汌ﾍ훢䁘氙ﾍ훩䀌氏ﾞ훤䁄氉ￂ").intern() + a2.a());
            return a2;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        h hVar = new h();
        b2.a(new d(hVar, countDownLatch, f1269d));
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f1266a);
        sb.append(m554("훠䁉氘ﾷ훲䁍氛ﾚ훮䁣氍ﾖ훣䀖汌ﾍ훢䁘氙ﾍ훩䀌氛ﾞ훮䁘氉ﾛ횺").intern());
        T t = hVar.f1276a;
        if (t != 0) {
            str = ((i.c) t).a();
        }
        sb.append(str);
        com.bytedance.embed_device_register.c.a(intern, sb.toString());
        return (i.c) hVar.f1276a;
    }

    /* renamed from: ًًٌٌٌٍٍَِّّّّْْْْْْٟٖٜٜٚٛٓٞٚٔٔٔٙٔٚٛٞٝٓٗ٘  reason: not valid java name and contains not printable characters */
    private static int m553(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1414536991);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍَََُُُِِِّّْٟٖٖٜٕٜٟٟٙٔٓٓ٘ٔٞٝٔٚٛٗٞٓٛٗٙ  reason: not valid java name and contains not printable characters */
    private static String m554(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54919));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16428));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27756));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AnyThread
    public static void a(Context context, SharedPreferences sharedPreferences) {
        e.a(context, sharedPreferences);
        i.a(context, sharedPreferences);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AnyThread
    public static void a(@Nullable IOaidObserver iOaidObserver) {
        f1268c = iOaidObserver;
        Map<String, String> map = f1267b;
        if (map != null) {
            b(new IOaidObserver.Oaid(map.get(m554("훮䁈").intern())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(@Nullable IOaidObserver.Oaid oaid) {
        IOaidObserver iOaidObserver;
        if (oaid != null && (iOaidObserver = f1268c) != null) {
            iOaidObserver.onOaidLoaded(oaid);
        }
    }
}
