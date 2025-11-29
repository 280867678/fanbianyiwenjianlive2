package com.googlecode.mp4parser.authoring.tracks.p234b;

import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7250c;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7406m;
import com.p117c.p118a.C3926e;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3893h;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import javax.imageio.ImageIO;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.b.a */
/* loaded from: classes4.dex */
public class C7279a extends AbstractC7234a {

    /* renamed from: d */
    File[] f24199d;

    /* renamed from: e */
    C7260i f24200e = new C7260i();

    /* renamed from: f */
    long[] f24201f;

    /* renamed from: g */
    C3833as f24202g;

    /* renamed from: h */
    long[] f24203h;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "vide";
    }

    public C7279a(String str, File[] fileArr, AbstractC7259h hVar) throws IOException {
        super(str);
        this.f24199d = fileArr;
        if (hVar.mo45736b().length == fileArr.length) {
            BufferedImage read = ImageIO.read(fileArr[0]);
            this.f24200e.m45870a(read.getWidth());
            this.f24200e.m45862b(read.getHeight());
            this.f24200e.m45867a(hVar.mo45729o().m45863b());
            long[] m = hVar.mo45731m();
            long[] b = hVar.mo45736b();
            this.f24201f = new long[b.length];
            boolean z = true;
            long j = 0;
            int i = 1;
            for (int i2 = 1; i2 < m.length; i2++) {
                if (i < b.length && i2 == b[i]) {
                    this.f24201f[i - 1] = j;
                    i++;
                    j = 0;
                }
                j += m[i2];
            }
            long[] jArr = this.f24201f;
            jArr[jArr.length - 1] = j;
            this.f24202g = new C3833as();
            C3893h hVar2 = new C3893h(C3893h.f11475b);
            this.f24202g.mo45225a((AbstractC3879d) hVar2);
            C7410b bVar = new C7410b();
            bVar.m45432c(ByteBuffer.wrap(C3926e.m57291a("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102")));
            bVar.m45342a((C7401h) C7406m.m45348a(-1, ByteBuffer.wrap(C3926e.m57291a("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102"))));
            hVar2.mo45225a(bVar);
            this.f24203h = new long[fileArr.length];
            int i3 = 0;
            while (true) {
                long[] jArr2 = this.f24203h;
                if (i3 >= jArr2.length) {
                    break;
                }
                int i4 = i3 + 1;
                jArr2[i3] = i4;
                i3 = i4;
            }
            double d = 0.0d;
            boolean z2 = true;
            for (C7250c cVar : hVar.mo45739g()) {
                if (cVar.m45889c() == -1 && !z) {
                    throw new RuntimeException("Cannot accept edit list for processing (1)");
                } else if (cVar.m45889c() >= 0 && !z2) {
                    throw new RuntimeException("Cannot accept edit list for processing (2)");
                } else if (cVar.m45889c() == -1) {
                    d += cVar.m45890b();
                } else {
                    double c = cVar.m45889c();
                    double a = cVar.m45891a();
                    Double.isNaN(c);
                    Double.isNaN(a);
                    d -= c / a;
                    z = false;
                    z2 = false;
                }
            }
            if (hVar.mo45737a() != null && hVar.mo45737a().size() > 0) {
                int[] copyOfRange = Arrays.copyOfRange(C3903i.m57345b(hVar.mo45737a()), 0, 50);
                long j2 = 0;
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (int) (copyOfRange[i5] + j2);
                    j2 += hVar.mo45731m()[i5];
                }
                Arrays.sort(copyOfRange);
                double d2 = copyOfRange[0];
                double b2 = hVar.mo45729o().m45863b();
                Double.isNaN(d2);
                Double.isNaN(b2);
                d += d2 / b2;
            }
            if (d < 0.0d) {
                List<C7250c> g = mo45739g();
                double b3 = mo45729o().m45863b();
                Double.isNaN(b3);
                long j3 = (long) ((-d) * b3);
                long b4 = mo45729o().m45863b();
                double e = mo45741e();
                double b5 = mo45729o().m45863b();
                Double.isNaN(e);
                Double.isNaN(b5);
                g.add(new C7250c(j3, b4, 1.0d, e / b5));
            } else if (d > 0.0d) {
                mo45739g().add(new C7250c(-1L, mo45729o().m45863b(), 1.0d, d));
                List<C7250c> g2 = mo45739g();
                long b6 = mo45729o().m45863b();
                double e2 = mo45741e();
                double b7 = mo45729o().m45863b();
                Double.isNaN(e2);
                Double.isNaN(b7);
                g2.add(new C7250c(0L, b6, 1.0d, e2 / b7));
            }
        } else {
            throw new RuntimeException("Number of sync samples doesn't match the number of stills (" + hVar.mo45736b().length + " vs. " + fileArr.length + ")");
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24202g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24201f;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24200e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return this.f24203h;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return new AbstractList<AbstractC7257f>() { // from class: com.googlecode.mp4parser.authoring.tracks.b.a.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C7279a.this.f24199d.length;
            }

            /* renamed from: a */
            public AbstractC7257f get(final int i) {
                return new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.tracks.b.a.1.1

                    /* renamed from: a */
                    ByteBuffer f24205a = null;

                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: a */
                    public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(C7279a.this.f24199d[i], "r");
                        randomAccessFile.getChannel().transferTo(0L, randomAccessFile.length(), writableByteChannel);
                        randomAccessFile.close();
                    }

                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: a */
                    public long mo45517a() {
                        return C7279a.this.f24199d[i].length();
                    }

                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: b */
                    public ByteBuffer mo45515b() {
                        if (this.f24205a == null) {
                            try {
                                RandomAccessFile randomAccessFile = new RandomAccessFile(C7279a.this.f24199d[i], "r");
                                this.f24205a = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        return this.f24205a;
                    }
                };
            }
        };
    }
}
