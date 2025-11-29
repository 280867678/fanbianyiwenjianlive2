package xyz.doikki.videocontroller.component;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class LiveControlView extends FrameLayout implements IControlComponent, View.OnClickListener {

    /* renamed from: a */
    public ControlWrapper f44687a;

    /* renamed from: b */
    public ImageView f44688b = (ImageView) findViewById(C5423R.C5426id.fullscreen);

    /* renamed from: c */
    public LinearLayout f44689c = (LinearLayout) findViewById(C5423R.C5426id.bottom_container);

    /* renamed from: d */
    public ImageView f44690d = (ImageView) findViewById(C5423R.C5426id.iv_play);

    public LiveControlView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_live_control_view, (ViewGroup) this, true);
        this.f44688b.setOnClickListener(this);
        this.f44690d.setOnClickListener(this);
        ((ImageView) findViewById(C5423R.C5426id.iv_refresh)).setOnClickListener(this);
    }

    /* renamed from: a */
    public final void m27a() {
        this.f44687a.toggleFullScreen(PlayerUtils.scanForActivity(getContext()));
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44687a = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5423R.C5426id.fullscreen) {
            m27a();
        } else if (id == C5423R.C5426id.iv_play) {
            this.f44687a.togglePlay();
        } else if (id == C5423R.C5426id.iv_refresh) {
            this.f44687a.replay(true);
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
            case 0:
            case 1:
            case 2:
            case 5:
            case 8:
                setVisibility(8);
                return;
            case 3:
                this.f44690d.setSelected(true);
                return;
            case 4:
                this.f44690d.setSelected(false);
                return;
            case 6:
            case 7:
                this.f44690d.setSelected(this.f44687a.isPlaying());
                return;
            default:
                return;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
        if (i == 10) {
            this.f44688b.setSelected(false);
        } else if (i == 11) {
            this.f44688b.setSelected(true);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f44687a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f44687a.getCutoutHeight();
            if (requestedOrientation == 1) {
                this.f44689c.setPadding(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                this.f44689c.setPadding(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                this.f44689c.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (z) {
            if (getVisibility() == 8) {
                setVisibility(0);
                if (animation != null) {
                    startAnimation(animation);
                }
            }
        } else if (getVisibility() == 0) {
            setVisibility(8);
            if (animation != null) {
                startAnimation(animation);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public LiveControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_live_control_view, (ViewGroup) this, true);
        this.f44688b.setOnClickListener(this);
        this.f44690d.setOnClickListener(this);
        ((ImageView) findViewById(C5423R.C5426id.iv_refresh)).setOnClickListener(this);
    }

    public LiveControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_live_control_view, (ViewGroup) this, true);
        this.f44688b.setOnClickListener(this);
        this.f44690d.setOnClickListener(this);
        ((ImageView) findViewById(C5423R.C5426id.iv_refresh)).setOnClickListener(this);
    }
}
