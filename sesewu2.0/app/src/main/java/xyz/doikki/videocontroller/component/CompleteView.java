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
import com.qq.ssw6.R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public class CompleteView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f27633a;

    /* renamed from: b */
    public ImageView f27634b;

    /* renamed from: xyz.doikki.videocontroller.component.CompleteView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC7322a implements View.OnClickListener {
        public View$OnClickListenerC7322a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CompleteView.this.f27633a.replay(true);
        }
    }

    /* renamed from: xyz.doikki.videocontroller.component.CompleteView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC7323b implements View.OnClickListener {
        public View$OnClickListenerC7323b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Activity scanForActivity;
            if (CompleteView.this.f27633a.isFullScreen() && (scanForActivity = PlayerUtils.scanForActivity(CompleteView.this.getContext())) != null && !scanForActivity.isFinishing()) {
                scanForActivity.setRequestedOrientation(1);
                CompleteView.this.f27633a.stopFullScreen();
            }
        }
    }

    public CompleteView(Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new View$OnClickListenerC7322a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.f27634b = imageView;
        imageView.setOnClickListener(new View$OnClickListenerC7323b());
        setClickable(true);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.f27633a = controlWrapper;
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
        int i2 = 8;
        if (i == 5) {
            setVisibility(0);
            ImageView imageView = this.f27634b;
            if (this.f27633a.isFullScreen()) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            bringToFront();
            return;
        }
        setVisibility(8);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onPlayerStateChanged(int i) {
        if (i == 11) {
            this.f27634b.setVisibility(0);
        } else if (i == 10) {
            this.f27634b.setVisibility(8);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f27633a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f27633a.getCutoutHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27634b.getLayoutParams();
            if (requestedOrientation == 1) {
                layoutParams.setMargins(0, 0, 0, 0);
            } else if (requestedOrientation == 0) {
                layoutParams.setMargins(cutoutHeight, 0, 0, 0);
            } else if (requestedOrientation == 8) {
                layoutParams.setMargins(0, 0, 0, 0);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void setProgress(int i, int i2) {
    }

    public CompleteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new View$OnClickListenerC7322a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.f27634b = imageView;
        imageView.setOnClickListener(new View$OnClickListenerC7323b());
        setClickable(true);
    }

    public CompleteView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(R.id.iv_replay).setOnClickListener(new View$OnClickListenerC7322a());
        ImageView imageView = (ImageView) findViewById(R.id.stop_fullscreen);
        this.f27634b = imageView;
        imageView.setOnClickListener(new View$OnClickListenerC7323b());
        setClickable(true);
    }
}
