package p006b.p007a.p014o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import p006b.p007a.C0871a;
import p006b.p007a.C0872b;
import p006b.p007a.C0874d;
import p006b.p007a.C0880j;

/* renamed from: b.a.o.a */
/* loaded from: classes.dex */
public class C0901a {

    /* renamed from: a */
    private Context f4756a;

    private C0901a(Context context) {
        this.f4756a = context;
    }

    /* renamed from: b */
    public static C0901a m23715b(Context context) {
        return new C0901a(context);
    }

    /* renamed from: a */
    public boolean m23716a() {
        return this.f4756a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int m23714c() {
        return this.f4756a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int m23713d() {
        Configuration configuration = this.f4756a.getResources().getConfiguration();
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
    public int m23712e() {
        return this.f4756a.getResources().getDimensionPixelSize(C0874d.f4252b);
    }

    /* renamed from: f */
    public int m23711f() {
        TypedArray obtainStyledAttributes = this.f4756a.obtainStyledAttributes(null, C0880j.f4528a, C0871a.f4218c, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0880j.f4574j, 0);
        Resources resources = this.f4756a.getResources();
        if (!m23710g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0874d.f4251a));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: g */
    public boolean m23710g() {
        return this.f4756a.getResources().getBoolean(C0872b.f4242a);
    }

    /* renamed from: h */
    public boolean m23709h() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f4756a).hasPermanentMenuKey();
    }
}
