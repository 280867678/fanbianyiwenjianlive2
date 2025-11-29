package com.google.android.exoplayer2.metadata.icy;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class IcyDecoder extends SimpleMetadataDecoder {

    /* renamed from: a */
    public static final Pattern f16232a = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: b */
    public final CharsetDecoder f16233b = Charsets.f24390c.newDecoder();

    /* renamed from: c */
    public final CharsetDecoder f16234c = Charsets.f24389b.newDecoder();

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* renamed from: a */
    public Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        String a = m28488a(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (a == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f16232a.matcher(a);
        String str = null;
        String str2 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String a2 = Ascii.m19140a(group);
                char c = 65535;
                int hashCode = a2.hashCode();
                if (hashCode != -315603473) {
                    if (hashCode == 1646559960 && a2.equals("streamtitle")) {
                        c = 0;
                    }
                } else if (a2.equals("streamurl")) {
                    c = 1;
                }
                if (c == 0) {
                    str = group2;
                } else if (c == 1) {
                    str2 = group2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    @Nullable
    /* renamed from: a */
    public final String m28488a(ByteBuffer byteBuffer) {
        try {
            return this.f16233b.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                return this.f16234c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f16234c.reset();
                byteBuffer.rewind();
            }
        } finally {
            this.f16233b.reset();
            byteBuffer.rewind();
        }
    }
}
