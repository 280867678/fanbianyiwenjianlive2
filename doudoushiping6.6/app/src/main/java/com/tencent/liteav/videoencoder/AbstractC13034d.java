package com.tencent.liteav.videoencoder;

import android.media.MediaFormat;
import com.tencent.liteav.basic.p365g.C12455b;

/* renamed from: com.tencent.liteav.videoencoder.d */
/* loaded from: classes5.dex */
public interface AbstractC13034d {
    void onEncodeFormat(MediaFormat mediaFormat);

    void onEncodeNAL(C12455b bVar, int i);
}
