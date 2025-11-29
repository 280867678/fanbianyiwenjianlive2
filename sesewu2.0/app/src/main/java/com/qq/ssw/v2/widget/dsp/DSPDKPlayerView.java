package com.qq.ssw.v2.widget.dsp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.qq.ssw6.R;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p583s1.outline;
import tencent.p762xp.AccountRepo;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.C7339L;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* renamed from: com.qq.ssw.v2.widget.dsp.DSPDKPlayerView */
/* loaded from: classes.dex */
public class DSPDKPlayerView extends FrameLayout implements IControlComponent, SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public ControlWrapper f3155d;

    /* renamed from: f */
    public int f3157f;

    /* renamed from: g */
    public int f3158g;

    /* renamed from: h */
    public SeekBar f3159h;

    /* renamed from: k */
    public boolean f3162k;

    /* renamed from: a */
    public ImageView f3152a = (ImageView) findViewById(R.id.iv_thumb);

    /* renamed from: b */
    public ImageView f3153b = (ImageView) findViewById(R.id.play_btn);

    /* renamed from: c */
    public View f3154c = findViewById(R.id.vip_expired_ui);

    /* renamed from: e */
    public int f3156e = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* renamed from: i */
    public TextView f3160i = (TextView) findViewById(R.id.total_time);

    /* renamed from: j */
    public TextView f3161j = (TextView) findViewById(R.id.curr_time);

    /* renamed from: com.qq.ssw.v2.widget.dsp.DSPDKPlayerView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0542a implements View.OnClickListener {
        public View$OnClickListenerC0542a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ControlWrapper controlWrapper = DSPDKPlayerView.this.f3155d;
            if (controlWrapper != null) {
                controlWrapper.togglePlay();
            }
        }
    }

    public DSPDKPlayerView(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        ((TextView) findViewById(R.id.video_open_vip_tips)).setText(AbstractApplicationC3661k.f15443b[4]);
        ((Button) findViewById(R.id.go_to_charge_vip_btn)).setText(AbstractApplicationC3661k.f15443b[5]);
        setOnClickListener(new View$OnClickListenerC0542a());
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f3159h = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f3155d = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onLockStateChanged(boolean z) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayStateChanged(int i) {
        if (i == -1) {
            StringBuilder T = outline.m3646T("STATE_ERROR ");
            T.append(hashCode());
            C7339L.m2e(T.toString());
        } else if (i == 0) {
            StringBuilder T2 = outline.m3646T("STATE_IDLE ");
            T2.append(hashCode());
            C7339L.m2e(T2.toString());
            this.f3152a.setVisibility(0);
            this.f3159h.setProgress(0);
            this.f3159h.setSecondaryProgress(0);
        } else if (i == 2) {
            StringBuilder T3 = outline.m3646T("STATE_PREPARED ");
            T3.append(hashCode());
            C7339L.m2e(T3.toString());
        } else if (i == 3) {
            StringBuilder T4 = outline.m3646T("STATE_PLAYING ");
            T4.append(hashCode());
            C7339L.m2e(T4.toString());
            this.f3152a.setVisibility(8);
            this.f3153b.setVisibility(8);
            ControlWrapper controlWrapper = this.f3155d;
            if (controlWrapper != null) {
                controlWrapper.startProgress();
            }
        } else if (i == 4) {
            StringBuilder T5 = outline.m3646T("STATE_PAUSED ");
            T5.append(hashCode());
            C7339L.m2e(T5.toString());
            this.f3152a.setVisibility(8);
            this.f3153b.setVisibility(0);
        } else if (i == 5) {
            this.f3159h.setProgress(0);
            this.f3159h.setSecondaryProgress(0);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            long j = 0;
            ControlWrapper controlWrapper = this.f3155d;
            if (controlWrapper != null) {
                j = controlWrapper.getDuration();
            }
            long max = (j * i) / this.f3159h.getMax();
            TextView textView = this.f3161j;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime((int) max));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f3162k = true;
        ControlWrapper controlWrapper = this.f3155d;
        if (controlWrapper != null) {
            controlWrapper.stopProgress();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        ControlWrapper controlWrapper = this.f3155d;
        if (controlWrapper == null) {
            this.f3162k = false;
            return;
        }
        this.f3155d.seekTo((int) ((controlWrapper.getDuration() * seekBar.getProgress()) / this.f3159h.getMax()));
        this.f3162k = false;
        this.f3155d.startProgress();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3157f = (int) motionEvent.getX();
            this.f3158g = (int) motionEvent.getY();
            return true;
        } else if (action != 1) {
            return false;
        } else {
            int y = (int) motionEvent.getY();
            if (Math.abs(((int) motionEvent.getX()) - this.f3157f) >= this.f3156e || Math.abs(y - this.f3158g) >= this.f3156e) {
                return false;
            }
            performClick();
            return false;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
        if (!this.f3162k) {
            int i3 = 0;
            if ((!AccountRepo.m1210d().m1205i()) && i2 > 10000) {
                ControlWrapper controlWrapper = this.f3155d;
                if (controlWrapper != null) {
                    controlWrapper.pause();
                }
                this.f3154c.setVisibility(0);
            }
            SeekBar seekBar = this.f3159h;
            if (seekBar != null) {
                if (i > 0) {
                    seekBar.setEnabled(true);
                    this.f3159h.setProgress((int) (((i2 * 1.0d) / i) * this.f3159h.getMax()));
                } else {
                    seekBar.setEnabled(false);
                }
                ControlWrapper controlWrapper2 = this.f3155d;
                if (controlWrapper2 != null) {
                    i3 = controlWrapper2.getBufferedPercentage();
                }
                if (i3 >= 95) {
                    SeekBar seekBar2 = this.f3159h;
                    seekBar2.setSecondaryProgress(seekBar2.getMax());
                } else {
                    this.f3159h.setSecondaryProgress(i3 * 10);
                }
                TextView textView = this.f3160i;
                if (textView != null) {
                    textView.setText(PlayerUtils.stringForTime(i));
                }
                TextView textView2 = this.f3161j;
                if (textView2 != null) {
                    textView2.setText(PlayerUtils.stringForTime(i2));
                }
            }
        }
    }

    public DSPDKPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        ((TextView) findViewById(R.id.video_open_vip_tips)).setText(AbstractApplicationC3661k.f15443b[4]);
        ((Button) findViewById(R.id.go_to_charge_vip_btn)).setText(AbstractApplicationC3661k.f15443b[5]);
        setOnClickListener(new View$OnClickListenerC0542a());
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f3159h = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
    }

    public DSPDKPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        ((TextView) findViewById(R.id.video_open_vip_tips)).setText(AbstractApplicationC3661k.f15443b[4]);
        ((Button) findViewById(R.id.go_to_charge_vip_btn)).setText(AbstractApplicationC3661k.f15443b[5]);
        setOnClickListener(new View$OnClickListenerC0542a());
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.f3159h = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
    }
}
