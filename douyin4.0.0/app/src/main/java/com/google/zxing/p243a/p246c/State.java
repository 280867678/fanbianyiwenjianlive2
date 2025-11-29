package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.a.c.f */
/* loaded from: classes2.dex */
public final class State {

    /* renamed from: a */
    static final State f25715a = new State(Token.f25720a, 0, 0, 0);

    /* renamed from: b */
    private final int f25716b;

    /* renamed from: c */
    private final Token f25717c;

    /* renamed from: d */
    private final int f25718d;

    /* renamed from: e */
    private final int f25719e;

    private State(Token gVar, int i, int i2, int i3) {
        this.f25717c = gVar;
        this.f25716b = i;
        this.f25718d = i2;
        this.f25719e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15937a() {
        return this.f25716b;
    }

    /* renamed from: b */
    Token m15932b() {
        return this.f25717c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15929c() {
        return this.f25718d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15928d() {
        return this.f25719e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public State m15935a(int i, int i2) {
        int i3 = this.f25719e;
        Token gVar = this.f25717c;
        if (i != this.f25716b) {
            int i4 = HighLevelEncoder.f25708g[this.f25716b][i];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m15926a(i5, i6);
            i3 += i6;
        }
        int i7 = i == 2 ? 4 : 5;
        return new State(gVar.m15926a(i2, i7), i, 0, i3 + i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public State m15930b(int i, int i2) {
        Token gVar = this.f25717c;
        int i3 = this.f25716b == 2 ? 4 : 5;
        return new State(gVar.m15926a(HighLevelEncoder.f25709h[this.f25716b][i], i3).m15926a(i2, 5), this.f25716b, 0, this.f25719e + i3 + 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public State m15936a(int i) {
        Token gVar = this.f25717c;
        int i2 = this.f25716b;
        int i3 = this.f25719e;
        if (i2 == 4 || i2 == 2) {
            int i4 = HighLevelEncoder.f25708g[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m15926a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f25718d;
        State fVar = new State(gVar, i2, this.f25718d + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return fVar.f25718d == 2078 ? fVar.m15931b(i + 1) : fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public State m15931b(int i) {
        int i2 = this.f25718d;
        return i2 == 0 ? this : new State(this.f25717c.m15924b(i - i2, i2), this.f25716b, 0, this.f25719e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15934a(State fVar) {
        int i;
        int i2 = this.f25719e + (HighLevelEncoder.f25708g[this.f25716b][fVar.f25716b] >> 16);
        int i3 = fVar.f25718d;
        if (i3 > 0 && ((i = this.f25718d) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= fVar.f25719e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BitArray m15933a(byte[] bArr) {
        LinkedList<Token> linkedList = new LinkedList();
        for (Token gVar = m15931b(bArr.length).f25717c; gVar != null; gVar = gVar.m15927a()) {
            linkedList.addFirst(gVar);
        }
        BitArray aVar = new BitArray();
        for (Token gVar2 : linkedList) {
            gVar2.mo15925a(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.f25702a[this.f25716b], Integer.valueOf(this.f25719e), Integer.valueOf(this.f25718d));
    }
}
