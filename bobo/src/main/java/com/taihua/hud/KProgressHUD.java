package com.taihua.hud;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import java.util.Date;

public class KProgressHUD implements DialogInterface.OnDismissListener {
    private int mAnimateSpeed = 1;
    private Context mContext;
    private float mCornerRadius = 10.0f;
    private DialogInterface.OnDismissListener mDismissListener;
    private boolean mFinished = false;
    private int mGraceTimeMs = 0;
    private Handler mGraceTimer;
    private boolean mIsAutoDismiss = true;
    private int mMaxProgress;
    private int mMinShowTimeMs;
    private Handler mMinShowTimer;
    private final ProgressDialog mProgressDialog;
    private Date mShowStarted;
    private int mTintColor = -1;
    private int mWindowColor;

    public enum Style {
        SPIN_INDETERMINATE,
        PIE_DETERMINATE,
        ANNULAR_DETERMINATE,
        BAR_DETERMINATE
    }

    public KProgressHUD(Context context) {
        this.mContext = context;
        this.mProgressDialog = new ProgressDialog(context);
        this.mProgressDialog.setOnDismissListener(this);
        this.mWindowColor = context.getResources().getColor(R.color.kprogresshud_default_color);
        setStyle(Style.SPIN_INDETERMINATE);
    }

    public static KProgressHUD create(Context context) {
        return new KProgressHUD(context);
    }

