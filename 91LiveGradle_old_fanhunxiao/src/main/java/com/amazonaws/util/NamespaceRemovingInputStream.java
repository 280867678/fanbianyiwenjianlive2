package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* access modifiers changed from: package-private */
public class NamespaceRemovingInputStream extends SdkFilterInputStream {
    private boolean hasRemovedNamespace = false;
    private final byte[] lookAheadData = new byte[200];

    public NamespaceRemovingInputStream(InputStream inputStream) {
        super(new BufferedInputStream(inputStream));
    }

    @Override // java.io.FilterInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.InputStream
    public int read() throws IOException {
        abortIfNeeded();
        int read = ((FilterInputStream) this).in.read();
        if (read != 120 || this.hasRemovedNamespace) {
            return read;
        }
        this.lookAheadData[0] = (byte) read;
        ((FilterInputStream) this).in.mark(this.lookAheadData.length);
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.lookAheadData;
        int read2 = inputStream.read(bArr, 1, bArr.length - 1);
        ((FilterInputStream) this).in.reset();
        int matchXmlNamespaceAttribute = matchXmlNamespaceAttribute(new String(this.lookAheadData, 0, read2 + 1, StringUtils.UTF8));
        if (matchXmlNamespaceAttribute <= 0) {
            return read;
        }
        for (int i = 0; i < matchXmlNamespaceAttribute - 1; i++) {
            ((FilterInputStream) this).in.read();
        }
        int read3 = ((FilterInputStream) this).in.read();
        this.hasRemovedNamespace = true;
        return read3;
    }

    @Override // java.io.FilterInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            int read = read();
            if (read != -1) {
                bArr[i3 + i] = (byte) read;
            } else if (i3 == 0) {
                return -1;
            } else {
                return i3;
            }
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    private int matchXmlNamespaceAttribute(String str) {
        StringPrefixSlicer stringPrefixSlicer = new StringPrefixSlicer(str);
        if (!stringPrefixSlicer.removePrefix("xmlns")) {
            return -1;
        }
        stringPrefixSlicer.removeRepeatingPrefix(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!stringPrefixSlicer.removePrefix(SimpleComparison.EQUAL_TO_OPERATION)) {
            return -1;
        }
        stringPrefixSlicer.removeRepeatingPrefix(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (stringPrefixSlicer.removePrefix("\"") && stringPrefixSlicer.removePrefixEndingWith("\"")) {
            return str.length() - stringPrefixSlicer.getString().length();
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public static final class StringPrefixSlicer {

        /* renamed from: s */
        private String f1212s;

        public StringPrefixSlicer(String str) {
            this.f1212s = str;
        }

        public String getString() {
            return this.f1212s;
        }

        public boolean removePrefix(String str) {
            if (!this.f1212s.startsWith(str)) {
                return false;
            }
            this.f1212s = this.f1212s.substring(str.length());
            return true;
        }

        public boolean removeRepeatingPrefix(String str) {
            if (!this.f1212s.startsWith(str)) {
                return false;
            }
            while (this.f1212s.startsWith(str)) {
                this.f1212s = this.f1212s.substring(str.length());
            }
            return true;
        }

        public boolean removePrefixEndingWith(String str) {
            int indexOf = this.f1212s.indexOf(str);
            if (indexOf < 0) {
                return false;
            }
            this.f1212s = this.f1212s.substring(indexOf + str.length());
            return true;
        }
    }
}
