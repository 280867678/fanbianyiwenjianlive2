package me.jessyan.autosize;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import java.util.Locale;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.unit.Subunits;
import me.jessyan.autosize.utils.AutoSizeLog;
import me.jessyan.autosize.utils.Preconditions;

public final class AutoSize {
    private static final int MODE_DEVICE_SIZE = Integer.MIN_VALUE;
    private static final int MODE_MASK = -1073741824;
    private static final int MODE_ON_WIDTH = 1073741824;
    private static final int MODE_SHIFT = 30;
    private static SparseArray<DisplayMetricsInfo> mCache = new SparseArray();

    /* renamed from: me.jessyan.autosize.AutoSize$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$me$jessyan$autosize$unit$Subunits = new int[Subunits.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = me.jessyan.autosize.unit.Subunits.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$me$jessyan$autosize$unit$Subunits = r0;
            r0 = $SwitchMap$me$jessyan$autosize$unit$Subunits;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = me.jessyan.autosize.unit.Subunits.PT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$me$jessyan$autosize$unit$Subunits;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = me.jessyan.autosize.unit.Subunits.MM;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$me$jessyan$autosize$unit$Subunits;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = me.jessyan.autosize.unit.Subunits.NONE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$me$jessyan$autosize$unit$Subunits;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = me.jessyan.autosize.unit.Subunits.IN;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: me.jessyan.autosize.AutoSize.1.<clinit>():void");
        }
    }

    private AutoSize() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static boolean checkInit() {
        return AutoSizeConfig.getInstance().getInitDensity() != -1.0f;
    }

    public static void checkAndInit(Application application) {
        if (!checkInit()) {
            AutoSizeConfig.getInstance().setLog(true).init(application).setUseDeviceSize(false);
        }
    }

    public static void autoConvertDensityOfGlobal(Activity activity) {
        if (AutoSizeConfig.getInstance().isBaseOnWidth()) {
            autoConvertDensityBaseOnWidth(activity, (float) AutoSizeConfig.getInstance().getDesignWidthInDp());
        } else {
            autoConvertDensityBaseOnHeight(activity, (float) AutoSizeConfig.getInstance().getDesignHeightInDp());
        }
    }

    public static void autoConvertDensityOfCustomAdapt(Activity activity, CustomAdapt customAdapt) {
        Preconditions.checkNotNull(customAdapt, "customAdapt == null");
        float sizeInDp = customAdapt.getSizeInDp();
        if (sizeInDp <= 0.0f) {
            int designWidthInDp;
            if (customAdapt.isBaseOnWidth()) {
                designWidthInDp = AutoSizeConfig.getInstance().getDesignWidthInDp();
            } else {
                designWidthInDp = AutoSizeConfig.getInstance().getDesignHeightInDp();
            }
            sizeInDp = (float) designWidthInDp;
        }
        autoConvertDensity(activity, sizeInDp, customAdapt.isBaseOnWidth());
    }

    public static void autoConvertDensityOfExternalAdaptInfo(Activity activity, ExternalAdaptInfo externalAdaptInfo) {
        Preconditions.checkNotNull(externalAdaptInfo, "externalAdaptInfo == null");
        float sizeInDp = externalAdaptInfo.getSizeInDp();
        if (sizeInDp <= 0.0f) {
            int designWidthInDp;
            if (externalAdaptInfo.isBaseOnWidth()) {
                designWidthInDp = AutoSizeConfig.getInstance().getDesignWidthInDp();
            } else {
                designWidthInDp = AutoSizeConfig.getInstance().getDesignHeightInDp();
            }
            sizeInDp = (float) designWidthInDp;
        }
        autoConvertDensity(activity, sizeInDp, externalAdaptInfo.isBaseOnWidth());
    }

    public static void autoConvertDensityBaseOnWidth(Activity activity, float f) {
        autoConvertDensity(activity, f, true);
    }

    public static void autoConvertDensityBaseOnHeight(Activity activity, float f) {
        autoConvertDensity(activity, f, false);
    }

    public static void autoConvertDensity(Activity activity, float f, boolean z) {
        float designWidth;
        int screenWidth;
        float f2;
        float privateFontScale;
        int i;
        int screenWidth2;
        int screenHeight;
        float f3;
        Activity activity2 = activity;
        Preconditions.checkNotNull(activity2, "activity == null");
        Preconditions.checkMainThread();
        if (z) {
            designWidth = AutoSizeConfig.getInstance().getUnitsManager().getDesignWidth();
        } else {
            designWidth = AutoSizeConfig.getInstance().getUnitsManager().getDesignHeight();
        }
        if (designWidth <= 0.0f) {
            designWidth = f;
        }
        if (z) {
            screenWidth = AutoSizeConfig.getInstance().getScreenWidth();
        } else {
            screenWidth = AutoSizeConfig.getInstance().getScreenHeight();
        }
        screenWidth = Math.round(((f + designWidth) + ((float) screenWidth)) * AutoSizeConfig.getInstance().getInitScaledDensity()) & LockFreeTaskQueueCore.MAX_CAPACITY_MASK;
        screenWidth = z ? screenWidth | 1073741824 : screenWidth & -1073741825;
        screenWidth = AutoSizeConfig.getInstance().isUseDeviceSize() ? screenWidth | Integer.MIN_VALUE : screenWidth & Integer.MAX_VALUE;
        DisplayMetricsInfo displayMetricsInfo = (DisplayMetricsInfo) mCache.get(screenWidth);
        if (displayMetricsInfo == null) {
            int screenWidth3;
            int screenWidth4;
            if (z) {
                screenWidth3 = AutoSizeConfig.getInstance().getScreenWidth();
            } else {
                screenWidth3 = AutoSizeConfig.getInstance().getScreenHeight();
            }
            f2 = (((float) screenWidth3) * 1.0f) / f;
            if (AutoSizeConfig.getInstance().getPrivateFontScale() > 0.0f) {
                privateFontScale = AutoSizeConfig.getInstance().getPrivateFontScale();
            } else if (AutoSizeConfig.getInstance().isExcludeFontScale()) {
                privateFontScale = 1.0f;
            } else {
                privateFontScale = (AutoSizeConfig.getInstance().getInitScaledDensity() * 1.0f) / AutoSizeConfig.getInstance().getInitDensity();
            }
            privateFontScale *= f2;
            i = (int) (160.0f * f2);
            screenWidth2 = (int) (((float) AutoSizeConfig.getInstance().getScreenWidth()) / f2);
            screenHeight = (int) (((float) AutoSizeConfig.getInstance().getScreenHeight()) / f2);
            if (z) {
                screenWidth4 = AutoSizeConfig.getInstance().getScreenWidth();
            } else {
                screenWidth4 = AutoSizeConfig.getInstance().getScreenHeight();
            }
            float f4 = (((float) screenWidth4) * 1.0f) / designWidth;
            float f5 = privateFontScale;
            DisplayMetricsInfo displayMetricsInfo2 = r6;
            float f6 = f4;
            SparseArray sparseArray = mCache;
            DisplayMetricsInfo displayMetricsInfo3 = new DisplayMetricsInfo(f2, i, privateFontScale, f4, screenWidth2, screenHeight);
            sparseArray.put(screenWidth, displayMetricsInfo2);
            privateFontScale = f5;
            f3 = f6;
        } else {
            f2 = displayMetricsInfo.getDensity();
            i = displayMetricsInfo.getDensityDpi();
            privateFontScale = displayMetricsInfo.getScaledDensity();
            f3 = displayMetricsInfo.getXdpi();
            screenWidth2 = displayMetricsInfo.getScreenWidthDp();
            screenHeight = displayMetricsInfo.getScreenHeightDp();
        }
        setDensity(activity2, f2, i, privateFontScale, f3);
        setScreenSizeDp(activity2, screenWidth2, screenHeight);
        Locale locale = Locale.ENGLISH;
        Object[] objArr = new Object[13];
        objArr[0] = activity.getClass().getName();
        objArr[1] = activity.getClass().getSimpleName();
        objArr[2] = Boolean.valueOf(z);
        objArr[3] = z ? "designWidthInDp" : "designHeightInDp";
        objArr[4] = Float.valueOf(f);
        objArr[5] = z ? "designWidthInSubunits" : "designHeightInSubunits";
        objArr[6] = Float.valueOf(designWidth);
        objArr[7] = Float.valueOf(f2);
        objArr[8] = Float.valueOf(privateFontScale);
        objArr[9] = Integer.valueOf(i);
        objArr[10] = Float.valueOf(f3);
        objArr[11] = Integer.valueOf(screenWidth2);
        objArr[12] = Integer.valueOf(screenHeight);
        AutoSizeLog.d(String.format(locale, "The %s has been adapted! \n%s Info: isBaseOnWidth = %s, %s = %f, %s = %f, targetDensity = %f, targetScaledDensity = %f, targetDensityDpi = %d, targetXdpi = %f, targetScreenWidthDp = %d, targetScreenHeightDp = %d", objArr));
    }

    public static void cancelAdapt(Activity activity) {
        float f;
        Preconditions.checkMainThread();
        float initXdpi = AutoSizeConfig.getInstance().getInitXdpi();
        int i = AnonymousClass1.$SwitchMap$me$jessyan$autosize$unit$Subunits[AutoSizeConfig.getInstance().getUnitsManager().getSupportSubunits().ordinal()];
        if (i == 1) {
            f = 72.0f;
        } else if (i != 2) {
            setDensity(activity, AutoSizeConfig.getInstance().getInitDensity(), AutoSizeConfig.getInstance().getInitDensityDpi(), AutoSizeConfig.getInstance().getInitScaledDensity(), initXdpi);
            setScreenSizeDp(activity, AutoSizeConfig.getInstance().getInitScreenWidthDp(), AutoSizeConfig.getInstance().getInitScreenHeightDp());
        } else {
            f = 25.4f;
        }
        initXdpi /= f;
        setDensity(activity, AutoSizeConfig.getInstance().getInitDensity(), AutoSizeConfig.getInstance().getInitDensityDpi(), AutoSizeConfig.getInstance().getInitScaledDensity(), initXdpi);
        setScreenSizeDp(activity, AutoSizeConfig.getInstance().getInitScreenWidthDp(), AutoSizeConfig.getInstance().getInitScreenHeightDp());
    }

    public static void initCompatMultiProcess(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(context.getPackageName());
        stringBuilder.append(".autosize-init-provider");
        contentResolver.query(Uri.parse(stringBuilder.toString()), null, null, null, null);
    }

    private static void setDensity(Activity activity, float f, int i, float f2, float f3) {
        setDensity(activity.getResources().getDisplayMetrics(), f, i, f2, f3);
        setDensity(AutoSizeConfig.getInstance().getApplication().getResources().getDisplayMetrics(), f, i, f2, f3);
        DisplayMetrics metricsOnMiui = getMetricsOnMiui(activity.getResources());
        DisplayMetrics metricsOnMiui2 = getMetricsOnMiui(AutoSizeConfig.getInstance().getApplication().getResources());
        if (metricsOnMiui != null) {
            setDensity(metricsOnMiui, f, i, f2, f3);
        }
        if (metricsOnMiui2 != null) {
            setDensity(metricsOnMiui2, f, i, f2, f3);
        }
    }

    private static void setDensity(DisplayMetrics displayMetrics, float f, int i, float f2, float f3) {
        if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP()) {
            displayMetrics.density = f;
            displayMetrics.densityDpi = i;
        }
        if (AutoSizeConfig.getInstance().getUnitsManager().isSupportSP() != null) {
            displayMetrics.scaledDensity = f2;
        }
        int i2 = AnonymousClass1.$SwitchMap$me$jessyan$autosize$unit$Subunits[AutoSizeConfig.getInstance().getUnitsManager().getSupportSubunits().ordinal()];
        if (i2 == 1) {
            displayMetrics.xdpi = f3 * 72.0f;
        } else if (i2 == 2) {
            displayMetrics.xdpi = f3 * 25.4f;
        } else if (i2 == 3) {
        } else {
            if (i2 == 4) {
                displayMetrics.xdpi = f3;
            }
        }
    }

    private static void setScreenSizeDp(Activity activity, int i, int i2) {
        if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP() && AutoSizeConfig.getInstance().getUnitsManager().isSupportScreenSizeDP()) {
            setScreenSizeDp(activity.getResources().getConfiguration(), i, i2);
            setScreenSizeDp(AutoSizeConfig.getInstance().getApplication().getResources().getConfiguration(), i, i2);
        }
    }

    private static void setScreenSizeDp(Configuration configuration, int i, int i2) {
        configuration.screenWidthDp = i;
        configuration.screenHeightDp = i2;
    }

    private static android.util.DisplayMetrics getMetricsOnMiui(android.content.res.Resources r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = me.jessyan.autosize.AutoSizeConfig.getInstance();
        r0 = r0.isMiui();
        r1 = 0;
        if (r0 == 0) goto L_0x0024;
    L_0x000b:
        r0 = me.jessyan.autosize.AutoSizeConfig.getInstance();
        r0 = r0.getTmpMetricsField();
        if (r0 == 0) goto L_0x0024;
    L_0x0015:
        r0 = me.jessyan.autosize.AutoSizeConfig.getInstance();	 Catch:{ Exception -> 0x0024 }
        r0 = r0.getTmpMetricsField();	 Catch:{ Exception -> 0x0024 }
        r2 = r0.get(r2);	 Catch:{ Exception -> 0x0024 }
        r2 = (android.util.DisplayMetrics) r2;	 Catch:{ Exception -> 0x0024 }
        return r2;
    L_0x0024:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: me.jessyan.autosize.AutoSize.getMetricsOnMiui(android.content.res.Resources):android.util.DisplayMetrics");
    }
}
