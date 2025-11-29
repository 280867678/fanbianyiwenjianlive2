package com.p137d.p138a.p141c;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.d.a.c.b */
/* loaded from: classes2.dex */
public class C4338b extends AbstractC3883a {

    /* renamed from: b */
    public static final String f12734b = "wvtt";

    public C4338b() {
        super(f12734b);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        mo45224a(eVar, j, cVar);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        mo45221b(writableByteChannel);
    }

    /* renamed from: b */
    public C4337a m56043b() {
        return (C4337a) C7478m.m45101a((C7315b) this, C4337a.f12732a);
    }

    /* renamed from: d */
    public C4339c m56042d() {
        return (C4339c) C7478m.m45101a((C7315b) this, C4339c.f12735a);
    }
}
