package tencent.p062bb;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.bb.f */
/* loaded from: classes.dex */
public class ToastStrategy extends Handler implements IToastStrategy {

    /* renamed from: a */
    public volatile Queue<CharSequence> f5995a = new ArrayBlockingQueue(3);

    /* renamed from: b */
    public volatile boolean f5996b;

    /* renamed from: c */
    public Toast f5997c;

    public ToastStrategy() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            CharSequence peek = this.f5995a.peek();
            if (peek != null) {
                this.f5997c.setText(peek);
                this.f5997c.show();
                sendEmptyMessageDelayed(2, (peek.length() > 20 ? 3500 : 2000) + IjkMediaCodecInfo.RANK_SECURE);
                return;
            }
            this.f5996b = false;
        } else if (i == 2) {
            this.f5995a.poll();
            if (!this.f5995a.isEmpty()) {
                sendEmptyMessage(1);
            } else {
                this.f5996b = false;
            }
        } else if (i == 3) {
            this.f5996b = false;
            this.f5995a.clear();
            this.f5997c.cancel();
        }
    }
}
