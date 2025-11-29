package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.p190a.EventStream;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes.dex */
final class EventSampleStream implements SampleStream {

    /* renamed from: a */
    private final Format f18202a;

    /* renamed from: c */
    private long[] f18204c;

    /* renamed from: d */
    private boolean f18205d;

    /* renamed from: e */
    private EventStream f18206e;

    /* renamed from: f */
    private boolean f18207f;

    /* renamed from: g */
    private int f18208g;

    /* renamed from: b */
    private final EventMessageEncoder f18203b = new EventMessageEncoder();

    /* renamed from: h */
    private long f18209h = C2423C.f15137b;

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo23933b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo23932c() throws IOException {
    }

    public EventSampleStream(EventStream eVar, Format format, boolean z) {
        this.f18202a = format;
        this.f18206e = eVar;
        this.f18204c = eVar.f18050b;
        m24470a(eVar, z);
    }

    /* renamed from: a */
    public String m24471a() {
        return this.f18206e.m24586a();
    }

    /* renamed from: a */
    public void m24470a(EventStream eVar, boolean z) {
        int i = this.f18208g;
        long j = i == 0 ? -9223372036854775807L : this.f18204c[i - 1];
        this.f18205d = z;
        this.f18206e = eVar;
        this.f18204c = eVar.f18050b;
        long j2 = this.f18209h;
        if (j2 != C2423C.f15137b) {
            m24469b(j2);
        } else if (j != C2423C.f15137b) {
            this.f18208g = C2855ab.m22923b(this.f18204c, j, false, false);
        }
    }

    /* renamed from: b */
    public void m24469b(long j) {
        boolean z = false;
        this.f18208g = C2855ab.m22923b(this.f18204c, j, true, false);
        if (this.f18205d && this.f18208g == this.f18204c.length) {
            z = true;
        }
        if (!z) {
            j = C2423C.f15137b;
        }
        this.f18209h = j;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (z || !this.f18207f) {
            mVar.f17333a = this.f18202a;
            this.f18207f = true;
            return -5;
        }
        int i = this.f18208g;
        if (i != this.f18204c.length) {
            this.f18208g = i + 1;
            byte[] a = this.f18203b.m25116a(this.f18206e.f18049a[i], this.f18206e.f18053e);
            if (a == null) {
                return -3;
            }
            decoderInputBuffer.m26001e(a.length);
            decoderInputBuffer.m25991d_(1);
            decoderInputBuffer.f15695e.put(a);
            decoderInputBuffer.f15696f = this.f18204c[i];
            return -4;
        } else if (this.f18205d) {
            return -3;
        } else {
            decoderInputBuffer.m25991d_(4);
            return -4;
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo23934a_(long j) {
        int max = Math.max(this.f18208g, C2855ab.m22923b(this.f18204c, j, true, false));
        int i = max - this.f18208g;
        this.f18208g = max;
        return i;
    }
}
