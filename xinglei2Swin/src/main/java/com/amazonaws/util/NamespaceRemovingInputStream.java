package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

class NamespaceRemovingInputStream extends SdkFilterInputStream {
    private static final int BUFFER_SIZE = 200;
    private boolean hasRemovedNamespace = null;
    private final byte[] lookAheadData = new byte[200];

    public NamespaceRemovingInputStream(InputStream inputStream) {
        super(new BufferedInputStream(inputStream));
    }

    public int read() throws IOException {
        abortIfNeeded();
        int read = this.in.read();
        if (read != 120 || this.hasRemovedNamespace) {
            return read;
        }
        int i = 0;
        this.lookAheadData[0] = (byte) read;
        this.in.mark(this.lookAheadData.length);
        InputStream inputStream = this.in;
        byte[] bArr = this.lookAheadData;
        int read2 = inputStream.read(bArr, 1, bArr.length - 1);
        this.in.reset();
        read2 = matchXmlNamespaceAttribute(new String(this.lookAheadData, 0, read2 + 1, StringUtils.UTF8));
        if (read2 <= 0) {
            return read;
        }
        while (i < read2 - 1) {
            this.in.read();
            i++;
        }
        read = this.in.read();
        this.hasRemovedNamespace = true;
        return read;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int read = read();
            if (read == -1) {
                return i3 == 0 ? -1 : i3;
            } else {
                bArr[i3 + i] = (byte) read;
                i3++;
            }
        }
        return i2;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    private int matchXmlNamespaceAttribute(String str) {
        NamespaceRemovingInputStream$StringPrefixSlicer namespaceRemovingInputStream$StringPrefixSlicer = new NamespaceRemovingInputStream$StringPrefixSlicer(str);
        if (!namespaceRemovingInputStream$StringPrefixSlicer.removePrefix("xmlns")) {
            return -1;
        }
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        namespaceRemovingInputStream$StringPrefixSlicer.removeRepeatingPrefix(str2);
        if (!namespaceRemovingInputStream$StringPrefixSlicer.removePrefix("=")) {
            return -1;
        }
        namespaceRemovingInputStream$StringPrefixSlicer.removeRepeatingPrefix(str2);
        str2 = "\"";
        if (namespaceRemovingInputStream$StringPrefixSlicer.removePrefix(str2) && namespaceRemovingInputStream$StringPrefixSlicer.removePrefixEndingWith(str2)) {
            return str.length() - namespaceRemovingInputStream$StringPrefixSlicer.getString().length();
        }
        return -1;
    }
}
