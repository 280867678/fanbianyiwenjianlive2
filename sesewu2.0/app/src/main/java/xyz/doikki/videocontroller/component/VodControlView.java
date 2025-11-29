package xyz.doikki.videocontroller.component;

import android.app.Activity;
import android.content.Context;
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
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public class VodControlView extends FrameLayout implements IControlComponent, View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    public ControlWrapper f27659a;

    /* renamed from: d */
    public ImageView f27662d;

    /* renamed from: f */
    public SeekBar f27664f;

    /* renamed from: h */
    public ImageView f27666h;

    /* renamed from: i */
    public boolean f27667i;

    /* renamed from: j */
    public boolean f27668j = true;

    /* renamed from: e */
    public LinearLayout f27663e = (LinearLayout) findViewById(R.id.bottom_container);

    /* renamed from: b */
    public TextView f27660b = (TextView) findViewById(R.id.total_time);

    /* renamed from: c */
    public TextView f27661c = (TextView) findViewById(R.id.curr_time);

    /* renamed from: g */
    public ProgressBar f27665g = (ProgressBar) findViewById(R.id.bottom_progress);

    public VodControlView(Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.fullscreen);
        this.f27662d = imageView;
        imageView.setOnClickListener(this);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f27664f = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_play);
        this.f27666h = imageView2;
        imageView2.setOnClickListener(this);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f27659a = controlWrapper;
    }

    public int getLayoutId() {
        return R.layout.dkplayer_layout_vod_control_view;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.fullscreen) {
            this.f27659a.toggleFullScreen(PlayerUtils.scanForActivity(getContext()));
        } else if (id == R.id.iv_play) {
            this.f27659a.togglePlay();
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
                this.f27665g.setProgress(0);
                this.f27665g.setSecondaryProgress(0);
                this.f27664f.setProgress(0);
                this.f27664f.setSecondaryProgress(0);
                return;
            case 3:
                this.f27666h.setSelected(true);
                if (!this.f27668j) {
                    this.f27663e.setVisibility(8);
                } else if (this.f27659a.isShowing()) {
                    this.f27665g.setVisibility(8);
                    this.f27663e.setVisibility(0);
                } else {
                    this.f27663e.setVisibility(8);
                    this.f27665g.setVisibility(0);
                }
                setVisibility(0);
                this.f27659a.startProgress();
                return;
            case 4:
                this.f27666h.setSelected(false);
                return;
            case 6:
            case 7:
                this.f27666h.setSelected(this.f27659a.isPlaying());
                return;
            default:
                return;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
        if (i == 10) {
            this.f27662d.setSelected(false);
        } else if (i == 11) {
            this.f27662d.setSelected(true);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f27659a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f27659a.getCutoutHeight();
            if (requestedOrientation == 1) {
                this.f27663e.setPadding(0, 0, 0, 0);
                this.f27665g.setPadding(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                this.f27663e.setPadding(cutoutHeight, 0, 0, 0);
                this.f27665g.setPadding(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                this.f27663e.setPadding(0, 0, cutoutHeight, 0);
                this.f27665g.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            long duration = (this.f27659a.getDuration() * i) / this.f27664f.getMax();
            TextView textView = this.f27661c;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime((int) duration));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f27667i = true;
        this.f27659a.stopProgress();
        this.f27659a.stopFadeOut();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f27659a.seekTo((int) ((this.f27659a.getDuration() * seekBar.getProgress()) / this.f27664f.getMax()));
        this.f27667i = false;
        this.f27659a.startProgress();
        this.f27659a.startFadeOut();
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (z) {
            this.f27663e.setVisibility(0);
            if (animation != null) {
                this.f27663e.startAnimation(animation);
            }
            if (this.f27668j) {
                this.f27665g.setVisibility(8);
                return;
            }
            return;
        }
        this.f27663e.setVisibility(8);
        if (animation != null) {
            this.f27663e.startAnimation(animation);
        }
        if (this.f27668j) {
            this.f27665g.setVisibility(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.f27665g.startAnimation(alphaAnimation);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
        if (!this.f27667i) {
            SeekBar seekBar = this.f27664f;
            if (seekBar != null) {
                if (i > 0) {
                    seekBar.setEnabled(true);
                    int max = (int) (((i2 * 1.0d) / i) * this.f27664f.getMax());
                    this.f27664f.setProgress(max);
                    this.f27665g.setProgress(max);
                } else {
                    seekBar.setEnabled(false);
                }
                int bufferedPercentage = this.f27659a.getBufferedPercentage();
                if (bufferedPercentage >= 95) {
                    SeekBar seekBar2 = this.f27664f;
                    seekBar2.setSecondaryProgress(seekBar2.getMax());
                    ProgressBar progressBar = this.f27665g;
                    progressBar.setSecondaryProgress(progressBar.getMax());
                } else {
                    int i3 = bufferedPercentage * 10;
                    this.f27664f.setSecondaryProgress(i3);
                    this.f27665g.setSecondaryProgress(i3);
                }
            }
            TextView textView = this.f27660b;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime(i));
            }
            TextView textView2 = this.f27661c;
            if (textView2 != null) {
                textView2.setText(PlayerUtils.stringForTime(i2));
            }
        }
    }

    public VodControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.fullscreen);
        this.f27662d = imageView;
        imageView.setOnClickListener(this);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f27664f = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_play);
        this.f27666h = imageView2;
        imageView2.setOnClickListener(this);
    }

    public VodControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.fullscreen);
        this.f27662d = imageView;
        imageView.setOnClickListener(this);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f27664f = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_play);
        this.f27666h = imageView2;
        imageView2.setOnClickListener(this);
    }
}
