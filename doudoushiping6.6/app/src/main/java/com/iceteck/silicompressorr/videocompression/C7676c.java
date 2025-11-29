package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7477l;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3816ad;
import com.p117c.p118a.p119a.C3817ae;
import com.p117c.p118a.p119a.C3818af;
import com.p117c.p118a.p119a.C3820ah;
import com.p117c.p118a.p119a.C3821ai;
import com.p117c.p118a.p119a.C3834at;
import com.p117c.p118a.p119a.C3835au;
import com.p117c.p118a.p119a.C3836av;
import com.p117c.p118a.p119a.C3841az;
import com.p117c.p118a.p119a.C3849bc;
import com.p117c.p118a.p119a.C3850bd;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.C3854bg;
import com.p117c.p118a.p119a.C3907l;
import com.p117c.p118a.p119a.C3909n;
import com.p117c.p118a.p119a.C3910o;
import com.p117c.p118a.p119a.C3915s;
import com.p117c.p118a.p119a.C3920x;
import com.p117c.p118a.p119a.p123d.C3880a;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

@TargetApi(16)
/* renamed from: com.iceteck.silicompressorr.videocompression.c */
/* loaded from: classes4.dex */
public class C7676c {

    /* renamed from: a */
    private C7678a f25539a = null;

    /* renamed from: b */
    private C7679d f25540b = null;

    /* renamed from: c */
    private FileOutputStream f25541c = null;

    /* renamed from: d */
    private FileChannel f25542d = null;

    /* renamed from: e */
    private long f25543e = 0;

    /* renamed from: f */
    private long f25544f = 0;

    /* renamed from: g */
    private boolean f25545g = true;

    /* renamed from: h */
    private HashMap<C7683h, long[]> f25546h = new HashMap<>();

    /* renamed from: i */
    private ByteBuffer f25547i = null;

    /* renamed from: a */
    public C7676c m44158a(C7679d dVar) throws Exception {
        this.f25540b = dVar;
        this.f25541c = new FileOutputStream(dVar.m44125e());
        this.f25542d = this.f25541c.getChannel();
        C3915s a = m44162a();
        a.mo44141a(this.f25542d);
        this.f25543e += a.mo44137f();
        this.f25544f += this.f25543e;
        this.f25539a = new C7678a();
        this.f25547i = ByteBuffer.allocateDirect(4);
        return this;
    }

    /* renamed from: b */
    private void m44153b() throws Exception {
        long position = this.f25542d.position();
        this.f25542d.position(this.f25539a.mo44136g());
        this.f25539a.mo44141a(this.f25542d);
        this.f25542d.position(position);
        this.f25539a.m44144a(0L);
        this.f25539a.m44140b(0L);
        this.f25541c.flush();
    }

    /* renamed from: a */
    public boolean m44161a(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) throws Exception {
        if (this.f25545g) {
            this.f25539a.m44140b(0L);
            this.f25539a.mo44141a(this.f25542d);
            this.f25539a.m44144a(this.f25543e);
            this.f25543e += 16;
            this.f25544f += 16;
            this.f25545g = false;
        }
        C7678a aVar = this.f25539a;
        aVar.m44140b(aVar.m44145a() + bufferInfo.size);
        this.f25544f += bufferInfo.size;
        boolean z2 = true;
        if (this.f25544f >= 32768) {
            m44153b();
            this.f25545g = true;
            this.f25544f -= 32768;
        } else {
            z2 = false;
        }
        this.f25540b.m44131a(i, this.f25543e, bufferInfo);
        byteBuffer.position(bufferInfo.offset + (z ? 0 : 4));
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        if (!z) {
            this.f25547i.position(0);
            this.f25547i.putInt(bufferInfo.size - 4);
            this.f25547i.position(0);
            this.f25542d.write(this.f25547i);
        }
        this.f25542d.write(byteBuffer);
        this.f25543e += bufferInfo.size;
        if (z2) {
            this.f25541c.flush();
        }
        return z2;
    }

    /* renamed from: a */
    public int m44159a(MediaFormat mediaFormat, boolean z) throws Exception {
        return this.f25540b.m44130a(mediaFormat, z);
    }

