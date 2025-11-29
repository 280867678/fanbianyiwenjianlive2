package com.cxw.comment.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.video.PlayVideo;
import com.google.android.exoplayer2.util.o000O00O;
import com.google.android.exoplayer2.util.o000Oo0;
import com.noober.background.view.BLTextView;

@SuppressLint({"SetTextI18n"})
/* loaded from: classes3.dex */
public class PlayVideo extends o000O00O {
    public int currentSpeed = 1;
    public float downX;
    public float downY;
    public boolean isMove;
    public TextView mSpeedText;
    public ImageView mVideoRotate;
    public Runnable runnable;
    public BLTextView speedTip;

    public PlayVideo(Context context) {
        super(context);
    }

    private void setSpeedState() {
        switch (this.currentSpeed) {
            case 1:
                this.mediaInterface.setSpeed(1.25f);
                this.currentSpeed = 2;
                this.mSpeedText.setText("1.25X");
                return;
            case 2:
                this.mediaInterface.setSpeed(1.5f);
                this.currentSpeed = 3;
                this.mSpeedText.setText("1.5X");
                return;
            case 3:
                this.mediaInterface.setSpeed(2.0f);
                this.mSpeedText.setText("2.0X");
                this.currentSpeed = 4;
                return;
            case 4:
                this.mediaInterface.setSpeed(3.0f);
                this.mSpeedText.setText("3.0X");
                this.currentSpeed = 5;
                return;
            case 5:
                this.mediaInterface.setSpeed(0.5f);
                this.mSpeedText.setText("0.5X");
                this.currentSpeed = 6;
                return;
            case 6:
                this.mediaInterface.setSpeed(0.75f);
                this.mSpeedText.setText("0.75X");
                this.currentSpeed = 7;
                return;
            case 7:
                this.mediaInterface.setSpeed(1.0f);
                this.mSpeedText.setText("1.0X");
                this.currentSpeed = 1;
                return;
            default:
                return;
        }
    }

    public /* synthetic */ void OooO0o() {
        this.speedTip.setVisibility(0);
        this.mediaInterface.setSpeed(3.0f);
    }

    public /* synthetic */ void OooO0o0() {
        this.mVideoRotate.setVisibility(8);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void changeStartButtonSize(int i) {
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void dissmissControlView() {
        super.dissmissControlView();
        if (this.screen == 1) {
            post(new Runnable() { // from class: com.google.android.exoplayer2.util.x2
                @Override // java.lang.Runnable
                public final void run() {
                    PlayVideo.this.OooO0o0();
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public int getLayoutId() {
        return R$layout.play_video_layout_std;
    }

    @Override // com.google.android.exoplayer2.util.o000O00
    public void gotoFullscreen() {
        super.gotoFullscreen();
        this.mSpeedText.setVisibility(0);
        this.mVideoRotate.setVisibility(0);
        TextView textView = this.mSpeedText;
        textView.setText(textView.getText());
    }

    @Override // com.google.android.exoplayer2.util.o000O00
    public void gotoNormalScreen() {
        super.gotoNormalScreen();
        this.mSpeedText.setVisibility(8);
        this.mVideoRotate.setVisibility(8);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void init(Context context) {
        super.init(context);
        this.mSpeedText = (TextView) findViewById(R$id.speed);
        this.speedTip = (BLTextView) findViewById(R$id.speed_tip);
        this.mSpeedText.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R$id.video_rotate);
        this.mVideoRotate = imageView;
        imageView.setOnClickListener(this);
        this.runnable = new Runnable() { // from class: com.google.android.exoplayer2.util.w2
            @Override // java.lang.Runnable
            public final void run() {
                PlayVideo.this.OooO0o();
            }
        };
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R$id.speed && this.mediaInterface != null) {
            setSpeedState();
        } else if (view.getId() != R$id.video_rotate) {
        } else {
            if (o000Oo0.OooOO0(this.jzvdContext).getRequestedOrientation() == 6) {
                o000Oo0.OooOO0O(this.jzvdContext, 7);
            } else {
                o000Oo0.OooOO0O(this.jzvdContext, 6);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void onClickUiToggle() {
        super.onClickUiToggle();
        if (this.screen == 1) {
            this.mVideoRotate.setVisibility(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r3 != 2) goto L21;
     */
    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00, android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r0 = r6.screen
            r1 = 1
            if (r0 != r1) goto L65
            float r0 = r8.getX()
            float r2 = r8.getY()
            int r3 = r8.getAction()
            if (r3 == 0) goto L30
            if (r3 == r1) goto L19
            r4 = 2
            if (r3 == r4) goto L41
            goto L65
        L19:
            java.lang.Runnable r0 = r6.runnable
            r6.removeCallbacks(r0)
            int r0 = r6.currentSpeed
            if (r0 != r1) goto L25
            r0 = 7
            r6.currentSpeed = r0
        L25:
            r6.setSpeedState()
            com.noober.background.view.BLTextView r0 = r6.speedTip
            r1 = 8
            r0.setVisibility(r1)
            goto L65
        L30:
            r3 = 0
            r6.isMove = r3
            r6.downX = r0
            r6.downY = r2
            java.lang.Runnable r3 = r6.runnable
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()
            long r4 = (long) r4
            r6.postDelayed(r3, r4)
        L41:
            boolean r3 = r6.isMove
            if (r3 == 0) goto L46
            goto L65
        L46:
            float r3 = r6.downX
            float r3 = r3 - r0
            float r0 = java.lang.Math.abs(r3)
            r3 = 1101004800(0x41a00000, float:20.0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L5e
            float r0 = r6.downY
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L65
        L5e:
            r6.isMove = r1
            java.lang.Runnable r0 = r6.runnable
            r6.removeCallbacks(r0)
        L65:
            boolean r7 = super.onTouch(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.comment.video.PlayVideo.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public PlayVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
