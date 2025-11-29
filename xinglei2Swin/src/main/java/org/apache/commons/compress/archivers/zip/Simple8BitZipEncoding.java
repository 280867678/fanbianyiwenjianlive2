package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Simple8BitZipEncoding implements ZipEncoding {
    private final char[] highChars;
    private final List<Simple8BitChar> reverseMapping;

    private static final class Simple8BitChar implements Comparable<Simple8BitChar> {
        public final byte code;
        public final char unicode;

        Simple8BitChar(byte b, char c) {
            this.code = b;
            this.unicode = c;
        }

        public int compareTo(Simple8BitChar simple8BitChar) {
            return this.unicode - simple8BitChar.unicode;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0x");
            stringBuilder.append(Integer.toHexString(this.unicode & 65535));
            stringBuilder.append("->0x");
            stringBuilder.append(Integer.toHexString(this.code & 255));
            return stringBuilder.toString();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Simple8BitChar)) {
                return false;
            }
            Simple8BitChar simple8BitChar = (Simple8BitChar) obj;
            if (this.unicode == simple8BitChar.unicode && this.code == simple8BitChar.code) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.unicode;
        }
    }

    public Simple8BitZipEncoding(char[] cArr) {
        this.highChars = (char[]) cArr.clone();
        cArr = new ArrayList(this.highChars.length);
        int i = 127;
        for (char simple8BitChar : this.highChars) {
            i = (byte) (i + 1);
            cArr.add(new Simple8BitChar(i, simple8BitChar));
        }
        Collections.sort(cArr);
        this.reverseMapping = Collections.unmodifiableList(cArr);
    }

    public char decodeByte(byte b) {
        return b >= (byte) 0 ? (char) b : this.highChars[b + 128];
    }

    public boolean canEncodeChar(char c) {
        boolean z = true;
        if (c >= '\u0000' && c < '') {
            return true;
        }
        if (encodeHighChar(c) == '\u0000') {
            z = false;
        }
        return z;
    }

    public boolean pushEncodedChar(ByteBuffer byteBuffer, char c) {
        if (c < '\u0000' || c >= '') {
            c = encodeHighChar(c);
            if (c == '\u0000') {
                return null;
            }
            byteBuffer.put(c.code);
            return true;
        }
        byteBuffer.put((byte) c);
        return true;
    }

    private Simple8BitChar encodeHighChar(char c) {
        int size = this.reverseMapping.size();
        int i = 0;
        while (size > i) {
            int i2 = ((size - i) / 2) + i;
            Simple8BitChar simple8BitChar = (Simple8BitChar) this.reverseMapping.get(i2);
            char c2 = simple8BitChar.unicode;
            if (c2 == c) {
                return simple8BitChar;
            }
            if (c2 < c) {
                i = i2 + 1;
            } else {
                size = i2;
            }
        }
        if (i >= this.reverseMapping.size()) {
            return null;
        }
        Simple8BitChar simple8BitChar2 = (Simple8BitChar) this.reverseMapping.get(i);
        if (simple8BitChar2.unicode != c) {
            return null;
        }
        return simple8BitChar2;
    }

    public boolean canEncode(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!canEncodeChar(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public ByteBuffer encode(String str) {
        ByteBuffer allocate = ByteBuffer.allocate((str.length() + 6) + ((str.length() + 1) / 2));
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (allocate.remaining() < 6) {
                allocate = ZipEncodingHelper.growBuffer(allocate, allocate.position() + 6);
            }
            if (!pushEncodedChar(allocate, charAt)) {
                ZipEncodingHelper.appendSurrogate(allocate, charAt);
            }
        }
        allocate.limit(allocate.position());
        allocate.rewind();
        return allocate;
    }

    public String decode(byte[] bArr) throws IOException {
        char[] cArr = new char[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            cArr[i] = decodeByte(bArr[i]);
        }
        return new String(cArr);
    }
}
