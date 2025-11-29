package e.t.a.h.f.f;

import android.support.annotation.NonNull;
import android.view.View;
import com.tomato.ijk.media.player.IMediaPlayer;

/* compiled from: IRenderView.java */
/* loaded from: classes2.dex */
public interface b {

    /* compiled from: IRenderView.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(@NonNull AbstractC0133b bVar);

        void a(@NonNull AbstractC0133b bVar, int i2, int i3);

        void a(@NonNull AbstractC0133b bVar, int i2, int i3, int i4);
    }

    /* compiled from: IRenderView.java */
    /* renamed from: e.t.a.h.f.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0133b {
        void bindToMediaPlayer(IMediaPlayer iMediaPlayer);

        @NonNull
        b getRenderView();
    }

    void a(@NonNull a aVar);

    void b(@NonNull a aVar);

    View getView();

    void setAspectRatio(int i2);

    void setVideoRotation(int i2);

    void setVideoSampleAspectRatio(int i2, int i3);

    void setVideoSize(int i2, int i3);

    boolean shouldWaitForResize();
}
