package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.p170a.EventStream;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes.dex */
final class EventSampleStream implements SampleStream {

    /* renamed from: a */
    private final Format f16176a;

    /* renamed from: c */
    private long[] f16178c;

    /* renamed from: d */
    private boolean f16179d;

    /* renamed from: e */
    private EventStream f16180e;

    /* renamed from: f */
    private boolean f16181f;

    /* renamed from: g */
    private int f16182g;

    /* renamed from: b */
    private final EventMessageEncoder f16177b = new EventMessageEncoder();

    /* renamed from: h */
    private long f16183h = C2061C.f13111b;

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo21348b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo21347c() throws IOException {
    }

    public EventSampleStream(EventStream eVar, Format format, boolean z) {
        this.f16176a = format;
        this.f16180e = eVar;
        this.f16178c = eVar.f16024b;
        m21885a(eVar, z);
    }

    /* renamed from: a */
    public String m21886a() {
        return this.f16180e.m22001a();
    }

    /* renamed from: a */
    public void m21885a(EventStream eVar, boolean z) {
        int i = this.f16182g;
        long j = i == 0 ? -9223372036854775807L : this.f16178c[i - 1];
        this.f16179d = z;
        this.f16180e = eVar;
        this.f16178c = eVar.f16024b;
        long j2 = this.f16183h;
        if (j2 != C2061C.f13111b) {
            m21884b(j2);
        } else if (j != C2061C.f13111b) {
            this.f16182g = C2493ab.m20338b(this.f16178c, j, false, false);
        }
    }

    /* renamed from: b */
    public void m21884b(long j) {
        boolean z = false;
        this.f16182g = C2493ab.m20338b(this.f16178c, j, true, false);
        if (this.f16179d && this.f16182g == this.f16178c.length) {
            z = true;
        }
        if (!z) {
            j = C2061C.f13111b;
        }
        this.f16183h = j;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (z || !this.f16181f) {
            mVar.f15307a = this.f16176a;
            this.f16181f = true;
            return -5;
        }
        int i = this.f16182g;
        if (i != this.f16178c.length) {
            this.f16182g = i + 1;
            byte[] a = this.f16177b.m22531a(this.f16180e.f16023a[i], this.f16180e.f16027e);
            if (a == null) {
                return -3;
            }
            decoderInputBuffer.m23416e(a.length);
            decoderInputBuffer.m23410b_(1);
            decoderInputBuffer.f13669e.put(a);
            decoderInputBuffer.f13670f = this.f16178c[i];
            return -4;
        } else if (this.f16179d) {
            return -3;
        } else {
            decoderInputBuffer.m23410b_(4);
            return -4;
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo21349a_(long j) {
        int max = Math.max(this.f16182g, C2493ab.m20338b(this.f16178c, j, true, false));
        int i = max - this.f16182g;
        this.f16182g = max;
        return i;
    }
}
