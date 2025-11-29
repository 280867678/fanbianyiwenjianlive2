package com.navigationhybrid;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import com.facebook.react.ReactRootView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReactView extends ReactRootView {
    protected static final String TAG = "ReactNative";
    private boolean shouldConsumeTouchEvent = true;

    public ReactView(Context context) {
        super(context);
    }

    public ReactView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ReactView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setShouldConsumeTouchEvent(boolean z) {
        this.shouldConsumeTouchEvent = z;
    }

    @Override // com.facebook.react.ReactRootView
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return this.shouldConsumeTouchEvent;
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.ReactRootView
    public void onAttachedToWindow() {
        removeOnGlobalLayoutListener();
        super.onAttachedToWindow();
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.ReactRootView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnGlobalLayoutListener();
    }

    /* access modifiers changed from: package-private */
    public void addOnGlobalLayoutListener() {
        try {
            Method declaredMethod = ReactRootView.class.getDeclaredMethod("getCustomGlobalLayoutListener", new Class[0]);
            declaredMethod.setAccessible(true);
            if (Build.VERSION.SDK_INT >= 16) {
                getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) declaredMethod.invoke(this, new Object[0]));
            } else {
                getViewTreeObserver().removeGlobalOnLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) declaredMethod.invoke(this, new Object[0]));
            }
            getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) declaredMethod.invoke(this, new Object[0]));
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void removeOnGlobalLayoutListener() {
        try {
            Method declaredMethod = ReactRootView.class.getDeclaredMethod("getCustomGlobalLayoutListener", new Class[0]);
            declaredMethod.setAccessible(true);
            if (Build.VERSION.SDK_INT >= 16) {
                getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) declaredMethod.invoke(this, new Object[0]));
            } else {
                getViewTreeObserver().removeGlobalOnLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) declaredMethod.invoke(this, new Object[0]));
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }
}
