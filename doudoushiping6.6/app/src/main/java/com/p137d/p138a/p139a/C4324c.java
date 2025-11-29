package com.p137d.p138a.p139a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.d.a.a.c */
/* loaded from: classes2.dex */
public class C4324c extends AbstractC7434c {

    /* renamed from: a */
    public static final String f12631a = "saiz";

    /* renamed from: b */
    static final /* synthetic */ boolean f12632b = !C4324c.class.desiredAssertionStatus();

    /* renamed from: c */
    private short f12633c;

    /* renamed from: d */
    private short[] f12634d = new short[0];

    /* renamed from: e */
    private int f12635e;

    /* renamed from: f */
    private String f12636f;

    /* renamed from: o */
    private String f12637o;

    public C4324c() {
        super(f12631a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return ((mo45084o_() & 1) == 1 ? 12 : 4) + 5 + (this.f12633c == 0 ? this.f12634d.length : 0);
    }

    /* renamed from: c */
    public short m56221c(int i) {
        if (m56217j() == 0) {
            return this.f12634d[i];
        }
        return this.f12633c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            byteBuffer.put(C3927f.m57287a(this.f12636f));
            byteBuffer.put(C3927f.m57287a(this.f12637o));
        }
        C3930i.m57254d(byteBuffer, (int) this.f12633c);
        if (this.f12633c == 0) {
            C3930i.m57260b(byteBuffer, this.f12634d.length);
            for (short s : this.f12634d) {
                C3930i.m57254d(byteBuffer, (int) s);
            }
            return;
        }
        C3930i.m57260b(byteBuffer, this.f12635e);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            this.f12636f = C3928g.m57269m(byteBuffer);
            this.f12637o = C3928g.m57269m(byteBuffer);
        }
        this.f12633c = (short) C3928g.m57276f(byteBuffer);
        this.f12635e = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        if (this.f12633c == 0) {
            this.f12634d = new short[this.f12635e];
            for (int i = 0; i < this.f12635e; i++) {
                this.f12634d[i] = (short) C3928g.m57276f(byteBuffer);
            }
        }
    }

    /* renamed from: c */
    public String m56222c() {
        return this.f12636f;
    }

    /* renamed from: a */
    public void m56225a(String str) {
        this.f12636f = str;
    }

    /* renamed from: i */
    public String m56218i() {
        return this.f12637o;
    }

    /* renamed from: b */
    public void m56223b(String str) {
        this.f12637o = str;
    }

    /* renamed from: j */
    public int m56217j() {
        return this.f12633c;
    }

    /* renamed from: d */
    public void m56220d(int i) {
        if (f12632b || i <= 255) {
            this.f12633c = (short) i;
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: k */
    public short[] m56216k() {
        short[] sArr = this.f12634d;
        return Arrays.copyOf(sArr, sArr.length);
    }

    /* renamed from: a */
    public void m56224a(short[] sArr) {
        this.f12634d = Arrays.copyOf(sArr, sArr.length);
    }

    /* renamed from: l */
    public int m56215l() {
        return this.f12635e;
    }

    /* renamed from: e */
    public void m56219e(int i) {
        this.f12635e = i;
    }

    public String toString() {
        return "SampleAuxiliaryInformationSizesBox{defaultSampleInfoSize=" + ((int) this.f12633c) + ", sampleCount=" + this.f12635e + ", auxInfoType='" + this.f12636f + "', auxInfoTypeParameter='" + this.f12637o + "'}";
    }
}
