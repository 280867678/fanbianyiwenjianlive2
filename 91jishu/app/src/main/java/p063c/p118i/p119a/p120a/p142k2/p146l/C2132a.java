package p063c.p118i.p119a.p120a.p142k2.p146l;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2120h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.k2.l.a */
/* loaded from: classes.dex */
public final class C2132a extends AbstractC2120h {

    /* renamed from: a */
    private static final Pattern f9244a = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: b */
    private final CharsetDecoder f9245b = C2641c.f11988c.newDecoder();

    /* renamed from: c */
    private final CharsetDecoder f9246c = C2641c.f11987b.newDecoder();

    /* renamed from: c */
    private String m18612c(ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder;
        try {
            str = this.f9245b.decode(byteBuffer).toString();
            charsetDecoder = this.f9245b;
        } catch (CharacterCodingException unused) {
            this.f9245b.reset();
            byteBuffer.rewind();
            try {
                str = this.f9246c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                str = null;
            } catch (Throwable th) {
                this.f9246c.reset();
                byteBuffer.rewind();
                throw th;
            }
            charsetDecoder = this.f9246c;
        } catch (Throwable th2) {
            this.f9245b.reset();
            byteBuffer.rewind();
            throw th2;
        }
        charsetDecoder.reset();
        byteBuffer.rewind();
        return str;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2120h
    /* renamed from: b */
    protected C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer) {
        String m18612c = m18612c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (m18612c == null) {
            return new C2110a(new C2135c(bArr, null, null));
        }
        Matcher matcher = f9244a.matcher(m18612c);
        String str2 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String m17414U0 = C2476p0.m17414U0(matcher.group(1));
            String group = matcher.group(2);
            if (m17414U0 != null) {
                if (m17414U0.equals("streamurl")) {
                    str2 = group;
                } else if (m17414U0.equals("streamtitle")) {
                    str = group;
                }
            }
        }
        return new C2110a(new C2135c(bArr, str, str2));
    }
}
