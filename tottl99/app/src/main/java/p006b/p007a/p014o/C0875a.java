package p006b.p007a.p014o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import p006b.p007a.C0845a;
import p006b.p007a.C0846b;
import p006b.p007a.C0848d;
import p006b.p007a.C0854j;

/* renamed from: b.a.o.a */
/* loaded from: classes.dex */
public class C0875a {

    /* renamed from: a */
    private Context f4765a;

    private C0875a(Context context) {
        this.f4765a = context;
    }

    /* renamed from: b */
    public static C0875a m4945b(Context context) {
        return new C0875a(context);
    }

    /* renamed from: a */
    public boolean mo5149a() {
        return this.f4765a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int mo5150c() {
        return this.f4765a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int mo5151d() {
        Configuration configuration = this.f4765a.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i > 480 && i2 > 640) {
            return 4;
        }
        return i >= 360 ? 3 : 2;
    }

    /* renamed from: e */
    public int mo5152e() {
        return this.f4765a.getResources().getDimensionPixelSize(C0848d.f4261b);
    }

    /* renamed from: f */
    public int mo5153f() {
        TypedArray obtainStyledAttributes = this.f4765a.obtainStyledAttributes(null, C0854j.f4537a, C0845a.f4227c, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0854j.f4583j, 0);
        Resources resources = this.f4765a.getResources();
        if (!mo5154g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0848d.f4260a));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: g */
    public boolean mo5154g() {
        return this.f4765a.getResources().getBoolean(C0846b.f4251a);
    }

    /* renamed from: h */
    public boolean mo5155h() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f4765a).hasPermanentMenuKey();
    }
}
