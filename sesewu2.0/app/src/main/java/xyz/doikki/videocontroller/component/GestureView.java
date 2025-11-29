package xyz.doikki.videocontroller.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IGestureComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public class GestureView extends FrameLayout implements IGestureComponent {

    /* renamed from: a */
    public ControlWrapper f27638a;

    /* renamed from: b */
    public ImageView f27639b = (ImageView) findViewById(R.id.iv_icon);

    /* renamed from: c */
    public ProgressBar f27640c = (ProgressBar) findViewById(R.id.pro_percent);

    /* renamed from: d */
    public TextView f27641d = (TextView) findViewById(R.id.tv_percent);

    /* renamed from: e */
    public LinearLayout f27642e = (LinearLayout) findViewById(R.id.center_container);

    /* renamed from: xyz.doikki.videocontroller.component.GestureView$a */
    /* loaded from: classes.dex */
    public class C7325a extends AnimatorListenerAdapter {
        public C7325a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            GestureView.this.f27642e.setVisibility(8);
        }
    }

    public GestureView(Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f27638a = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onBrightnessChange(int i) {
        this.f27640c.setVisibility(0);
        this.f27639b.setImageResource(R.drawable.dkplayer_ic_action_brightness);
        TextView textView = this.f27641d;
        textView.setText(i + "%");
        this.f27640c.setProgress(i);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onLockStateChanged(boolean z) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayStateChanged(int i) {
        if (i == 0 || i == 8 || i == 1 || i == 2 || i == -1 || i == 5) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onPositionChange(int i, int i2, int i3) {
        this.f27640c.setVisibility(8);
        if (i > i2) {
            this.f27639b.setImageResource(R.drawable.dkplayer_ic_action_fast_forward);
        } else {
            this.f27639b.setImageResource(R.drawable.dkplayer_ic_action_fast_rewind);
        }
        this.f27641d.setText(String.format("%s/%s", PlayerUtils.stringForTime(i), PlayerUtils.stringForTime(i3)));
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onStartSlide() {
        this.f27638a.hide();
        this.f27642e.setVisibility(0);
        this.f27642e.setAlpha(1.0f);
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onStopSlide() {
        this.f27642e.animate().alpha(0.0f).setDuration(300L).setListener(new C7325a()).start();
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onVolumeChange(int i) {
        this.f27640c.setVisibility(0);
        if (i <= 0) {
            this.f27639b.setImageResource(R.drawable.dkplayer_ic_action_volume_off);
        } else {
            this.f27639b.setImageResource(R.drawable.dkplayer_ic_action_volume_up);
        }
        TextView textView = this.f27641d;
        textView.setText(i + "%");
        this.f27640c.setProgress(i);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public GestureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }

    public GestureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }
}
