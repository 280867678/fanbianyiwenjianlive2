package p063c.p118i.p119a.p120a.p142k2.p146l;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2102h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.k2.l.a */
/* loaded from: classes.dex */
public final class C2114a extends AbstractC2102h {

    /* renamed from: a */
    private static final Pattern f9238a = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: b */
    private final CharsetDecoder f9239b = C2623c.f11982c.newDecoder();

    /* renamed from: c */
    private final CharsetDecoder f9240c = C2623c.f11981b.newDecoder();

    /* renamed from: c */
    private String m10245c(ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder;
        try {
            str = this.f9239b.decode(byteBuffer).toString();
            charsetDecoder = this.f9239b;
        } catch (CharacterCodingException unused) {
            this.f9239b.reset();
            byteBuffer.rewind();
            try {
                str = this.f9240c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                str = null;
            } catch (Throwable th) {
                this.f9240c.reset();
                byteBuffer.rewind();
                throw th;
            }
            charsetDecoder = this.f9240c;
        } catch (Throwable th2) {
            this.f9239b.reset();
            byteBuffer.rewind();
            throw th2;
        }
        charsetDecoder.reset();
        byteBuffer.rewind();
        return str;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2102h
    /* renamed from: b */
    protected C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer) {
        String m10245c = m10245c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (m10245c == null) {
            return new C2092a(new C2117c(bArr, null, null));
        }
        Matcher matcher = f9238a.matcher(m10245c);
        String str2 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String m11935U0 = C2458p0.m11935U0(matcher.group(1));
            String group = matcher.group(2);
            if (m11935U0 != null) {
                if (m11935U0.equals("streamurl")) {
                    str2 = group;
                } else if (m11935U0.equals("streamtitle")) {
                    str = group;
                }
            }
        }
        return new C2092a(new C2117c(bArr, str, str2));
    }
}
