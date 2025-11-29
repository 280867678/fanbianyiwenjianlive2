package com.one.tomato.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.one.fq.ad.R;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class VideoLoadView extends LinearLayout {
    private ProgressBar a;
    private ProgressBar b;
    private Timer e;
    private int c = 100;
    int d = 1;
    private Handler f = new a();

    /* loaded from: classes2.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            VideoLoadView videoLoadView = VideoLoadView.this;
            videoLoadView.d++;
            if (videoLoadView.d == videoLoadView.c) {
                VideoLoadView.this.d = 1;
            }
            VideoLoadView.this.a.setProgress(VideoLoadView.this.d);
            VideoLoadView.this.b.setProgress(VideoLoadView.this.d);
        }
    }

    /* loaded from: classes2.dex */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            VideoLoadView.this.f.sendEmptyMessage(0);
        }
    }

    public VideoLoadView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_video_loading, (ViewGroup) this, true);
        this.a = (ProgressBar) inflate.findViewById(R.id.pb_left);
        this.b = (ProgressBar) inflate.findViewById(R.id.pb_right);
        this.a.setMax(this.c);
        this.b.setMax(this.c);
    }

    public void b() {
        Timer timer = this.e;
        if (timer != null) {
            timer.cancel();
            this.e = null;
        }
    }

    public VideoLoadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a() {
        if (this.e == null) {
            this.e = new Timer();
        }
        this.e.schedule(new b(), 0L, 5L);
    }

    public VideoLoadView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
