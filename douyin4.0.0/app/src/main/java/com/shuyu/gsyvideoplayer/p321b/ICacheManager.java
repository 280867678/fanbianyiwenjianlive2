package com.shuyu.gsyvideoplayer.p321b;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b.b */
/* loaded from: classes2.dex */
public interface ICacheManager {

    /* compiled from: ICacheManager.java */
    /* renamed from: com.shuyu.gsyvideoplayer.b.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6710a {
        /* renamed from: a */
        void mo5625a(File file, String str, int i);
    }

    /* renamed from: a */
    void mo376a();

    /* renamed from: a */
    void mo375a(Context context, File file, String str);

    /* renamed from: a */
    void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file);

    /* renamed from: a */
    void mo373a(AbstractC6710a aVar);

    /* renamed from: b */
    boolean mo372b();

    /* renamed from: b */
    boolean mo371b(Context context, File file, String str);
}
