package com.luck.picture.lib.immersive;

import android.os.Build;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;

/* loaded from: classes7.dex */
public class ImmersiveManage {
    public static void immersiveAboveAPI23(AppCompatActivity appCompatActivity, int i, int i2, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            immersiveAboveAPI23(appCompatActivity, false, false, i, i2, z);
        }
    }

    public static void immersiveAboveAPI23(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3) {
        try {
            Window window = appCompatActivity.getWindow();
            if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
                window.setFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR, BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
            } else if (Build.VERSION.SDK_INT >= 21) {
                boolean z4 = false;
                if (z && z2) {
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    LightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else if (!z && !z2) {
                    window.requestFeature(1);
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    LightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else if (!z && z2) {
                    window.requestFeature(1);
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    LightStatusBarUtils.setLightStatusBar(appCompatActivity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    return;
                }
                window.setStatusBarColor(i);
                window.setNavigationBarColor(i2);
            }
        } catch (Exception unused) {
        }
    }
}
