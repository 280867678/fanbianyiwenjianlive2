package com.tencent.liteav.videodecoder;

import android.view.Surface;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12455b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.videodecoder.a */
/* loaded from: classes5.dex */
public interface AbstractC12985a {
    int config(Surface surface);

    void decode(C12455b bVar);

    boolean isHevc();

    void setListener(AbstractC12989d dVar);

    void setNotifyListener(WeakReference<AbstractC12414a> weakReference);

    int start(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, boolean z2);

    void stop();
}
