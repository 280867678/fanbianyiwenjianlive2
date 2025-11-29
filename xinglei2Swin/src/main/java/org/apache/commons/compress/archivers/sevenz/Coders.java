package org.apache.commons.compress.archivers.sevenz;

import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream;
import org.tukaani.xz.ARMOptions;
import org.tukaani.xz.ARMThumbOptions;
import org.tukaani.xz.FilterOptions;
import org.tukaani.xz.FinishableWrapperOutputStream;
import org.tukaani.xz.IA64Options;
import org.tukaani.xz.LZMAInputStream;
import org.tukaani.xz.PowerPCOptions;
import org.tukaani.xz.SPARCOptions;
import org.tukaani.xz.X86Options;

class Coders {
    private static final Map<SevenZMethod, CoderBase> CODER_MAP = new HashMap<SevenZMethod, CoderBase>() {
        private static final long serialVersionUID = 1664829131806520867L;

        {
            put(SevenZMethod.COPY, new CopyDecoder());
            put(SevenZMethod.LZMA, new LZMADecoder());
            put(SevenZMethod.LZMA2, new LZMA2Decoder());
            put(SevenZMethod.DEFLATE, new DeflateDecoder());
            put(SevenZMethod.BZIP2, new BZIP2Decoder());
            put(SevenZMethod.AES256SHA256, new AES256SHA256Decoder());
            put(SevenZMethod.BCJ_X86_FILTER, new BCJDecoder(new X86Options()));
            put(SevenZMethod.BCJ_PPC_FILTER, new BCJDecoder(new PowerPCOptions()));
            put(SevenZMethod.BCJ_IA64_FILTER, new BCJDecoder(new IA64Options()));
            put(SevenZMethod.BCJ_ARM_FILTER, new BCJDecoder(new ARMOptions()));
            put(SevenZMethod.BCJ_ARM_THUMB_FILTER, new BCJDecoder(new ARMThumbOptions()));
            put(SevenZMethod.BCJ_SPARC_FILTER, new BCJDecoder(new SPARCOptions()));
            put(SevenZMethod.DELTA_FILTER, new DeltaDecoder());
        }
    };

    static class BCJDecoder extends CoderBase {
        private final FilterOptions opts;

        BCJDecoder(FilterOptions filterOptions) {
            super(new Class[0]);
            this.opts = filterOptions;
        }

        InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
            try {
                return this.opts.getInputStream(inputStream);
            } catch (InputStream inputStream2) {
                coder = new IOException("BCJ filter needs XZ for Java > 1.4 - see http://commons.apache.org/proper/commons-compress/limitations.html#7Z");
                coder.initCause(inputStream2);
                throw coder;
            }
        }

        OutputStream encode(OutputStream outputStream, Object obj) {
            return new FilterOutputStream(this.opts.getOutputStream(new FinishableWrapperOutputStream(outputStream))) {
                public void flush() {
                }
            };
        }
    }

    static class BZIP2Decoder extends CoderBase {
        BZIP2Decoder() {
            super(Number.class);
        }

        InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
            return new BZip2CompressorInputStream(inputStream);
        }

        OutputStream encode(OutputStream outputStream, Object obj) throws IOException {
            return new BZip2CompressorOutputStream(outputStream, CoderBase.numberOptionOrDefault(obj, 9));
        }
    }

    static class CopyDecoder extends CoderBase {
        InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
            return inputStream;
        }

        OutputStream encode(OutputStream outputStream, Object obj) {
            return outputStream;
        }

        CopyDecoder() {
            super(new Class[0]);
        }
    }

    static class DeflateDecoder extends CoderBase {
        DeflateDecoder() {
            super(Number.class);
        }

        InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
            return new InflaterInputStream(new DummyByteAddingInputStream(inputStream), new Inflater(true));
        }

        OutputStream encode(OutputStream outputStream, Object obj) {
            return new DeflaterOutputStream(outputStream, new Deflater(CoderBase.numberOptionOrDefault(obj, 9), true));
        }
    }

    private static class DummyByteAddingInputStream extends FilterInputStream {
        private boolean addDummyByte;

        private DummyByteAddingInputStream(InputStream inputStream) {
            super(inputStream);
            this.addDummyByte = true;
        }

        public int read() throws IOException {
            int read = super.read();
            if (read != -1 || !this.addDummyByte) {
                return read;
            }
            this.addDummyByte = false;
            return 0;
        }

        public int read(byte[] bArr, int i, int i2) throws IOException {
            i2 = super.read(bArr, i, i2);
            if (i2 != -1 || !this.addDummyByte) {
                return i2;
            }
            this.addDummyByte = false;
            bArr[i] = (byte) 0;
            return 1;
        }
    }

    static class LZMADecoder extends CoderBase {
        LZMADecoder() {
            super(new Class[0]);
        }

        InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
            bArr = coder.properties;
            byte b = bArr[0];
            int i = 1;
            long j = (long) bArr[1];
            while (i < 4) {
                int i2 = i + 1;
                j |= (((long) coder.properties[i2]) & 255) << (i * 8);
                i = i2;
            }
            if (j <= 2147483632) {
                return new LZMAInputStream(inputStream, -1, b, (int) j);
            }
            throw new IOException("Dictionary larger than 4GiB maximum size");
        }
    }

    Coders() {
    }

    static CoderBase findByMethod(SevenZMethod sevenZMethod) {
        return (CoderBase) CODER_MAP.get(sevenZMethod);
    }

    static InputStream addDecoder(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
        CoderBase findByMethod = findByMethod(SevenZMethod.byId(coder.decompressionMethodId));
        if (findByMethod != null) {
            return findByMethod.decode(inputStream, coder, bArr);
        }
        bArr = new StringBuilder();
        bArr.append("Unsupported compression method ");
        bArr.append(Arrays.toString(coder.decompressionMethodId));
        throw new IOException(bArr.toString());
    }

    static OutputStream addEncoder(OutputStream outputStream, SevenZMethod sevenZMethod, Object obj) throws IOException {
        CoderBase findByMethod = findByMethod(sevenZMethod);
        if (findByMethod != null) {
            return findByMethod.encode(outputStream, obj);
        }
        obj = new StringBuilder();
        obj.append("Unsupported compression method ");
        obj.append(sevenZMethod);
        throw new IOException(obj.toString());
    }
}
