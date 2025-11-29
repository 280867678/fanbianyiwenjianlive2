package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

class NioZipEncoding implements ZipEncoding {
    private final Charset charset;

    public NioZipEncoding(Charset charset) {
        this.charset = charset;
    }

    public boolean canEncode(String str) {
        CharsetEncoder newEncoder = this.charset.newEncoder();
        newEncoder.onMalformedInput(CodingErrorAction.REPORT);
        newEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        return newEncoder.canEncode(str);
    }

    public ByteBuffer encode(String str) {
        CharsetEncoder newEncoder = this.charset.newEncoder();
        newEncoder.onMalformedInput(CodingErrorAction.REPORT);
        newEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        CharBuffer wrap = CharBuffer.wrap(str);
        str = ByteBuffer.allocate(str.length() + ((str.length() + 1) / 2));
        while (wrap.remaining() > 0) {
            CoderResult encode = newEncoder.encode(wrap, str, true);
            int i = 0;
            if (!encode.isUnmappable()) {
                if (!encode.isMalformed()) {
                    if (encode.isOverflow()) {
                        str = ZipEncodingHelper.growBuffer(str, 0);
                    } else if (encode.isUnderflow()) {
                        newEncoder.flush(str);
                        break;
                    }
                }
            }
            if (encode.length() * 6 > str.remaining()) {
                str = ZipEncodingHelper.growBuffer(str, str.position() + (encode.length() * 6));
            }
            while (i < encode.length()) {
                ZipEncodingHelper.appendSurrogate(str, wrap.get());
                i++;
            }
        }
        str.limit(str.position());
        str.rewind();
        return str;
    }

    public String decode(byte[] bArr) throws IOException {
        return this.charset.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr)).toString();
    }
}
