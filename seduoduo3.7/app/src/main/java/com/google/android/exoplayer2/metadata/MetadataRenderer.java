package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: m */
    public final MetadataDecoderFactory f16200m;

    /* renamed from: n */
    public final MetadataOutput f16201n;
    @Nullable

    /* renamed from: o */
    public final Handler f16202o;

    /* renamed from: p */
    public final MetadataInputBuffer f16203p;
    @Nullable

    /* renamed from: q */
    public MetadataDecoder f16204q;

    /* renamed from: r */
    public boolean f16205r;

    /* renamed from: s */
    public boolean f16206s;

    /* renamed from: t */
    public long f16207t;

    /* renamed from: u */
    public long f16208u;
    @Nullable

    /* renamed from: v */
    public Metadata f16209v;

    public MetadataRenderer(MetadataOutput metadataOutput, @Nullable Looper looper) {
        this(metadataOutput, looper, MetadataDecoderFactory.f16198a);
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo25067a(Format format) {
        if (!this.f16200m.mo28500a(format)) {
            return RendererCapabilities.m36055a(0);
        }
        return RendererCapabilities.m36055a(format.f13919E == null ? 4 : 2);
    }

    /* renamed from: b */
    public final void m28496b(Metadata metadata) {
        this.f16201n.onMetadata(metadata);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f16206s;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m28496b((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f16209v = null;
        this.f16208u = -9223372036854775807L;
        this.f16204q = null;
    }

    /* renamed from: x */
    public final void m28494x() {
        if (!this.f16205r && this.f16209v == null) {
            this.f16203p.mo26949c();
            FormatHolder p = m30780p();
            int a = m30785a(p, this.f16203p, 0);
            if (a == -4) {
                if (this.f16203p.m29593f()) {
                    this.f16205r = true;
                    return;
                }
                MetadataInputBuffer metadataInputBuffer = this.f16203p;
                metadataInputBuffer.f16199i = this.f16207t;
                metadataInputBuffer.m29581h();
                MetadataDecoder metadataDecoder = this.f16204q;
                Util.m25335a(metadataDecoder);
                Metadata a2 = metadataDecoder.mo28493a(this.f16203p);
                if (a2 != null) {
                    ArrayList arrayList = new ArrayList(a2.m28504a());
                    m28497a(a2, arrayList);
                    if (!arrayList.isEmpty()) {
                        this.f16209v = new Metadata(arrayList);
                        this.f16208u = this.f16203p.f14853e;
                    }
                }
            } else if (a == -5) {
                Format format = p.f13978b;
                Assertions.m25717a(format);
                this.f16207t = format.f13936p;
            }
        }
    }

    public MetadataRenderer(MetadataOutput metadataOutput, @Nullable Looper looper, MetadataDecoderFactory metadataDecoderFactory) {
        super(5);
        Assertions.m25717a(metadataOutput);
        this.f16201n = metadataOutput;
        this.f16202o = looper == null ? null : Util.m25346a(looper, (Handler.Callback) this);
        Assertions.m25717a(metadataDecoderFactory);
        this.f16200m = metadataDecoderFactory;
        this.f16203p = new MetadataInputBuffer();
        this.f16208u = -9223372036854775807L;
    }

    /* renamed from: c */
    public final boolean m28495c(long j) {
        boolean z;
        Metadata metadata = this.f16209v;
        if (metadata == null || this.f16208u > j) {
            z = false;
        } else {
            m28498a(metadata);
            this.f16209v = null;
            this.f16208u = -9223372036854775807L;
            z = true;
        }
        if (this.f16205r && this.f16209v == null) {
            this.f16206s = true;
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) {
        this.f16204q = this.f16200m.mo28499b(formatArr[0]);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) {
        this.f16209v = null;
        this.f16208u = -9223372036854775807L;
        this.f16205r = false;
        this.f16206s = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) {
        boolean z = true;
        while (z) {
            m28494x();
            z = m28495c(j);
        }
    }

    /* renamed from: a */
    public final void m28497a(Metadata metadata, List<Metadata.Entry> list) {
        for (int i = 0; i < metadata.m28504a(); i++) {
            Format c = metadata.m28503a(i).mo27480c();
            if (c == null || !this.f16200m.mo28500a(c)) {
                list.add(metadata.m28503a(i));
            } else {
                MetadataDecoder b = this.f16200m.mo28499b(c);
                byte[] d = metadata.m28503a(i).mo27479d();
                Assertions.m25717a(d);
                byte[] bArr = d;
                this.f16203p.mo26949c();
                this.f16203p.m29582g(bArr.length);
                ByteBuffer byteBuffer = this.f16203p.f14851c;
                Util.m25335a(byteBuffer);
                byteBuffer.put(bArr);
                this.f16203p.m29581h();
                Metadata a = b.mo28493a(this.f16203p);
                if (a != null) {
                    m28497a(a, list);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28498a(Metadata metadata) {
        Handler handler = this.f16202o;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m28496b(metadata);
        }
    }
}
