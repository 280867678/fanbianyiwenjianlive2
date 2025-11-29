package com.p117c.p118a.p119a.p124e;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.AbstractC3924c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.c.a.a.e.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3883a extends C7315b implements AbstractC3889f {

    /* renamed from: a */
    protected int f11418a = 1;

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public abstract void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException;

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public abstract void mo44141a(WritableByteChannel writableByteChannel) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3883a(String str) {
        super(str);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3889f
    /* renamed from: a */
    public int mo45627a() {
        return this.f11418a;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3889f
    /* renamed from: a */
    public void mo45626a(int i) {
        this.f11418a = i;
    }
}
