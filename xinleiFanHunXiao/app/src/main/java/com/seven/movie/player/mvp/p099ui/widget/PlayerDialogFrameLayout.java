package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.player.C5252R;

/* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout */
/* loaded from: classes2.dex */
public class PlayerDialogFrameLayout extends FrameLayout {
    public static final int COLLECTION_DIALOG = 1;
    public static final int DIALOG_TYPE_NONE = 0;
    public static final int PLAYER_DIALOG_TYPE_DANMU_AND_COMMENT = 100;
    public static final int VIDEO_DIALOG_TYPE_NETWORK_CATON = 20;
    public static final int VIDEO_DIALOG_TYPE_SPEED_BIT = 30;
    private Callback callback;
    private BasePlayerDialogView contentView;
    boolean isFull;
    boolean isShowHalf;
    private boolean isShowing;
    private LinearLayout llHalfContainer;
    private View rootView;
    public boolean screenOrientation;
    private TextView tvTitle;
    private View viewHalfLeft;
    private LinearLayout viewHalfRight;
    private View viewTitleLine;
    private int animDuration = 500;
    private int dialogType = 0;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout$Callback */
    /* loaded from: classes2.dex */
    public interface Callback {
        void showControlWidget();
    }

    public PlayerDialogFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rootView = LayoutInflater.from(context).inflate(C5252R.C5259layout.view_base_player_dialog_container, (ViewGroup) null);
        addView(this.rootView);
        initRootView();
    }

    private void initRootView() {
        this.tvTitle = (TextView) this.rootView.findViewById(C5252R.C5257id.tv_player_dialog_title);
        this.viewTitleLine = this.rootView.findViewById(C5252R.C5257id.view_player_dialog_title_line);
        this.llHalfContainer = (LinearLayout) this.rootView.findViewById(C5252R.C5257id.ll_player_dialog_half_container);
        this.viewHalfLeft = this.rootView.findViewById(C5252R.C5257id.view_player_dialog_half_left);
        this.viewHalfRight = (LinearLayout) this.rootView.findViewById(C5252R.C5257id.view_player_dialog_half_right);
    }

    private void calHalfView() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.viewHalfRight.getLayoutParams();
        if (this.isShowHalf) {
            layoutParams.width = (int) DeviceUtils.dpToPixel(getContext(), 340.0f);
        } else {
            layoutParams.width = (int) DeviceUtils.dpToPixel(getContext(), this.isFull ? 214.0f : 120.0f);
        }
        this.viewHalfRight.setLayoutParams(layoutParams);
    }

    private void calFullView() {
        this.viewHalfLeft.setVisibility(8);
        this.viewHalfRight.setBackgroundColor(ArmsUtils.getColor(getContext(), C5252R.C5255color.black_transparent_50));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.viewHalfRight.getLayoutParams();
        layoutParams.width = -1;
        this.viewHalfRight.setLayoutParams(layoutParams);
    }

    public PlayerDialogFrameLayout addContentHalfView(BasePlayerDialogView basePlayerDialogView) {
        this.isShowHalf = true;
        addChildView(basePlayerDialogView);
        return this;
    }

    public PlayerDialogFrameLayout addContentView(BasePlayerDialogView basePlayerDialogView) {
        if (basePlayerDialogView == null) {
            return this;
        }
        if (this.isShowing) {
            this.contentView.destroyView();
            this.llHalfContainer.removeAllViewsInLayout();
        }
        addChildView(basePlayerDialogView);
        this.dialogType = 0;
        return this;
    }

    public PlayerDialogFrameLayout addContentView(BasePlayerDialogView basePlayerDialogView, int i) {
        if (basePlayerDialogView == null) {
            return this;
        }
        addChildView(basePlayerDialogView);
        this.dialogType = i;
        return this;
    }

    private PlayerDialogFrameLayout addChildView(BasePlayerDialogView basePlayerDialogView) {
        if (basePlayerDialogView == null) {
            return this;
        }
        this.contentView = basePlayerDialogView;
        gravityCenter();
        setScreenOrientation(false);
        showHalf();
        this.llHalfContainer.addView(this.contentView.provideView());
        this.isShowing = false;
        return this;
    }

    public PlayerDialogFrameLayout addChildFullView(BasePlayerDialogView basePlayerDialogView) {
        if (basePlayerDialogView == null) {
            return this;
        }
        this.contentView = basePlayerDialogView;
        gravityCenter();
        setScreenOrientation(false);
        showFull();
        this.llHalfContainer.addView(this.contentView.provideView());
        this.isShowing = false;
        return this;
    }

    public PlayerDialogFrameLayout setTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.tvTitle.setVisibility(0);
        this.viewTitleLine.setVisibility(0);
        this.tvTitle.setText(str);
        return this;
    }

    public BasePlayerDialogView getContentView() {
        return this.contentView;
    }

    public PlayerDialogFrameLayout hasNoTitle() {
        this.tvTitle.setVisibility(8);
        this.viewTitleLine.setVisibility(8);
        return this;
    }

    public PlayerDialogFrameLayout gravityTop() {
        this.llHalfContainer.setGravity(0);
        return this;
    }

    public PlayerDialogFrameLayout gravityCenter() {
        this.llHalfContainer.setGravity(17);
        return this;
    }

    public PlayerDialogFrameLayout showFull() {
        this.viewHalfLeft.setVisibility(8);
        this.animDuration = 0;
        hasNoTitle();
        calFullView();
        return this;
    }

    public PlayerDialogFrameLayout showHalf() {
        this.viewHalfLeft.setVisibility(0);
        calHalfView();
        return this;
    }

    public void show() {
        this.isShowing = true;
        setVisibility(0);
        showAnim();
    }

    public void showAnim() {
        setAnimation(AnimationUtil.moveLeft2Self(this.animDuration));
    }

    public TranslateAnimation hiddenAnim() {
        return AnimationUtil.moveSelf2Left(this.animDuration);
    }

    public void dismissView(boolean z) {
        this.isShowing = false;
        if (this.contentView != null) {
            setVisibility(8);
            if (z) {
                TranslateAnimation hiddenAnim = hiddenAnim();
                hiddenAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        PlayerDialogFrameLayout.this.contentView.destroyView();
                        PlayerDialogFrameLayout.this.llHalfContainer.removeAllViewsInLayout();
                    }
                });
                setAnimation(hiddenAnim);
            } else {
                this.contentView.destroyView();
                this.llHalfContainer.removeAllViewsInLayout();
            }
            this.dialogType = 0;
            this.isShowHalf = false;
        }
    }

    public void dismissView() {
        dismissView(true);
    }

    public boolean isShowing() {
        return this.isShowing;
    }

    public void goInHorizontal() {
        if (this.contentView != null && isShowing()) {
            removeView(this.contentView.provideView());
            this.contentView.goInHorizontal();
            addView(this.contentView.provideView());
        }
    }

    public void exitHorizontal() {
        if (this.contentView != null && isShowing()) {
            removeView(this.contentView.provideView());
            this.contentView.exitHorizontal();
            addView(this.contentView.provideView());
        }
    }

    public PlayerDialogFrameLayout setCanceledOnTouchOutside(boolean z) {
        if (!z) {
            return this;
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.player.mvp.ui.widget.-$$Lambda$PlayerDialogFrameLayout$PQswK4MTjvdKrrazy8fdDPzXkM0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PlayerDialogFrameLayout.this.lambda$setCanceledOnTouchOutside$0$PlayerDialogFrameLayout(view, motionEvent);
            }
        });
        return this;
    }

    public /* synthetic */ boolean lambda$setCanceledOnTouchOutside$0$PlayerDialogFrameLayout(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            dismissView();
            Callback callback = this.callback;
            if (callback != null) {
                callback.showControlWidget();
            }
        }
        return true;
    }

    public void displayInScreenOrientation(boolean z) {
        this.isFull = z;
        if (!this.screenOrientation) {
            dismissView(false);
            return;
        }
        BasePlayerDialogView basePlayerDialogView = this.contentView;
        if (basePlayerDialogView != null) {
            basePlayerDialogView.setHorizontal(z);
        }
    }

    public boolean isScreenOrientation() {
        return this.screenOrientation;
    }

    public PlayerDialogFrameLayout setScreenOrientation(boolean z) {
        this.screenOrientation = z;
        return this;
    }

    public int getDialogType() {
        return this.dialogType;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }
}
