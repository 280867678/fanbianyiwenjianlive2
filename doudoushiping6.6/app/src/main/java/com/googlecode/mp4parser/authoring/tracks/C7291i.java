package com.googlecode.mp4parser.authoring.tracks;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.C7484i;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7250c;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p239d.C7375b;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7411a;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7479n;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3929h;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3824al;
import com.p117c.p118a.p119a.C3828ao;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3838aw;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p140b.C4325a;
import com.p137d.p138a.p140b.C4327c;
import com.p137d.p142b.p143a.C4342a;
import com.p137d.p142b.p143a.C4359c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.SecretKey;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.i */
/* loaded from: classes4.dex */
public class C7291i implements AbstractC7290h {

    /* renamed from: a */
    AbstractC7259h f24237a;

    /* renamed from: b */
    Map<UUID, SecretKey> f24238b;

    /* renamed from: c */
    UUID f24239c;

    /* renamed from: d */
    List<AbstractC7257f> f24240d;

    /* renamed from: e */
    List<C4342a> f24241e;

    /* renamed from: f */
    boolean f24242f;

    /* renamed from: g */
    boolean f24243g;

    /* renamed from: h */
    C3833as f24244h;

    /* renamed from: i */
    C7479n<Integer, SecretKey> f24245i;

    /* renamed from: j */
    Map<AbstractC7412b, long[]> f24246j;

    /* renamed from: k */
    private final String f24247k;

    public C7291i(AbstractC7259h hVar, UUID uuid, SecretKey secretKey, boolean z) {
        this(hVar, uuid, Collections.singletonMap(uuid, secretKey), null, C6011c.f17752bd, z);
    }

    public C7291i(AbstractC7259h hVar, UUID uuid, Map<UUID, SecretKey> map, Map<C7411a, long[]> map2, String str, boolean z) {
        this(hVar, uuid, map, map2, str, z, false);
    }

