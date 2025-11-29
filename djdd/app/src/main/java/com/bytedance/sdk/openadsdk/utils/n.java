package com.bytedance.sdk.openadsdk.utils;

import a.b.a.h0;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.os.Process;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: InitChecker.java */
/* loaded from: classes.dex */
public class n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InitChecker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f3530a;

        /* renamed from: b  reason: collision with root package name */
        String f3531b;

        /* renamed from: c  reason: collision with root package name */
        String f3532c;

        a(String str, String str2, String str3) {
            this.f3530a = str;
            this.f3531b = str2;
            this.f3532c = str3;
        }

        /* renamed from: ًًٌٌٌٍٍََُِّٖٕٖٜٖٜٜٟٟٔٝٙٚٛٚٗٗٝٚ٘ٝٚٛٓٓٓٚٔ  reason: not valid java name and contains not printable characters */
        private static String m2497(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26914));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30398));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35835));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍَََِّّْْٜٕٟٖٟٕٜٕٖٟ٘ٚ٘ٝٙٚٗٞ٘ٝٞ٘ٔٚٔٓٗ  reason: not valid java name and contains not printable characters */
        private static int m2498(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 614567705;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            String str2 = this.f3530a;
            return str2 != null && str2.equals(aVar.f3530a) && (str = this.f3532c) != null && str.equals(aVar.f3532c);
        }

        public String toString() {
            try {
                return m2497("椞").intern() + this.f3530a + m2497("椂盐讚ﾒ楇皃诙").intern() + this.f3531b + m2497("椀皞讋ﾞ楖盖识\uffdd").intern() + this.f3532c + m2497("椀皞诔\uffc1").intern();
            } catch (Throwable unused) {
                return super.toString();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a() {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.n.a():void");
    }

    private static List<String> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾶ衭ග\uf53eﾭ衭ඍ\uf52f").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾾ衠උ\uf53eﾬ衰\u0d97\uf535ﾺ衷ඟ\uf534ﾭ表\u0d97\uf528ﾫ衢ග\uf53e").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾾ衠උ\uf53eﾬ衰\u0d97\uf52cﾶ补\u0d81\uf524ﾬ衷ඉ\uf52fﾺ").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾭ衦ඉ\uf53fﾠ衳\u0d80\uf534ﾱ衦\u0d97\uf528ﾫ衢ග\uf53e").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾨ衱\u0d81\uf52fﾺ衼ඍ\uf523ﾫ衦ක\uf535ﾾ衯\u0d97\uf528ﾫ衬ක\uf53aﾸ衦").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾭ衦\u0d99\uf52eﾺ衰ග\uf524ﾶ衭ඛ\uf52fﾾ衯\u0d84\uf524ﾯ衢උ\uf530ﾾ衤ඍ\uf528").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾸ衦ග\uf524ﾫ衢ඛ\uf530ﾬ").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾨ衢ඃ\uf53eﾠ衯ඇ\uf538ﾴ").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾾ衠උ\uf53eﾬ衰\u0d97\uf538ﾰ衢ක\uf528ﾺ衼\u0d84\uf534ﾼ衢ග\uf532ﾰ衭").intern());
        arrayList.add(m2495("衂ඦ\uf51fﾍ行ඡ\uf51f\uffd1術ත\uf509ﾒ衊ර\uf508ﾖ行ඦ\uf555ﾾ衠උ\uf53eﾬ衰\u0d97\uf53dﾶ衭ඍ\uf524ﾳ衬උ\uf53aﾫ衪ඇ\uf535").intern());
        return arrayList;
    }

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        String intern = m2495("衧ට\uf50cﾑ衏ට\uf51aﾛ").intern();
        arrayList.add(new a(m2495("衆ධ\uf50fﾚ衑ඦ\uf51aﾓ蠎ම\uf51aﾋ衋").intern(), m2495("街\u0dbc\uf524ﾚ衛\u0dbc\uf51eﾍ衍ඩ\uf517ﾠ衇ට\uf50cﾑ衏ට\uf51aﾛ").intern(), intern));
        arrayList.add(new a(m2495("衆ධ\uf50fﾚ衑ඦ\uf51aﾓ蠎ථ\uf512ﾓ衆ර\uf556ﾏ衂\u0dbc\uf513").intern(), m2495("街\u0dbc\uf524ﾚ衛\u0dbc\uf51eﾍ衍ඩ\uf517ﾠ衅ඡ\uf517ﾚ衐\u0d97\uf51fﾐ衔ඦ\uf517ﾐ衂ඬ").intern(), intern));
        arrayList.add(new a(m2495("衅ඡ\uf517ﾚ衐\u0de5\uf50bﾞ街ච").intern(), m2495("街\u0dbc\uf524ﾖ衍\u0dbc\uf51eﾍ衍ඩ\uf517ﾠ衅ඡ\uf517ﾚ衼ඬ\uf514ﾈ衍ඤ\uf514ﾞ衇").intern(), intern));
        arrayList.add(new a(m2495("血ඩ\uf518ﾗ衆\u0de5\uf50bﾞ街ච").intern(), m2495("街\u0dbc\uf524ﾖ衍\u0dbc\uf51eﾍ衍ඩ\uf517ﾠ血ඩ\uf518ﾗ衆\u0d97\uf51fﾐ衔ඦ\uf517ﾐ衂ඬ").intern(), intern));
        return arrayList;
    }

    private static List<a> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(m2495("衆ධ\uf50fﾚ衑ඦ\uf51aﾓ蠎ම\uf51aﾋ衋").intern(), m2495("街\u0dbc\uf524ﾚ衛\u0dbc\uf51eﾍ衍ඩ\uf517ﾠ衑ට\uf514ﾋ").intern(), m2495("蠍").intern()));
        return arrayList;
    }

    /* renamed from: ًًٌٌٌٌٌٍََُُِّْْٟٖٕٜٜٕٖٕٜٟٞٝٞ٘ٚٞ٘٘ٛٙٚٙٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2495(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34851));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3528));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62843));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍََََُُُُِْْْٟٜٖٖٟٕٖٜٜ٘ٔٞٚٗٞٚٝٚٓٔٗ  reason: not valid java name and contains not printable characters */
    private static int m2496(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1092146550);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static String a(Context context) {
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(m2495("衂ණ\uf50fﾖ衕ඡ\uf50fﾆ").intern());
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return m2495("衖ඦ\uf510ﾑ行\u0dbf\uf515").intern();
    }

    @h0
    private static List<a> a(Context context, int i2) {
        try {
            ArrayList arrayList = new ArrayList();
            XmlResourceParser xml = context.getResources().getXml(i2);
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0 && eventType == 2) {
                    String name = xml.getName();
                    int attributeCount = xml.getAttributeCount();
                    String str = null;
                    String str2 = null;
                    for (int i3 = 0; i3 < attributeCount; i3++) {
                        String attributeName = xml.getAttributeName(i3);
                        if (attributeName.equals(m2495("衍ඩ\uf516ﾚ").intern())) {
                            str = xml.getAttributeValue(i3);
                        } else if (attributeName.equals(m2495("術ඩ\uf50fﾗ").intern())) {
                            str2 = xml.getAttributeValue(i3);
                        }
                    }
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        arrayList.add(new a(name, str, str2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
