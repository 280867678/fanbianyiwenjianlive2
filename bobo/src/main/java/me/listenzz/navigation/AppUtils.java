package me.listenzz.navigation;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewCompat;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.eclipsesource.v8.Platform;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.youdao.sdk.app.LanguageUtils;
import java.lang.reflect.Method;

public class AppUtils {
    private static final String BRAND = Build.BRAND.toLowerCase();
    private static final String MIUI_NOTCH = "ro.miui.notch";
    public static final int NOTCH_IN_SCREEN_VOIO = 32;
    public static final int ROUNDED_IN_SCREEN_VOIO = 8;
    private static final String TAG = "Navigation";
    private static volatile boolean sHasCheckCutout;
    private static volatile boolean sIsCutout;
    private static int statusBarHeight = -1;

    public static int toGrey(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    private AppUtils() {
    }

    public static boolean isBlackColor(int i, int i2) {
        return toGrey(i) < i2;
    }

    public static String colorToString(@ColorInt int i) {
        return String.format("#%08X", Integer.valueOf(i));
    }

    public static Bitmap createBitmapFromView(View view) {
        view.clearFocus();
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        if (createBitmap != null) {
            Canvas canvas = new Canvas();
            canvas.setBitmap(createBitmap);
            canvas.save();
            canvas.drawColor(0);
            view.draw(canvas);
            canvas.restore();
            canvas.setBitmap(null);
        }
        return createBitmap;
    }

    public static int getScreenWidth(Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return point.x;
    }

    public static int fetchContextColor(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    public static int fetchContextDimension(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        obtainStyledAttributes.recycle();
        return dimensionPixelOffset;
    }

    public static int fetchContextResource(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int dp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void hideSoftInput(View view) {
        InputMethodManager inputMethodManager;
        if (view != null && view.getContext() != null && (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean isHuawei() {
        return BRAND.contains("huawei") || BRAND.contains("honor");
    }

    public static boolean isXiaomi() {
        return Build.MANUFACTURER.toLowerCase().equals("xiaomi");
    }

    public static boolean isVivo() {
        return BRAND.contains("vivo") || BRAND.contains("bbk");
    }

    public static boolean isOppo() {
        return BRAND.contains(LanguageUtils.OPPO_PROFILE);
    }

    public static void setStatusBarTranslucent(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            setRenderContentInShortEdgeCutoutAreas(window, z);
            View decorView = window.getDecorView();
            if (z) {
                decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                    /* class me.listenzz.navigation.AppUtils.AnonymousClass1 */

                    @TargetApi(21)
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
                        return onApplyWindowInsets.replaceSystemWindowInsets(onApplyWindowInsets.getSystemWindowInsetLeft(), 0, onApplyWindowInsets.getSystemWindowInsetRight(), onApplyWindowInsets.getSystemWindowInsetBottom());
                    }
                });
            } else {
                decorView.setOnApplyWindowInsetsListener(null);
            }
            ViewCompat.requestApplyInsets(decorView);
        } else if (Build.VERSION.SDK_INT >= 19) {
            if (z) {
                window.addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
            } else {
                window.clearFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
            }
            ViewCompat.requestApplyInsets(window.getDecorView());
        }
    }

    public static boolean shouldAdjustStatusBarColor(@NonNull AwesomeFragment awesomeFragment) {
        boolean z = !isBlackColor(awesomeFragment.preferredStatusBarColor(), 176);
        if (Build.VERSION.SDK_INT >= 23) {
            return z && awesomeFragment.preferredStatusBarStyle() == BarStyle.LightContent;
        }
        return z;
    }

    public static void setNavigationBarColor(Window window, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (!isHuawei()) {
                setNavigationBarStyle(window, !isBlackColor(i, 176));
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(i);
        }
    }

    public static void setNavigationBarStyle(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 16 : systemUiVisibility & -17);
        }
    }

