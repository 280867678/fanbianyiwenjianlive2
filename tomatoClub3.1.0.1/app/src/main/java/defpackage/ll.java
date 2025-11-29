package defpackage;

import com.one.tomato.thirdpart.video.player.VideoDownloadView;

/* compiled from: VideoDownloadViewManager.java */
/* renamed from: ll  reason: default package */
/* loaded from: classes.dex */
public class ll {
    private static ll b;
    private VideoDownloadView a;

    private ll() {
    }

    public static ll b() {
        if (b == null) {
            synchronized (ll.class) {
                if (b == null) {
                    b = new ll();
                }
            }
        }
        return b;
    }

    public void a(VideoDownloadView videoDownloadView) {
        this.a = videoDownloadView;
    }

    public void a() {
        VideoDownloadView videoDownloadView = this.a;
        if (videoDownloadView != null) {
            videoDownloadView.release();
            this.a = null;
        }
    }
}
