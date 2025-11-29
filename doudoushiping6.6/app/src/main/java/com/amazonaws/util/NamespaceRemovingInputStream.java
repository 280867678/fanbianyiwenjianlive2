package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.XMLConstants;

/* loaded from: classes2.dex */
class NamespaceRemovingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private static final int f9192a = 200;

    /* renamed from: b */
    private final byte[] f9193b = new byte[200];

    /* renamed from: c */
    private boolean f9194c = false;

    public NamespaceRemovingInputStream(InputStream inputStream) {
        super(new BufferedInputStream(inputStream));
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        m65899f();
        int read = this.in.read();
        if (read != 120 || this.f9194c) {
            return read;
        }
        this.f9193b[0] = (byte) read;
        this.in.mark(this.f9193b.length);
        InputStream inputStream = this.in;
        byte[] bArr = this.f9193b;
        int read2 = inputStream.read(bArr, 1, bArr.length - 1);
        this.in.reset();
        int a = m61918a(new String(this.f9193b, 0, read2 + 1, StringUtils.f9201a));
        if (a <= 0) {
            return read;
        }
        for (int i = 0; i < a - 1; i++) {
            this.in.read();
        }
        int read3 = this.in.read();
        this.f9194c = true;
        return read3;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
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

    /* renamed from: a */
    private int m61918a(String str) {
        StringPrefixSlicer stringPrefixSlicer = new StringPrefixSlicer(str);
        if (!stringPrefixSlicer.m61916a(XMLConstants.XMLNS_ATTRIBUTE)) {
            return -1;
        }
        stringPrefixSlicer.m61915b(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!stringPrefixSlicer.m61916a("=")) {
            return -1;
        }
        stringPrefixSlicer.m61915b(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (stringPrefixSlicer.m61916a("\"") && stringPrefixSlicer.m61914c("\"")) {
            return str.length() - stringPrefixSlicer.m61917a().length();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class StringPrefixSlicer {

        /* renamed from: a */
        private String f9195a;

        public StringPrefixSlicer(String str) {
            this.f9195a = str;
        }

        /* renamed from: a */
        public String m61917a() {
            return this.f9195a;
        }

        /* renamed from: a */
        public boolean m61916a(String str) {
            if (!this.f9195a.startsWith(str)) {
                return false;
            }
            this.f9195a = this.f9195a.substring(str.length());
            return true;
        }

        /* renamed from: b */
        public boolean m61915b(String str) {
            if (!this.f9195a.startsWith(str)) {
                return false;
            }
            while (this.f9195a.startsWith(str)) {
                this.f9195a = this.f9195a.substring(str.length());
            }
            return true;
        }

        /* renamed from: c */
        public boolean m61914c(String str) {
            int indexOf = this.f9195a.indexOf(str);
            if (indexOf < 0) {
                return false;
            }
            this.f9195a = this.f9195a.substring(indexOf + str.length());
            return true;
        }
    }
}