    public static void setNavigationBarHidden(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(z ? systemUiVisibility | 2 | 4096 : systemUiVisibility & -3 & -4097);
        }
    }

    public static void setStatusBarColor(final Window window, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            window.addFlags(Integer.MIN_VALUE);
            if (z) {
                ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), Integer.valueOf(i));
                ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    /* class me.listenzz.navigation.AppUtils.AnonymousClass2 */

                    @TargetApi(21)
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        window.setStatusBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    }
                });
                ofObject.setDuration(200L).setStartDelay(0);
                ofObject.start();
                return;
            }
            window.setStatusBarColor(i);
        } else if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            final View findViewWithTag = viewGroup.findViewWithTag("custom_status_bar_tag");
            if (findViewWithTag == null) {
                findViewWithTag = new View(window.getContext());
                findViewWithTag.setTag("custom_status_bar_tag");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, getStatusBarHeight(window.getContext()));
                layoutParams.gravity = 48;
                findViewWithTag.setLayoutParams(layoutParams);
                viewGroup.addView(findViewWithTag);
            }
            if (z) {
                Drawable background = findViewWithTag.getBackground();
                int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : Integer.MAX_VALUE;
                if (color != Integer.MAX_VALUE) {
                    ValueAnimator ofObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i));
                    ofObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        /* class me.listenzz.navigation.AppUtils.AnonymousClass3 */

                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            findViewWithTag.setBackground(new ColorDrawable(((Integer) valueAnimator.getAnimatedValue()).intValue()));
                        }
                    });
                    ofObject2.setDuration(200L).setStartDelay(0);
                    ofObject2.start();
                    return;
                }
                findViewWithTag.setBackground(new ColorDrawable(i));
                return;
            }
            findViewWithTag.setBackground(new ColorDrawable(i));
        }
    }

    public static void setStatusBarStyle(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & -8193);
        }
    }

    public static void setStatusBarHidden(Window window, boolean z) {
        View findViewWithTag;
        if (Build.VERSION.SDK_INT >= 19) {
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(z ? systemUiVisibility | 4 | 4096 : systemUiVisibility & -5 & -4097);
        }
        if (Build.VERSION.SDK_INT == 19 && (findViewWithTag = ((ViewGroup) window.getDecorView()).findViewWithTag("custom_status_bar_tag")) != null && findViewWithTag.isClickable() != z) {
            if (z) {
                findViewWithTag.setClickable(true);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(findViewWithTag, "y", (float) (-getStatusBarHeight(window.getContext())));
                ofFloat.setDuration(200L);
                ofFloat.setStartDelay(200);
                ofFloat.start();
                return;
            }
            findViewWithTag.setClickable(false);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(findViewWithTag, "y", 0.0f);
            ofFloat2.setDuration(200L);
            ofFloat2.start();
        }
    }

    public static void appendStatusBarPadding(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19 && view != null) {
            int statusBarHeight2 = getStatusBarHeight(view.getContext());
            view.setPadding(view.getPaddingLeft(), statusBarHeight2, view.getPaddingRight(), view.getPaddingBottom());
            if (i > 0) {
                view.getLayoutParams().height = statusBarHeight2 + i;
                return;
            }
            view.getLayoutParams().height = i;
        }
    }

    public static void removeStatusBarPadding(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19 && view != null) {
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            view.getLayoutParams().height = i;
        }
    }

    public static int getStatusBarHeight(Context context) {
        int i = statusBarHeight;
        if (i != -1) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
        if (identifier > 0) {
            statusBarHeight = context.getResources().getDimensionPixelSize(identifier);
        }
        return statusBarHeight;
    }

    public static boolean isCutout(Activity activity) {
        if (sHasCheckCutout) {
            return sIsCutout;
        }
        boolean z = true;
        sHasCheckCutout = true;
        if (Build.VERSION.SDK_INT < 27) {
            sIsCutout = false;
            return false;
        }
        if (!isHuaweiCutout(activity) && !isOppoCutout(activity) && !isVivoCutout(activity) && !isXiaomiCutout(activity)) {
            z = false;
        }
        sIsCutout = z;
        if (!isGoogleCutoutSupport()) {
            return sIsCutout;
        }
        if (!sIsCutout) {
            Window window = activity.getWindow();
            if (window != null) {
                sIsCutout = attachHasOfficialNotch(window.getDecorView());
            } else {
                throw new IllegalStateException("activity has not attach to window");
            }
        }
        return sIsCutout;
    }

    @TargetApi(28)
    private static boolean attachHasOfficialNotch(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            return rootWindowInsets.getDisplayCutout() != null;
        }
        throw new IllegalStateException("activity has not yet attach to window, you must call `isCutout` after `Activity#onAttachedToWindow` is called.");
    }

    public static boolean isHuaweiCutout(Context context) {
        if (!isHuawei()) {
            return false;
        }
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isOppoCutout(Context context) {
        if (!isOppo()) {
            return false;
        }
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean isVivoCutout(Context context) {
        if (!isVivo()) {
            return false;
        }
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            Method[] declaredMethods = loadClass.getDeclaredMethods();
            if (declaredMethods == null) {
                return false;
            }
            for (Method method : declaredMethods) {
                if (method.getName().equalsIgnoreCase("isFeatureSupport")) {
                    return ((Boolean) method.invoke(loadClass, 32)).booleanValue();
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @SuppressLint({"PrivateApi"})
    public static boolean isXiaomiCutout(Context context) {
        if (!isXiaomi()) {
            return false;
        }
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getInt", String.class, Integer.TYPE);
            declaredMethod.setAccessible(true);
            if (((Integer) declaredMethod.invoke(null, MIUI_NOTCH, 0)).intValue() == 1) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isGoogleCutoutSupport() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static void setRenderContentInShortEdgeCutoutAreas(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (z) {
                attributes.layoutInDisplayCutoutMode = 1;
            } else {
                attributes.layoutInDisplayCutoutMode = 0;
            }
            window.setAttributes(attributes);
        }
    }
}
