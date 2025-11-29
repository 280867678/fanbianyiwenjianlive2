package com.googlecode.mp4parser.authoring.tracks;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.C7484i;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p239d.C7374a;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7411a;
import com.googlecode.mp4parser.p254f.C7478m;
import com.googlecode.mp4parser.p254f.C7479n;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3824al;
import com.p117c.p118a.p119a.C3828ao;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.SecretKey;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.g */
/* loaded from: classes4.dex */
public class C7289g extends AbstractC7234a {

    /* renamed from: d */
    C7374a f24234d;

    /* renamed from: e */
    AbstractC7259h f24235e;

    /* renamed from: f */
    C7479n<Integer, SecretKey> f24236f;

    public C7289g(AbstractC7290h hVar, SecretKey secretKey) {
        this(hVar, Collections.singletonMap(hVar.mo45788i(), secretKey));
    }

    public C7289g(AbstractC7290h hVar, Map<UUID, SecretKey> map) {
        super("dec(" + hVar.mo45740f() + ")");
        this.f24236f = new C7479n<>();
        this.f24235e = hVar;
        C3839ax axVar = (C3839ax) C7478m.m45101a((C7315b) hVar.mo45730n(), "enc./sinf/schm");
        if (C6011c.f17752bd.equals(axVar.m57699c()) || C6011c.f17753be.equals(axVar.m57699c())) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<AbstractC7412b, long[]> entry : hVar.mo45738h().entrySet()) {
                if (entry.getKey() instanceof C7411a) {
                    arrayList.add((C7411a) entry.getKey());
                } else {
                    mo45738h().put(entry.getKey(), entry.getValue());
                }
            }
            int i = -1;
            for (int i2 = 0; i2 < hVar.mo45732l().size(); i2++) {
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (Arrays.binarySearch(hVar.mo45738h().get((AbstractC7412b) arrayList.get(i4)), i2) >= 0) {
                        i3 = i4 + 1;
                    }
                }
                if (i != i3) {
                    if (i3 == 0) {
                        this.f24236f.put(Integer.valueOf(i2), map.get(hVar.mo45788i()));
                    } else {
                        int i5 = i3 - 1;
                        if (((C7411a) arrayList.get(i5)).m45337c()) {
                            SecretKey secretKey = map.get(((C7411a) arrayList.get(i5)).m45335e());
                            if (secretKey != null) {
                                this.f24236f.put(Integer.valueOf(i2), secretKey);
                            } else {
                                throw new RuntimeException("Key " + ((C7411a) arrayList.get(i5)).m45335e() + " was not supplied for decryption");
                            }
                        } else {
                            this.f24236f.put(Integer.valueOf(i2), null);
                        }
                    }
                    i = i3;
                }
            }
            this.f24234d = new C7374a(this.f24236f, hVar.mo45732l(), hVar.mo45786k(), axVar.m57699c());
            return;
        }
        throw new RuntimeException("You can only use the CencDecryptingTrackImpl with CENC (cenc or cbc1) encrypted tracks");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24235e.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return this.f24235e.mo45736b();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        C3824al alVar = (C3824al) C7478m.m45101a((C7315b) this.f24235e.mo45730n(), "enc./sinf/frma");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.f24235e.mo45730n().mo44141a(Channels.newChannel(byteArrayOutputStream));
            C3833as asVar = (C3833as) new C3927f(new C7484i(byteArrayOutputStream.toByteArray())).mo45220c().get(0);
            if (asVar.m57725d() instanceof C3885c) {
                ((C3885c) asVar.m57725d()).m57465a(alVar.m57758a());
            } else if (asVar.m57725d() instanceof C3893h) {
                ((C3893h) asVar.m57725d()).m57407a(alVar.m57758a());
            } else {
                throw new RuntimeException("I don't know " + asVar.m57725d().mo44135h());
            }
            LinkedList linkedList = new LinkedList();
            for (AbstractC3879d dVar : asVar.m57725d().mo45220c()) {
                if (!dVar.mo44135h().equals(C3828ao.f11258a)) {
                    linkedList.add(dVar);
                }
            }
            asVar.m57725d().mo45222a(linkedList);
            return asVar;
        } catch (IOException unused) {
            throw new RuntimeException("Dumping stsd to memory failed");
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24235e.mo45731m();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24235e.mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24235e.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24234d;
    }
}
