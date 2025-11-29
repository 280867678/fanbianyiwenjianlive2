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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IGestureComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class GestureView extends FrameLayout implements IGestureComponent {

    /* renamed from: a */
    public ControlWrapper f44682a;

    /* renamed from: b */
    public ImageView f44683b = (ImageView) findViewById(C5423R.C5426id.iv_icon);

    /* renamed from: c */
    public ProgressBar f44684c = (ProgressBar) findViewById(C5423R.C5426id.pro_percent);

    /* renamed from: d */
    public TextView f44685d = (TextView) findViewById(C5423R.C5426id.tv_percent);

    /* renamed from: e */
    public LinearLayout f44686e = (LinearLayout) findViewById(C5423R.C5426id.center_container);

    public GestureView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44682a = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onBrightnessChange(int i) {
        this.f44684c.setVisibility(0);
        this.f44683b.setImageResource(C5423R.C5425drawable.dkplayer_ic_action_brightness);
        TextView textView = this.f44685d;
        textView.setText(i + "%");
        this.f44684c.setProgress(i);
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
        this.f44684c.setVisibility(8);
        if (i > i2) {
            this.f44683b.setImageResource(C5423R.C5425drawable.dkplayer_ic_action_fast_forward);
        } else {
            this.f44683b.setImageResource(C5423R.C5425drawable.dkplayer_ic_action_fast_rewind);
        }
        this.f44685d.setText(String.format("%s/%s", PlayerUtils.stringForTime(i), PlayerUtils.stringForTime(i3)));
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onStartSlide() {
        this.f44682a.hide();
        this.f44686e.setVisibility(0);
        this.f44686e.setAlpha(1.0f);
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onStopSlide() {
        this.f44686e.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: xyz.doikki.videocontroller.component.GestureView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                GestureView.this.f44686e.setVisibility(8);
            }
        }).start();
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // xyz.doikki.videoplayer.controller.IGestureComponent
    public void onVolumeChange(int i) {
        this.f44684c.setVisibility(0);
        if (i <= 0) {
            this.f44683b.setImageResource(C5423R.C5425drawable.dkplayer_ic_action_volume_off);
        } else {
            this.f44683b.setImageResource(C5423R.C5425drawable.dkplayer_ic_action_volume_up);
        }
        TextView textView = this.f44685d;
        textView.setText(i + "%");
        this.f44684c.setProgress(i);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public GestureView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }

    public GestureView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
    }
}
