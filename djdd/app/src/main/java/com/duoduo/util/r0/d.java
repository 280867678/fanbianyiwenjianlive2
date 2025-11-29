package com.duoduo.util.r0;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: MemoryCache.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: c  reason: collision with root package name */
    private static long f4979c = 20971520;

    /* renamed from: d  reason: collision with root package name */
    private static long f4980d;

    /* renamed from: e  reason: collision with root package name */
    private static d f4981e;

    /* renamed from: a  reason: collision with root package name */
    private Queue<String> f4982a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, byte[]> f4983b = new HashMap<>();

    private d() {
    }

    public static d b() {
        if (f4981e == null) {
            f4981e = new d();
        }
        return f4981e;
    }

    private void c() {
        this.f4983b.clear();
        this.f4982a.clear();
        f4980d = 0L;
    }

    /* renamed from: ًًًٌٌٌٍَُِِِّْْْْٟٜٕٟٜٗٓٝٚٓٔٞٔٙٗٞٔٚٚٚٛٓٔ  reason: not valid java name and contains not printable characters */
    private static String m4075(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48440));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14691));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33258));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍُُُُُُِِِِِّٟٟٜٕٟٜٖٖٟٕ٘ٛٗٛٛٞٗٚٓٚٝٔٞٔٗ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m4076(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1255555193);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public byte[] a(String str) {
        if (!k0.e(str)) {
            return this.f4983b.get(str);
        }
        return null;
    }

    public void a(String str, byte[] bArr) {
        byte[] remove;
        if (bArr != null && !k0.e(str)) {
            if (this.f4983b.remove(str) != null) {
                f4980d -= remove.length;
            }
            this.f4983b.put(str, bArr);
            f4980d += bArr.length;
            a();
        }
    }

    private void a() {
        byte[] remove;
        while (f4980d > f4979c) {
            if (!this.f4982a.isEmpty() && !this.f4983b.isEmpty()) {
                String poll = this.f4982a.poll();
                if (!k0.e(poll)) {
                    if (this.f4983b.remove(poll) != null) {
                        f4980d -= remove.length;
                    }
                }
            }
            c();
            return;
        }
    }
}
