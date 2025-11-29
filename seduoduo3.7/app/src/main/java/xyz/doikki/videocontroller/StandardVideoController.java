package xyz.doikki.videocontroller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videoplayer.controller.GestureVideoController;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class StandardVideoController extends GestureVideoController implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f44675a;

    /* renamed from: b */
    public ProgressBar f44676b;

    public StandardVideoController(@NonNull Context context) {
        this(context, null);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public int getLayoutId() {
        return C5423R.C5427layout.dkplayer_layout_standard_controller;
    }

    @Override // xyz.doikki.videoplayer.controller.GestureVideoController, xyz.doikki.videoplayer.controller.BaseVideoController
    public void initView() {
        super.initView();
        this.f44675a = (ImageView) findViewById(C5423R.C5426id.lock);
        this.f44675a.setOnClickListener(this);
        this.f44676b = (ProgressBar) findViewById(C5423R.C5426id.loading);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public boolean onBackPressed() {
        if (isLocked()) {
            show();
            Toast.makeText(getContext(), C5423R.string.dkplayer_lock_tip, 0).show();
            return true;
        } else if (this.mControlWrapper.isFullScreen()) {
            return stopFullScreen();
        } else {
            return super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C5423R.C5426id.lock) {
            this.mControlWrapper.toggleLockState();
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onLockStateChanged(boolean z) {
        if (z) {
            this.f44675a.setSelected(true);
            Toast.makeText(getContext(), C5423R.string.dkplayer_locked, 0).show();
            return;
        }
        this.f44675a.setSelected(false);
        Toast.makeText(getContext(), C5423R.string.dkplayer_unlocked, 0).show();
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        switch (i) {
            case -1:
            case 2:
            case 3:
            case 4:
            case 7:
                this.f44676b.setVisibility(8);
                return;
            case 0:
                this.f44675a.setSelected(false);
                this.f44676b.setVisibility(8);
                return;
            case 1:
            case 6:
                this.f44676b.setVisibility(0);
                return;
            case 5:
                this.f44676b.setVisibility(8);
                this.f44675a.setVisibility(8);
                this.f44675a.setSelected(false);
                return;
            default:
                return;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onPlayerStateChanged(int i) {
        super.onPlayerStateChanged(i);
        if (i == 10) {
            setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f44675a.setVisibility(8);
        } else if (i == 11) {
            if (isShowing()) {
                this.f44675a.setVisibility(0);
            } else {
                this.f44675a.setVisibility(8);
            }
        }
        if (this.mActivity != null && hasCutout()) {
            int requestedOrientation = this.mActivity.getRequestedOrientation();
            int dp2px = PlayerUtils.dp2px(getContext(), 24.0f);
            int cutoutHeight = getCutoutHeight();
            if (requestedOrientation == 1) {
                ((FrameLayout.LayoutParams) this.f44675a.getLayoutParams()).setMargins(dp2px, 0, dp2px, 0);
            } else if (requestedOrientation == 0) {
                int i2 = dp2px + cutoutHeight;
                ((FrameLayout.LayoutParams) this.f44675a.getLayoutParams()).setMargins(i2, 0, i2, 0);
            } else if (requestedOrientation == 8) {
                ((FrameLayout.LayoutParams) this.f44675a.getLayoutParams()).setMargins(dp2px, 0, dp2px, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (!this.mControlWrapper.isFullScreen()) {
            return;
        }
        if (!z) {
            this.f44675a.setVisibility(8);
            if (animation != null) {
                this.f44675a.startAnimation(animation);
            }
        } else if (this.f44675a.getVisibility() == 8) {
            this.f44675a.setVisibility(0);
            if (animation != null) {
                this.f44675a.startAnimation(animation);
            }
        }
    }

    public StandardVideoController(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StandardVideoController(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }
}
