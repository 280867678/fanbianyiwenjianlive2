package com.bytedance.embedapplog.c;

import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.e.a;
import com.bytedance.embedapplog.e.c;
import com.bytedance.embedapplog.e.i;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final LinkedList<a> f1373a = new LinkedList<>();

    /* renamed from: b  reason: collision with root package name */
    private static final LinkedList<a> f1374b = new LinkedList<>();

    public static void a(a aVar) {
        synchronized (f1373a) {
            if (f1373a.size() > 200) {
                h.b(m624("\uf21e\u9ffa䑔ﾏ\uf25a\u9fed䑍ﾚ\uf214\u9ffc䐛ﾖ\uf214龨䑘ﾞ\uf219\u9fe0䑞").intern(), null);
                f1374b.add(f1373a.poll());
            }
            f1373a.add(aVar);
        }
    }

    /* renamed from: ًًًًٌَُُِِّّْْٟٜٜٟٖٖٕٟٖٝٚٓٞٞٛٝٞٚٙٞٔ٘٘ٝٛ٘  reason: not valid java name and contains not printable characters */
    private static int m623(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 194565790;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍََُُُِّّّّّْْٟٟٜٕٖٕٚ٘ٗٚٚٓ٘ٝٙٔ٘ٛٝٚٛ٘٘  reason: not valid java name and contains not printable characters */
    private static String m624(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62074));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40840));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17467));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        synchronized (f1373a) {
            linkedList.addAll(f1373a);
            linkedList2.addAll(f1374b);
            f1373a.clear();
            f1374b.clear();
        }
        while (!linkedList.isEmpty()) {
            e.a((a) linkedList.poll());
        }
        while (!linkedList2.isEmpty()) {
            a aVar = (a) linkedList2.poll();
            i iVar = null;
            if (aVar instanceof i) {
                iVar = (i) aVar;
            } else if (aVar instanceof c) {
                c cVar = (c) aVar;
                iVar = new i("" + cVar.i() + cVar.j(), m624("\uf24b龾").intern(), 1);
            } else if (aVar instanceof com.bytedance.embedapplog.e.e) {
                iVar = new i(((com.bytedance.embedapplog.e.e) aVar).j(), m624("\uf24b龾").intern(), 1);
            }
            e.a(iVar);
        }
    }
}