    /* renamed from: a */
    public void m44154a(boolean z) throws Exception {
        if (this.f25539a.m44145a() != 0) {
            m44153b();
        }
        Iterator<C7683h> it2 = this.f25540b.m44126d().iterator();
        while (it2.hasNext()) {
            C7683h next = it2.next();
            ArrayList<C7681f> b = next.m44103b();
            long[] jArr = new long[b.size()];
            for (int i = 0; i < jArr.length; i++) {
                jArr[i] = b.get(i).m44113b();
            }
            this.f25546h.put(next, jArr);
        }
        m44150c(this.f25540b).mo44141a(this.f25542d);
        this.f25541c.flush();
        this.f25542d.close();
        this.f25541c.close();
    }

    /* renamed from: a */
    protected C3915s m44162a() {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("3gp4");
        return new C3915s("isom", 0L, linkedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.iceteck.silicompressorr.videocompression.c$a */
    /* loaded from: classes4.dex */
    public class C7678a implements AbstractC3879d {

        /* renamed from: b */
        private AbstractC3905j f25549b;

        /* renamed from: c */
        private long f25550c;

        /* renamed from: d */
        private long f25551d;

        /* renamed from: c */
        private boolean m44139c(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: h */
        public String mo44135h() {
            return C3880a.f11408a;
        }

        private C7678a() {
            this.f25550c = 1073741824L;
            this.f25551d = 0L;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: e */
        public AbstractC3905j mo44138e() {
            return this.f25549b;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: g */
        public long mo44136g() {
            return this.f25551d;
        }

        /* renamed from: a */
        public void m44144a(long j) {
            this.f25551d = j;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44143a(AbstractC3905j jVar) {
            this.f25549b = jVar;
        }

        /* renamed from: b */
        public void m44140b(long j) {
            this.f25550c = j;
        }

        /* renamed from: a */
        public long m44145a() {
            return this.f25550c;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: f */
        public long mo44137f() {
            return this.f25550c + 16;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long f = mo44137f();
            if (m44139c(f)) {
                C3930i.m57260b(allocate, f);
            } else {
                C3930i.m57260b(allocate, 1L);
            }
            allocate.put(C3927f.m57287a(C3880a.f11408a));
            if (m44139c(f)) {
                allocate.put(new byte[8]);
            } else {
                C3930i.m57264a(allocate, f);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }
    }

    /* renamed from: a */
    public static long m44160a(long j, long j2) {
        return j2 == 0 ? j : m44160a(j2, j % j2);
    }

    /* renamed from: b */
    public long m44152b(C7679d dVar) {
        long h = !dVar.m44126d().isEmpty() ? dVar.m44126d().iterator().next().m44097h() : 0L;
        Iterator<C7683h> it2 = dVar.m44126d().iterator();
        while (it2.hasNext()) {
            h = m44160a(it2.next().m44097h(), h);
        }
        return h;
    }

    /* renamed from: c */
    protected C3820ah m44150c(C7679d dVar) {
        C3820ah ahVar = new C3820ah();
        C3821ai aiVar = new C3821ai();
        aiVar.m57788a(new Date());
        aiVar.m57786b(new Date());
        aiVar.m57789a(C7477l.f24951j);
        long b = m44152b(dVar);
        Iterator<C7683h> it2 = dVar.m44126d().iterator();
        long j = 0;
        while (it2.hasNext()) {
            C7683h next = it2.next();
            long c = (next.m44102c() * b) / next.m44097h();
            if (c > j) {
                j = c;
            }
        }
        aiVar.m57787b(j);
        aiVar.m57790a(b);
        aiVar.m57783c(dVar.m44126d().size() + 1);
        ahVar.mo45225a(aiVar);
        Iterator<C7683h> it3 = dVar.m44126d().iterator();
        while (it3.hasNext()) {
            ahVar.mo45225a((AbstractC3879d) m44155a(it3.next(), dVar));
        }
        return ahVar;
    }

    /* renamed from: a */
    protected C3853bf m44155a(C7683h hVar, C7679d dVar) {
        C3853bf bfVar = new C3853bf();
        C3854bg bgVar = new C3854bg();
        bgVar.m57646a(true);
        bgVar.m57642b(true);
        bgVar.m57639c(true);
        if (hVar.m44091n()) {
            bgVar.m57648a(C7477l.f24951j);
        } else {
            bgVar.m57648a(dVar.m44134a());
        }
        bgVar.m57638d(0);
        bgVar.m57647a(hVar.m44096i());
        bgVar.m57644b((hVar.m44102c() * m44152b(dVar)) / hVar.m44097h());
        bgVar.m57645b(hVar.m44094k());
        bgVar.m57651a(hVar.m44095j());
        bgVar.m57640c(0);
        bgVar.m57643b(new Date());
        bgVar.m57649a(hVar.m44105a() + 1);
        bgVar.m57650a(hVar.m44093l());
        bfVar.mo45225a(bgVar);
        C3816ad adVar = new C3816ad();
        bfVar.mo45225a((AbstractC3879d) adVar);
        C3817ae aeVar = new C3817ae();
        aeVar.m57811a(hVar.m44096i());
        aeVar.m57810b(hVar.m44102c());
        aeVar.m57813a(hVar.m44097h());
        aeVar.m57812a("eng");
        adVar.mo45225a(aeVar);
        C3920x xVar = new C3920x();
        xVar.m57306a(hVar.m44091n() ? "SoundHandle" : "VideoHandle");
        xVar.m57305b(hVar.m44101d());
        adVar.mo45225a(xVar);
        C3818af afVar = new C3818af();
        afVar.mo45225a(hVar.m44100e());
        C3909n nVar = new C3909n();
        C3910o oVar = new C3910o();
        nVar.mo45225a((AbstractC3879d) oVar);
        C3907l lVar = new C3907l();
        lVar.mo45088b(1);
        oVar.mo45225a(lVar);
        afVar.mo45225a((AbstractC3879d) nVar);
        afVar.mo45225a(m44157a(hVar));
        adVar.mo45225a((AbstractC3879d) afVar);
        return bfVar;
    }

    /* renamed from: a */
    protected AbstractC3879d m44157a(C7683h hVar) {
        C3835au auVar = new C3835au();
        m44156a(hVar, auVar);
        m44151b(hVar, auVar);
        m44149c(hVar, auVar);
        m44148d(hVar, auVar);
        m44147e(hVar, auVar);
        m44146f(hVar, auVar);
        return auVar;
    }

    /* renamed from: a */
    protected void m44156a(C7683h hVar, C3835au auVar) {
        auVar.mo45225a((AbstractC3879d) hVar.m44099f());
    }

    /* renamed from: b */
    protected void m44151b(C7683h hVar, C3835au auVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it2 = hVar.m44092m().iterator();
        C3850bd.C3851a aVar = null;
        while (it2.hasNext()) {
            long longValue = it2.next().longValue();
            if (aVar == null || aVar.m57660b() != longValue) {
                aVar = new C3850bd.C3851a(1L, longValue);
                arrayList.add(aVar);
            } else {
                aVar.m57661a(aVar.m57662a() + 1);
            }
        }
        C3850bd bdVar = new C3850bd();
        bdVar.m57665a(arrayList);
        auVar.mo45225a(bdVar);
    }

    /* renamed from: c */
    protected void m44149c(C7683h hVar, C3835au auVar) {
        long[] g = hVar.m44098g();
        if (g != null && g.length > 0) {
            C3849bc bcVar = new C3849bc();
            bcVar.m57667a(g);
            auVar.mo45225a(bcVar);
        }
    }

    /* renamed from: d */
    protected void m44148d(C7683h hVar, C3835au auVar) {
        C3836av avVar = new C3836av();
        avVar.m57710a(new LinkedList());
        int size = hVar.m44103b().size();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 1;
        while (i < size) {
            C7681f fVar = hVar.m44103b().get(i);
            i2++;
            if (i == size + (-1) || fVar.m44114a() + fVar.m44113b() != hVar.m44103b().get(i + 1).m44114a()) {
                if (i3 != i2) {
                    avVar.m57709c().add(new C3836av.C3837a(i4, i2, 1L));
                } else {
                    i2 = i3;
                }
                i4++;
                i3 = i2;
                i2 = 0;
            }
            i++;
        }
        auVar.mo45225a(avVar);
    }

    /* renamed from: e */
    protected void m44147e(C7683h hVar, C3835au auVar) {
        C3834at atVar = new C3834at();
        atVar.m57723a(this.f25546h.get(hVar));
        auVar.mo45225a(atVar);
    }

    /* renamed from: f */
    protected void m44146f(C7683h hVar, C3835au auVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<C7681f> it2 = hVar.m44103b().iterator();
        long j = -1;
        while (it2.hasNext()) {
            C7681f next = it2.next();
            long a = next.m44114a();
            if (!(j == -1 || j == a)) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(a));
            }
            j = next.m44113b() + a;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            jArr[i] = ((Long) arrayList.get(i)).longValue();
        }
        C3841az azVar = new C3841az();
        azVar.mo57392a(jArr);
        auVar.mo45225a(azVar);
    }
}
