package tencent.p120d5;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p712w6.DataReader;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.d5.f */
/* loaded from: classes.dex */
public final class DummyTrackOutput implements TrackOutput {

    /* renamed from: a */
    public final byte[] f7262a = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: b */
    public int mo299b(DataReader hVar, int i, boolean z, int i2) {
        int c = hVar.mo225c(this.f7262a, 0, Math.min(this.f7262a.length, i));
        if (c != -1) {
            return c;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: c */
    public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: d */
    public void mo297d(Format y0Var) {
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: e */
    public void mo296e(ParsableByteArray b0Var, int i, int i2) {
        b0Var.m732E(b0Var.f26284b + i);
    }
}
