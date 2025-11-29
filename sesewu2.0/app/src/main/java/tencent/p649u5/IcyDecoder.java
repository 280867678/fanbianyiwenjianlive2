package tencent.p649u5;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p060b9.C1048c;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p525q5.SimpleMetadataDecoder;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.u5.a */
/* loaded from: classes.dex */
public final class IcyDecoder extends SimpleMetadataDecoder {

    /* renamed from: c */
    public static final Pattern f21041c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: a */
    public final CharsetDecoder f21042a = C1048c.f5976c.newDecoder();

    /* renamed from: b */
    public final CharsetDecoder f21043b = C1048c.f5975b.newDecoder();

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p525q5.SimpleMetadataDecoder
    /* renamed from: b */
    public Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer) {
        String str;
        String str2 = null;
        try {
            str = this.f21042a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                str = this.f21043b.decode(byteBuffer).toString();
                this.f21043b.reset();
                byteBuffer.rewind();
            } catch (CharacterCodingException unused2) {
                this.f21043b.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                this.f21043b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f21042a.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f21041c.matcher(str);
        String str3 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String w0 = AnimatorSetCompat.m2309w0(group);
                w0.hashCode();
                if (w0.equals("streamurl")) {
                    str3 = group2;
                } else if (w0.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str2, str3));
    }
}
