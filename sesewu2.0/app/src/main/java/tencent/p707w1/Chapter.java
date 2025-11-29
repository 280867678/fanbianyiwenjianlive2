package tencent.p707w1;

import tencent.p583s1.outline;
import tencent.p738x1.IChapter;

/* renamed from: tencent.w1.a */
/* loaded from: classes.dex */
public class Chapter implements IChapter {

    /* renamed from: a */
    public String f23166a;

    /* renamed from: b */
    public int f23167b;

    /* renamed from: c */
    public int f23168c;

    /* renamed from: d */
    public int f23169d;

    /* renamed from: e */
    public int f23170e;

    /* renamed from: f */
    public int f23171f;

    public Chapter(int i, int i2, String str, int i3, int i4, int i5, int i6) {
        this.f23171f = i;
        this.f23166a = str;
        this.f23167b = i2;
        this.f23168c = i3;
        this.f23169d = i4;
        this.f23170e = i6;
    }

    @Override // tencent.p738x1.IChapter
    /* renamed from: a */
    public int mo1645a() {
        return this.f23171f;
    }

    @Override // tencent.p738x1.IChapter
    /* renamed from: b */
    public int mo1644b() {
        return this.f23167b;
    }

    @Override // tencent.p738x1.IChapter
    /* renamed from: c */
    public int mo1643c() {
        return this.f23168c;
    }

    @Override // tencent.p738x1.IChapter
    /* renamed from: d */
    public void mo1642d(int i) {
        this.f23169d = i;
    }

    @Override // tencent.p738x1.IChapter
    /* renamed from: e */
    public int mo1641e() {
        return this.f23169d;
    }

    @Override // tencent.p738x1.IChapter
    public String getTitle() {
        return this.f23166a;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Chapter{Title='");
        outline.m3604r0(T, this.f23166a, '\'', ", Index=");
        T.append(this.f23167b);
        T.append(", StartParagraphIndex=");
        T.append(this.f23168c);
        T.append(", EndParagraphIndex=");
        T.append(this.f23169d);
        T.append(", StartCharIndex=");
        T.append(0);
        T.append(", EndCharIndex=");
        return outline.m3658H(T, this.f23170e, '}');
    }
}
