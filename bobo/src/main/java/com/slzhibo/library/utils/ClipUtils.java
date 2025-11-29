package com.slzhibo.library.utils;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.blankj.utilcode.util.ConvertUtils;

public class ClipUtils {
    public static void clipWithDefaultRadius(View view) {
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.setOutlineProvider(new ViewOutlineProvider() {
                /* class com.slzhibo.library.utils.ClipUtils.AnonymousClass1 */

                public void getOutline(View view, Outline outline) {
                    Rect rect = new Rect();
                    view.getGlobalVisibleRect(rect);
                    outline.setRoundRect(new Rect(0, 0, (rect.right - rect.left) - 0, (rect.bottom - rect.top) - 0), (float) ConvertUtils.dp2px(14.0f));
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static void clip(View view, final float f) {
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.setOutlineProvider(new ViewOutlineProvider() {
                /* class com.slzhibo.library.utils.ClipUtils.AnonymousClass2 */

                public void getOutline(View view, Outline outline) {
                    Rect rect = new Rect();
                    view.getGlobalVisibleRect(rect);
                    outline.setRoundRect(new Rect(0, 0, (rect.right - rect.left) - 0, (rect.bottom - rect.top) - 0), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static void cancelClip(View view) {
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.setClipToOutline(false);
        }
    }
}
