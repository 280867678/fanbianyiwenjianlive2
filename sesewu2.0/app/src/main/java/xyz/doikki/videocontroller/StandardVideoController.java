package xyz.doikki.videocontroller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.GestureVideoController;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public class StandardVideoController extends GestureVideoController implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f27631a;

    /* renamed from: b */
    public ProgressBar f27632b;

    public StandardVideoController(Context context) {
        this(context, null);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public int getLayoutId() {
        return R.layout.dkplayer_layout_standard_controller;
    }

    @Override // xyz.doikki.videoplayer.controller.GestureVideoController, xyz.doikki.videoplayer.controller.BaseVideoController
    public void initView() {
        super.initView();
        ImageView imageView = (ImageView) findViewById(R.id.lock);
        this.f27631a = imageView;
        imageView.setOnClickListener(this);
        this.f27632b = (ProgressBar) findViewById(R.id.loading);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public boolean onBackPressed() {
        if (isLocked()) {
            show();
            Toast.makeText(getContext(), (int) R.string.dkplayer_lock_tip, 0).show();
            return true;
        } else if (this.mControlWrapper.isFullScreen()) {
            return stopFullScreen();
        } else {
            return super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.lock) {
            this.mControlWrapper.toggleLockState();
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onLockStateChanged(boolean z) {
        if (z) {
            this.f27631a.setSelected(true);
            Toast.makeText(getContext(), (int) R.string.dkplayer_locked, 0).show();
            return;
        }
        this.f27631a.setSelected(false);
        Toast.makeText(getContext(), (int) R.string.dkplayer_unlocked, 0).show();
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
                this.f27632b.setVisibility(8);
                return;
            case 0:
                this.f27631a.setSelected(false);
                this.f27632b.setVisibility(8);
                return;
            case 1:
            case 6:
                this.f27632b.setVisibility(0);
                return;
            case 5:
                this.f27632b.setVisibility(8);
                this.f27631a.setVisibility(8);
                this.f27631a.setSelected(false);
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
            this.f27631a.setVisibility(8);
        } else if (i == 11) {
            if (isShowing()) {
                this.f27631a.setVisibility(0);
            } else {
                this.f27631a.setVisibility(8);
            }
        }
        if (this.mActivity != null && hasCutout()) {
            int requestedOrientation = this.mActivity.getRequestedOrientation();
            int dp2px = PlayerUtils.dp2px(getContext(), 24.0f);
            int cutoutHeight = getCutoutHeight();
            if (requestedOrientation == 1) {
                ((FrameLayout.LayoutParams) this.f27631a.getLayoutParams()).setMargins(dp2px, 0, dp2px, 0);
            } else if (requestedOrientation == 0) {
                int i2 = dp2px + cutoutHeight;
                ((FrameLayout.LayoutParams) this.f27631a.getLayoutParams()).setMargins(i2, 0, i2, 0);
            } else if (requestedOrientation == 8) {
                ((FrameLayout.LayoutParams) this.f27631a.getLayoutParams()).setMargins(dp2px, 0, dp2px, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (!this.mControlWrapper.isFullScreen()) {
            return;
        }
        if (!z) {
            this.f27631a.setVisibility(8);
            if (animation != null) {
                this.f27631a.startAnimation(animation);
            }
        } else if (this.f27631a.getVisibility() == 8) {
            this.f27631a.setVisibility(0);
            if (animation != null) {
                this.f27631a.startAnimation(animation);
            }
        }
    }

    public StandardVideoController(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StandardVideoController(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
