package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Build.VERSION;
import android.view.Display;
import android.view.Display.Mode;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import java.util.ArrayList;

public final class DisplayCompat {
    private static final int DISPLAY_SIZE_4K_HEIGHT = 2160;
    private static final int DISPLAY_SIZE_4K_WIDTH = 3840;

    public static final class ModeCompat {
        private final boolean mIsNative;
        private final Mode mMode;
        private final Point mPhysicalDisplaySize;

        ModeCompat(@NonNull Point point) {
            Preconditions.checkNotNull(point, "physicalDisplaySize == null");
            this.mIsNative = true;
            this.mPhysicalDisplaySize = point;
            this.mMode = null;
        }

        @RequiresApi(23)
        ModeCompat(@NonNull Mode mode, boolean z) {
            Preconditions.checkNotNull(mode, "Display.Mode == null, can't wrap a null reference");
            this.mIsNative = z;
            this.mPhysicalDisplaySize = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            this.mMode = mode;
        }

        public int getPhysicalWidth() {
            return this.mPhysicalDisplaySize.x;
        }

        public int getPhysicalHeight() {
            return this.mPhysicalDisplaySize.y;
        }

        @RequiresApi(23)
        @Nullable
        public Mode toMode() {
            return this.mMode;
        }

        public boolean isNative() {
            return this.mIsNative;
        }
    }

    private DisplayCompat() {
    }

    @SuppressLint({"ArrayReturn"})
    @NonNull
    public static ModeCompat[] getSupportedModes(@NonNull Context context, @NonNull Display display) {
        context = getPhysicalDisplaySize(context, display);
        if (VERSION.SDK_INT >= 23) {
            display = display.getSupportedModes();
            ArrayList arrayList = new ArrayList(display.length);
            Object obj = null;
            for (int i = 0; i < display.length; i++) {
                if (physicalSizeEquals(display[i], context)) {
                    arrayList.add(i, new ModeCompat(display[i], true));
                    obj = 1;
                } else {
                    arrayList.add(i, new ModeCompat(display[i], false));
                }
            }
            if (obj == null) {
                arrayList.add(new ModeCompat(context));
            }
            return (ModeCompat[]) arrayList.toArray(new ModeCompat[0]);
        }
        return new ModeCompat[]{new ModeCompat(context)};
    }

    private static Point parseDisplaySize(@NonNull String str) throws NumberFormatException {
        str = str.trim().split("x", -1);
        if (str.length == 2) {
            int parseInt = Integer.parseInt(str[0]);
            str = Integer.parseInt(str[1]);
            if (parseInt > 0 && str > null) {
                return new Point(parseInt, str);
            }
        }
        throw new NumberFormatException();
    }

    @androidx.annotation.Nullable
    private static java.lang.String getSystemProperty(java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "android.os.SystemProperties";	 Catch:{ Exception -> 0x001f }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x001f }
        r1 = "get";	 Catch:{ Exception -> 0x001f }
        r2 = 1;	 Catch:{ Exception -> 0x001f }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x001f }
        r4 = java.lang.String.class;	 Catch:{ Exception -> 0x001f }
        r5 = 0;	 Catch:{ Exception -> 0x001f }
        r3[r5] = r4;	 Catch:{ Exception -> 0x001f }
        r1 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x001f }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x001f }
        r2[r5] = r6;	 Catch:{ Exception -> 0x001f }
        r6 = r1.invoke(r0, r2);	 Catch:{ Exception -> 0x001f }
        r6 = (java.lang.String) r6;	 Catch:{ Exception -> 0x001f }
        return r6;
    L_0x001f:
        r6 = 0;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getSystemProperty(java.lang.String):java.lang.String");
    }

    @RequiresApi(23)
    private static boolean physicalSizeEquals(Mode mode, Point point) {
        return ((mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x)) ? true : null;
    }

    private static boolean isTv(@NonNull Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? null : true;
    }

    @androidx.annotation.Nullable
    private static android.graphics.Point parsePhysicalDisplaySizeFromSystemProperties(@androidx.annotation.NonNull java.lang.String r0, @androidx.annotation.NonNull android.view.Display r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = r1.getDisplayId();
        if (r1 != 0) goto L_0x0015;
    L_0x0006:
        r0 = getSystemProperty(r0);
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 != 0) goto L_0x0015;
    L_0x0010:
        r0 = parseDisplaySize(r0);	 Catch:{ NumberFormatException -> 0x0015 }
        return r0;
    L_0x0015:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.parsePhysicalDisplaySizeFromSystemProperties(java.lang.String, android.view.Display):android.graphics.Point");
    }

    private static Point getPhysicalDisplaySize(@NonNull Context context, @NonNull Display display) {
        Point parsePhysicalDisplaySizeFromSystemProperties;
        if (VERSION.SDK_INT < 28) {
            parsePhysicalDisplaySizeFromSystemProperties = parsePhysicalDisplaySizeFromSystemProperties("sys.display-size", display);
        } else {
            parsePhysicalDisplaySizeFromSystemProperties = parsePhysicalDisplaySizeFromSystemProperties("vendor.display-size", display);
        }
        if (parsePhysicalDisplaySizeFromSystemProperties != null) {
            return parsePhysicalDisplaySizeFromSystemProperties;
        }
        if (isSonyBravia4kTv(context) != null) {
            return new Point(DISPLAY_SIZE_4K_WIDTH, DISPLAY_SIZE_4K_HEIGHT);
        }
        context = new Point();
        int i = VERSION.SDK_INT;
        if (i >= 23) {
            display = display.getMode();
            context.x = display.getPhysicalWidth();
            context.y = display.getPhysicalHeight();
        } else if (i >= 17) {
            display.getRealSize(context);
        } else {
            display.getSize(context);
        }
        return context;
    }

    private static boolean isSonyBravia4kTv(@NonNull Context context) {
        if (isTv(context)) {
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd") != null) {
                return true;
            }
        }
        return null;
    }
}
