package com.p117c.p118a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3858bk;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* renamed from: com.c.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3801a implements AbstractC3924c {

    /* renamed from: b */
    private static Logger f11168b = Logger.getLogger(AbstractC3801a.class.getName());

    /* renamed from: a */
    ThreadLocal<ByteBuffer> f11169a = new ThreadLocal<ByteBuffer>() { // from class: com.c.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(32);
        }
    };

    /* renamed from: a */
    public abstract AbstractC3879d mo57250a(String str, byte[] bArr, String str2);

    @Override // com.p117c.p118a.AbstractC3924c
    /* renamed from: a */
    public AbstractC3879d mo57293a(AbstractC7461e eVar, AbstractC3905j jVar) throws IOException {
        int a;
        long j;
        long b = eVar.mo45077b();
        this.f11169a.get().rewind().limit(8);
        do {
            a = eVar.mo45078a(this.f11169a.get());
            if (a == 8) {
                this.f11169a.get().rewind();
                long b2 = C3928g.m57280b(this.f11169a.get());
                byte[] bArr = null;
                if (b2 >= 8 || b2 <= 1) {
                    String m = C3928g.m57269m(this.f11169a.get());
                    if (b2 == 1) {
                        this.f11169a.get().limit(16);
                        eVar.mo45078a(this.f11169a.get());
                        this.f11169a.get().position(8);
                        j = C3928g.m57274h(this.f11169a.get()) - 16;
                    } else {
                        j = b2 == 0 ? eVar.mo45082a() - eVar.mo45077b() : b2 - 8;
                    }
                    if (C3858bk.f11338b.equals(m)) {
                        this.f11169a.get().limit(this.f11169a.get().limit() + 16);
                        eVar.mo45078a(this.f11169a.get());
                        bArr = new byte[16];
                        for (int position = this.f11169a.get().position() - 16; position < this.f11169a.get().position(); position++) {
                            bArr[position - (this.f11169a.get().position() - 16)] = this.f11169a.get().get(position);
                        }
                        j -= 16;
                    }
                    long j2 = j;
                    AbstractC3879d a2 = mo57250a(m, bArr, jVar instanceof AbstractC3879d ? ((AbstractC3879d) jVar).mo44135h() : "");
                    a2.mo44143a(jVar);
                    this.f11169a.get().rewind();
                    a2.mo44142a(eVar, this.f11169a.get(), j2, this);
                    return a2;
                }
                Logger logger = f11168b;
                logger.severe("Plausibility check failed: size < 8 (size = " + b2 + "). Stop parsing!");
                return null;
            }
        } while (a >= 0);
        eVar.mo45081a(b);
        throw new EOFException();
    }
}
