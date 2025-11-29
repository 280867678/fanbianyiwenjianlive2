package p063c.p120j.p121a.p122a.p144k2.p148l;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2144h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.k2.l.a */
/* loaded from: classes.dex */
public final class C2156a extends AbstractC2144h {

    /* renamed from: a */
    private static final Pattern f9272a = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: b */
    private final CharsetDecoder f9273b = C2665c.f12016c.newDecoder();

    /* renamed from: c */
    private final CharsetDecoder f9274c = C2665c.f12015b.newDecoder();

    /* renamed from: c */
    private String m19619c(ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder;
        try {
            str = this.f9273b.decode(byteBuffer).toString();
            charsetDecoder = this.f9273b;
        } catch (CharacterCodingException unused) {
            this.f9273b.reset();
            byteBuffer.rewind();
            try {
                str = this.f9274c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                str = null;
            } catch (Throwable th) {
                this.f9274c.reset();
                byteBuffer.rewind();
                throw th;
            }
            charsetDecoder = this.f9274c;
        } catch (Throwable th2) {
            this.f9273b.reset();
            byteBuffer.rewind();
            throw th2;
        }
        charsetDecoder.reset();
        byteBuffer.rewind();
        return str;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2144h
    /* renamed from: b */
    protected C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer) {
        String m19619c = m19619c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (m19619c == null) {
            return new C2134a(new C2159c(bArr, null, null));
        }
        Matcher matcher = f9272a.matcher(m19619c);
        String str2 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String m18421U0 = C2500p0.m18421U0(matcher.group(1));
            String group = matcher.group(2);
            if (m18421U0 != null) {
                if (m18421U0.equals("streamurl")) {
                    str2 = group;
                } else if (m18421U0.equals("streamtitle")) {
                    str = group;
                }
            }
        }
        return new C2134a(new C2159c(bArr, str, str2));
    }
}
