package defpackage;

import com.one.tomato.thirdpart.video.player.PostVideoView;

/* compiled from: PostVideoViewManager.java */
/* renamed from: kl  reason: default package */
/* loaded from: classes.dex */
public class kl {
    private static kl b;
    private PostVideoView a;

    private kl() {
    }

    public static kl b() {
        if (b == null) {
            synchronized (kl.class) {
                if (b == null) {
                    b = new kl();
                }
            }
        }
        return b;
    }

    public void a(PostVideoView postVideoView) {
        this.a = postVideoView;
    }

    public void a() {
        PostVideoView postVideoView = this.a;
        if (postVideoView != null) {
            postVideoView.release();
            this.a = null;
        }
    }
}
