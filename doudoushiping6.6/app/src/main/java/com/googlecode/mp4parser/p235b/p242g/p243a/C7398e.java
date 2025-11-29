package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.amazonaws.services.p092s3.internal.Constants;
import com.p117c.p118a.C3926e;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

@AbstractC7400g(m45378a = {4})
/* renamed from: com.googlecode.mp4parser.b.g.a.e */
/* loaded from: classes4.dex */
public class C7398e extends AbstractC7395b {

    /* renamed from: k */
    private static Logger f24661k = Logger.getLogger(C7398e.class.getName());

    /* renamed from: a */
    int f24662a;

    /* renamed from: b */
    int f24663b;

    /* renamed from: c */
    int f24664c;

    /* renamed from: d */
    int f24665d;

    /* renamed from: e */
    long f24666e;

    /* renamed from: f */
    long f24667f;

    /* renamed from: g */
    C7399f f24668g;

    /* renamed from: h */
    C7392a f24669h;

    /* renamed from: i */
    List<C7407n> f24670i = new ArrayList();

    /* renamed from: j */
    byte[] f24671j;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        int i;
        this.f24662a = C3928g.m57276f(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f24663b = f >>> 2;
        this.f24664c = (f >> 1) & 1;
        this.f24665d = C3928g.m57279c(byteBuffer);
        this.f24666e = C3928g.m57280b(byteBuffer);
        this.f24667f = C3928g.m57280b(byteBuffer);
        if (byteBuffer.remaining() > 2) {
            int position = byteBuffer.position();
            AbstractC7395b a = C7406m.m45348a(this.f24662a, byteBuffer);
            int position2 = byteBuffer.position() - position;
            Logger logger = f24661k;
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(" - DecoderConfigDescr1 read: ");
            sb.append(position2);
            sb.append(", size: ");
            sb.append(a != null ? Integer.valueOf(a.m45407i()) : null);
            logger.finer(sb.toString());
            if (a != null && position2 < (i = a.m45407i())) {
                this.f24671j = new byte[i - position2];
                byteBuffer.get(this.f24671j);
            }
            if (a instanceof C7399f) {
                this.f24668g = (C7399f) a;
            }
            if (a instanceof C7392a) {
                this.f24669h = (C7392a) a;
            }
        }
        while (byteBuffer.remaining() > 2) {
            long position3 = byteBuffer.position();
            AbstractC7395b a2 = C7406m.m45348a(this.f24662a, byteBuffer);
            long position4 = byteBuffer.position() - position3;
            Logger logger2 = f24661k;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a2);
            sb2.append(" - DecoderConfigDescr2 read: ");
            sb2.append(position4);
            sb2.append(", size: ");
            sb2.append(a2 != null ? Integer.valueOf(a2.m45407i()) : null);
            logger2.finer(sb2.toString());
            if (a2 instanceof C7407n) {
                this.f24670i.add((C7407n) a2);
            }
        }
    }

    /* renamed from: a */
    public int m45398a() {
        C7392a aVar = this.f24669h;
        return (aVar == null ? 0 : aVar.m45429a()) + 15;
    }

    /* renamed from: b */
    public ByteBuffer m45394b() {
        ByteBuffer allocate = ByteBuffer.allocate(m45398a());
        C3930i.m57254d(allocate, 4);
        C3930i.m57254d(allocate, m45398a() - 2);
        C3930i.m57254d(allocate, this.f24662a);
        C3930i.m57254d(allocate, (this.f24663b << 2) | (this.f24664c << 1) | 1);
        C3930i.m57265a(allocate, this.f24665d);
        C3930i.m57260b(allocate, this.f24666e);
        C3930i.m57260b(allocate, this.f24667f);
        C7392a aVar = this.f24669h;
        if (aVar != null) {
            allocate.put(aVar.m45425b().array());
        }
        return allocate;
    }

    /* renamed from: c */
    public C7399f m45391c() {
        return this.f24668g;
    }

    /* renamed from: d */
    public C7392a m45389d() {
        return this.f24669h;
    }

    /* renamed from: a */
    public void m45395a(C7392a aVar) {
        this.f24669h = aVar;
    }

    /* renamed from: e */
    public List<C7407n> m45387e() {
        return this.f24670i;
    }

    /* renamed from: f */
    public int m45386f() {
        return this.f24662a;
    }

    /* renamed from: a */
    public void m45397a(int i) {
        this.f24662a = i;
    }

    /* renamed from: g */
    public int m45385g() {
        return this.f24663b;
    }

    /* renamed from: b */
    public void m45393b(int i) {
        this.f24663b = i;
    }

    /* renamed from: l */
    public int m45384l() {
        return this.f24664c;
    }

    /* renamed from: c */
    public void m45390c(int i) {
        this.f24664c = i;
    }

    /* renamed from: m */
    public int m45383m() {
        return this.f24665d;
    }

    /* renamed from: d */
    public void m45388d(int i) {
        this.f24665d = i;
    }

    /* renamed from: n */
    public long m45382n() {
        return this.f24666e;
    }

    /* renamed from: a */
    public void m45396a(long j) {
        this.f24666e = j;
    }

    /* renamed from: o */
    public long m45381o() {
        return this.f24667f;
    }

    /* renamed from: b */
    public void m45392b(long j) {
        this.f24667f = j;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DecoderConfigDescriptor");
        sb.append("{objectTypeIndication=");
        sb.append(this.f24662a);
        sb.append(", streamType=");
        sb.append(this.f24663b);
        sb.append(", upStream=");
        sb.append(this.f24664c);
        sb.append(", bufferSizeDB=");
        sb.append(this.f24665d);
        sb.append(", maxBitRate=");
        sb.append(this.f24666e);
        sb.append(", avgBitRate=");
        sb.append(this.f24667f);
        sb.append(", decoderSpecificInfo=");
        sb.append(this.f24668g);
        sb.append(", audioSpecificInfo=");
        sb.append(this.f24669h);
        sb.append(", configDescriptorDeadBytes=");
        byte[] bArr = this.f24671j;
        if (bArr == null) {
            bArr = new byte[0];
        }
        sb.append(C3926e.m57290a(bArr));
        sb.append(", profileLevelIndicationDescriptors=");
        List<C7407n> list = this.f24670i;
        sb.append(list == null ? Constants.f8361n : Arrays.asList(list).toString());
        sb.append('}');
        return sb.toString();
    }
}
