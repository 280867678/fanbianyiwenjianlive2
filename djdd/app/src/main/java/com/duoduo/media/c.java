package com.duoduo.media;

import com.duoduo.data.model.h;
import com.duoduo.data.model.j;
import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Random;

/* compiled from: CurrentPlay.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public int f4005a;

    /* renamed from: b  reason: collision with root package name */
    private Random f4006b = new Random();

    /* renamed from: c  reason: collision with root package name */
    private List<r> f4007c;

    /* renamed from: d  reason: collision with root package name */
    private int f4008d;

    public c(List<r> list, int i2) {
        this.f4008d = -1;
        this.f4007c = list;
        this.f4008d = i2;
    }

    /* renamed from: ًٍَََُُِِِِّّْْْٜٜٟٕٖ٘ٛٚ٘ٞٚٝٛٚٔٝٚٞٝٛٔٞٞٞ  reason: not valid java name and contains not printable characters */
    private static String m2919(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57772));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27811));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41176));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََُُِِْْْٕٜٜٕٖٜٚٔ٘٘ٓٗٝٛٗٗٓٝٓٞٓٝٝٝٝٔ  reason: not valid java name and contains not printable characters */
    private static int m2920(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1942714402;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        r c2 = c();
        if (c2 != null) {
            return c2.b();
        }
        return g.UNKNOWN_ARTIST;
    }

    public int b() {
        List<r> list = this.f4007c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public r c() {
        List<r> list;
        if (this.f4008d == -1 || (list = this.f4007c) == null || list.size() == 0) {
            return null;
        }
        if (this.f4008d < this.f4007c.size()) {
            return this.f4007c.get(this.f4008d);
        }
        List<r> list2 = this.f4007c;
        return list2.get(list2.size() - 1);
    }

    public int d() {
        return this.f4008d;
    }

    public String e() {
        r c2 = c();
        return c2 == null ? "" : c2.f3688b;
    }

    public r f() {
        if (this.f4007c.size() == 0) {
            return null;
        }
        int i2 = this.f4008d + 1;
        this.f4008d = i2;
        this.f4008d = i2 % this.f4007c.size();
        this.f4005a = 0;
        return this.f4007c.get(this.f4008d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h g() {
        r c2 = c();
        if (c2 == null) {
            return null;
        }
        return a(c2);
    }

    public List<r> h() {
        return this.f4007c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r i() {
        int size = this.f4007c.size();
        this.f4008d = (((size * 2) + this.f4008d) - 1) % size;
        this.f4005a = 0;
        return this.f4007c.get(this.f4008d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r j() {
        if (this.f4007c.size() - 1 > 0) {
            this.f4008d = this.f4006b.nextInt(this.f4007c.size() - 1);
        } else {
            this.f4008d = 0;
        }
        this.f4005a = 0;
        return this.f4007c.get(this.f4008d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j k() {
        j jVar = new j();
        r c2 = c();
        if (c2 == null) {
            return null;
        }
        c2.a(jVar);
        jVar.M = this.f4005a;
        return jVar;
    }

    public t l() {
        r c2 = c();
        if (c2 == null) {
            return new t(-1, 0);
        }
        return new t(c2.f3687a, 0);
    }

    public int m() {
        return 2;
    }

    public boolean n() {
        int i2;
        List<r> list = this.f4007c;
        return list != null && (i2 = this.f4008d) >= 0 && i2 < list.size();
    }

    public boolean o() {
        List<r> list = this.f4007c;
        return list == null || list.size() == 0;
    }

    public void a(int i2) {
        List<r> list = this.f4007c;
        if (!(list == null || list.size() == 0)) {
            int i3 = 0;
            for (r rVar : this.f4007c) {
                if (rVar.f3687a == i2) {
                    this.f4007c.remove(rVar);
                    int i4 = this.f4008d;
                    if (i3 <= i4) {
                        this.f4008d = Math.max(0, i4 - 1);
                        return;
                    }
                    return;
                }
                i3++;
            }
        }
    }

    public void a(List<r> list) {
        this.f4007c = list;
    }

    private h a(r rVar) {
        if (rVar == null) {
            return null;
        }
        return new h(rVar);
    }
}
