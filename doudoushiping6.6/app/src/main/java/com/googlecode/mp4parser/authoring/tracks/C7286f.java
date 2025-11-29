package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.C7484i;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7261j;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3931j;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p140b.C4325a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.f */
/* loaded from: classes4.dex */
public class C7286f extends C7261j {

    /* renamed from: b */
    C3833as f24225b;

    /* renamed from: c */
    C4325a f24226c;

    /* renamed from: d */
    List<AbstractC7257f> f24227d;

    public C7286f(AbstractC7259h hVar) throws IOException {
        super(hVar);
        if (C3893h.f11477d.equals(hVar.mo45730n().m57725d().mo44135h())) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            hVar.mo45730n().mo44141a(Channels.newChannel(byteArrayOutputStream));
            this.f24225b = (C3833as) C7478m.m45103a(new C3927f(new C7484i(byteArrayOutputStream.toByteArray())), C3833as.f11269a);
            ((C3893h) this.f24225b.m57725d()).m57407a(C3893h.f11478e);
            this.f24226c = (C4325a) C7478m.m45101a((C7315b) this.f24225b, "avc./avcC");
            this.f24227d = new C7287a(hVar.mo45732l());
            return;
        }
        throw new RuntimeException("Only avc1 tracks can be converted to avc3 tracks");
    }

    @Override // com.googlecode.mp4parser.authoring.C7261j, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24225b;
    }

    @Override // com.googlecode.mp4parser.authoring.C7261j, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24227d;
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.f$a */
    /* loaded from: classes4.dex */
    private class C7287a extends AbstractList<AbstractC7257f> {

        /* renamed from: a */
        List<AbstractC7257f> f24228a;

        public C7287a(List<AbstractC7257f> list) {
            this.f24228a = list;
        }

        /* renamed from: a */
        public AbstractC7257f get(int i) {
            if (Arrays.binarySearch(C7286f.this.mo45736b(), i + 1) < 0) {
                return this.f24228a.get(i);
            }
            final int j = C7286f.this.f24226c.m56198j() + 1;
            final ByteBuffer allocate = ByteBuffer.allocate(j);
            final AbstractC7257f fVar = this.f24228a.get(i);
            return new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.tracks.f.a.1
                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                    for (byte[] bArr : C7286f.this.f24226c.m56197k()) {
                        C3931j.m57251a(bArr.length, (ByteBuffer) allocate.rewind(), j);
                        writableByteChannel.write((ByteBuffer) allocate.rewind());
                        writableByteChannel.write(ByteBuffer.wrap(bArr));
                    }
                    for (byte[] bArr2 : C7286f.this.f24226c.m56192p()) {
                        C3931j.m57251a(bArr2.length, (ByteBuffer) allocate.rewind(), j);
                        writableByteChannel.write((ByteBuffer) allocate.rewind());
                        writableByteChannel.write(ByteBuffer.wrap(bArr2));
                    }
                    for (byte[] bArr3 : C7286f.this.f24226c.m56196l()) {
                        C3931j.m57251a(bArr3.length, (ByteBuffer) allocate.rewind(), j);
                        writableByteChannel.write((ByteBuffer) allocate.rewind());
                        writableByteChannel.write(ByteBuffer.wrap(bArr3));
                    }
                    fVar.mo45516a(writableByteChannel);
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public long mo45517a() {
                    int i2 = 0;
                    for (byte[] bArr : C7286f.this.f24226c.m56197k()) {
                        i2 += j + bArr.length;
                    }
                    for (byte[] bArr2 : C7286f.this.f24226c.m56192p()) {
                        i2 += j + bArr2.length;
                    }
                    for (byte[] bArr3 : C7286f.this.f24226c.m56196l()) {
                        i2 += j + bArr3.length;
                    }
                    return fVar.mo45517a() + i2;
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: b */
                public ByteBuffer mo45515b() {
                    int i2 = 0;
                    for (byte[] bArr : C7286f.this.f24226c.m56197k()) {
                        i2 += j + bArr.length;
                    }
                    for (byte[] bArr2 : C7286f.this.f24226c.m56192p()) {
                        i2 += j + bArr2.length;
                    }
                    for (byte[] bArr3 : C7286f.this.f24226c.m56196l()) {
                        i2 += j + bArr3.length;
                    }
                    ByteBuffer allocate2 = ByteBuffer.allocate(C7466c.m45137a(fVar.mo45517a()) + i2);
                    for (byte[] bArr4 : C7286f.this.f24226c.m56197k()) {
                        C3931j.m57251a(bArr4.length, allocate2, j);
                        allocate2.put(bArr4);
                    }
                    for (byte[] bArr5 : C7286f.this.f24226c.m56192p()) {
                        C3931j.m57251a(bArr5.length, allocate2, j);
                        allocate2.put(bArr5);
                    }
                    for (byte[] bArr6 : C7286f.this.f24226c.m56196l()) {
                        C3931j.m57251a(bArr6.length, allocate2, j);
                        allocate2.put(bArr6);
                    }
                    allocate2.put(fVar.mo45515b());
                    return (ByteBuffer) allocate2.rewind();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f24228a.size();
        }
    }
}
