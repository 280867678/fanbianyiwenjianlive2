package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7398e;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7408o;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p477jc.cameralibrary.JCameraView;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.p */
/* loaded from: classes4.dex */
public class C7302p extends AbstractC7234a {

    /* renamed from: i */
    private static final int f24327i = 3;

    /* renamed from: j */
    private static final int f24328j = 1;

    /* renamed from: k */
    private static final int[] f24329k = {TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_32000, 0};

    /* renamed from: l */
    private static final int[] f24330l = {0, TXRecordCommon.AUDIO_SAMPLERATE_32000, 40000, TXRecordCommon.AUDIO_SAMPLERATE_48000, 56000, C17720u.f56317ao, JCameraView.MEDIA_QUALITY_SORRY, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0};

    /* renamed from: m */
    private static final int f24331m = 1152;

    /* renamed from: n */
    private static final int f24332n = 107;

    /* renamed from: o */
    private static final int f24333o = 5;

    /* renamed from: d */
    C7260i f24334d;

    /* renamed from: e */
    C3833as f24335e;

    /* renamed from: f */
    C7303a f24336f;

    /* renamed from: g */
    long f24337g;

    /* renamed from: h */
    long f24338h;

    /* renamed from: p */
    private final AbstractC7461e f24339p;

    /* renamed from: q */
    private List<AbstractC7257f> f24340q;

    /* renamed from: r */
    private long[] f24341r;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "soun";
    }

    public String toString() {
        return "MP3TrackImpl";
    }

    public C7302p(AbstractC7461e eVar) throws IOException {
        this(eVar, "eng");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24339p.close();
    }

    public C7302p(AbstractC7461e eVar, String str) throws IOException {
        super(eVar.toString());
        double d;
        double d2;
        this.f24334d = new C7260i();
        this.f24339p = eVar;
        this.f24340q = new LinkedList();
        this.f24336f = m45754a(eVar);
        double d3 = this.f24336f.f24348g;
        Double.isNaN(d3);
        double d4 = d3 / 1152.0d;
        double size = this.f24340q.size();
        Double.isNaN(size);
        double d5 = size / d4;
        LinkedList linkedList = new LinkedList();
        Iterator<AbstractC7257f> it2 = this.f24340q.iterator();
        long j = 0;
        while (true) {
            int i = 0;
            if (it2.hasNext()) {
                int a = (int) it2.next().mo45517a();
                j += a;
                linkedList.add(Integer.valueOf(a));
                while (linkedList.size() > d4) {
                    linkedList.pop();
                }
                if (linkedList.size() == ((int) d4)) {
                    Iterator it3 = linkedList.iterator();
                    while (it3.hasNext()) {
                        i += ((Integer) it3.next()).intValue();
                    }
                    double d6 = i;
                    Double.isNaN(d6);
                    double size2 = linkedList.size();
                    Double.isNaN(size2);
                    if (((d6 * 8.0d) / size2) * d4 > this.f24337g) {
                        this.f24337g = (int) d2;
                    }
                }
            } else {
                Double.isNaN(j * 8);
                this.f24338h = (int) (d / d5);
                this.f24335e = new C3833as();
                C3885c cVar = new C3885c(C3885c.f11427d);
                cVar.m57462b(this.f24336f.f24351j);
                cVar.m57466a(this.f24336f.f24348g);
                cVar.mo45626a(1);
                cVar.m57460c(16);
                C7410b bVar = new C7410b();
                C7401h hVar = new C7401h();
                hVar.m45370b(0);
                C7408o oVar = new C7408o();
                oVar.m45346a(2);
                hVar.m45373a(oVar);
                C7398e eVar2 = new C7398e();
                eVar2.m45397a(107);
                eVar2.m45393b(5);
                eVar2.m45396a(this.f24337g);
                eVar2.m45392b(this.f24338h);
                hVar.m45374a(eVar2);
                bVar.m45432c(hVar.m45371b());
                cVar.mo45225a(bVar);
                this.f24335e.mo45225a((AbstractC3879d) cVar);
                this.f24334d.m45859b(new Date());
                this.f24334d.m45864a(new Date());
                this.f24334d.m45865a(str);
                this.f24334d.m45869a(1.0f);
                this.f24334d.m45867a(this.f24336f.f24348g);
                this.f24341r = new long[this.f24340q.size()];
                Arrays.fill(this.f24341r, 1152L);
                return;
            }
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24335e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24341r;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24334d;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24340q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.p$a */
    /* loaded from: classes4.dex */
    public class C7303a {

        /* renamed from: a */
        int f24342a;

        /* renamed from: b */
        int f24343b;

        /* renamed from: c */
        int f24344c;

        /* renamed from: d */
        int f24345d;

        /* renamed from: e */
        int f24346e;

        /* renamed from: f */
        int f24347f;

        /* renamed from: g */
        int f24348g;

        /* renamed from: h */
        int f24349h;

        /* renamed from: i */
        int f24350i;

        /* renamed from: j */
        int f24351j;

        C7303a() {
        }

        /* renamed from: a */
        int m45752a() {
            return ((this.f24346e * 144) / this.f24348g) + this.f24349h;
        }
    }

    /* renamed from: a */
    private C7303a m45754a(AbstractC7461e eVar) throws IOException {
        C7303a aVar = null;
        while (true) {
            long b = eVar.mo45077b();
            C7303a b2 = m45753b(eVar);
            if (b2 == null) {
                return aVar;
            }
            if (aVar == null) {
                aVar = b2;
            }
            eVar.mo45081a(b);
            ByteBuffer allocate = ByteBuffer.allocate(b2.m45752a());
            eVar.mo45078a(allocate);
            allocate.rewind();
            this.f24340q.add(new C7258g(allocate));
        }
    }

    /* renamed from: b */
    private C7303a m45753b(AbstractC7461e eVar) throws IOException {
        C7303a aVar = new C7303a();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        while (allocate.position() < 4) {
            if (eVar.mo45078a(allocate) == -1) {
                return null;
            }
        }
        C7396c cVar = new C7396c((ByteBuffer) allocate.rewind());
        if (cVar.m45403a(11) == 2047) {
            int i = 2;
            aVar.f24342a = cVar.m45403a(2);
            if (aVar.f24342a == 3) {
                aVar.f24343b = cVar.m45403a(2);
                if (aVar.f24343b == 1) {
                    aVar.f24344c = cVar.m45403a(1);
                    aVar.f24345d = cVar.m45403a(4);
                    aVar.f24346e = f24330l[aVar.f24345d];
                    if (aVar.f24346e != 0) {
                        aVar.f24347f = cVar.m45403a(2);
                        aVar.f24348g = f24329k[aVar.f24347f];
                        if (aVar.f24348g != 0) {
                            aVar.f24349h = cVar.m45403a(1);
                            cVar.m45403a(1);
                            aVar.f24350i = cVar.m45403a(2);
                            if (aVar.f24350i == 3) {
                                i = 1;
                            }
                            aVar.f24351j = i;
                            return aVar;
                        }
                        throw new IOException("Unexpected (reserved) sample rate frequency");
                    }
                    throw new IOException("Unexpected (free/bad) bit rate");
                }
                throw new IOException("Expected Layer III");
            }
            throw new IOException("Expected MPEG Version 1 (ISO/IEC 11172-3)");
        }
        throw new IOException("Expected Start Word 0x7ff");
    }
}
