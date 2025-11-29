package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.ViewGroup;

public class ViewOverlayUtils {
    private static final BaseViewOverlayUtils IMPL;

    static class BaseViewOverlayUtils {
        BaseViewOverlayUtils() {
        }

        public void addOverlay(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.getOverlay(viewGroup).addDrawable(drawable);
        }

        public void removeOverlay(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.getOverlay(viewGroup).removeDrawable(drawable);
        }
    }

    @TargetApi(18)
    static class JellyBeanMR2ViewUtils extends BaseViewOverlayUtils {
        JellyBeanMR2ViewUtils() {
        }

        public void addOverlay(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        public void removeOverlay(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (VERSION.SDK_INT >= 18) {
            IMPL = new JellyBeanMR2ViewUtils();
        } else {
            IMPL = new BaseViewOverlayUtils();
        }
    }

    public static void addOverlay(ViewGroup viewGroup, Drawable drawable) {
        IMPL.addOverlay(viewGroup, drawable);
    }

    public static void removeOverlay(ViewGroup viewGroup, Drawable drawable) {
        IMPL.removeOverlay(viewGroup, drawable);
    }
}
