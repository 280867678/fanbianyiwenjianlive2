package me.jessyan.autosize;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.unit.Subunits;
import me.jessyan.autosize.utils.Preconditions;

public final class AutoSizeCompat {
    private static final int MODE_DEVICE_SIZE = Integer.MIN_VALUE;
    private static final int MODE_MASK = -1073741824;
    private static final int MODE_ON_WIDTH = 1073741824;
    private static final int MODE_SHIFT = 30;
    private static SparseArray<DisplayMetricsInfo> mCache = new SparseArray();

    /* renamed from: me.jessyan.autosize.AutoSizeCompat$1 */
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
            throw new UnsupportedOperationException("Method not decompiled: me.jessyan.autosize.AutoSizeCompat.1.<clinit>():void");
        }
    }

    private AutoSizeCompat() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static void autoConvertDensityOfGlobal(Resources resources) {
        if (AutoSizeConfig.getInstance().isBaseOnWidth()) {
            autoConvertDensityBaseOnWidth(resources, (float) AutoSizeConfig.getInstance().getDesignWidthInDp());
        } else {
            autoConvertDensityBaseOnHeight(resources, (float) AutoSizeConfig.getInstance().getDesignHeightInDp());
        }
    }

    public static void autoConvertDensityOfCustomAdapt(Resources resources, CustomAdapt customAdapt) {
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
        autoConvertDensity(resources, sizeInDp, customAdapt.isBaseOnWidth());
    }

    public static void autoConvertDensityOfExternalAdaptInfo(Resources resources, ExternalAdaptInfo externalAdaptInfo) {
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
        autoConvertDensity(resources, sizeInDp, externalAdaptInfo.isBaseOnWidth());
    }

    public static void autoConvertDensityBaseOnWidth(Resources resources, float f) {
        autoConvertDensity(resources, f, true);
    }

    public static void autoConvertDensityBaseOnHeight(Resources resources, float f) {
        autoConvertDensity(resources, f, false);
    }

    public static void autoConvertDensity(Resources resources, float f, boolean z) {
        float designWidth;
        int screenWidth;
        float f2;
        float privateFontScale;
        int i;
        int screenWidth2;
        int screenHeight;
        Resources resources2 = resources;
        Preconditions.checkNotNull(resources2, "resources == null");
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
            designWidth = (((float) screenWidth4) * 1.0f) / designWidth;
            SparseArray sparseArray = mCache;
            f = designWidth;
            DisplayMetricsInfo displayMetricsInfo2 = r6;
            DisplayMetricsInfo displayMetricsInfo3 = new DisplayMetricsInfo(f2, i, privateFontScale, designWidth, screenWidth2, screenHeight);
            sparseArray.put(screenWidth, displayMetricsInfo2);
            designWidth = f;
        } else {
            f2 = displayMetricsInfo.getDensity();
            i = displayMetricsInfo.getDensityDpi();
            privateFontScale = displayMetricsInfo.getScaledDensity();
            designWidth = displayMetricsInfo.getXdpi();
            screenWidth2 = displayMetricsInfo.getScreenWidthDp();
            screenHeight = displayMetricsInfo.getScreenHeightDp();
        }
        setDensity(resources2, f2, i, privateFontScale, designWidth);
        setScreenSizeDp(resources2, screenWidth2, screenHeight);
    }

    public static void cancelAdapt(Resources resources) {
        float f;
        Preconditions.checkMainThread();
        float initXdpi = AutoSizeConfig.getInstance().getInitXdpi();
        int i = AnonymousClass1.$SwitchMap$me$jessyan$autosize$unit$Subunits[AutoSizeConfig.getInstance().getUnitsManager().getSupportSubunits().ordinal()];
        if (i == 1) {
            f = 72.0f;
        } else if (i != 2) {
            setDensity(resources, AutoSizeConfig.getInstance().getInitDensity(), AutoSizeConfig.getInstance().getInitDensityDpi(), AutoSizeConfig.getInstance().getInitScaledDensity(), initXdpi);
            setScreenSizeDp(resources, AutoSizeConfig.getInstance().getInitScreenWidthDp(), AutoSizeConfig.getInstance().getInitScreenHeightDp());
        } else {
            f = 25.4f;
        }
        initXdpi /= f;
        setDensity(resources, AutoSizeConfig.getInstance().getInitDensity(), AutoSizeConfig.getInstance().getInitDensityDpi(), AutoSizeConfig.getInstance().getInitScaledDensity(), initXdpi);
        setScreenSizeDp(resources, AutoSizeConfig.getInstance().getInitScreenWidthDp(), AutoSizeConfig.getInstance().getInitScreenHeightDp());
    }

    private static void setDensity(Resources resources, float f, int i, float f2, float f3) {
        setDensity(resources.getDisplayMetrics(), f, i, f2, f3);
        setDensity(AutoSizeConfig.getInstance().getApplication().getResources().getDisplayMetrics(), f, i, f2, f3);
        DisplayMetrics metricsOnMiui = getMetricsOnMiui(resources);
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

    private static void setScreenSizeDp(Resources resources, int i, int i2) {
        if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP() && AutoSizeConfig.getInstance().getUnitsManager().isSupportScreenSizeDP()) {
            setScreenSizeDp(resources.getConfiguration(), i, i2);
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
        throw new UnsupportedOperationException("Method not decompiled: me.jessyan.autosize.AutoSizeCompat.getMetricsOnMiui(android.content.res.Resources):android.util.DisplayMetrics");
    }
}
