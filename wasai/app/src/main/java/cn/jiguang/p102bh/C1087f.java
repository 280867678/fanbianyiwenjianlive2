package cn.jiguang.p102bh;

import com.zhihu.matisse.filter.Filter;
import java.util.HashMap;

/* renamed from: cn.jiguang.bh.f */
/* loaded from: classes.dex */
class C1087f {

    /* renamed from: a */
    private static Integer[] f5759a = new Integer[64];

    /* renamed from: d */
    private String f5762d;

    /* renamed from: e */
    private int f5763e;

    /* renamed from: f */
    private String f5764f;

    /* renamed from: h */
    private boolean f5766h;

    /* renamed from: b */
    private HashMap f5760b = new HashMap();

    /* renamed from: c */
    private HashMap f5761c = new HashMap();

    /* renamed from: g */
    private int f5765g = Filter.MAX;

    static {
        int i = 0;
        while (true) {
            Integer[] numArr = f5759a;
            if (i < numArr.length) {
                numArr[i] = Integer.valueOf(i);
                i++;
            } else {
                return;
            }
        }
    }

    public C1087f(String str, int i) {
        this.f5762d = str;
        this.f5763e = i;
    }

    /* renamed from: a */
    private String m20085a(String str) {
        int i = this.f5763e;
        return i == 2 ? str.toUpperCase() : i == 3 ? str.toLowerCase() : str;
    }

    /* renamed from: b */
    public static Integer m20083b(int i) {
        if (i >= 0) {
            Integer[] numArr = f5759a;
            if (i < numArr.length) {
                return numArr[i];
            }
        }
        return Integer.valueOf(i);
    }

    /* renamed from: a */
    public void m20087a(int i) {
        this.f5765g = i;
    }

    /* renamed from: a */
    public void m20086a(int i, String str) {
        m20082c(i);
        Integer b = m20083b(i);
        String a = m20085a(str);
        this.f5760b.put(a, b);
        this.f5761c.put(b, a);
    }

    /* renamed from: a */
    public void m20084a(boolean z) {
        this.f5766h = z;
    }

    /* renamed from: c */
    public void m20082c(int i) {
        if (i < 0 || i > this.f5765g) {
            throw new IllegalArgumentException(this.f5762d + " " + i + "is out of range");
        }
    }

    /* renamed from: d */
    public String m20081d(int i) {
        m20082c(i);
        String str = (String) this.f5761c.get(m20083b(i));
        if (str != null) {
            return str;
        }
        String num = Integer.toString(i);
        if (this.f5764f == null) {
            return num;
        }
        return this.f5764f + num;
    }
}
