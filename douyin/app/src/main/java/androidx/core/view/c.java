package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.i.i;
import java.util.ArrayList;

/* compiled from: DisplayCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final int f1082a = 3840;

    /* renamed from: b  reason: collision with root package name */
    private static final int f1083b = 2160;

    private c() {
    }

    @Nullable
    private static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    @NonNull
    @SuppressLint({"ArrayReturn"})
    public static a[] b(@NonNull Context context, @NonNull Display display) {
        Point a2 = a(context, display);
        if (Build.VERSION.SDK_INT < 23) {
            return new a[]{new a(a2)};
        }
        Display.Mode[] supportedModes = display.getSupportedModes();
        ArrayList arrayList = new ArrayList(supportedModes.length);
        boolean z = false;
        for (int i = 0; i < supportedModes.length; i++) {
            if (a(supportedModes[i], a2)) {
                arrayList.add(i, new a(supportedModes[i], true));
                z = true;
            } else {
                arrayList.add(i, new a(supportedModes[i], false));
            }
        }
        if (!z) {
            arrayList.add(new a(a2));
        }
        return (a[]) arrayList.toArray(new a[0]);
    }

    @RequiresApi(23)
    private static boolean a(Display.Mode mode, Point point) {
        return (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x);
    }

    /* compiled from: DisplayCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Display.Mode f1084a;

        /* renamed from: b  reason: collision with root package name */
        private final Point f1085b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f1086c;

        a(@NonNull Point point) {
            i.a(point, "physicalDisplaySize == null");
            this.f1086c = true;
            this.f1085b = point;
            this.f1084a = null;
        }

        public int a() {
            return this.f1085b.y;
        }

        public int b() {
            return this.f1085b.x;
        }

        public boolean c() {
            return this.f1086c;
        }

        @Nullable
        @RequiresApi(23)
        public Display.Mode d() {
            return this.f1084a;
        }

        @RequiresApi(23)
        a(@NonNull Display.Mode mode, boolean z) {
            i.a(mode, "Display.Mode == null, can't wrap a null reference");
            this.f1086c = z;
            this.f1085b = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            this.f1084a = mode;
        }
    }

    @Nullable
    private static Point a(@NonNull String str, @NonNull Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String a2 = a(str);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        try {
            return b(a2);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static Point a(@NonNull Context context, @NonNull Display display) {
        Point point;
        if (Build.VERSION.SDK_INT < 28) {
            point = a("sys.display-size", display);
        } else {
            point = a("vendor.display-size", display);
        }
        if (point != null) {
            return point;
        }
        if (a(context)) {
            return new Point(f1082a, f1083b);
        }
        Point point2 = new Point();
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            Display.Mode mode = display.getMode();
            point2.x = mode.getPhysicalWidth();
            point2.y = mode.getPhysicalHeight();
        } else if (i >= 17) {
            display.getRealSize(point2);
        } else {
            display.getSize(point2);
        }
        return point2;
    }

    private static Point b(@NonNull String str) throws NumberFormatException {
        String[] split = str.trim().split("x", -1);
        if (split.length == 2) {
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            if (parseInt > 0 && parseInt2 > 0) {
                return new Point(parseInt, parseInt2);
            }
        }
        throw new NumberFormatException();
    }

    private static boolean b(@NonNull Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    private static boolean a(@NonNull Context context) {
        return b(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }
}
