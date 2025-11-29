package p067e.p170j.p171a.p172a.p196r0.p199j0;

import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p190o0.p191f.EventMessageEncoder;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.EventStream;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.j0.i */
/* loaded from: classes.dex */
public final class EventSampleStream implements SampleStream {

    /* renamed from: b */
    public final Format f15165b;

    /* renamed from: d */
    public long[] f15167d;

    /* renamed from: e */
    public boolean f15168e;

    /* renamed from: f */
    public EventStream f15169f;

    /* renamed from: g */
    public boolean f15170g;

    /* renamed from: h */
    public int f15171h;

    /* renamed from: c */
    public final EventMessageEncoder f15166c = new EventMessageEncoder();

    /* renamed from: i */
    public long f15172i = -9223372036854775807L;

    public EventSampleStream(EventStream eVar, Format format, boolean z) {
        this.f15165b = format;
        this.f15169f = eVar;
        this.f15167d = eVar.f15223b;
        m7448a(eVar, z);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public void mo7059a() throws IOException {
    }

    /* renamed from: a */
    public void m7448a(EventStream eVar, boolean z) {
        int i = this.f15171h;
        long j = i == 0 ? -9223372036854775807L : this.f15167d[i - 1];
        this.f15168e = z;
        this.f15169f = eVar;
        this.f15167d = eVar.f15223b;
        long j2 = this.f15172i;
        if (j2 != -9223372036854775807L) {
            m7449a(j2);
        } else if (j != -9223372036854775807L) {
            this.f15171h = C4643i0.m6248a(this.f15167d, j, false, false);
        }
    }

    /* renamed from: b */
    public String m7447b() {
        return this.f15169f.m7358a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: d */
    public int mo7056d(long j) {
        int max = Math.max(this.f15171h, C4643i0.m6248a(this.f15167d, j, true, false));
        int i = max - this.f15171h;
        this.f15171h = max;
        return i;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    public boolean isReady() {
        return true;
    }

    /* renamed from: a */
    public void m7449a(long j) {
        boolean z = false;
        this.f15171h = C4643i0.m6248a(this.f15167d, j, true, false);
        if (this.f15168e && this.f15171h == this.f15167d.length) {
            z = true;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f15172i = j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        if (z || !this.f15170g) {
            oVar.f14817a = this.f15165b;
            this.f15170g = true;
            return -5;
        }
        int i = this.f15171h;
        if (i != this.f15167d.length) {
            this.f15171h = i + 1;
            EventMessageEncoder bVar = this.f15166c;
            EventStream eVar2 = this.f15169f;
            byte[] a = bVar.m7754a(eVar2.f15222a[i], eVar2.f15226e);
            if (a == null) {
                return -3;
            }
            eVar.m8507g(a.length);
            eVar.m8518e(1);
            eVar.f13668d.put(a);
            eVar.f13669e = this.f15167d[i];
            return -4;
        } else if (this.f15168e) {
            return -3;
        } else {
            eVar.m8518e(4);
            return -4;
        }
    }
}
