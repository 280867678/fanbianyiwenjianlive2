package com.google.zxing.p223a.p226c;

import com.google.zxing.common.BitArray;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.a.c.f */
/* loaded from: classes.dex */
public final class State {

    /* renamed from: a */
    static final State f23689a = new State(Token.f23694a, 0, 0, 0);

    /* renamed from: b */
    private final int f23690b;

    /* renamed from: c */
    private final Token f23691c;

    /* renamed from: d */
    private final int f23692d;

    /* renamed from: e */
    private final int f23693e;

    private State(Token gVar, int i, int i2, int i3) {
        this.f23691c = gVar;
        this.f23690b = i;
        this.f23692d = i2;
        this.f23693e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m13352a() {
        return this.f23690b;
    }

    /* renamed from: b */
    Token m13347b() {
        return this.f23691c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m13344c() {
        return this.f23692d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m13343d() {
        return this.f23693e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public State m13350a(int i, int i2) {
        int i3 = this.f23693e;
        Token gVar = this.f23691c;
        if (i != this.f23690b) {
            int i4 = HighLevelEncoder.f23682g[this.f23690b][i];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m13341a(i5, i6);
            i3 += i6;
        }
        int i7 = i == 2 ? 4 : 5;
        return new State(gVar.m13341a(i2, i7), i, 0, i3 + i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public State m13345b(int i, int i2) {
        Token gVar = this.f23691c;
        int i3 = this.f23690b == 2 ? 4 : 5;
        return new State(gVar.m13341a(HighLevelEncoder.f23683h[this.f23690b][i], i3).m13341a(i2, 5), this.f23690b, 0, this.f23693e + i3 + 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public State m13351a(int i) {
        Token gVar = this.f23691c;
        int i2 = this.f23690b;
        int i3 = this.f23693e;
        if (i2 == 4 || i2 == 2) {
            int i4 = HighLevelEncoder.f23682g[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m13341a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f23692d;
        State fVar = new State(gVar, i2, this.f23692d + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return fVar.f23692d == 2078 ? fVar.m13346b(i + 1) : fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public State m13346b(int i) {
        int i2 = this.f23692d;
        return i2 == 0 ? this : new State(this.f23691c.m13339b(i - i2, i2), this.f23690b, 0, this.f23693e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m13349a(State fVar) {
        int i;
        int i2 = this.f23693e + (HighLevelEncoder.f23682g[this.f23690b][fVar.f23690b] >> 16);
        int i3 = fVar.f23692d;
        if (i3 > 0 && ((i = this.f23692d) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= fVar.f23693e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BitArray m13348a(byte[] bArr) {
        LinkedList<Token> linkedList = new LinkedList();
        for (Token gVar = m13346b(bArr.length).f23691c; gVar != null; gVar = gVar.m13342a()) {
            linkedList.addFirst(gVar);
        }
        BitArray aVar = new BitArray();
        for (Token gVar2 : linkedList) {
            gVar2.mo13340a(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.f23676a[this.f23690b], Integer.valueOf(this.f23693e), Integer.valueOf(this.f23692d));
    }
}
