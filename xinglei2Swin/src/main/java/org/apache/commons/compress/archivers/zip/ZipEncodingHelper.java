package org.apache.commons.compress.archivers.zip;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.Charsets;

public abstract class ZipEncodingHelper {
    private static final byte[] HEX_DIGITS = new byte[]{TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, (byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70};
    static final String UTF8 = "UTF8";
    static final ZipEncoding UTF8_ZIP_ENCODING = new FallbackZipEncoding("UTF8");
    private static final Map<String, SimpleEncodingHolder> simpleEncodings;

    private static class SimpleEncodingHolder {
        private Simple8BitZipEncoding encoding;
        private final char[] highChars;

        SimpleEncodingHolder(char[] cArr) {
            this.highChars = cArr;
        }

        public synchronized Simple8BitZipEncoding getEncoding() {
            if (this.encoding == null) {
                this.encoding = new Simple8BitZipEncoding(this.highChars);
            }
            return this.encoding;
        }
    }

    static {
        Map hashMap = new HashMap();
        SimpleEncodingHolder simpleEncodingHolder = new SimpleEncodingHolder(new char[]{'Ç', 'ü', 'é', 'â', 'ä', 'à', 'å', 'ç', 'ê', 'ë', 'è', 'ï', 'î', 'ì', 'Ä', 'Å', 'É', 'æ', 'Æ', 'ô', 'ö', 'ò', 'û', 'ù', 'ÿ', 'Ö', 'Ü', Typography.cent, Typography.pound, '¥', '₧', 'ƒ', 'á', 'í', 'ó', 'ú', 'ñ', 'Ñ', 'ª', 'º', '¿', '⌐', '¬', Typography.half, '¼', '¡', Typography.leftGuillemete, Typography.rightGuillemete, '░', '▒', '▓', '│', '┤', '╡', '╢', '╖', '╕', '╣', '║', '╗', '╝', '╜', '╛', '┐', '└', '┴', '┬', '├', '─', '┼', '╞', '╟', '╚', '╔', '╩', '╦', '╠', '═', '╬', '╧', '╨', '╤', '╥', '╙', '╘', '╒', '╓', '╫', '╪', '┘', '┌', '█', '▄', '▌', '▐', '▀', 'α', 'ß', 'Γ', 'π', 'Σ', 'σ', 'µ', 'τ', 'Φ', 'Θ', 'Ω', 'δ', '∞', 'φ', 'ε', '∩', '≡', Typography.plusMinus, Typography.greaterOrEqual, Typography.lessOrEqual, '⌠', '⌡', '÷', Typography.almostEqual, Typography.degree, '∙', Typography.middleDot, '√', 'ⁿ', '²', '■', Typography.nbsp});
        hashMap.put("CP437", simpleEncodingHolder);
        hashMap.put("Cp437", simpleEncodingHolder);
        hashMap.put("cp437", simpleEncodingHolder);
        hashMap.put("IBM437", simpleEncodingHolder);
        hashMap.put("ibm437", simpleEncodingHolder);
        SimpleEncodingHolder simpleEncodingHolder2 = new SimpleEncodingHolder(new char[]{'Ç', 'ü', 'é', 'â', 'ä', 'à', 'å', 'ç', 'ê', 'ë', 'è', 'ï', 'î', 'ì', 'Ä', 'Å', 'É', 'æ', 'Æ', 'ô', 'ö', 'ò', 'û', 'ù', 'ÿ', 'Ö', 'Ü', 'ø', Typography.pound, 'Ø', Typography.times, 'ƒ', 'á', 'í', 'ó', 'ú', 'ñ', 'Ñ', 'ª', 'º', '¿', Typography.registered, '¬', Typography.half, '¼', '¡', Typography.leftGuillemete, Typography.rightGuillemete, '░', '▒', '▓', '│', '┤', 'Á', 'Â', 'À', Typography.copyright, '╣', '║', '╗', '╝', Typography.cent, '¥', '┐', '└', '┴', '┬', '├', '─', '┼', 'ã', 'Ã', '╚', '╔', '╩', '╦', '╠', '═', '╬', '¤', 'ð', 'Ð', 'Ê', 'Ë', 'È', 'ı', 'Í', 'Î', 'Ï', '┘', '┌', '█', '▄', '¦', 'Ì', '▀', 'Ó', 'ß', 'Ô', 'Ò', 'õ', 'Õ', 'µ', 'þ', 'Þ', 'Ú', 'Û', 'Ù', 'ý', 'Ý', '¯', '´', '­', Typography.plusMinus, '‗', '¾', Typography.paragraph, Typography.section, '÷', '¸', Typography.degree, '¨', Typography.middleDot, '¹', '³', '²', '■', Typography.nbsp});
        hashMap.put("CP850", simpleEncodingHolder2);
        hashMap.put("Cp850", simpleEncodingHolder2);
        hashMap.put("cp850", simpleEncodingHolder2);
        hashMap.put("IBM850", simpleEncodingHolder2);
        hashMap.put("ibm850", simpleEncodingHolder2);
        simpleEncodings = Collections.unmodifiableMap(hashMap);
    }

    static ByteBuffer growBuffer(ByteBuffer byteBuffer, int i) {
        byteBuffer.limit(byteBuffer.position());
        byteBuffer.rewind();
        int capacity = byteBuffer.capacity() * 2;
        if (capacity >= i) {
            i = capacity;
        }
        i = ByteBuffer.allocate(i);
        i.put(byteBuffer);
        return i;
    }

    static void appendSurrogate(ByteBuffer byteBuffer, char c) {
        byteBuffer.put((byte) 37);
        byteBuffer.put((byte) 85);
        byteBuffer.put(HEX_DIGITS[(c >> 12) & 15]);
        byteBuffer.put(HEX_DIGITS[(c >> 8) & 15]);
        byteBuffer.put(HEX_DIGITS[(c >> 4) & 15]);
        byteBuffer.put(HEX_DIGITS[c & 15]);
    }

    public static org.apache.commons.compress.archivers.zip.ZipEncoding getZipEncoding(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = isUTF8(r2);
        if (r0 == 0) goto L_0x0009;
    L_0x0006:
        r2 = UTF8_ZIP_ENCODING;
        return r2;
    L_0x0009:
        if (r2 != 0) goto L_0x0011;
    L_0x000b:
        r2 = new org.apache.commons.compress.archivers.zip.FallbackZipEncoding;
        r2.<init>();
        return r2;
    L_0x0011:
        r0 = simpleEncodings;
        r0 = r0.get(r2);
        r0 = (org.apache.commons.compress.archivers.zip.ZipEncodingHelper.SimpleEncodingHolder) r0;
        if (r0 == 0) goto L_0x0020;
    L_0x001b:
        r2 = r0.getEncoding();
        return r2;
    L_0x0020:
        r0 = java.nio.charset.Charset.forName(r2);	 Catch:{ UnsupportedCharsetException -> 0x002a }
        r1 = new org.apache.commons.compress.archivers.zip.NioZipEncoding;	 Catch:{ UnsupportedCharsetException -> 0x002a }
        r1.<init>(r0);	 Catch:{ UnsupportedCharsetException -> 0x002a }
        return r1;
    L_0x002a:
        r0 = new org.apache.commons.compress.archivers.zip.FallbackZipEncoding;
        r0.<init>(r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding(java.lang.String):org.apache.commons.compress.archivers.zip.ZipEncoding");
    }

    static boolean isUTF8(String str) {
        if (str == null) {
            str = System.getProperty("file.encoding");
        }
        if (Charsets.UTF_8.name().equalsIgnoreCase(str)) {
            return true;
        }
        for (String equalsIgnoreCase : Charsets.UTF_8.aliases()) {
            if (equalsIgnoreCase.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return null;
    }
}
