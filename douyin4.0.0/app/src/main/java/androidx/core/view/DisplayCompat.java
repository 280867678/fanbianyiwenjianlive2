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
import androidx.core.p032h.Preconditions;
import java.util.ArrayList;

/* renamed from: androidx.core.view.c */
/* loaded from: classes.dex */
public final class DisplayCompat {

    /* renamed from: a */
    private static final int f5423a = 3840;

    /* renamed from: b */
    private static final int f5424b = 2160;

    private DisplayCompat() {
    }

    @NonNull
    @SuppressLint({"ArrayReturn"})
    /* renamed from: a */
    public static C0626a[] m38465a(@NonNull Context context, @NonNull Display display) {
        Point b = m38460b(context, display);
        if (Build.VERSION.SDK_INT < 23) {
            return new C0626a[]{new C0626a(b)};
        }
        Display.Mode[] supportedModes = display.getSupportedModes();
        ArrayList arrayList = new ArrayList(supportedModes.length);
        boolean z = false;
        for (int i = 0; i < supportedModes.length; i++) {
            if (m38464a(supportedModes[i], b)) {
                arrayList.add(i, new C0626a(supportedModes[i], true));
                z = true;
            } else {
                arrayList.add(i, new C0626a(supportedModes[i], false));
            }
        }
        if (!z) {
            arrayList.add(new C0626a(b));
        }
        return (C0626a[]) arrayList.toArray(new C0626a[0]);
    }

    /* renamed from: a */
    private static Point m38463a(@NonNull String str) throws NumberFormatException {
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

    @Nullable
    /* renamed from: b */
    private static String m38459b(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static boolean m38464a(Display.Mode mode, Point point) {
        return (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x);
    }

    /* renamed from: a */
    private static boolean m38466a(@NonNull Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    @Nullable
    /* renamed from: a */
    private static Point m38462a(@NonNull String str, @NonNull Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String b = m38459b(str);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        try {
            return m38463a(b);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Point m38460b(@NonNull Context context, @NonNull Display display) {
        Point point;
        if (Build.VERSION.SDK_INT < 28) {
            point = m38462a("sys.display-size", display);
        } else {
            point = m38462a("vendor.display-size", display);
        }
        if (point != null) {
            return point;
        }
        if (m38461b(context)) {
            return new Point(f5423a, f5424b);
        }
        Point point2 = new Point();
        if (Build.VERSION.SDK_INT >= 23) {
            Display.Mode mode = display.getMode();
            point2.x = mode.getPhysicalWidth();
            point2.y = mode.getPhysicalHeight();
        } else if (Build.VERSION.SDK_INT >= 17) {
            display.getRealSize(point2);
        } else {
            display.getSize(point2);
        }
        return point2;
    }

    /* renamed from: b */
    private static boolean m38461b(@NonNull Context context) {
        return m38466a(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }

    /* compiled from: DisplayCompat.java */
    /* renamed from: androidx.core.view.c$a */
    /* loaded from: classes.dex */
    public static final class C0626a {

        /* renamed from: a */
        private final Display.Mode f5425a;

        /* renamed from: b */
        private final Point f5426b;

        /* renamed from: c */
        private final boolean f5427c;

        C0626a(@NonNull Point point) {
            Preconditions.m39338a(point, "physicalDisplaySize == null");
            this.f5427c = true;
            this.f5426b = point;
            this.f5425a = null;
        }

        @RequiresApi(23)
        C0626a(@NonNull Display.Mode mode, boolean z) {
            Preconditions.m39338a(mode, "Display.Mode == null, can't wrap a null reference");
            this.f5427c = z;
            this.f5426b = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            this.f5425a = mode;
        }

        /* renamed from: a */
        public int m38458a() {
            return this.f5426b.x;
        }

        /* renamed from: b */
        public int m38455b() {
            return this.f5426b.y;
        }

        @Nullable
        @RequiresApi(23)
        /* renamed from: c */
        public Display.Mode m38453c() {
            return this.f5425a;
        }

        /* renamed from: d */
        public boolean m38452d() {
            return this.f5427c;
        }
    }
}
