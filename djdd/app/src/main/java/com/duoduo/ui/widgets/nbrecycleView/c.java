package com.duoduo.ui.widgets.nbrecycleView;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.d0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RecyclerViewAdapter.java */
/* loaded from: classes.dex */
public abstract class c<T extends RecyclerView.d0, V> extends RecyclerView.g<T> {

    /* renamed from: g  reason: collision with root package name */
    protected static final int f4720g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected static final int f4721h = 1;

    /* renamed from: i  reason: collision with root package name */
    protected static final int f4722i = 2;

    /* renamed from: j  reason: collision with root package name */
    protected static int f4723j = 2;

    /* renamed from: c  reason: collision with root package name */
    protected Context f4724c;

    /* renamed from: d  reason: collision with root package name */
    protected List<V> f4725d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    protected int f4726e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected int f4727f = 0;

    /* compiled from: RecyclerViewAdapter.java */
    /* loaded from: classes.dex */
    class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }

        /* renamed from: ًًٌٌٍََِِِّْٕٖٟٜٕٟٖٜٜٔٓٛٙٗٙ٘ٛٓٗٗٙٗٞٝٙ٘ٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3835(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1824394792);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌََِّّّّٟٖٕٟٕٖٖٖٖٟٟٛٚٝٙٗٔ٘ٗ٘ٝٛٚٓٗٞٞ٘  reason: not valid java name and contains not printable characters */
        private static String m3836(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44356));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25675));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30377));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public c(Context context) {
        this.f4724c = context;
    }

    /* renamed from: ًًًٌٌَُِِّّّْْْٜٜٟٖٟٚ٘ٞٝٔٚٝٔٔٚٛٚٞٛٛٓٙٝٓٛ  reason: not valid java name and contains not printable characters */
    private static int m3833(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2105815328;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍَُُِِّْْٖٖٖٜٜٟٜٕٗٙٚٞٛٛٗٛ٘ٚٚٝٝٓٙٛٞٔ  reason: not valid java name and contains not printable characters */
    private static String m3834(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50020));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56161));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4221));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public abstract RecyclerView.d0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i2);

    public void a(List<V> list) {
        if (list != null) {
            this.f4725d.addAll(list);
        }
        d();
    }

    public void b(List<V> list) {
        if (list != null) {
            this.f4725d = list;
        }
        d();
    }

    public void e() {
        this.f4727f++;
    }

    public void f() {
        this.f4726e++;
    }

    public void g() {
        this.f4725d.clear();
        d();
    }

    public boolean h() {
        List<V> list = this.f4725d;
        return list == null || list.size() == 0;
    }

    public V f(int i2) {
        int i3 = i2 - this.f4726e;
        if (i3 < 0 || i3 >= this.f4725d.size()) {
            return null;
        }
        return this.f4725d.get(i3);
    }

    public int a() {
        return this.f4725d.size() + this.f4726e + this.f4727f;
    }

    public int b(int i2) {
        int i3 = this.f4726e;
        if (i2 < i3) {
            return 0;
        }
        return i2 + 1 > i3 + this.f4725d.size() ? 1 : 2;
    }
}