    public C7291i(AbstractC7259h hVar, UUID uuid, Map<UUID, SecretKey> map, Map<C7411a, long[]> map2, String str, boolean z, boolean z2) {
        int i;
        boolean z3;
        this.f24238b = new HashMap();
        this.f24242f = false;
        this.f24243g = false;
        this.f24244h = null;
        this.f24237a = hVar;
        this.f24238b = map;
        this.f24239c = uuid;
        this.f24242f = z;
        this.f24247k = str;
        this.f24246j = new HashMap();
        for (Map.Entry<AbstractC7412b, long[]> entry : hVar.mo45738h().entrySet()) {
            if (!(entry.getKey() instanceof C7411a)) {
                this.f24246j.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            for (Map.Entry<C7411a, long[]> entry2 : map2.entrySet()) {
                this.f24246j.put(entry2.getKey(), entry2.getValue());
            }
        }
        final Map<AbstractC7412b, long[]> map3 = this.f24246j;
        this.f24246j = new HashMap<AbstractC7412b, long[]>(map3) { // from class: com.googlecode.mp4parser.authoring.tracks.CencEncryptingTrackImpl$1
            public long[] put(AbstractC7412b bVar, long[] jArr) {
                if (!(bVar instanceof C7411a)) {
                    return (long[]) super.put((CencEncryptingTrackImpl$1) bVar, (AbstractC7412b) jArr);
                }
                throw new RuntimeException("Please supply CencSampleEncryptionInformationGroupEntries in the constructor");
            }
        };
        this.f24240d = hVar.mo45732l();
        this.f24241e = new ArrayList();
        BigInteger bigInteger = new BigInteger("1");
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        if (!z) {
            new SecureRandom().nextBytes(bArr);
        }
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        ArrayList arrayList = new ArrayList();
        if (map2 != null) {
            arrayList.addAll(map2.keySet());
        }
        this.f24245i = new C7479n<>();
        int i2 = -1;
        for (int i3 = 0; i3 < hVar.mo45732l().size(); i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                if (Arrays.binarySearch(mo45738h().get((AbstractC7412b) arrayList.get(i5)), i3) >= 0) {
                    i4 = i5 + 1;
                }
            }
            if (i2 != i4) {
                if (i4 == 0) {
                    this.f24245i.put(Integer.valueOf(i3), map.get(uuid));
                } else {
                    int i6 = i4 - 1;
                    if (((C7411a) arrayList.get(i6)).m45335e() != null) {
                        SecretKey secretKey = map.get(((C7411a) arrayList.get(i6)).m45335e());
                        if (secretKey != null) {
                            this.f24245i.put(Integer.valueOf(i3), secretKey);
                        } else {
                            throw new RuntimeException("Key " + ((C7411a) arrayList.get(i6)).m45335e() + " was not supplied for decryption");
                        }
                    } else {
                        this.f24245i.put(Integer.valueOf(i3), null);
                    }
                }
                i2 = i4;
            }
        }
        int i7 = -1;
        for (AbstractC3879d dVar : hVar.mo45730n().m57725d().mo45220c()) {
            if (dVar instanceof C4325a) {
                z3 = true;
                this.f24243g = true;
                i7 = ((C4325a) dVar).m56198j() + 1;
            } else {
                z3 = true;
            }
            if (dVar instanceof C4327c) {
                this.f24243g = z3;
                int u = ((C4327c) dVar).m56162u();
                int i8 = z3 ? 1 : 0;
                int i9 = z3 ? 1 : 0;
                i7 = u + i8;
            }
        }
        for (int i10 = 0; i10 < this.f24240d.size(); i10++) {
            AbstractC7257f fVar = this.f24240d.get(i10);
            C4342a aVar = new C4342a();
            this.f24241e.add(aVar);
            if (this.f24245i.get(Integer.valueOf(i10)) != null) {
                byte[] byteArray = bigInteger2.toByteArray();
                byte[] bArr2 = {0, 0, 0, 0, 0, 0, 0, 0};
                System.arraycopy(byteArray, byteArray.length - 8 > 0 ? byteArray.length - 8 : 0, bArr2, 8 - byteArray.length < 0 ? 0 : 8 - byteArray.length, byteArray.length > 8 ? 8 : byteArray.length);
                aVar.f12744a = bArr2;
                ByteBuffer byteBuffer = (ByteBuffer) fVar.mo45515b().rewind();
                if (this.f24243g) {
                    if (z2) {
                        aVar.f12745b = new C4342a.AbstractC4353j[]{aVar.m56032a(byteBuffer.remaining(), 0L)};
                    } else {
                        ArrayList arrayList2 = new ArrayList(5);
                        while (byteBuffer.remaining() > 0) {
                            int a = C7466c.m45137a(C3929h.m57267a(byteBuffer, i7));
                            int i11 = a + i7;
                            arrayList2.add(aVar.m56032a(i11 >= 112 ? (i11 % 16) + 96 : i11, i11 - i));
                            byteBuffer.position(byteBuffer.position() + a);
                        }
                        aVar.f12745b = (C4342a.AbstractC4353j[]) arrayList2.toArray(new C4342a.AbstractC4353j[arrayList2.size()]);
                    }
                }
                bigInteger2 = bigInteger2.add(bigInteger);
            }
        }
        System.err.println("");
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: i */
    public UUID mo45788i() {
        return this.f24239c;
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: j */
    public boolean mo45787j() {
        return this.f24243g;
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: k */
    public List<C4342a> mo45786k() {
        return this.f24241e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public synchronized C3833as mo45730n() {
        if (this.f24244h == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                this.f24237a.mo45730n().mo44141a(Channels.newChannel(byteArrayOutputStream));
                int i = 0;
                this.f24244h = (C3833as) new C3927f(new C7484i(byteArrayOutputStream.toByteArray())).mo45220c().get(0);
                C3824al alVar = new C3824al();
                alVar.m57757a(this.f24244h.m57725d().mo44135h());
                if (this.f24244h.m57725d() instanceof C3885c) {
                    ((C3885c) this.f24244h.m57725d()).m57465a(C3885c.f11437n);
                } else if (this.f24244h.m57725d() instanceof C3893h) {
                    ((C3893h) this.f24244h.m57725d()).m57407a(C3893h.f11482i);
                } else {
                    throw new RuntimeException("I don't know how to cenc " + this.f24244h.m57725d().mo44135h());
                }
                C3828ao aoVar = new C3828ao();
                aoVar.mo45225a(alVar);
                C3839ax axVar = new C3839ax();
                axVar.m57701a(this.f24247k);
                axVar.m57698c(65536);
                aoVar.mo45225a(axVar);
                C3838aw awVar = new C3838aw();
                C4359c cVar = new C4359c();
                cVar.m45565d(this.f24239c == null ? 0 : 8);
                if (this.f24239c != null) {
                    i = 1;
                }
                cVar.m45566c(i);
                cVar.m45568a(this.f24239c == null ? new UUID(0L, 0L) : this.f24239c);
                awVar.mo45225a(cVar);
                aoVar.mo45225a((AbstractC3879d) awVar);
                this.f24244h.m57725d().mo45225a((AbstractC3879d) aoVar);
            } catch (IOException unused) {
                throw new RuntimeException("Dumping stsd to memory failed");
            }
        }
        return this.f24244h;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24237a.mo45731m();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: e */
    public long mo45741e() {
        return this.f24237a.mo45741e();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return this.f24237a.mo45737a();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return this.f24237a.mo45736b();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f24237a.mo45735c();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24237a.mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24237a.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return new C7375b(this.f24245i, this.f24237a.mo45732l(), this.f24241e, this.f24247k);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24237a.mo45734d();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24237a.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return "enc(" + this.f24237a.mo45740f() + ")";
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: g */
    public List<C7250c> mo45739g() {
        return this.f24237a.mo45739g();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: h */
    public Map<AbstractC7412b, long[]> mo45738h() {
        return this.f24246j;
    }
}
