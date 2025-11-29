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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* loaded from: classes3.dex */
public class PrepareView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f44691a;

    /* renamed from: b */
    public ImageView f44692b = (ImageView) findViewById(C5423R.C5426id.thumb);

    /* renamed from: c */
    public ImageView f44693c = (ImageView) findViewById(C5423R.C5426id.start_play);

    /* renamed from: d */
    public ProgressBar f44694d = (ProgressBar) findViewById(C5423R.C5426id.loading);

    /* renamed from: e */
    public FrameLayout f44695e = (FrameLayout) findViewById(C5423R.C5426id.net_warning_layout);

    /* renamed from: xyz.doikki.videocontroller.component.PrepareView$2 */
    /* loaded from: classes3.dex */
    public class View$OnClickListenerC54332 implements View.OnClickListener {
        public final /* synthetic */ PrepareView this$0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.this$0.f44691a.start();
        }
    }

    public PrepareView(@NonNull Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.status_btn).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.PrepareView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrepareView.this.f44695e.setVisibility(8);
                VideoViewManager.instance().setPlayOnMobileNetwork(true);
                PrepareView.this.f44691a.start();
            }
        });
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44691a = controlWrapper;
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
                this.f44694d.setVisibility(8);
                this.f44695e.setVisibility(8);
                this.f44693c.setVisibility(0);
                this.f44692b.setVisibility(0);
                return;
            case 1:
                bringToFront();
                setVisibility(0);
                this.f44693c.setVisibility(8);
                this.f44695e.setVisibility(8);
                this.f44694d.setVisibility(0);
                return;
            case 2:
            default:
                return;
            case 8:
                setVisibility(0);
                this.f44695e.setVisibility(0);
                this.f44695e.bringToFront();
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

    public PrepareView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.status_btn).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.PrepareView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrepareView.this.f44695e.setVisibility(8);
                VideoViewManager.instance().setPlayOnMobileNetwork(true);
                PrepareView.this.f44691a.start();
            }
        });
    }

    public PrepareView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_prepare_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.status_btn).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.PrepareView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrepareView.this.f44695e.setVisibility(8);
                VideoViewManager.instance().setPlayOnMobileNetwork(true);
                PrepareView.this.f44691a.start();
            }
        });
    }
}
