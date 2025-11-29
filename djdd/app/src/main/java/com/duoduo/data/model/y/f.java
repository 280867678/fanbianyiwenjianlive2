package com.duoduo.data.model.y;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.duoduo.util.o0;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: FeedAD.java */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: f  reason: collision with root package name */
    protected static final String f3787f = "";

    /* renamed from: a  reason: collision with root package name */
    private t f3788a;

    /* renamed from: b  reason: collision with root package name */
    protected int f3789b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f3790c;

    /* renamed from: d  reason: collision with root package name */
    protected long f3791d = System.currentTimeMillis();

    /* renamed from: e  reason: collision with root package name */
    protected Runnable f3792e;

    public f() {
        this.f3788a = null;
        this.f3788a = new t();
    }

    /* renamed from: ًٌٌٍٍٍُُُُُِّّّّْْْٖٕٜٕٟٕ٘ٔٛٞٓٗٞٙٞٔٝٓٚٔٛ  reason: not valid java name and contains not printable characters */
    private static String m2649(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42564));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42420));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3601));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍَََََُُُّّّٕٕٟٕٜٕٜٟ٘ٔٗٓٗٗٛٗٝٚٗٙٝٔ٘ٗٚٝ  reason: not valid java name and contains not printable characters */
    private static int m2650(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2131004404;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public abstract String a();

    protected void a(Context context, ViewGroup viewGroup, View view) {
    }

    protected abstract void a(View view);

    public void a(Runnable runnable) {
        this.f3792e = runnable;
    }

    public abstract String b();

    public final void b(Context context, ViewGroup viewGroup, View view) {
        a(context, viewGroup, view);
    }

    protected abstract void b(View view);

    public abstract String c();

    public final void c(View view) {
        a(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long d() {
        return ((System.currentTimeMillis() - this.f3791d) / 1000) / 60;
    }

    protected int e() {
        return 0;
    }

    protected abstract String f();

    public abstract int g();

    public abstract String h();

    public abstract boolean i();

    public abstract boolean j();

    public boolean k() {
        if (e() <= 0) {
            return false;
        }
        if (this.f3788a == null) {
            return true;
        }
        return new t().a(60, e()).after(this.f3788a);
    }

    public void l() {
    }

    protected void m() {
        if (!this.f3790c) {
            this.f3790c = true;
            o0.d(m2649("ꘂꗑ\u0e74ﾛꘅꗰ").intern(), m2649("ꘗꗜ\u0e7eﾈꘛ").intern() + g());
            o0.d(f(), m2649("ꘅꗐโﾗꘫꗃ").intern());
        }
    }

    public final void a(View view, String str, String str2) {
        b(view);
        a(str, str2);
    }

    public final void b(View view, int i2) {
        b(view);
    }

    public final void d(View view) {
        b(view);
        m();
    }

    public final void a(Context context, ViewGroup viewGroup, View view, String str, String str2) {
        a(context, viewGroup, view);
        a(str, str2);
    }

    public final void a(View view, int i2) {
        a(view);
    }

    protected void a(String str, String str2) {
        if (!this.f3790c) {
            this.f3790c = true;
            o0.d(str, str2);
        }
    }

    public void a(ImageView imageView) {
        if (g() == 1) {
            imageView.setImageDrawable(null);
        } else if (g() == 0) {
            imageView.setImageResource(m2650(-1946356413));
        }
    }
}
