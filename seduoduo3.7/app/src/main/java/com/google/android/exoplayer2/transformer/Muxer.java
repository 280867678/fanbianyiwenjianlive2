package com.google.android.exoplayer2.transformer;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface Muxer {

    /* loaded from: classes.dex */
    public interface Factory {
    }

    /* renamed from: a */
    int mo26475a(Format format);

    /* renamed from: a */
    void mo26476a(int i, ByteBuffer byteBuffer, boolean z, long j);

    /* renamed from: a */
    void mo26473a(boolean z);

    /* renamed from: a */
    boolean mo26474a(@Nullable String str);
}
