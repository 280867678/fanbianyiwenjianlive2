package com.tencent.liteav.txcvodplayer;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.tencent.ijk.media.player.IMediaPlayer;

/* renamed from: com.tencent.liteav.txcvodplayer.a */
/* loaded from: classes5.dex */
public interface AbstractC12975a {

    /* renamed from: com.tencent.liteav.txcvodplayer.a$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12976a {
        /* renamed from: a */
        void mo27679a(@AbstractC0208af AbstractC12977b bVar);

        /* renamed from: a */
        void mo27678a(@AbstractC0208af AbstractC12977b bVar, int i, int i2);

        /* renamed from: a */
        void mo27677a(@AbstractC0208af AbstractC12977b bVar, int i, int i2, int i3);
    }

    /* renamed from: com.tencent.liteav.txcvodplayer.a$b */
    /* loaded from: classes5.dex */
    public interface AbstractC12977b {
        @AbstractC0208af
        /* renamed from: a */
        AbstractC12975a mo27672a();

        /* renamed from: a */
        void mo27670a(IMediaPlayer iMediaPlayer);
    }

    void addRenderCallback(@AbstractC0208af AbstractC12976a aVar);

    View getView();

    void removeRenderCallback(@AbstractC0208af AbstractC12976a aVar);

    void setAspectRatio(int i);

    void setVideoRotation(int i);

    void setVideoSampleAspectRatio(int i, int i2);

    void setVideoSize(int i, int i2);

    boolean shouldWaitForResize();
}
