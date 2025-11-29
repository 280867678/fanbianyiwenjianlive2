package com.google.android.exoplayer2.video;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class VideoDecoderOutputBuffer extends OutputBuffer {

    /* renamed from: d */
    public int f19729d;

    /* renamed from: e */
    public int f19730e;

    /* renamed from: f */
    public int f19731f;
    @Nullable

    /* renamed from: g */
    public ByteBuffer[] f19732g;
    @Nullable

    /* renamed from: h */
    public int[] f19733h;

    /* renamed from: i */
    public int f19734i;

    /* renamed from: j */
    public final OutputBuffer.Owner<VideoDecoderOutputBuffer> f19735j;

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: h */
    public void mo25122h() {
        this.f19735j.mo29577a(this);
    }
}
