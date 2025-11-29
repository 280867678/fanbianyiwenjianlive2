package p063c.p104h.p105a.p106a.p113f;

import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.github.penfeizhou.animation.gif.decode.C4221h;
import com.github.penfeizhou.animation.p319io.C4231d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p107b.p108b.C1525d;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p115h.p116b.C1578m;

/* renamed from: c.h.a.a.f.f */
/* loaded from: classes.dex */
public class C1562f implements AbstractC3526l<InputStream, AbstractC1537b> {

    /* renamed from: a */
    private final AbstractC3526l<ByteBuffer, AbstractC1537b> f7087a;

    public C1562f(AbstractC3526l<ByteBuffer, AbstractC1537b> abstractC3526l) {
        this.f7087a = abstractC3526l;
    }

    /* renamed from: e */
    private static byte[] m7719e(InputStream inputStream) {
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

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<AbstractC1537b> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        byte[] m7719e = m7719e(inputStream);
        if (m7719e == null) {
            return null;
        }
        return this.f7087a.mo6925b(ByteBuffer.wrap(m7719e), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        return (!((Boolean) c3524j.mo13002b(C1552a.f7077b)).booleanValue() && C1578m.m7750a(new C4231d(inputStream))) || (!((Boolean) c3524j.mo13002b(C1552a.f7078c)).booleanValue() && C1525d.m7637a(new C4231d(inputStream))) || (!((Boolean) c3524j.mo13002b(C1552a.f7076a)).booleanValue() && C4221h.m18178b(new C4231d(inputStream)));
    }
}
