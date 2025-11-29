package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.EOFException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.f */
/* loaded from: classes.dex */
public final class DummyTrackOutput implements TrackOutput {
    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public int mo7423a(ExtractorInput hVar, int i, boolean z) throws IOException, InterruptedException {
        int b = hVar.mo8292b(i);
        if (b != -1) {
            return b;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7426a(long j, int i, int i2, int i3, @Nullable TrackOutput.C4411a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7242a(Format format) {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7421a(ParsableByteArray vVar, int i) {
        vVar.m6113f(i);
    }
}
