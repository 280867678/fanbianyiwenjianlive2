package defpackage;

import com.one.tomato.thirdpart.video.player.PapaVideoView;

/* compiled from: PapaVideoViewManager.java */
/* renamed from: jl  reason: default package */
/* loaded from: classes.dex */
public class jl {
    private static jl b;
    private PapaVideoView a;

    private jl() {
    }

    public static jl b() {
        if (b == null) {
            synchronized (jl.class) {
                if (b == null) {
                    b = new jl();
                }
            }
        }
        return b;
    }

    public void a(PapaVideoView papaVideoView) {
        this.a = papaVideoView;
    }

    public void a() {
        PapaVideoView papaVideoView = this.a;
        if (papaVideoView != null) {
            papaVideoView.release();
            this.a = null;
        }
    }
}
