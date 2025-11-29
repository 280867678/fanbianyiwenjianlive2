package org.apache.commons.compress.archivers.sevenz;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.tukaani.xz.FinishableWrapperOutputStream;
import org.tukaani.xz.LZMA2InputStream;
import org.tukaani.xz.LZMA2Options;

class LZMA2Decoder extends CoderBase {
    LZMA2Decoder() {
        super(LZMA2Options.class, Number.class);
    }

    InputStream decode(InputStream inputStream, Coder coder, byte[] bArr) throws IOException {
        try {
            return new LZMA2InputStream(inputStream, getDictionarySize(coder));
        } catch (InputStream inputStream2) {
            throw new IOException(inputStream2.getMessage());
        }
    }

    OutputStream encode(OutputStream outputStream, Object obj) throws IOException {
        return getOptions(obj).getOutputStream(new FinishableWrapperOutputStream(outputStream));
    }

    byte[] getOptionsAsProperties(Object obj) {
        obj = getDictSize(obj);
        int numberOfLeadingZeros = Integer.numberOfLeadingZeros(obj);
        byte[] bArr = new byte[1];
        bArr[0] = (byte) (((19 - numberOfLeadingZeros) * 2) + ((obj >>> (30 - numberOfLeadingZeros)) - 2));
        return bArr;
    }

    Object getOptionsFromCoder(Coder coder, InputStream inputStream) {
        return Integer.valueOf(getDictionarySize(coder));
    }

    private int getDictSize(Object obj) {
        if (obj instanceof LZMA2Options) {
            return ((LZMA2Options) obj).getDictSize();
        }
        return numberOptionOrDefault(obj);
    }

    private int getDictionarySize(Coder coder) throws IllegalArgumentException {
        coder = coder.properties[0] & 255;
        if ((coder & -64) != 0) {
            throw new IllegalArgumentException("Unsupported LZMA2 property bits");
        } else if (coder > 40) {
            throw new IllegalArgumentException("Dictionary larger than 4GiB maximum size");
        } else if (coder == 40) {
            return -1;
        } else {
            return ((coder & 1) | 2) << ((coder / 2) + 11);
        }
    }

    private LZMA2Options getOptions(Object obj) throws IOException {
        if (obj instanceof LZMA2Options) {
            return (LZMA2Options) obj;
        }
        LZMA2Options lZMA2Options = new LZMA2Options();
        lZMA2Options.setDictSize(numberOptionOrDefault(obj));
        return lZMA2Options;
    }

    private int numberOptionOrDefault(Object obj) {
        return CoderBase.numberOptionOrDefault(obj, 8388608);
    }
}
