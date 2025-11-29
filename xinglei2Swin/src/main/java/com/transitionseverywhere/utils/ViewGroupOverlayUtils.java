package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;

public class ViewGroupOverlayUtils {
    private static final BaseViewGroupOverlayUtils IMPL;

    static class BaseViewGroupOverlayUtils {
        BaseViewGroupOverlayUtils() {
        }

        public void addOverlay(ViewGroup viewGroup, View view, int i, int i2) {
            viewGroup = ViewOverlayPreJellybean.getOverlay(viewGroup);
            if (viewGroup != null) {
                viewGroup.addView(view, i, i2);
            }
        }

        public void removeOverlay(ViewGroup viewGroup, View view) {
            viewGroup = ViewOverlayPreJellybean.getOverlay(viewGroup);
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }

        public void moveViewInOverlay(ViewGroup viewGroup, View view, int i, int i2) {
            viewGroup = ViewOverlayPreJellybean.getOverlay(viewGroup);
            if (viewGroup != null) {
                viewGroup.moveView(view, i, i2);
            }
        }

        public void initializeOverlay(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.getOverlay(viewGroup);
        }

        public int[] getLocationOnScreenOfOverlayView(ViewGroup viewGroup, View view) {
            viewGroup = new int[2];
            view.getLocationOnScreen(viewGroup);
            return viewGroup;
        }

        public void addCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() && (view.getParent() instanceof ViewGroup)) {
                z = ViewOverlayPreJellybean.getOverlay((ViewGroup) view.getParent());
                if (i == 1) {
                    z.addDrawable(bitmapDrawable2);
                }
                z.addDrawable(bitmapDrawable);
            }
        }

        public void removeCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() && (view.getParent() instanceof ViewGroup)) {
                z = ViewOverlayPreJellybean.getOverlay((ViewGroup) view.getParent());
                z.removeDrawable(bitmapDrawable);
                if (i == 1) {
                    z.removeDrawable(bitmapDrawable2);
                }
            }
        }
    }

    @TargetApi(18)
    static class JellyBeanMR2ViewGroupUtils extends BaseViewGroupOverlayUtils {
        public void initializeOverlay(ViewGroup viewGroup) {
        }

        JellyBeanMR2ViewGroupUtils() {
        }

        public void addOverlay(ViewGroup viewGroup, View view, int i, int i2) {
            moveViewInOverlay(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        public void removeOverlay(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }

        public void moveViewInOverlay(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[null]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        public void addCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            z = getViewOverlay(z, view);
            if (i == 1) {
                z.add(bitmapDrawable2);
            }
            z.add(bitmapDrawable);
        }

        public int[] getLocationOnScreenOfOverlayView(ViewGroup viewGroup, View view) {
            r0 = new int[2];
            viewGroup.getLocationOnScreen(r0);
            r0[0] = r0[0] + view.getLeft();
            r0[1] = r0[1] + view.getTop();
            return r0;
        }

        public void removeCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            z = getViewOverlay(z, view);
            z.remove(bitmapDrawable);
            if (i == 1) {
                z.remove(bitmapDrawable2);
            }
        }

        private static ViewOverlay getViewOverlay(boolean z, View view) {
            return z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
        }
    }

    static {
        if (VERSION.SDK_INT >= 18) {
            IMPL = new JellyBeanMR2ViewGroupUtils();
        } else {
            IMPL = new BaseViewGroupOverlayUtils();
        }
    }

    public static void addOverlay(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            IMPL.addOverlay(viewGroup, view, i, i2);
        }
    }

    public static void initializeOverlay(ViewGroup viewGroup) {
        IMPL.initializeOverlay(viewGroup);
    }

    public static void removeOverlay(ViewGroup viewGroup, View view) {
        if (view != null) {
            IMPL.removeOverlay(viewGroup, view);
        }
    }

    public static void moveViewInOverlay(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            IMPL.moveViewInOverlay(viewGroup, view, i, i2);
        }
    }

    public static int[] getLocationOnScreenOfOverlayView(ViewGroup viewGroup, View view) {
        return view != null ? IMPL.getLocationOnScreenOfOverlayView(viewGroup, view) : new int[2];
    }

    public static void addCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            IMPL.addCrossfadeOverlay(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }

    public static void removeCrossfadeOverlay(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            IMPL.removeCrossfadeOverlay(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }
}
