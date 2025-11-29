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
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public class TitleView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f27652a;

    /* renamed from: b */
    public LinearLayout f27653b = (LinearLayout) findViewById(R.id.title_container);

    /* renamed from: c */
    public TextView f27654c = (TextView) findViewById(R.id.title);

    /* renamed from: d */
    public TextView f27655d = (TextView) findViewById(R.id.sys_time);

    /* renamed from: e */
    public C7328b f27656e = new C7328b((ImageView) findViewById(R.id.iv_battery));

    /* renamed from: f */
    public boolean f27657f;

    /* renamed from: xyz.doikki.videocontroller.component.TitleView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC7327a implements View.OnClickListener {
        public View$OnClickListenerC7327a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Activity scanForActivity = PlayerUtils.scanForActivity(TitleView.this.getContext());
            if (scanForActivity != null && TitleView.this.f27652a.isFullScreen()) {
                scanForActivity.setRequestedOrientation(1);
                TitleView.this.f27652a.stopFullScreen();
            }
        }
    }

    /* renamed from: xyz.doikki.videocontroller.component.TitleView$b */
    /* loaded from: classes.dex */
    public static class C7328b extends BroadcastReceiver {

        /* renamed from: a */
        public ImageView f27658a;

        public C7328b(ImageView imageView) {
            this.f27658a = imageView;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.f27658a.getDrawable().setLevel((extras.getInt("level") * 100) / extras.getInt("scale"));
            }
        }
    }

    public TitleView(Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.back)).setOnClickListener(new View$OnClickListenerC7327a());
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f27652a = controlWrapper;
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f27657f) {
            getContext().registerReceiver(this.f27656e, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.f27657f = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f27657f) {
            getContext().unregisterReceiver(this.f27656e);
            this.f27657f = false;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onLockStateChanged(boolean z) {
        if (z) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f27655d.setText(PlayerUtils.getCurrentSystemTime());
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
            if (this.f27652a.isShowing() && !this.f27652a.isLocked()) {
                setVisibility(0);
                this.f27655d.setText(PlayerUtils.getCurrentSystemTime());
            }
            this.f27654c.setSelected(true);
        } else {
            setVisibility(8);
            this.f27654c.setSelected(false);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f27652a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f27652a.getCutoutHeight();
            if (requestedOrientation == 1) {
                this.f27653b.setPadding(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                this.f27653b.setPadding(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                this.f27653b.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
        if (this.f27652a.isFullScreen()) {
            if (z) {
                if (getVisibility() == 8) {
                    this.f27655d.setText(PlayerUtils.getCurrentSystemTime());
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
        this.f27654c.setText(str);
    }

    public TitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.back)).setOnClickListener(new View$OnClickListenerC7327a());
    }

    public TitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_title_view, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.back)).setOnClickListener(new View$OnClickListenerC7327a());
    }
}
