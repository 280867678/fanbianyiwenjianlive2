package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.c.a.a.i */
/* loaded from: classes2.dex */
public class C3903i extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11525a = "ctts";

    /* renamed from: c */
    static final /* synthetic */ boolean f11526c = !C3903i.class.desiredAssertionStatus();

    /* renamed from: b */
    List<C3904a> f11527b = Collections.emptyList();

    public C3903i() {
        super(f11525a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11527b.size() * 8) + 8;
    }

    /* renamed from: a */
    public List<C3904a> m57347a() {
        return this.f11527b;
    }

    /* renamed from: a */
    public void m57346a(List<C3904a> list) {
        this.f11527b = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11527b = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.f11527b.add(new C3904a(C7466c.m45137a(C3928g.m57280b(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11527b.size());
        for (C3904a aVar : this.f11527b) {
            C3930i.m57260b(byteBuffer, aVar.m57344a());
            byteBuffer.putInt(aVar.m57342b());
        }
    }

    /* renamed from: com.c.a.a.i$a */
    /* loaded from: classes2.dex */
    public static class C3904a {

        /* renamed from: a */
        int f11528a;

        /* renamed from: b */
        int f11529b;

        public C3904a(int i, int i2) {
            this.f11528a = i;
            this.f11529b = i2;
        }

        /* renamed from: a */
        public int m57344a() {
            return this.f11528a;
        }

        /* renamed from: b */
        public int m57342b() {
            return this.f11529b;
        }

        /* renamed from: a */
        public void m57343a(int i) {
            this.f11528a = i;
        }

        /* renamed from: b */
        public void m57341b(int i) {
            this.f11529b = i;
        }

        public String toString() {
            return "Entry{count=" + this.f11528a + ", offset=" + this.f11529b + '}';
        }
    }

    /* renamed from: b */
    public static int[] m57345b(List<C3904a> list) {
        long j = 0;
        for (C3904a aVar : list) {
            j += aVar.m57344a();
        }
        if (f11526c || j <= 2147483647L) {
            int[] iArr = new int[(int) j];
            int i = 0;
            for (C3904a aVar2 : list) {
                int i2 = i;
                for (int i3 = 0; i3 < aVar2.m57344a(); i3++) {
                    i2++;
                    iArr[i2] = aVar2.m57342b();
                }
                i = i2;
            }
            return iArr;
        }
        throw new AssertionError();
    }
}
