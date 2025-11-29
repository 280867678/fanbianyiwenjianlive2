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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xyz.doikki.videocontroller.C5423R;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes3.dex */
public class CompleteView extends FrameLayout implements IControlComponent {

    /* renamed from: a */
    public ControlWrapper f44677a;

    /* renamed from: b */
    public ImageView f44678b = (ImageView) findViewById(C5423R.C5426id.stop_fullscreen);

    public CompleteView(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.iv_replay).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompleteView.this.f44677a.replay(true);
            }
        });
        this.f44678b.setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity;
                if (CompleteView.this.f44677a.isFullScreen() && (scanForActivity = PlayerUtils.scanForActivity(CompleteView.this.getContext())) != null && !scanForActivity.isFinishing()) {
                    scanForActivity.setRequestedOrientation(1);
                    CompleteView.this.f44677a.stopFullScreen();
                }
            }
        });
        setClickable(true);
    }

    @Override // xyz.doikki.videoplayer.controller.IControlComponent
    public void attach(@NonNull ControlWrapper controlWrapper) {
        this.f44677a = controlWrapper;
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
        if (i == 5) {
            int i2 = 0;
            setVisibility(0);
            ImageView imageView = this.f44678b;
            if (!this.f44677a.isFullScreen()) {
                i2 = 8;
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
            this.f44678b.setVisibility(0);
        } else if (i == 10) {
            this.f44678b.setVisibility(8);
        }
        Activity scanForActivity = PlayerUtils.scanForActivity(getContext());
        if (scanForActivity != null && this.f44677a.hasCutout()) {
            int requestedOrientation = scanForActivity.getRequestedOrientation();
            int cutoutHeight = this.f44677a.getCutoutHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f44678b.getLayoutParams();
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

    public CompleteView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.iv_replay).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompleteView.this.f44677a.replay(true);
            }
        });
        this.f44678b.setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity;
                if (CompleteView.this.f44677a.isFullScreen() && (scanForActivity = PlayerUtils.scanForActivity(CompleteView.this.getContext())) != null && !scanForActivity.isFinishing()) {
                    scanForActivity.setRequestedOrientation(1);
                    CompleteView.this.f44677a.stopFullScreen();
                }
            }
        });
        setClickable(true);
    }

    public CompleteView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(C5423R.C5427layout.dkplayer_layout_complete_view, (ViewGroup) this, true);
        findViewById(C5423R.C5426id.iv_replay).setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompleteView.this.f44677a.replay(true);
            }
        });
        this.f44678b.setOnClickListener(new View.OnClickListener() { // from class: xyz.doikki.videocontroller.component.CompleteView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Activity scanForActivity;
                if (CompleteView.this.f44677a.isFullScreen() && (scanForActivity = PlayerUtils.scanForActivity(CompleteView.this.getContext())) != null && !scanForActivity.isFinishing()) {
                    scanForActivity.setRequestedOrientation(1);
                    CompleteView.this.f44677a.stopFullScreen();
                }
            }
        });
        setClickable(true);
    }
}
