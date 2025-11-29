package com.hjq.xtoast;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.draggable.BaseDraggable;
import com.hjq.xtoast.draggable.MovingDraggable;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes6.dex */
public class XToast<X extends XToast<?>> {
    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private Context mContext;
    private BaseDraggable mDraggable;
    private int mDuration;
    private ToastLifecycle mLifecycle;
    private OnToastListener mListener;
    private View mRootView;
    private boolean mShow;
    private WindowManager mWindowManager;
    private WindowManager.LayoutParams mWindowParams;

    /* loaded from: classes6.dex */
    public interface OnClickListener<V extends View> {
        void onClick(XToast<?> xToast, V v);
    }

    /* loaded from: classes6.dex */
    public interface OnToastListener {
        void onDismiss(XToast<?> xToast);

        void onShow(XToast<?> xToast);
    }

    /* loaded from: classes6.dex */
    public interface OnTouchListener<V extends View> {
        boolean onTouch(XToast<?> xToast, V v, MotionEvent motionEvent);
    }

    public XToast(Activity activity) {
        this((Context) activity);
        if (!((activity.getWindow().getAttributes().flags & 1024) == 0 && (activity.getWindow().getDecorView().getSystemUiVisibility() & 4) == 0)) {
            addWindowFlags(1024);
        }
        this.mLifecycle = new ToastLifecycle(this, activity);
    }

    public XToast(Application application) {
        this((Context) application);
        if (Build.VERSION.SDK_INT >= 26) {
            setWindowType(2038);
        } else {
            setWindowType(2003);
        }
    }

