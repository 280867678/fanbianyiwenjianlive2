package com.yalantis1.ucrop1.immersion;

import android.os.Build.VERSION;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;

public class CropImmersiveManage {
    public static boolean immersiveUseful() {
        return VERSION.SDK_INT >= 23;
    }

    public static void immersiveAboveAPI23(AppCompatActivity appCompatActivity, int i, int i2, boolean z) {
        if (VERSION.SDK_INT >= 23) {
            immersiveAboveAPI23(appCompatActivity, false, false, i, i2, z);
        }
    }

    public static void immersiveAboveAPI23(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3) {
        try {
            Window window = appCompatActivity.getWindow();
            if (VERSION.SDK_INT < 19 || VERSION.SDK_INT >= 21) {
                if (VERSION.SDK_INT >= 21) {
                    boolean z4 = false;
                    if (z && z2) {
                        window.clearFlags(201326592);
                        if (i == 0) {
                            z4 = true;
                        }
                        CropLightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                        window.addFlags(Integer.MIN_VALUE);
                    } else if (!z && !z2) {
                        window.requestFeature(1);
                        window.clearFlags(201326592);
                        if (i == 0) {
                            z4 = true;
                        }
                        CropLightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                        window.addFlags(Integer.MIN_VALUE);
                    } else if (!z && z2) {
                        window.requestFeature(1);
                        window.clearFlags(201326592);
                        if (i == 0) {
                            z4 = true;
                        }
                        CropLightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                        window.addFlags(Integer.MIN_VALUE);
                    } else {
                        return;
                    }
                    window.setStatusBarColor(i);
                    window.setNavigationBarColor(i2);
                }
            }
            window.setFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR, BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        } catch (AppCompatActivity appCompatActivity2) {
            appCompatActivity2.printStackTrace();
        }
    }
}
