package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build.VERSION;
import android.view.ViewGroup;
import com.transitionseverywhere.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@TargetApi(14)
public class ViewGroupUtils {
    private static final BaseViewGroupUtils IMPL;

    @TargetApi(16)
    static class BaseViewGroupUtils {
        private static final Method METHOD_LAYOUT_TRANSITION_CANCEL = ReflectionUtils.getPrivateMethod(LayoutTransition.class, "cancel", new Class[0]);
        private static LayoutTransition sEmptyLayoutTransition;
        private static Field sFieldLayoutSuppressed;

        BaseViewGroupUtils() {
        }

        public void suppressLayout(final ViewGroup viewGroup, boolean z) {
            if (sEmptyLayoutTransition == null) {
                sEmptyLayoutTransition = new LayoutTransition() {
                    public boolean isChangingLayout() {
                        return true;
                    }
                };
                sEmptyLayoutTransition.setAnimator(2, null);
                sEmptyLayoutTransition.setAnimator(0, null);
                sEmptyLayoutTransition.setAnimator(1, null);
                sEmptyLayoutTransition.setAnimator(3, null);
                sEmptyLayoutTransition.setAnimator(4, null);
            }
            if (z) {
                cancelLayoutTransition(viewGroup);
                z = viewGroup.getLayoutTransition();
                if (z && z != sEmptyLayoutTransition) {
                    viewGroup.setTag(R.id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(sEmptyLayoutTransition);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (!sFieldLayoutSuppressed) {
                sFieldLayoutSuppressed = ReflectionUtils.getPrivateField(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) ReflectionUtils.getFieldValue(viewGroup, Boolean.FALSE, sFieldLayoutSuppressed))) {
                ReflectionUtils.setFieldValue(viewGroup, sFieldLayoutSuppressed, Boolean.valueOf(false));
                viewGroup.requestLayout();
            }
            final LayoutTransition layoutTransition = (LayoutTransition) viewGroup.getTag(R.id.group_layouttransition_backup);
            if (layoutTransition != null) {
                viewGroup.setTag(R.id.group_layouttransition_backup, null);
                viewGroup.post(new Runnable() {
                    public void run() {
                        viewGroup.setLayoutTransition(layoutTransition);
                    }
                });
            }
        }

        public boolean cancelLayoutTransition(ViewGroup viewGroup) {
            if (viewGroup != null) {
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || !layoutTransition.isRunning() || METHOD_LAYOUT_TRANSITION_CANCEL == null)) {
                    ReflectionUtils.invoke(viewGroup.getLayoutTransition(), null, METHOD_LAYOUT_TRANSITION_CANCEL);
                    return true;
                }
            }
            return null;
        }
    }

    @TargetApi(18)
    static class JellyBeanMr2ViewGroupUtils extends BaseViewGroupUtils {
        private static final Method METHOD_suppressLayout = ReflectionUtils.getMethod(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        JellyBeanMr2ViewGroupUtils() {
        }

        public void suppressLayout(ViewGroup viewGroup, boolean z) {
            ReflectionUtils.invoke((Object) viewGroup, null, METHOD_suppressLayout, Boolean.valueOf(z));
        }
    }

    static {
        if (VERSION.SDK_INT >= 18) {
            IMPL = new JellyBeanMr2ViewGroupUtils();
        } else {
            IMPL = new BaseViewGroupUtils();
        }
    }

    public static void suppressLayout(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            IMPL.suppressLayout(viewGroup, z);
        }
    }

    public static boolean cancelLayoutTransition(ViewGroup viewGroup) {
        return IMPL.cancelLayoutTransition(viewGroup);
    }
}
