package p067e.slzhibo.library.ui.view.ijkplayer;

import android.support.annotation.NonNull;
import android.view.View;
import com.tomato.ijk.media.player.IMediaPlayer;

/* renamed from: e.t.a.h.f.f.b */
/* loaded from: classes2.dex */
public interface IRenderView {

    /* compiled from: IRenderView.java */
    /* renamed from: e.t.a.h.f.f.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5785a {
        /* renamed from: a */
        void mo3188a(@NonNull AbstractC5786b bVar);

        /* renamed from: a */
        void mo3187a(@NonNull AbstractC5786b bVar, int i, int i2);

        /* renamed from: a */
        void mo3186a(@NonNull AbstractC5786b bVar, int i, int i2, int i3);
    }

    /* compiled from: IRenderView.java */
    /* renamed from: e.t.a.h.f.f.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5786b {
        void bindToMediaPlayer(IMediaPlayer iMediaPlayer);

        @NonNull
        IRenderView getRenderView();
    }

    /* renamed from: a */
    void mo3190a(@NonNull AbstractC5785a aVar);

    /* renamed from: b */
    void mo3189b(@NonNull AbstractC5785a aVar);

    View getView();

    void setAspectRatio(int i);

    void setVideoRotation(int i);

    void setVideoSampleAspectRatio(int i, int i2);

    void setVideoSize(int i, int i2);

    boolean shouldWaitForResize();
}
