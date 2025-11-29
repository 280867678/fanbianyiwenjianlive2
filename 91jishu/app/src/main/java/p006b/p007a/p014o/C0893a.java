package p006b.p007a.p014o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import p006b.p007a.C0863a;
import p006b.p007a.C0864b;
import p006b.p007a.C0866d;
import p006b.p007a.C0872j;

/* renamed from: b.a.o.a */
/* loaded from: classes.dex */
public class C0893a {

    /* renamed from: a */
    private Context f4771a;

    private C0893a(Context context) {
        this.f4771a = context;
    }

    /* renamed from: b */
    public static C0893a m22670b(Context context) {
        return new C0893a(context);
    }

    /* renamed from: a */
    public boolean m22671a() {
        return this.f4771a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int m22669c() {
        return this.f4771a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int m22668d() {
        Configuration configuration = this.f4771a.getResources().getConfiguration();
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
    public int m22667e() {
        return this.f4771a.getResources().getDimensionPixelSize(C0866d.f4267b);
    }

    /* renamed from: f */
    public int m22666f() {
        TypedArray obtainStyledAttributes = this.f4771a.obtainStyledAttributes(null, C0872j.f4543a, C0863a.f4233c, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0872j.f4589j, 0);
        Resources resources = this.f4771a.getResources();
        if (!m22665g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0866d.f4266a));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: g */
    public boolean m22665g() {
        return this.f4771a.getResources().getBoolean(C0864b.f4257a);
    }

    /* renamed from: h */
    public boolean m22664h() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f4771a).hasPermanentMenuKey();
    }
}
