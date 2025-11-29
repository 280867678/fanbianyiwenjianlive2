package p063c.p104h.p105a.p106a.p113f;

import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.github.penfeizhou.animation.gif.decode.C4243h;
import com.github.penfeizhou.animation.p318io.C4253d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p107b.p108b.C1543d;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p115h.p116b.C1596m;

/* renamed from: c.h.a.a.f.f */
/* loaded from: classes.dex */
public class C1580f implements AbstractC3544l<InputStream, AbstractC1555b> {

    /* renamed from: a */
    private final AbstractC3544l<ByteBuffer, AbstractC1555b> f7093a;

    public C1580f(AbstractC3544l<ByteBuffer, AbstractC1555b> abstractC3544l) {
        this.f7093a = abstractC3544l;
    }

    /* renamed from: e */
    private static byte[] m20380e(InputStream inputStream) {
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

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<AbstractC1555b> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        byte[] m20380e = m20380e(inputStream);
        if (m20380e == null) {
            return null;
        }
        return this.f7093a.mo13342b(ByteBuffer.wrap(m20380e), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return (!((Boolean) c3542j.m13926b(C1570a.f7083b)).booleanValue() && C1596m.m20365a(new C4253d(inputStream))) || (!((Boolean) c3542j.m13926b(C1570a.f7084c)).booleanValue() && C1543d.m20438a(new C4253d(inputStream))) || (!((Boolean) c3542j.m13926b(C1570a.f7082a)).booleanValue() && C4243h.m12281b(new C4253d(inputStream)));
    }
}
