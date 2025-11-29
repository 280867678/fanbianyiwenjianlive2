package com.googlecode.mp4parser.authoring.tracks.p233a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7482g;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7255d;
import com.googlecode.mp4parser.authoring.p229a.C7236b;
import com.googlecode.mp4parser.authoring.tracks.AbstractC7282c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p254f.C7465b;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p140b.C4327c;
import com.p137d.p138a.p140b.C4328d;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.a.a */
/* loaded from: classes4.dex */
public class C7270a extends AbstractC7282c implements AbstractC7272c {

    /* renamed from: j */
    ArrayList<ByteBuffer> f24126j = new ArrayList<>();

    /* renamed from: k */
    ArrayList<ByteBuffer> f24127k = new ArrayList<>();

    /* renamed from: l */
    ArrayList<ByteBuffer> f24128l = new ArrayList<>();

    /* renamed from: m */
    ArrayList<AbstractC7257f> f24129m = new ArrayList<>();

    /* renamed from: n */
    C3833as f24130n;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "vide";
    }

    public C7270a(AbstractC7461e eVar) throws IOException {
        super(eVar);
        ArrayList arrayList = new ArrayList();
        AbstractC7282c.C7283a aVar = new AbstractC7282c.C7283a(eVar);
        boolean[] zArr = {false};
        boolean[] zArr2 = {true};
        while (true) {
            ByteBuffer a = m45805a(aVar);
            if (a != null) {
                C7271b b = m45817b(a);
                if (zArr[0]) {
                    if (!m45820a(b)) {
                        switch (b.f24132b) {
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                                m45819a(arrayList, zArr, zArr2);
                                break;
                        }
                    } else if ((a.get(2) & C19592n.f60139a) != 0) {
                        m45819a(arrayList, zArr, zArr2);
                    }
                }
                int i = b.f24132b;
                if (i != 39) {
                    switch (i) {
                        case 32:
                            a.position(2);
                            this.f24128l.add(a.slice());
                            System.err.println("Stored VPS");
                            break;
                        case 33:
                            a.position(2);
                            this.f24126j.add(a.slice());
                            a.position(1);
                            new C7275f(Channels.newInputStream(new C7465b(a.slice())));
                            System.err.println("Stored SPS");
                            break;
                        case 34:
                            a.position(2);
                            this.f24127k.add(a.slice());
                            System.err.println("Stored PPS");
                            break;
                    }
                } else {
                    new C7274e(new C7396c(a.slice()));
                }
                switch (b.f24132b) {
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                        break;
                    default:
                        PrintStream printStream = System.err;
                        printStream.println("Adding " + b.f24132b);
                        arrayList.add(a);
                        break;
                }
                if (m45820a(b)) {
                    int i2 = b.f24132b;
                    if (i2 == 19 || i2 == 20) {
                        zArr2[0] = zArr2[0] & true;
                    } else {
                        zArr2[0] = false;
                    }
                }
                zArr[0] = zArr[0] | m45820a(b);
            } else {
                this.f24130n = m45816i();
                this.f24209e_ = new long[this.f24129m.size()];
                mo45729o().m45867a(25L);
                Arrays.fill(this.f24209e_, 1L);
                return;
            }
        }
    }

    /* renamed from: i */
    private C3833as m45816i() {
        this.f24130n = new C3833as();
        C3893h hVar = new C3893h(C3893h.f11480g);
        hVar.mo45626a(1);
        hVar.m57399e(24);
        hVar.m57400d(1);
        hVar.m57408a(72.0d);
        hVar.m57405b(72.0d);
        hVar.m57404b(640);
        hVar.m57402c(480);
        hVar.m57403b("HEVC Coding");
        C4327c cVar = new C4327c();
        C4328d.C4329a aVar = new C4328d.C4329a();
        aVar.f12686a = true;
        aVar.f12688c = 33;
        aVar.f12689d = new ArrayList();
        Iterator<ByteBuffer> it2 = this.f24126j.iterator();
        while (it2.hasNext()) {
            aVar.f12689d.add(m45803a(it2.next()));
        }
        C4328d.C4329a aVar2 = new C4328d.C4329a();
        aVar2.f12686a = true;
        aVar2.f12688c = 34;
        aVar2.f12689d = new ArrayList();
        Iterator<ByteBuffer> it3 = this.f24127k.iterator();
        while (it3.hasNext()) {
            aVar2.f12689d.add(m45803a(it3.next()));
        }
        C4328d.C4329a aVar3 = new C4328d.C4329a();
        aVar3.f12686a = true;
        aVar3.f12688c = 34;
        aVar3.f12689d = new ArrayList();
        Iterator<ByteBuffer> it4 = this.f24128l.iterator();
        while (it4.hasNext()) {
            aVar3.f12689d.add(m45803a(it4.next()));
        }
        cVar.m56179B().addAll(Arrays.asList(aVar, aVar3, aVar2));
        hVar.mo45225a(cVar);
        this.f24130n.mo45225a((AbstractC3879d) hVar);
        return this.f24130n;
    }

    /* renamed from: a */
    public void m45819a(List<ByteBuffer> list, boolean[] zArr, boolean[] zArr2) {
        this.f24129m.add(m45802a(list));
        PrintStream printStream = System.err;
        printStream.print("Create AU from " + list.size() + " NALs");
        if (zArr2[0]) {
            System.err.println("  IDR");
        } else {
            System.err.println();
        }
        zArr[0] = false;
        zArr2[0] = true;
        list.clear();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24129m;
    }

    /* renamed from: a */
    boolean m45820a(C7271b bVar) {
        return bVar.f24132b >= 0 && bVar.f24132b <= 31;
    }

    /* renamed from: b */
    public C7271b m45817b(ByteBuffer byteBuffer) {
        byteBuffer.position(0);
        int d = C3928g.m57278d(byteBuffer);
        C7271b bVar = new C7271b();
        bVar.f24131a = (32768 & d) >> 15;
        bVar.f24132b = (d & 32256) >> 9;
        bVar.f24133c = (d & 504) >> 3;
        bVar.f24134d = d & 7;
        return bVar;
    }

    /* renamed from: a */
    public static void m45818a(String[] strArr) throws IOException {
        C7270a aVar = new C7270a(new C7482g("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
        C7255d dVar = new C7255d();
        dVar.m45879a(aVar);
        new C7236b().mo45906a(dVar).mo45221b(new FileOutputStream("output.mp4").getChannel());
    }
}
