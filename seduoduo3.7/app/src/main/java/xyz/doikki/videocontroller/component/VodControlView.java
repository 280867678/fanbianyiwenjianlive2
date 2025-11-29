package xyz.doikki.videocontroller.component;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class VodControlView extends FrameLayout implements IControlComponent, View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    public ControlWrapper f44703a;

    /* renamed from: i */
    public boolean f44711i;

    /* renamed from: j */
    public boolean f44712j = true;

    /* renamed from: d */
    public ImageView f44706d = (ImageView) findViewById(C5423R.C5426id.fullscreen);

    /* renamed from: e */
    public LinearLayout f44707e = (LinearLayout) findViewById(C5423R.C5426id.bottom_container);

    /* renamed from: f */
    public SeekBar f44708f = (SeekBar) findViewById(C5423R.C5426id.seekBar);

    /* renamed from: b */
    public TextView f44704b = (TextView) findViewById(C5423R.C5426id.total_time);

    /* renamed from: c */
    public TextView f44705c = (TextView) findViewById(C5423R.C5426id.curr_time);

    /* renamed from: h */
    public ImageView f44710h = (ImageView) findViewById(C5423R.C5426id.iv_play);

    /* renamed from: g */
    public ProgressBar f44709g = (ProgressBar) findViewById(C5423R.C5426id.bottom_progress);

    public VodControlView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        this.f44706d.setOnClickListener(this);
        this.f44708f.setOnSeekBarChangeListener(this);
        this.f44710h.setOnClickListener(this);
        if (Build.VERSION.SDK_INT <= 22) {
            this.f44708f.getLayoutParams().height = -2;
        }
    }

    /* renamed from: a */
    public final void m23a() {
        this.f44703a.toggleFullScreen(PlayerUtils.scanForActivity(getContext()));
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44703a = controlWrapper;
    }

    public int getLayoutId() {
        return C5423R.C5427layout.dkplayer_layout_vod_control_view;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5423R.C5426id.fullscreen) {
            m23a();
        } else if (id == C5423R.C5426id.iv_play) {
            this.f44703a.togglePlay();
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onLockStateChanged(boolean z) {
        onVisibilityChanged(!z, (Animation) null);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayStateChanged(int i) {
        switch (i) {
            case -1:
            case 1:
            case 2:
            case 8:
                setVisibility(8);
                return;
            case 0:
            case 5:
                setVisibility(8);
                this.f44709g.setProgress(0);
                this.f44709g.setSecondaryProgress(0);
                this.f44708f.setProgress(0);
                this.f44708f.setSecondaryProgress(0);
                return;
            case 3:
                this.f44710h.setSelected(true);
                if (!this.f44712j) {
                    this.f44707e.setVisibility(8);
                } else if (this.f44703a.isShowing()) {
                    this.f44709g.setVisibility(8);
                    this.f44707e.setVisibility(0);
                } else {
                    this.f44707e.setVisibility(8);
                    this.f44709g.setVisibility(0);
                }
                setVisibility(0);
                this.f44703a.startProgress();
                return;
            case 4:
                this.f44710h.setSelected(false);
                return;
            case 6:
            case 7:
                this.f44710h.setSelected(this.f44703a.isPlaying());
                return;
            default:
                return;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
        if (i == 10) {
            this.f44706d.setSelected(false);
        } else if (i == 11) {
            this.f44706d.setSelected(true);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f44703a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f44703a.getCutoutHeight();
            if (requestedOrientation == 1) {
                this.f44707e.setPadding(0, 0, 0, 0);
                this.f44709g.setPadding(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                this.f44707e.setPadding(cutoutHeight, 0, 0, 0);
                this.f44709g.setPadding(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                this.f44707e.setPadding(0, 0, cutoutHeight, 0);
                this.f44709g.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            long duration = (this.f44703a.getDuration() * i) / this.f44708f.getMax();
            TextView textView = this.f44705c;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime((int) duration));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f44711i = true;
        this.f44703a.stopProgress();
        this.f44703a.stopFadeOut();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f44703a.seekTo((int) ((this.f44703a.getDuration() * seekBar.getProgress()) / this.f44708f.getMax()));
        this.f44711i = false;
        this.f44703a.startProgress();
        this.f44703a.startFadeOut();
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (z) {
            this.f44707e.setVisibility(0);
            if (animation != null) {
                this.f44707e.startAnimation(animation);
            }
            if (this.f44712j) {
                this.f44709g.setVisibility(8);
                return;
            }
            return;
        }
        this.f44707e.setVisibility(8);
        if (animation != null) {
            this.f44707e.startAnimation(animation);
        }
        if (this.f44712j) {
            this.f44709g.setVisibility(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.f44709g.startAnimation(alphaAnimation);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
        if (!this.f44711i) {
            SeekBar seekBar = this.f44708f;
            if (seekBar != null) {
                if (i > 0) {
                    seekBar.setEnabled(true);
                    int max = (int) (((i2 * 1.0d) / i) * this.f44708f.getMax());
                    this.f44708f.setProgress(max);
                    this.f44709g.setProgress(max);
                } else {
                    seekBar.setEnabled(false);
                }
                int bufferedPercentage = this.f44703a.getBufferedPercentage();
                if (bufferedPercentage >= 95) {
                    SeekBar seekBar2 = this.f44708f;
                    seekBar2.setSecondaryProgress(seekBar2.getMax());
                    ProgressBar progressBar = this.f44709g;
                    progressBar.setSecondaryProgress(progressBar.getMax());
                } else {
                    int i3 = bufferedPercentage * 10;
                    this.f44708f.setSecondaryProgress(i3);
                    this.f44709g.setSecondaryProgress(i3);
                }
            }
            TextView textView = this.f44704b;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime(i));
            }
            TextView textView2 = this.f44705c;
            if (textView2 != null) {
                textView2.setText(PlayerUtils.stringForTime(i2));
            }
        }
    }

    public VodControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        this.f44706d.setOnClickListener(this);
        this.f44708f.setOnSeekBarChangeListener(this);
        this.f44710h.setOnClickListener(this);
        if (Build.VERSION.SDK_INT <= 22) {
            this.f44708f.getLayoutParams().height = -2;
        }
    }

    public VodControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        this.f44706d.setOnClickListener(this);
        this.f44708f.setOnSeekBarChangeListener(this);
        this.f44710h.setOnClickListener(this);
        if (Build.VERSION.SDK_INT <= 22) {
            this.f44708f.getLayoutParams().height = -2;
        }
    }
}
