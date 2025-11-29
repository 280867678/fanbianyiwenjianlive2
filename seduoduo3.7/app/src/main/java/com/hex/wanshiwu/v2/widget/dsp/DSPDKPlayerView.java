package com.hex.wanshiwu.v2.widget.dsp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.util.RouterUtil;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.C5445L;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* renamed from: com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView */
/* loaded from: classes2.dex */
public class DSPDKPlayerView extends FrameLayout implements IControlComponent, SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public ControlWrapper f32368d;

    /* renamed from: f */
    public int f32370f;

    /* renamed from: g */
    public int f32371g;

    /* renamed from: k */
    public boolean f32375k;

    /* renamed from: a */
    public ImageView f32365a = (ImageView) findViewById(R.id.iv_thumb);

    /* renamed from: b */
    public ImageView f32366b = (ImageView) findViewById(R.id.play_btn);

    /* renamed from: c */
    public View f32367c = findViewById(R.id.vip_expired_ui);

    /* renamed from: e */
    public int f32369e = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* renamed from: h */
    public SeekBar f32372h = (SeekBar) findViewById(R.id.seekBar);

    /* renamed from: i */
    public TextView f32373i = (TextView) findViewById(R.id.total_time);

    /* renamed from: j */
    public TextView f32374j = (TextView) findViewById(R.id.curr_time);

    public DSPDKPlayerView(@NonNull Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DSPDKPlayerView.this.f32368d.togglePlay();
            }
        });
        this.f32372h.setOnSeekBarChangeListener(this);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f32368d = controlWrapper;
    }

    /* renamed from: b */
    public final void m8799b() {
        this.f32367c.setVisibility(0);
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
            C5445L.m2e("STATE_ERROR " + hashCode());
        } else if (i == 0) {
            C5445L.m2e("STATE_IDLE " + hashCode());
            this.f32365a.setVisibility(0);
            this.f32372h.setProgress(0);
            this.f32372h.setSecondaryProgress(0);
        } else if (i == 2) {
            C5445L.m2e("STATE_PREPARED " + hashCode());
        } else if (i == 3) {
            C5445L.m2e("STATE_PLAYING " + hashCode());
            this.f32365a.setVisibility(8);
            this.f32366b.setVisibility(8);
            this.f32368d.startProgress();
        } else if (i == 4) {
            C5445L.m2e("STATE_PAUSED " + hashCode());
            this.f32365a.setVisibility(8);
            this.f32366b.setVisibility(0);
        } else if (i == 5) {
            this.f32372h.setProgress(0);
            this.f32372h.setSecondaryProgress(0);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            long duration = (this.f32368d.getDuration() * i) / this.f32372h.getMax();
            TextView textView = this.f32374j;
            if (textView != null) {
                textView.setText(PlayerUtils.stringForTime((int) duration));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f32375k = true;
        this.f32368d.stopProgress();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f32368d.seekTo((int) ((this.f32368d.getDuration() * seekBar.getProgress()) / this.f32372h.getMax()));
        this.f32375k = false;
        this.f32368d.startProgress();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f32370f = (int) motionEvent.getX();
            this.f32371g = (int) motionEvent.getY();
            return true;
        } else if (action != 1) {
            return false;
        } else {
            int y = (int) motionEvent.getY();
            if (Math.abs(((int) motionEvent.getX()) - this.f32370f) >= this.f32369e || Math.abs(y - this.f32371g) >= this.f32369e) {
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
        if (!this.f32375k) {
            if (m8801a() && i2 > AppConst.VideoPlayConfig.f28932c * 1000) {
                this.f32368d.pause();
                m8799b();
            }
            SeekBar seekBar = this.f32372h;
            if (seekBar != null) {
                if (i > 0) {
                    seekBar.setEnabled(true);
                    this.f32372h.setProgress((int) (((i2 * 1.0d) / i) * this.f32372h.getMax()));
                } else {
                    seekBar.setEnabled(false);
                }
                int bufferedPercentage = this.f32368d.getBufferedPercentage();
                if (bufferedPercentage >= 95) {
                    SeekBar seekBar2 = this.f32372h;
                    seekBar2.setSecondaryProgress(seekBar2.getMax());
                } else {
                    this.f32372h.setSecondaryProgress(bufferedPercentage * 10);
                }
                TextView textView = this.f32373i;
                if (textView != null) {
                    textView.setText(PlayerUtils.stringForTime(i));
                }
                TextView textView2 = this.f32374j;
                if (textView2 != null) {
                    textView2.setText(PlayerUtils.stringForTime(i2));
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m8801a() {
        return !RouterUtil.m14682c();
    }

    public DSPDKPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DSPDKPlayerView.this.f32368d.togglePlay();
            }
        });
        this.f32372h.setOnSeekBarChangeListener(this);
    }

    public DSPDKPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(R.layout.dsp_dk_controller, (ViewGroup) this, true);
        setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DSPDKPlayerView.this.f32368d.togglePlay();
            }
        });
        this.f32372h.setOnSeekBarChangeListener(this);
    }
}
