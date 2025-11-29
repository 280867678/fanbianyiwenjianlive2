package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class EventSampleStream implements SampleStream {

    /* renamed from: a */
    public final Format f17123a;

    /* renamed from: c */
    public long[] f17125c;

    /* renamed from: d */
    public boolean f17126d;

    /* renamed from: e */
    public EventStream f17127e;

    /* renamed from: f */
    public boolean f17128f;

    /* renamed from: g */
    public int f17129g;

    /* renamed from: b */
    public final EventMessageEncoder f17124b = new EventMessageEncoder();

    /* renamed from: h */
    public long f17130h = -9223372036854775807L;

    public EventSampleStream(EventStream eventStream, Format format, boolean z) {
        this.f17123a = format;
        this.f17127e = eventStream;
        this.f17125c = eventStream.f17182b;
        m27758a(eventStream, z);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public void mo27158a() throws IOException {
    }

    /* renamed from: a */
    public void m27758a(EventStream eventStream, boolean z) {
        int i = this.f17129g;
        long j = i == 0 ? -9223372036854775807L : this.f17125c[i - 1];
        this.f17126d = z;
        this.f17127e = eventStream;
        this.f17125c = eventStream.f17182b;
        long j2 = this.f17130h;
        if (j2 != -9223372036854775807L) {
            m27759a(j2);
        } else if (j != -9223372036854775807L) {
            this.f17129g = Util.m25314a(this.f17125c, j, false, false);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo27156b() {
        return true;
    }

    /* renamed from: c */
    public String m27757c() {
        return this.f17127e.m27657a();
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: d */
    public int mo27155d(long j) {
        int max = Math.max(this.f17129g, Util.m25314a(this.f17125c, j, true, false));
        int i = max - this.f17129g;
        this.f17129g = max;
        return i;
    }

    /* renamed from: a */
    public void m27759a(long j) {
        boolean z = false;
        this.f17129g = Util.m25314a(this.f17125c, j, true, false);
        if (this.f17126d && this.f17129g == this.f17125c.length) {
            z = true;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f17130h = j;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if ((i & 2) != 0 || !this.f17128f) {
            formatHolder.f13978b = this.f17123a;
            this.f17128f = true;
            return -5;
        }
        int i2 = this.f17129g;
        if (i2 != this.f17125c.length) {
            this.f17129g = i2 + 1;
            byte[] a = this.f17124b.m28490a(this.f17127e.f17181a[i2]);
            decoderInputBuffer.m29582g(a.length);
            decoderInputBuffer.f14851c.put(a);
            decoderInputBuffer.f14853e = this.f17125c[i2];
            decoderInputBuffer.m29594e(1);
            return -4;
        } else if (this.f17126d) {
            return -3;
        } else {
            decoderInputBuffer.m29594e(4);
            return -4;
        }
    }
}