    private XToast(Context context) {
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        this.mWindowParams = new WindowManager.LayoutParams();
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 16973828;
        layoutParams.packageName = context.getPackageName();
        this.mWindowParams.flags = TbsListener.ErrorCode.STARTDOWNLOAD_9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWidth(int i) {
        this.mWindowParams.width = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHeight(int i) {
        this.mWindowParams.height = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setGravity(int i) {
        this.mWindowParams.gravity = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setOrientation(int i) {
        this.mWindowParams.screenOrientation = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setXOffset(int i) {
        this.mWindowParams.x = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setYOffset(int i) {
        this.mWindowParams.y = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setOutsideTouchable(boolean z) {
        if (z) {
            addWindowFlags(40);
        } else {
            clearWindowFlags(40);
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBackgroundDimAmount(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("are you ok?");
        }
        this.mWindowParams.dimAmount = f;
        if (f != 0.0f) {
            addWindowFlags(2);
        } else {
            clearWindowFlags(2);
        }
        update();
        return this;
    }

    public boolean hasWindowFlags(int i) {
        return (i & this.mWindowParams.flags) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X addWindowFlags(int i) {
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        layoutParams.flags = i | layoutParams.flags;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X clearWindowFlags(int i) {
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        layoutParams.flags = (i ^ (-1)) & layoutParams.flags;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowFlags(int i) {
        this.mWindowParams.flags = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowType(int i) {
        this.mWindowParams.type = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setAnimStyle(int i) {
        this.mWindowParams.windowAnimations = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setSoftInputMode(int i) {
        this.mWindowParams.softInputMode = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowToken(IBinder iBinder) {
        this.mWindowParams.token = iBinder;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowAlpha(float f) {
        this.mWindowParams.alpha = f;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVerticalMargin(float f) {
        this.mWindowParams.verticalMargin = f;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHorizontalMargin(float f) {
        this.mWindowParams.horizontalMargin = f;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBitmapFormat(int i) {
        this.mWindowParams.format = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setSystemUiVisibility(int i) {
        this.mWindowParams.systemUiVisibility = i;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVerticalWeight(float f) {
        this.mWindowParams.verticalWeight = f;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setLayoutInDisplayCutoutMode(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.mWindowParams.layoutInDisplayCutoutMode = i;
            update();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setPreferredDisplayModeId(int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.mWindowParams.preferredDisplayModeId = i;
            update();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowParams(WindowManager.LayoutParams layoutParams) {
        this.mWindowParams = layoutParams;
        update();
        return this;
    }

    public X setDraggable() {
        return setDraggable(new MovingDraggable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setDraggable(BaseDraggable baseDraggable) {
        if (hasWindowFlags(16)) {
            clearWindowFlags(16);
        }
        if (hasWindowFlags(512)) {
            clearWindowFlags(512);
        }
        this.mDraggable = baseDraggable;
        if (isShow()) {
            update();
            this.mDraggable.start(this);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setDuration(int i) {
        this.mDuration = i;
        if (isShow() && this.mDuration != 0) {
            removeCallbacks();
            postDelayed(new CancelRunnable(this), this.mDuration);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setOnToastListener(OnToastListener onToastListener) {
        this.mListener = onToastListener;
        return this;
    }

    public X setView(int i) {
        return setView(LayoutInflater.from(this.mContext).inflate(i, (ViewGroup) new FrameLayout(this.mContext), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setView(View view) {
        int i;
        this.mRootView = view;
        ViewGroup.LayoutParams layoutParams = this.mRootView.getLayoutParams();
        if (layoutParams != null && this.mWindowParams.width == -2 && this.mWindowParams.height == -2) {
            setWidth(layoutParams.width);
            setHeight(layoutParams.height);
        }
        if (this.mWindowParams.gravity == 0) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int i2 = ((FrameLayout.LayoutParams) layoutParams).gravity;
                if (i2 != -1) {
                    setGravity(i2);
                }
            } else if ((layoutParams instanceof LinearLayout.LayoutParams) && (i = ((LinearLayout.LayoutParams) layoutParams).gravity) != -1) {
                setGravity(i);
            }
            if (this.mWindowParams.gravity == 0) {
                setGravity(17);
            }
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X show() {
        if (this.mRootView == null || this.mWindowParams == null) {
            throw new IllegalArgumentException("WindowParams and view cannot be empty");
        } else if (this.mShow) {
            update();
            return this;
        } else {
            Context context = this.mContext;
            if ((context instanceof Activity) && (((Activity) context).isFinishing() || (Build.VERSION.SDK_INT >= 17 && ((Activity) this.mContext).isDestroyed()))) {
                return this;
            }
            try {
                if (this.mRootView.getParent() != null) {
                    this.mWindowManager.removeViewImmediate(this.mRootView);
                }
                this.mWindowManager.addView(this.mRootView, this.mWindowParams);
                this.mShow = true;
                if (this.mDuration != 0) {
                    postDelayed(new CancelRunnable(this), this.mDuration);
                }
                if (this.mDraggable != null) {
                    this.mDraggable.start(this);
                }
                if (this.mLifecycle != null) {
                    this.mLifecycle.register();
                }
                if (this.mListener != null) {
                    this.mListener.onShow(this);
                }
            } catch (WindowManager.BadTokenException | IllegalArgumentException | IllegalStateException | NullPointerException e) {
                e.printStackTrace();
            }
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X cancel() {
        if (!this.mShow) {
            return this;
        }
        try {
            try {
                if (this.mLifecycle != null) {
                    this.mLifecycle.unregister();
                }
                this.mWindowManager.removeViewImmediate(this.mRootView);
                if (this.mListener != null) {
                    this.mListener.onDismiss(this);
                }
            } finally {
                this.mShow = false;
            }
        } catch (IllegalArgumentException | IllegalStateException | NullPointerException e) {
            e.printStackTrace();
        }
        return this;
    }

    public void update() {
        if (isShow()) {
            this.mWindowManager.updateViewLayout(this.mRootView, this.mWindowParams);
        }
    }

    public void recycle() {
        this.mContext = null;
        this.mRootView = null;
        this.mWindowManager = null;
        this.mWindowParams = null;
        this.mLifecycle = null;
        this.mDraggable = null;
        this.mListener = null;
    }

    public boolean isShow() {
        return this.mShow;
    }

    public WindowManager getWindowManager() {
        return this.mWindowManager;
    }

    public WindowManager.LayoutParams getWindowParams() {
        return this.mWindowParams;
    }

    public Context getContext() {
        return this.mContext;
    }

    public View getView() {
        return this.mRootView;
    }

    public <V extends View> V findViewById(int i) {
        View view = this.mRootView;
        if (view != null) {
            return (V) view.findViewById(i);
        }
        throw new IllegalStateException("Please setup view");
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this.mContext, cls));
    }

    public void startActivity(Intent intent) {
        if (!(this.mContext instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.mContext.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVisibility(int i, int i2) {
        findViewById(i).setVisibility(i2);
        return this;
    }

    public X setText(int i) {
        return setText(16908299, i);
    }

    public X setText(int i, int i2) {
        return setText(i, this.mContext.getResources().getString(i2));
    }

    public X setText(CharSequence charSequence) {
        return setText(16908299, charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setText(int i, CharSequence charSequence) {
        ((TextView) findViewById(i)).setText(charSequence);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setTextColor(int i, int i2) {
        ((TextView) findViewById(i)).setTextColor(i2);
        return this;
    }

    public X setHint(int i, int i2) {
        return setHint(i, this.mContext.getResources().getString(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHint(int i, CharSequence charSequence) {
        ((TextView) findViewById(i)).setHint(charSequence);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHintColor(int i, int i2) {
        ((TextView) findViewById(i)).setHintTextColor(i2);
        return this;
    }

    public X setBackground(int i, int i2) {
        Drawable drawable;
        if (Build.VERSION.SDK_INT >= 21) {
            drawable = this.mContext.getDrawable(i2);
        } else {
            drawable = this.mContext.getResources().getDrawable(i2);
        }
        return setBackground(i, drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBackground(int i, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            findViewById(i).setBackground(drawable);
        } else {
            findViewById(i).setBackgroundDrawable(drawable);
        }
        return this;
    }

    public X setImageDrawable(int i, int i2) {
        Drawable drawable;
        if (Build.VERSION.SDK_INT >= 21) {
            drawable = this.mContext.getDrawable(i2);
        } else {
            drawable = this.mContext.getResources().getDrawable(i2);
        }
        return setImageDrawable(i, drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setImageDrawable(int i, Drawable drawable) {
        ((ImageView) findViewById(i)).setImageDrawable(drawable);
        return this;
    }

    public Handler getHandler() {
        return HANDLER;
    }

    public boolean post(Runnable runnable) {
        return postDelayed(runnable, 0L);
    }

    public boolean postDelayed(Runnable runnable, long j) {
        if (j < 0) {
            j = 0;
        }
        return postAtTime(runnable, SystemClock.uptimeMillis() + j);
    }

    public boolean postAtTime(Runnable runnable, long j) {
        return HANDLER.postAtTime(runnable, this, j);
    }

    public void removeCallbacks() {
        HANDLER.removeCallbacksAndMessages(this);
    }

    public X setOnClickListener(OnClickListener<? extends View> onClickListener) {
        return setOnClickListener(this.mRootView, onClickListener);
    }

    public X setOnClickListener(int i, OnClickListener<? extends View> onClickListener) {
        return setOnClickListener(findViewById(i), onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private X setOnClickListener(View view, OnClickListener<? extends View> onClickListener) {
        if (hasWindowFlags(16)) {
            clearWindowFlags(16);
        }
        view.setClickable(true);
        view.setOnClickListener(new ViewClickWrapper(this, onClickListener));
        return this;
    }

    public X setOnTouchListener(OnTouchListener<? extends View> onTouchListener) {
        return setOnTouchListener(this.mRootView, onTouchListener);
    }

    public X setOnTouchListener(int i, OnTouchListener<? extends View> onTouchListener) {
        return setOnTouchListener(findViewById(i), onTouchListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private X setOnTouchListener(View view, OnTouchListener<? extends View> onTouchListener) {
        if (hasWindowFlags(16)) {
            clearWindowFlags(16);
        }
        view.setEnabled(true);
        view.setOnTouchListener(new ViewTouchWrapper(this, onTouchListener));
        return this;
    }
}