    public static KProgressHUD create(Context context, Style style) {
        return new KProgressHUD(context).setStyle(style);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.taihua.hud.KProgressHUD$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$taihua$hud$KProgressHUD$Style = new int[Style.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            $SwitchMap$com$taihua$hud$KProgressHUD$Style[Style.SPIN_INDETERMINATE.ordinal()] = 1;
            $SwitchMap$com$taihua$hud$KProgressHUD$Style[Style.PIE_DETERMINATE.ordinal()] = 2;
            $SwitchMap$com$taihua$hud$KProgressHUD$Style[Style.ANNULAR_DETERMINATE.ordinal()] = 3;
            try {
                $SwitchMap$com$taihua$hud$KProgressHUD$Style[Style.BAR_DETERMINATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public KProgressHUD setStyle(Style style) {
        View view;
        int i = AnonymousClass3.$SwitchMap$com$taihua$hud$KProgressHUD$Style[style.ordinal()];
        if (i == 1) {
            view = new LoadingView(this.mContext);
        } else if (i == 2) {
            view = new PieView(this.mContext);
        } else if (i != 3) {
            view = i != 4 ? null : new BarView(this.mContext);
        } else {
            view = new AnnularView(this.mContext);
        }
        this.mProgressDialog.setView(view);
        return this;
    }

    public KProgressHUD setSize(int i, int i2) {
        this.mProgressDialog.setSize(i, i2);
        return this;
    }

    @Deprecated
    public KProgressHUD setWindowColor(int i) {
        this.mWindowColor = i;
        return this;
    }

    public KProgressHUD setBackgroundColor(int i) {
        this.mWindowColor = i;
        return this;
    }

    public KProgressHUD setTintColor(int i) {
        this.mTintColor = i;
        return this;
    }

    public KProgressHUD setCornerRadius(float f) {
        this.mCornerRadius = f;
        return this;
    }

    public KProgressHUD setAnimationSpeed(int i) {
        this.mAnimateSpeed = i;
        return this;
    }

    public KProgressHUD setLabel(String str) {
        this.mProgressDialog.setLabel(str);
        return this;
    }

    public KProgressHUD setLabel(String str, int i) {
        this.mProgressDialog.setLabel(str, i);
        return this;
    }

    public KProgressHUD setDetailsLabel(String str) {
        this.mProgressDialog.setDetailsLabel(str);
        return this;
    }

    public KProgressHUD setDetailsLabel(String str, int i) {
        this.mProgressDialog.setDetailsLabel(str, i);
        return this;
    }

    public KProgressHUD setMaxProgress(int i) {
        this.mMaxProgress = i;
        return this;
    }

    public void setProgress(int i) {
        this.mProgressDialog.setProgress(i);
    }

    public KProgressHUD setCustomView(View view) {
        if (view != null) {
            this.mProgressDialog.setView(view);
            return this;
        }
        throw new RuntimeException("Custom view must not be null!");
    }

    public KProgressHUD setCancellable(boolean z) {
        this.mProgressDialog.setCancelable(z);
        this.mProgressDialog.setOnCancelListener(null);
        return this;
    }

    public KProgressHUD setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        return this;
    }

    public KProgressHUD setCancellable(DialogInterface.OnCancelListener onCancelListener) {
        this.mProgressDialog.setCancelable(onCancelListener != null);
        this.mProgressDialog.setOnCancelListener(onCancelListener);
        return this;
    }

    public KProgressHUD setAutoDismiss(boolean z) {
        this.mIsAutoDismiss = z;
        return this;
    }

    public KProgressHUD setGraceTime(int i) {
        this.mGraceTimeMs = i;
        return this;
    }

    public KProgressHUD setMinShowTime(int i) {
        this.mMinShowTimeMs = i;
        return this;
    }

    public KProgressHUD show() {
        if (!isShowing()) {
            Handler handler = this.mMinShowTimer;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.mMinShowTimer = null;
            }
            this.mFinished = false;
            if (this.mGraceTimeMs == 0) {
                showInternal();
            } else {
                this.mGraceTimer = new Handler(Looper.getMainLooper());
                this.mGraceTimer.postDelayed(new Runnable() {
                    /* class com.taihua.hud.KProgressHUD.AnonymousClass1 */

                    public void run() {
                        if (!KProgressHUD.this.mFinished) {
                            KProgressHUD.this.showInternal();
                        }
                    }
                }, (long) this.mGraceTimeMs);
            }
        }
        return this;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showInternal() {
        this.mShowStarted = new Date();
        this.mProgressDialog.show();
        Window window = this.mProgressDialog.getWindow();
        if (Build.VERSION.SDK_INT >= 23) {
            Helper.setStatusBarStyle(window, isDark());
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Helper.setStatusBarTranslucent(window, isTranslucent());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Helper.setNavigationBarColor(window, 0);
            Helper.setNavigationBarStyle(window, isNavigationBarDark());
        }
    }

    @TargetApi(23)
    private boolean isDark() {
        return (((Activity) this.mContext).getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @TargetApi(26)
    private boolean isNavigationBarDark() {
        return (((Activity) this.mContext).getWindow().getDecorView().getSystemUiVisibility() & 16) != 0;
    }

    @TargetApi(19)
    private boolean isTranslucent() {
        return (((Activity) this.mContext).getWindow().getAttributes().flags & BasePopupFlag.AS_HEIGHT_AS_ANCHOR) != 0;
    }

    public boolean isShowing() {
        return this.mShowStarted != null && this.mProgressDialog.isShowing();
    }

    public void dismiss() {
        int time;
        Handler handler = this.mGraceTimer;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mGraceTimer = null;
        }
        this.mFinished = true;
        if (((double) this.mMinShowTimeMs) <= 0.0d || this.mShowStarted == null || (time = (int) (new Date().getTime() - this.mShowStarted.getTime())) >= this.mMinShowTimeMs) {
            dismissInternal();
            return;
        }
        this.mMinShowTimer = new Handler(Looper.getMainLooper());
        this.mMinShowTimer.postDelayed(new Runnable() {
            /* class com.taihua.hud.KProgressHUD.AnonymousClass2 */

            public void run() {
                KProgressHUD.this.dismissInternal();
            }
        }, (long) (this.mMinShowTimeMs - time));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dismissInternal() {
        if (isShowing()) {
            this.mProgressDialog.dismiss();
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.mShowStarted = null;
        this.mFinished = true;
        DialogInterface.OnDismissListener onDismissListener = this.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void onDestroy() {
        dismissInternal();
        Handler handler = this.mGraceTimer;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mGraceTimer = null;
        }
        Handler handler2 = this.mMinShowTimer;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.mMinShowTimer = null;
        }
    }

    /* access modifiers changed from: private */
    public class ProgressDialog extends Dialog {
        private BackgroundLayout mBackgroundLayout;
        private FrameLayout mCustomViewContainer;
        private int mDetailColor = -1;
        private String mDetailsLabel;
        private TextView mDetailsText;
        private Determinate mDeterminateView;
        private int mHeight;
        private Indeterminate mIndeterminateView;
        private String mLabel;
        private int mLabelColor = -1;
        private TextView mLabelText;
        private View mView;
        private int mWidth;

        public ProgressDialog(Context context) {
            super(context, R.style.Theme_HUD_FullScreenDialog);
        }

        /* access modifiers changed from: protected */
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            requestWindowFeature(1);
            setContentView(R.layout.kprogresshud_hud);
            setCanceledOnTouchOutside(false);
            initViews();
        }

        private void initViews() {
            this.mBackgroundLayout = (BackgroundLayout) findViewById(R.id.background);
            this.mBackgroundLayout.setBaseColor(KProgressHUD.this.mWindowColor);
            this.mBackgroundLayout.setCornerRadius(KProgressHUD.this.mCornerRadius);
            if (this.mWidth != 0) {
                updateBackgroundSize();
            }
            this.mCustomViewContainer = (FrameLayout) findViewById(R.id.container);
            addViewToFrame(this.mView);
            Determinate determinate = this.mDeterminateView;
            if (determinate != null) {
                determinate.setMax(KProgressHUD.this.mMaxProgress);
            }
            Indeterminate indeterminate = this.mIndeterminateView;
            if (indeterminate != null) {
                indeterminate.setAnimationSpeed((float) KProgressHUD.this.mAnimateSpeed);
            }
            this.mLabelText = (TextView) findViewById(R.id.label);
            setLabel(this.mLabel, this.mLabelColor);
            this.mDetailsText = (TextView) findViewById(R.id.details_label);
            setDetailsLabel(this.mDetailsLabel, this.mDetailColor);
        }

        private void addViewToFrame(View view) {
            if (view != null) {
                if (view instanceof LoadingView) {
                    LoadingView loadingView = (LoadingView) view;
                    loadingView.setColor(KProgressHUD.this.mTintColor);
                    loadingView.setSize(Helper.dpToPixel(32.0f, getContext()));
                }
                this.mCustomViewContainer.addView(view, new ViewGroup.LayoutParams(-2, -2));
            }
        }

        private void updateBackgroundSize() {
            ViewGroup.LayoutParams layoutParams = this.mBackgroundLayout.getLayoutParams();
            layoutParams.width = Helper.dpToPixel((float) this.mWidth, getContext());
            layoutParams.height = Helper.dpToPixel((float) this.mHeight, getContext());
            this.mBackgroundLayout.setLayoutParams(layoutParams);
        }

        public void setProgress(int i) {
            Determinate determinate = this.mDeterminateView;
            if (determinate != null) {
                determinate.setProgress(i);
                if (KProgressHUD.this.mIsAutoDismiss && i >= KProgressHUD.this.mMaxProgress) {
                    dismiss();
                }
            }
        }

        public void setView(View view) {
            if (view != null) {
                if (view instanceof Determinate) {
                    this.mDeterminateView = (Determinate) view;
                }
                if (view instanceof Indeterminate) {
                    this.mIndeterminateView = (Indeterminate) view;
                }
                this.mView = view;
                if (isShowing()) {
                    this.mCustomViewContainer.removeAllViews();
                    addViewToFrame(view);
                }
            }
        }

        public void setLabel(String str) {
            this.mLabel = str;
            TextView textView = this.mLabelText;
            if (textView == null) {
                return;
            }
            if (str != null) {
                textView.setText(str);
                this.mLabelText.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
        }

        public void setDetailsLabel(String str) {
            this.mDetailsLabel = str;
            TextView textView = this.mDetailsText;
            if (textView == null) {
                return;
            }
            if (str != null) {
                textView.setText(str);
                this.mDetailsText.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
        }

        public void setLabel(String str, int i) {
            this.mLabel = str;
            this.mLabelColor = i;
            TextView textView = this.mLabelText;
            if (textView == null) {
                return;
            }
            if (str != null) {
                textView.setText(str);
                this.mLabelText.setTextColor(i);
                this.mLabelText.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
        }

        public void setDetailsLabel(String str, int i) {
            this.mDetailsLabel = str;
            this.mDetailColor = i;
            TextView textView = this.mDetailsText;
            if (textView == null) {
                return;
            }
            if (str != null) {
                textView.setText(str);
                this.mDetailsText.setTextColor(i);
                this.mDetailsText.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
        }

        public void setSize(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
            if (this.mBackgroundLayout != null) {
                updateBackgroundSize();
            }
        }
    }
}
