package com.lody.virtual.helper.utils;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.lody.virtual.client.core.RomChecker;
import com.lody.virtual.helper.compat.SystemPropertiesCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class OSUtils {
    public static final String KEY_EMUI_VERSION_CODE = "ro.build.version.emui";
    public static final String KEY_MIUI_INTERNAL_STORAGE = "ro.miui.internal.storage";
    public static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    public static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    public static final OSUtils sOSUtils = new OSUtils();
    public boolean emui;
    public boolean flyme;
    public boolean miui;
    public String miuiVersion;

    public OSUtils() {
        Properties properties;
        try {
            properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
        } catch (IOException unused) {
            properties = null;
        }
        if (properties != null) {
            boolean z = true;
            this.emui = !TextUtils.isEmpty(properties.getProperty("ro.build.version.emui"));
            this.miuiVersion = properties.getProperty(KEY_MIUI_VERSION_CODE);
            if (TextUtils.isEmpty(this.miuiVersion) && TextUtils.isEmpty(properties.getProperty("ro.miui.ui.version.name")) && TextUtils.isEmpty(properties.getProperty(KEY_MIUI_INTERNAL_STORAGE))) {
                z = false;
            }
            this.miui = z;
        }
        this.flyme = hasFlyme();
    }

    public static OSUtils getInstance() {
        return sOSUtils;
    }

    private boolean hasFlyme() {
        try {
            return Build.class.getMethod("hasSmartBar", new Class[0]) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean is360UI() {
        String str = SystemPropertiesCompat.get("ro.build.uiversion");
        return str != null && str.toUpperCase().contains("360UI");
    }

    public static boolean isColorOS() {
        return SystemPropertiesCompat.isExist(RomChecker.KEY_VERSION_OPPO) || SystemPropertiesCompat.isExist("ro.rom.different.version");
    }

    public static boolean isLetv() {
        return Build.MANUFACTURER.equalsIgnoreCase("Letv");
    }

    public static boolean isVivo() {
        return SystemPropertiesCompat.isExist("ro.vivo.os.build.display.id");
    }

    public String getMiuiVersion() {
        return this.miuiVersion;
    }

    public boolean isAndroidQ() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public boolean isEmui() {
        return Build.DISPLAY.toUpperCase().startsWith(RomChecker.ROM_EMUI) || SystemPropertiesCompat.get("ro.build.version.emui") != null;
    }

    public boolean isFlyme() {
        return Build.DISPLAY.toLowerCase().contains("flyme");
    }

    public boolean isMiui() {
        return SystemPropertiesCompat.getInt(KEY_MIUI_VERSION_CODE, 0) > 0;
    }
}
