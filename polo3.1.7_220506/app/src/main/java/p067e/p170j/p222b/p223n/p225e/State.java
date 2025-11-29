package p067e.p170j.p222b.p223n.p225e;

import java.util.LinkedList;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.n.e.f */
/* loaded from: classes.dex */
public final class State {

    /* renamed from: e */
    public static final State f16664e = new State(Token.f16669b, 0, 0, 0);

    /* renamed from: a */
    public final int f16665a;

    /* renamed from: b */
    public final Token f16666b;

    /* renamed from: c */
    public final int f16667c;

    /* renamed from: d */
    public final int f16668d;

    public State(Token gVar, int i, int i2, int i3) {
        this.f16666b = gVar;
        this.f16665a = i;
        this.f16667c = i2;
        this.f16668d = i3;
    }

    /* renamed from: a */
    public int m5854a() {
        return this.f16667c;
    }

    /* renamed from: b */
    public int m5849b() {
        return this.f16668d;
    }

    /* renamed from: c */
    public int m5846c() {
        return this.f16665a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.f16657b[this.f16665a], Integer.valueOf(this.f16668d), Integer.valueOf(this.f16667c));
    }

    /* renamed from: a */
    public State m5852a(int i, int i2) {
        int i3 = this.f16668d;
        Token gVar = this.f16666b;
        int i4 = this.f16665a;
        if (i != i4) {
            int i5 = HighLevelEncoder.f16658c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVar = gVar.m5844a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new State(gVar.m5844a(i2, i8), i, 0, i3 + i8);
    }

    /* renamed from: b */
    public State m5847b(int i, int i2) {
        Token gVar = this.f16666b;
        int i3 = this.f16665a == 2 ? 4 : 5;
        return new State(gVar.m5844a(HighLevelEncoder.f16660e[this.f16665a][i], i3).m5844a(i2, 5), this.f16665a, 0, this.f16668d + i3 + 5);
    }

    /* renamed from: b */
    public State m5848b(int i) {
        int i2 = this.f16667c;
        return i2 == 0 ? this : new State(this.f16666b.m5842b(i - i2, i2), this.f16665a, 0, this.f16668d);
    }

    /* renamed from: a */
    public State m5853a(int i) {
        Token gVar = this.f16666b;
        int i2 = this.f16665a;
        int i3 = this.f16668d;
        if (i2 == 4 || i2 == 2) {
            int i4 = HighLevelEncoder.f16658c[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m5844a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f16667c;
        State fVar = new State(gVar, i2, this.f16667c + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return fVar.f16667c == 2078 ? fVar.m5848b(i + 1) : fVar;
    }

    /* renamed from: a */
    public boolean m5851a(State fVar) {
        int i;
        int i2 = this.f16668d + (HighLevelEncoder.f16658c[this.f16665a][fVar.f16665a] >> 16);
        int i3 = fVar.f16667c;
        if (i3 > 0 && ((i = this.f16667c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= fVar.f16668d;
    }

    /* renamed from: a */
    public BitArray m5850a(byte[] bArr) {
        LinkedList<Token> linkedList = new LinkedList();
        for (Token gVar = m5848b(bArr.length).f16666b; gVar != null; gVar = gVar.m5845a()) {
            linkedList.addFirst(gVar);
        }
        BitArray aVar = new BitArray();
        for (Token gVar2 : linkedList) {
            gVar2.mo5843a(aVar, bArr);
        }
        return aVar;
    }
}
