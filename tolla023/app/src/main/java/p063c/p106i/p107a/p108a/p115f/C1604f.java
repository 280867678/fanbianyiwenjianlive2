package p063c.p106i.p107a.p108a.p115f;

import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.github.penfeizhou.animation.gif.decode.C4316h;
import com.github.penfeizhou.animation.p323io.C4326d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p106i.p107a.p108a.p109b.p110b.C1567d;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p117h.p118b.C1620m;

/* renamed from: c.i.a.a.f.f */
/* loaded from: classes.dex */
public class C1604f implements AbstractC3617l<InputStream, AbstractC1579b> {

    /* renamed from: a */
    private final AbstractC3617l<ByteBuffer, AbstractC1579b> f7121a;

    public C1604f(AbstractC3617l<ByteBuffer, AbstractC1579b> abstractC3617l) {
        this.f7121a = abstractC3617l;
    }

    /* renamed from: e */
    private static byte[] m21387e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<AbstractC1579b> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        byte[] m21387e = m21387e(inputStream);
        if (m21387e == null) {
            return null;
        }
        return this.f7121a.mo14253b(ByteBuffer.wrap(m21387e), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return (!((Boolean) c3615j.m14837b(C1594a.f7111b)).booleanValue() && C1620m.m21372a(new C4326d(inputStream))) || (!((Boolean) c3615j.m14837b(C1594a.f7112c)).booleanValue() && C1567d.m21445a(new C4326d(inputStream))) || (!((Boolean) c3615j.m14837b(C1594a.f7110a)).booleanValue() && C4316h.m13191b(new C4326d(inputStream)));
    }
}
