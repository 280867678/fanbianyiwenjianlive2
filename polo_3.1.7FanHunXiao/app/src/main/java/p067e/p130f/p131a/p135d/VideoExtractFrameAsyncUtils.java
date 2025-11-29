package p067e.p130f.p131a.p135d;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Message;
import com.comod.baselib.bean.VideoEditInfo;
import com.slzhibo.library.p018ui.view.widget.luban.Checker;

/* renamed from: e.f.a.d.o0 */
/* loaded from: classes.dex */
public class VideoExtractFrameAsyncUtils {

    /* renamed from: a */
    public Handler f13209a;

    /* renamed from: b */
    public volatile boolean f13210b;

    public VideoExtractFrameAsyncUtils(int i, int i2, Handler handler) {
        this.f13209a = handler;
    }

    /* renamed from: a */
    public void m9092a(String str, String str2, long j, long j2, int i) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        int i2 = i - 1;
        long j3 = (j2 - j) / i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            } else if (this.f13210b) {
                mediaMetadataRetriever.release();
                break;
            } else {
                long j4 = (i3 * j3) + j;
                if (i3 != i2) {
                    m9093a(m9094a(mediaMetadataRetriever, j4, str2), j4);
                } else if (j3 > 1000) {
                    long j5 = j2 - 800;
                    m9093a(m9094a(mediaMetadataRetriever, j5, str2), j5);
                } else {
                    m9093a(m9094a(mediaMetadataRetriever, j2, str2), j2);
                }
                i3++;
            }
        }
        mediaMetadataRetriever.release();
    }

    /* renamed from: a */
    public final void m9093a(String str, long j) {
        VideoEditInfo videoEditInfo = new VideoEditInfo();
        videoEditInfo.path = str;
        videoEditInfo.time = j;
        Message obtainMessage = this.f13209a.obtainMessage(0);
        obtainMessage.obj = videoEditInfo;
        this.f13209a.sendMessage(obtainMessage);
    }

    /* renamed from: a */
    public final String m9094a(MediaMetadataRetriever mediaMetadataRetriever, long j, String str) {
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1000 * j, 2);
        if (frameAtTime == null) {
            return null;
        }
        String a = PictureUtils.m9221a(frameAtTime, str, System.currentTimeMillis() + "_" + j + Checker.JPEG);
        if (frameAtTime != null && !frameAtTime.isRecycled()) {
            frameAtTime.recycle();
        }
        return a;
    }

    /* renamed from: a */
    public void m9095a() {
        this.f13210b = true;
    }
}
