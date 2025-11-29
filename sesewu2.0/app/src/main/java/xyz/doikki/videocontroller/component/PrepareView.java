package xyz.doikki.videocontroller.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* loaded from: classes.dex */
public class PrepareView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f27647a;

    /* renamed from: b */
    public ImageView f27648b = (ImageView) findViewById(R.id.thumb);

    /* renamed from: c */
    public ImageView f27649c = (ImageView) findViewById(R.id.start_play);

    /* renamed from: d */
    public ProgressBar f27650d = (ProgressBar) findViewById(R.id.loading);

    /* renamed from: e */
    public FrameLayout f27651e = (FrameLayout) findViewById(R.id.net_warning_layout);

    /* renamed from: xyz.doikki.videocontroller.component.PrepareView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC7326a implements View.OnClickListener {
        public View$OnClickListenerC7326a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PrepareView.this.f27651e.setVisibility(8);
            VideoViewManager.instance().setPlayOnMobileNetwork(true);
            PrepareView.this.f27647a.start();
        }
    }

    public PrepareView(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(R.id.status_btn).setOnClickListener(new View$OnClickListenerC7326a());
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f27647a = controlWrapper;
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
        switch (i) {
            case -1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                setVisibility(8);
                return;
            case 0:
                setVisibility(0);
                bringToFront();
                this.f27650d.setVisibility(8);
                this.f27651e.setVisibility(8);
                this.f27649c.setVisibility(0);
                this.f27648b.setVisibility(0);
                return;
            case 1:
                bringToFront();
                setVisibility(0);
                this.f27649c.setVisibility(8);
                this.f27651e.setVisibility(8);
                this.f27650d.setVisibility(0);
                return;
            case 2:
            default:
                return;
            case 8:
                setVisibility(0);
                this.f27651e.setVisibility(0);
                this.f27651e.bringToFront();
                return;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public PrepareView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(R.id.status_btn).setOnClickListener(new View$OnClickListenerC7326a());
    }

    public PrepareView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(R.id.status_btn).setOnClickListener(new View$OnClickListenerC7326a());
    }
}
