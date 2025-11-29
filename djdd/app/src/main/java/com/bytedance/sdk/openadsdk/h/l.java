package com.bytedance.sdk.openadsdk.h;

import a.b.a.g0;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: Urls.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f3336a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f3337b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<a> f3338c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3339d;

    /* renamed from: e  reason: collision with root package name */
    private int f3340e;

    /* renamed from: f  reason: collision with root package name */
    private int f3341f;

    /* renamed from: g  reason: collision with root package name */
    private final int f3342g;

    /* compiled from: Urls.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        final String f3343a;

        /* renamed from: b  reason: collision with root package name */
        int f3344b;

        a(String str) {
            this.f3343a = str;
        }

        /* renamed from: ًًًًًٌٌٌٍٍََُِِِْْْْٜٖٕٜٜٖٟٟٓٗٓٙٗٓٛٙٓٓٞٚ  reason: not valid java name and contains not printable characters */
        private static int m2269(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1619242328);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍََِِّّْْٖٕٜٖٜٕٟٟٟٕٟٕٟٛٚ٘ٝٝٝٛٙٛٛ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m2270(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58827));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30493));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7197));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            l.f3336a.add(this.f3343a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            l.f3337b.add(this.f3343a);
        }

        public String toString() {
            return this.f3343a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(@g0 List<String> list) {
        int i2;
        this.f3340e = -1;
        if (!list.isEmpty()) {
            this.f3339d = list.size();
            this.f3338c = new ArrayList<>(this.f3339d);
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            for (String str : list) {
                a aVar = new a(str);
                if (f3336a.contains(str)) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(aVar);
                } else if (f3337b.contains(str)) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(aVar);
                } else {
                    this.f3338c.add(aVar);
                }
            }
            if (arrayList != null) {
                this.f3338c.addAll(arrayList);
            }
            if (arrayList2 != null) {
                this.f3338c.addAll(arrayList2);
            }
            Integer num = e.f3247i;
            if (num == null || num.intValue() <= 0) {
                i2 = this.f3339d >= 2 ? 1 : 2;
            } else {
                i2 = num.intValue();
            }
            this.f3342g = i2;
            return;
        }
        throw new IllegalArgumentException(m2267("㊋熥傴ﾌ㋞熴傹ﾑ㋙熣僸ﾝ㊛燷傽ﾒ㊎熣傡").intern());
    }

    /* renamed from: ًًًًًًًٌٌٍََّّّْْْْْٕٖٜٟٖٕٞٚٞٞٞٚٞٗٞٓٔٞٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2267(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13054));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29143));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20696));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍٍٍٍَََُُُُّْٟٖٟٜٖٜٝٝ٘ٝ٘ٛٙٗٞٚٓٓٛٝٔٚ٘  reason: not valid java name and contains not printable characters */
    private static int m2268(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1668364655);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f3341f < this.f3342g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a b() {
        if (a()) {
            int i2 = this.f3340e + 1;
            if (i2 >= this.f3339d - 1) {
                this.f3340e = -1;
                this.f3341f++;
            } else {
                this.f3340e = i2;
            }
            a aVar = this.f3338c.get(i2);
            aVar.f3344b = (this.f3341f * this.f3339d) + this.f3340e;
            return aVar;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(@g0 String str) {
        this.f3340e = -1;
        this.f3338c = new ArrayList<>(1);
        this.f3338c.add(new a(str));
        this.f3339d = 1;
        this.f3342g = 1;
    }
}
