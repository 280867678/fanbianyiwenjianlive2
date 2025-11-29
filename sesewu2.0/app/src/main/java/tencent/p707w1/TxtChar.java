package tencent.p707w1;

import tencent.p583s1.outline;

/* renamed from: tencent.w1.i */
/* loaded from: classes.dex */
public class TxtChar {

    /* renamed from: a */
    public char f23188a;

    /* renamed from: b */
    public int f23189b;

    /* renamed from: c */
    public float f23190c = 0.0f;

    /* renamed from: d */
    public int f23191d;

    /* renamed from: e */
    public int f23192e;

    /* renamed from: f */
    public int f23193f;

    /* renamed from: g */
    public int f23194g;

    /* renamed from: h */
    public int f23195h;

    public TxtChar(char c) {
        this.f23188a = c;
    }

    /* renamed from: a */
    public int mo1931a() {
        return -16777216;
    }

    public boolean equals(Object obj) {
        TxtChar iVar = (TxtChar) obj;
        return iVar != null && this.f23189b == iVar.f23189b && this.f23191d == iVar.f23191d && this.f23188a == iVar.f23188a && this.f23195h == iVar.f23195h;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TxtChar{Char=");
        T.append(this.f23188a);
        T.append(", ParagraphIndex=");
        T.append(this.f23189b);
        T.append(", CharWidth=");
        T.append(this.f23190c);
        T.append(", CharIndex=");
        T.append(this.f23191d);
        T.append(", TextColor=");
        T.append(-16777216);
        T.append(", PositionX=");
        T.append(0);
        T.append(", PositionY=");
        T.append(0);
        T.append(", Left=");
        T.append(this.f23192e);
        T.append(", Right=");
        T.append(this.f23193f);
        T.append(", Bottom=");
        T.append(this.f23194g);
        T.append(", Top=");
        return outline.m3658H(T, this.f23195h, '}');
    }
}
