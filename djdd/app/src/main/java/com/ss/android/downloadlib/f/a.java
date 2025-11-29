package com.ss.android.downloadlib.f;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* compiled from: AntiHijackUtils.java */
/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AntiHijackUtils.java */
    /* renamed from: com.ss.android.downloadlib.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0136a {
        /* renamed from: ًًًًٌََََُُُِِّّّْْٕٕٟٜٕٙٝٛٝٗٝٓ٘ٙٚٙٓٞٞٝٞ  reason: not valid java name and contains not printable characters */
        private static int m4834(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 165798350;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍٍََََُُُِّْْْٜٜٟٟٟٕ٘ٔٚٞٗٚٛٗٛٛٚٔ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m4835(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59741));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32453));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9767));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AntiHijackUtils.java */
    /* loaded from: classes.dex */
    public static class b implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private Object f5734a;

        /* synthetic */ b(Object obj, C0136a aVar) {
            this(obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x0011, B:7:0x001a, B:8:0x0020, B:10:0x0024, B:12:0x002d, B:13:0x0036, B:15:0x003c, B:16:0x0043, B:18:0x0046, B:21:0x004b, B:23:0x0055, B:25:0x0065, B:27:0x0071, B:30:0x007e, B:31:0x0081, B:32:0x0084, B:35:0x008b, B:36:0x0091, B:38:0x0094, B:39:0x009f), top: B:42:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x0011, B:7:0x001a, B:8:0x0020, B:10:0x0024, B:12:0x002d, B:13:0x0036, B:15:0x003c, B:16:0x0043, B:18:0x0046, B:21:0x004b, B:23:0x0055, B:25:0x0065, B:27:0x0071, B:30:0x007e, B:31:0x0081, B:32:0x0084, B:35:0x008b, B:36:0x0091, B:38:0x0094, B:39:0x009f), top: B:42:0x0000 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.lang.Throwable a(java.lang.Throwable r8) {
            /*
                r7 = this;
                java.lang.StackTraceElement[] r0 = r8.getStackTrace()     // Catch: all -> 0x00a2
                boolean r1 = r8 instanceof java.lang.reflect.InvocationTargetException     // Catch: all -> 0x00a2
                if (r1 == 0) goto L_0x0020
                r1 = r8
                java.lang.reflect.InvocationTargetException r1 = (java.lang.reflect.InvocationTargetException) r1     // Catch: all -> 0x00a2
                java.lang.Throwable r2 = r1.getTargetException()     // Catch: all -> 0x00a2
                if (r2 == 0) goto L_0x001a
                java.lang.Throwable r8 = r1.getTargetException()     // Catch: all -> 0x00a2
                java.lang.StackTraceElement[] r0 = r8.getStackTrace()     // Catch: all -> 0x00a2
                goto L_0x003c
            L_0x001a:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: all -> 0x00a2
                r1.<init>()     // Catch: all -> 0x00a2
                goto L_0x003b
            L_0x0020:
                boolean r1 = r8 instanceof java.lang.reflect.UndeclaredThrowableException     // Catch: all -> 0x00a2
                if (r1 == 0) goto L_0x003c
                r1 = r8
                java.lang.reflect.UndeclaredThrowableException r1 = (java.lang.reflect.UndeclaredThrowableException) r1     // Catch: all -> 0x00a2
                java.lang.Throwable r2 = r1.getUndeclaredThrowable()     // Catch: all -> 0x00a2
                if (r2 == 0) goto L_0x0036
                java.lang.Throwable r8 = r1.getUndeclaredThrowable()     // Catch: all -> 0x00a2
                java.lang.StackTraceElement[] r0 = r8.getStackTrace()     // Catch: all -> 0x00a2
                goto L_0x003c
            L_0x0036:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: all -> 0x00a2
                r1.<init>()     // Catch: all -> 0x00a2
            L_0x003b:
                r8 = r1
            L_0x003c:
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x00a2
                r1.<init>()     // Catch: all -> 0x00a2
                r2 = 0
                r3 = 0
            L_0x0043:
                int r4 = r0.length     // Catch: all -> 0x00a2
                if (r3 >= r4) goto L_0x0084
                r4 = r0[r3]     // Catch: all -> 0x00a2
                if (r4 != 0) goto L_0x004b
                goto L_0x0081
            L_0x004b:
                java.lang.String r5 = r4.getClassName()     // Catch: all -> 0x00a2
                boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: all -> 0x00a2
                if (r6 != 0) goto L_0x007e
                java.lang.String r6 = "駪龪\ue108\uffd1駺龶\ue14bﾞ駧龡\ue117ﾐ駠龡\ue14bﾛ駦龲\ue10bﾓ駦龤\ue101ﾓ駠龧"
                java.lang.String r6 = m4837(r6)     // Catch: all -> 0x00a2
                java.lang.String r6 = r6.intern()     // Catch: all -> 0x00a2
                boolean r6 = r5.contains(r6)     // Catch: all -> 0x00a2
                if (r6 != 0) goto L_0x0081
                java.lang.Class<java.lang.reflect.Proxy> r6 = java.lang.reflect.Proxy.class
                java.lang.String r6 = r6.getName()     // Catch: all -> 0x00a2
                boolean r6 = r5.equals(r6)     // Catch: all -> 0x00a2
                if (r6 != 0) goto L_0x0081
                java.lang.Class<java.lang.reflect.Method> r6 = java.lang.reflect.Method.class
                java.lang.String r6 = r6.getName()     // Catch: all -> 0x00a2
                boolean r5 = r5.equals(r6)     // Catch: all -> 0x00a2
                if (r5 == 0) goto L_0x007e
                goto L_0x0081
            L_0x007e:
                r1.add(r4)     // Catch: all -> 0x00a2
            L_0x0081:
                int r3 = r3 + 1
                goto L_0x0043
            L_0x0084:
                boolean r0 = r1.isEmpty()     // Catch: all -> 0x00a2
                if (r0 == 0) goto L_0x008b
                return r8
            L_0x008b:
                int r0 = r1.size()     // Catch: all -> 0x00a2
                java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]     // Catch: all -> 0x00a2
            L_0x0091:
                int r3 = r0.length     // Catch: all -> 0x00a2
                if (r2 >= r3) goto L_0x009f
                java.lang.Object r3 = r1.get(r2)     // Catch: all -> 0x00a2
                java.lang.StackTraceElement r3 = (java.lang.StackTraceElement) r3     // Catch: all -> 0x00a2
                r0[r2] = r3     // Catch: all -> 0x00a2
                int r2 = r2 + 1
                goto L_0x0091
            L_0x009f:
                r8.setStackTrace(r0)     // Catch: all -> 0x00a2
            L_0x00a2:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.f.a.b.a(java.lang.Throwable):java.lang.Throwable");
        }

        /* renamed from: ًًًٌٌٍَُِِّّّْٜٟٟٕٖٔٙٞٚٝٓٝٗٚٚٛٝٞٔٙٙٞٔٛٙٞ  reason: not valid java name and contains not printable characters */
        private static int m4836(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1116468637);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَُِِِّّّٕٕٕٟٜٖٞٗٙ٘ٛٞٔٞٞٞٝٚٞ٘ٞٞٙٙٙٓ  reason: not valid java name and contains not printable characters */
        private static String m4837(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39305));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40901));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57701));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String intern = m4837("駻龠\ue103ﾚ駻龠\ue117ﾷ駦龶\ue111").intern();
            String intern2 = m4837("駦龵\ue115ﾐ駖龠\ue11dﾋ駻龤\ue13aﾏ駢龢\ue13aﾑ駨龨\ue100").intern();
            try {
                if (m4837("駺龱\ue104ﾍ駽龄\ue106ﾋ駠龳\ue10cﾋ駰").intern().contains(method.getName())) {
                    boolean z = true;
                    if ((objArr[1] instanceof String) && (objArr[2] instanceof Intent)) {
                        Intent intent = (Intent) objArr[2];
                        if (m4837("駨龫\ue101ﾍ駦龬\ue101\uffd1駠龫\ue111ﾚ駧龱\ue14bﾞ駪龱\ue10cﾐ駧\u9feb\ue133ﾶ駌龒").intern().equals(intent.getAction()) && m4837("駨龵\ue115ﾓ駠龦\ue104ﾋ駠龪\ue10b\uffd0駿龫\ue101\uffd1駨龫\ue101ﾍ駦龬\ue101\uffd1駹龤\ue106ﾔ駨龢\ue100ￒ駨龷\ue106ﾗ駠龳\ue100").intern().equals(intent.getType())) {
                            boolean b2 = f.b();
                            String intern3 = m4837("駧龰\ue109ﾓ").intern();
                            String intern4 = m4837("駪龪\ue108\uffd1駨龫\ue101ﾍ駦龬\ue101\uffd1駺龠\ue111ﾋ駠龫\ue102ﾌ").intern();
                            if (b2) {
                                String optString = b.r.h().optString(m4837("駡龪\ue10aﾔ駖龳\ue10cﾉ駦龚\ue104ﾍ駮").intern(), intern4);
                                if (!intern3.equals(optString)) {
                                    objArr[1] = optString;
                                }
                            } else if (f.c()) {
                                String optString2 = b.r.h().optString(m4837("駡龪\ue10aﾔ駖龪\ue115ﾏ駦龚\ue104ﾍ駮\u9ff4").intern(), intern4);
                                if (!intern3.equals(optString2)) {
                                    objArr[1] = optString2;
                                }
                                String optString3 = b.r.h().optString(m4837("駡龪\ue10aﾔ駖龪\ue115ﾏ駦龚\ue104ﾍ駮\u9ff7").intern(), m4837("駪龪\ue108\uffd1駨龫\ue101ﾍ駦龬\ue101\uffd1駫龷\ue10aﾈ駺龠\ue117").intern());
                                String optString4 = b.r.h().optString(m4837("駡龪\ue10aﾔ駖龪\ue115ﾏ駦龚\ue104ﾍ駮\u9ff6").intern(), m4837("駤\u9feb\ue116ﾋ駦龷\ue100\uffd1駦龵\ue115ﾐ駤龪\ue107ﾖ駥龠\ue14bﾜ駦龨").intern());
                                intent.putExtra(intern2, optString3);
                                intent.putExtra(intern, optString4);
                                if (b.r.h().optInt(m4837("駡龪\ue10aﾔ駖龪\ue115ﾏ駦龚\ue104ﾍ駮\u9ff1").intern(), 0) != 1) {
                                    z = false;
                                }
                                if (z) {
                                    Intent intent2 = new Intent();
                                    intent2.putExtra(intern2, optString3);
                                    intent2.putExtra(intern, optString4);
                                    intent.putExtra(m4837("駨龫\ue101ﾍ駦龬\ue101\uffd1駠龫\ue111ﾚ駧龱\ue14bﾚ駱龱\ue117ﾞ馧龌\ue12bﾫ駌龋\ue131").intern(), intent2);
                                }
                            } else if (f.a()) {
                                String optString5 = b.r.h().optString(m4837("駡龪\ue10aﾔ駖龭\ue110ﾞ駾龠\ue10cﾠ駨龷\ue102ￎ").intern(), intern4);
                                if (!intern3.equals(optString5)) {
                                    objArr[1] = optString5;
                                }
                                intent.putExtra(m4837("駪龤\ue109ﾓ駬龷\ue13aﾏ駨龦\ue10eﾞ駮龠").intern(), b.r.h().optString(m4837("駡龪\ue10aﾔ駖龭\ue110ﾞ駾龠\ue10cﾠ駨龷\ue102ￍ").intern(), m4837("駪龪\ue108\uffd1駡龰\ue104ﾈ駬龬\ue14bﾞ駹龵\ue108ﾞ駻龮\ue100ﾋ").intern()));
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                return method.invoke(this.f5734a, objArr);
            } catch (Throwable th) {
                throw a(th);
            }
        }

        private b(Object obj) {
            this.f5734a = obj;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists() && file.length() <= 70000000) {
            return h.a(file);
        }
        return null;
    }

    public static String b(String str) {
        return a(c(str));
    }

    public static String c(String str) {
        List<ApplicationInfo> installedApplications;
        if (!TextUtils.isEmpty(str) && (installedApplications = b.r.a().getPackageManager().getInstalledApplications(0)) != null && !installedApplications.isEmpty()) {
            for (ApplicationInfo applicationInfo : installedApplications) {
                if (applicationInfo != null && str.equals(applicationInfo.packageName)) {
                    return applicationInfo.sourceDir;
                }
            }
        }
        return null;
    }

    /* renamed from: ٌٍٍٍٍٍََُُُُِِِّّّْْٜٜٕٖٖٖٖٜٚٛٝٞٔٓٚٚٝٞٝٓ  reason: not valid java name and contains not printable characters */
    private static int m4832(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 141690698;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌَََُُُِِّْْٟٖٜٜٟٞٗٞٔٚٚٙٙٔٙٗٗٞٝٛٙٝ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m4833(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6519));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62360));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45333));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a() {
        Field field;
        Class<?> cls;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                field = Class.forName(m4833("ᤖ\uf3f6녱ﾍᤘ\uf3f1녱\uffd1ᤖ\uf3e8녥\uffd1ᤶ\uf3fb녡ﾖᤁ\uf3f1녡ﾆ᤺\uf3f9녻ﾞᤐ\uf3fd녧ﾱᤖ\uf3ec논ﾉᤒ").intern()).getDeclaredField(m4833("ᤐ\uf3dc녰ﾙᤖ\uf3ed녹ﾋ").intern());
            } else {
                field = Class.forName(m4833("ᤖ\uf3f6녱ﾍᤘ\uf3f1녱\uffd1ᤖ\uf3e8녥\uffd1ᤶ\uf3fb녡ﾖᤁ\uf3f1녡ﾆ᤺\uf3f9녻ﾞᤐ\uf3fd녧").intern()).getDeclaredField(m4833("\u193e\uf3d9녶ﾋ\u191e\uf3ee논ﾋᤎ\uf3d5녴ﾑᤖ\uf3ff녰ﾍᤤ\uf3f1녻ﾘᤛ\uf3fd녡ﾐᤙ").intern());
            }
            field.setAccessible(true);
            Object obj = field.get(null);
            Field declaredField = Class.forName(m4833("ᤖ\uf3f6녱ﾍᤘ\uf3f1녱\uffd1ᤂ\uf3ec논ﾓᥙ\uf3cb논ﾑᤐ\uf3f4녰ﾋᤘ\uf3f6").intern()).getDeclaredField(m4833("ᤚ\uf3d1녻ﾌᤃ\uf3f9녻ﾜᤒ").intern());
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null && (cls = Class.forName(m4833("ᤖ\uf3f6녱ﾍᤘ\uf3f1녱\uffd1ᤖ\uf3e8녥\uffd1\u193e\uf3d9녶ﾋ\u191e\uf3ee논ﾋᤎ\uf3d5녴ﾑᤖ\uf3ff녰ﾍ").intern())) != null) {
                declaredField.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new b(obj2, null)));
            }
        } catch (Throwable unused) {
        }
    }
}
