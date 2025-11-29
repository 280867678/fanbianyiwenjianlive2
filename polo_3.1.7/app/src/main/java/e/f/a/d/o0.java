package e.f.a.d;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Message;
import com.comod.baselib.bean.VideoEditInfo;
import com.slzhibo.library.ui.view.widget.luban.Checker;

/* compiled from: VideoExtractFrameAsyncUtils.java */
/* loaded from: classes.dex */
public class o0 {

    /* renamed from: a  reason: collision with root package name */
    public Handler f8735a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f8736b;

    public o0(int i2, int i3, Handler handler) {
        this.f8735a = handler;
    }

    public void a(String str, String str2, long j, long j2, int i2) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        int i3 = i2 - 1;
        long j3 = (j2 - j) / i3;
        int i4 = 0;
        while (true) {
            if (i4 >= i2) {
                break;
            } else if (this.f8736b) {
                mediaMetadataRetriever.release();
                break;
            } else {
                long j4 = (i4 * j3) + j;
                if (i4 != i3) {
                    a(a(mediaMetadataRetriever, j4, str2), j4);
                } else if (j3 > 1000) {
                    long j5 = j2 - 800;
                    a(a(mediaMetadataRetriever, j5, str2), j5);
                } else {
                    a(a(mediaMetadataRetriever, j2, str2), j2);
                }
                i4++;
            }
        }
        mediaMetadataRetriever.release();
    }

    public final void a(String str, long j) {
        VideoEditInfo videoEditInfo = new VideoEditInfo();
        videoEditInfo.path = str;
        videoEditInfo.time = j;
        Message obtainMessage = this.f8735a.obtainMessage(0);
        obtainMessage.obj = videoEditInfo;
        this.f8735a.sendMessage(obtainMessage);
    }

    public final String a(MediaMetadataRetriever mediaMetadataRetriever, long j, String str) {
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1000 * j, 2);
        if (frameAtTime == null) {
            return null;
        }
        String a2 = b0.a(frameAtTime, str, System.currentTimeMillis() + "_" + j + Checker.JPEG);
        if (frameAtTime != null && !frameAtTime.isRecycled()) {
            frameAtTime.recycle();
        }
        return a2;
    }

    public void a() {
        this.f8736b = true;
    }
}
