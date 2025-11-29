package com.hjq.toast;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes2.dex */
public class ToastStrategy extends Handler implements IToastStrategy {

    /* renamed from: a */
    public volatile Queue<CharSequence> f32468a = m8731a();

    /* renamed from: b */
    public volatile boolean f32469b;

    /* renamed from: c */
    public Toast f32470c;

    public ToastStrategy() {
        super(Looper.getMainLooper());
    }

    @Override // com.hjq.toast.IToastStrategy
    /* renamed from: a */
    public void mo8730a(Toast toast) {
        this.f32470c = toast;
    }

    /* renamed from: b */
    public int m8728b(CharSequence charSequence) {
        if (charSequence.length() > 20) {
            return 3500;
        }
        return GSYVideoView.CHANGE_DELAY_TIME;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            CharSequence peek = this.f32468a.peek();
            if (peek != null) {
                this.f32470c.setText(peek);
                this.f32470c.show();
                sendEmptyMessageDelayed(2, m8728b(peek) + 300);
                return;
            }
            this.f32469b = false;
        } else if (i == 2) {
            this.f32468a.poll();
            if (!this.f32468a.isEmpty()) {
                sendEmptyMessage(1);
            } else {
                this.f32469b = false;
            }
        } else if (i == 3) {
            this.f32469b = false;
            this.f32468a.clear();
            this.f32470c.cancel();
        }
    }

    @Override // com.hjq.toast.IToastStrategy
    /* renamed from: a */
    public void mo8729a(CharSequence charSequence) {
        if ((this.f32468a.isEmpty() || !this.f32468a.contains(charSequence)) && !this.f32468a.offer(charSequence)) {
            this.f32468a.poll();
            this.f32468a.offer(charSequence);
        }
        if (!this.f32469b) {
            this.f32469b = true;
            sendEmptyMessageDelayed(1, 300L);
        }
    }

    /* renamed from: a */
    public Queue<CharSequence> m8731a() {
        return new ArrayBlockingQueue(3);
    }
}
