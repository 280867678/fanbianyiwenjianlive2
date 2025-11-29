package com.jess.arms.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.jess.arms.base.Platform;
import com.jess.arms.base.delegate.ActivityDelegate;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;

/* loaded from: classes7.dex */
public class ThirdViewUtil {
    private static int HAS_AUTO_LAYOUT_META = -1;

    private ThirdViewUtil() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static boolean isUseAutolayout() {
        return Platform.DEPENDENCY_AUTO_LAYOUT && HAS_AUTO_LAYOUT_META == 1;
    }

    public static Unbinder bindTarget(Object obj, Object obj2) {
        if (obj2 instanceof Activity) {
            return ButterKnife.bind(obj, (Activity) obj2);
        }
        if (obj2 instanceof View) {
            return ButterKnife.bind(obj, (View) obj2);
        }
        if (obj2 instanceof Dialog) {
            return ButterKnife.bind(obj, (Dialog) obj2);
        }
        return Unbinder.EMPTY;
    }

    @Nullable
    public static View convertAutoView(String str, Context context, AttributeSet attributeSet) {
        if (!Platform.DEPENDENCY_AUTO_LAYOUT) {
            return null;
        }
        if (HAS_AUTO_LAYOUT_META == -1) {
            HAS_AUTO_LAYOUT_META = 1;
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if (applicationInfo == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("design_width") || !applicationInfo.metaData.containsKey("design_height")) {
                    HAS_AUTO_LAYOUT_META = 0;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HAS_AUTO_LAYOUT_META = 0;
            }
        }
        if (HAS_AUTO_LAYOUT_META == 0) {
            return null;
        }
        if (str.equals(ActivityDelegate.LAYOUT_FRAMELAYOUT)) {
            return new AutoFrameLayout(context, attributeSet);
        }
        if (str.equals(ActivityDelegate.LAYOUT_LINEARLAYOUT)) {
            return new AutoLinearLayout(context, attributeSet);
        }
        if (str.equals(ActivityDelegate.LAYOUT_RELATIVELAYOUT)) {
            return new AutoRelativeLayout(context, attributeSet);
        }
        return null;
    }
}
