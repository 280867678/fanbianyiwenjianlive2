package xyz.doikki.videocontroller.component;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class TitleView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f44696a;

    /* renamed from: b */
    public LinearLayout f44697b = (LinearLayout) findViewById(C5423R.C5426id.title_container);

    /* renamed from: c */
    public TextView f44698c = (TextView) findViewById(C5423R.C5426id.title);

    /* renamed from: d */
    public TextView f44699d = (TextView) findViewById(C5423R.C5426id.sys_time);

    /* renamed from: e */
    public BatteryReceiver f44700e = new BatteryReceiver((ImageView) findViewById(C5423R.C5426id.iv_battery));

    /* renamed from: f */
    public boolean f44701f;

    /* loaded from: classes3.dex */
    private static class BatteryReceiver extends BroadcastReceiver {

        /* renamed from: a */
        public ImageView f44702a;

        public BatteryReceiver(ImageView imageView) {
            this.f44702a = imageView;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.f44702a.getDrawable().setLevel((extras.getInt("level") * 100) / extras.getInt("scale"));
            }
        }
    }

    public TitleView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(C5423R.C5426id.back)).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.TitleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity = PlayerUtils.scanForActivity(TitleView.this.getContext());
                if (scanForActivity != null && TitleView.this.f44696a.isFullScreen()) {
                    scanForActivity.setRequestedOrientation(1);
                    TitleView.this.f44696a.stopFullScreen();
                }
            }
        });
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44696a = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f44701f) {
            getContext().registerReceiver(this.f44700e, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.f44701f = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f44701f) {
            getContext().unregisterReceiver(this.f44700e);
            this.f44701f = false;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onLockStateChanged(boolean z) {
        if (z) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f44699d.setText(PlayerUtils.getCurrentSystemTime());
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayStateChanged(int i) {
        if (i == -1 || i == 0 || i == 1 || i == 2 || i == 5 || i == 8) {
            setVisibility(8);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
        if (i == 11) {
            if (this.f44696a.isShowing() && !this.f44696a.isLocked()) {
                setVisibility(0);
                this.f44699d.setText(PlayerUtils.getCurrentSystemTime());
            }
            this.f44698c.setSelected(true);
        } else {
            setVisibility(8);
            this.f44698c.setSelected(false);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f44696a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f44696a.getCutoutHeight();
            if (requestedOrientation == 1) {
                this.f44697b.setPadding(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                this.f44697b.setPadding(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                this.f44697b.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (this.f44696a.isFullScreen()) {
            if (z) {
                if (getVisibility() == 8) {
                    this.f44699d.setText(PlayerUtils.getCurrentSystemTime());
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
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public void setTitle(String str) {
        this.f44698c.setText(str);
    }

    public TitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(C5423R.C5426id.back)).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.TitleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity = PlayerUtils.scanForActivity(TitleView.this.getContext());
                if (scanForActivity != null && TitleView.this.f44696a.isFullScreen()) {
                    scanForActivity.setRequestedOrientation(1);
                    TitleView.this.f44696a.stopFullScreen();
                }
            }
        });
    }

    public TitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(C5423R.C5426id.back)).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.TitleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity = PlayerUtils.scanForActivity(TitleView.this.getContext());
                if (scanForActivity != null && TitleView.this.f44696a.isFullScreen()) {
                    scanForActivity.setRequestedOrientation(1);
                    TitleView.this.f44696a.stopFullScreen();
                }
            }
        });
    }
}
