package com.yalantis.ucrop.util;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class ImageHeaderParser {
    private static final int EXIF_MAGIC_NUMBER = 65496;
    private static final int EXIF_SEGMENT_TYPE = 225;
    private static final int INTEL_TIFF_MAGIC_NUMBER = 18761;
    private static final String JPEG_EXIF_SEGMENT_PREAMBLE = "Exif\u0000\u0000";
    private static final int MARKER_EOI = 217;
    private static final int MOTOROLA_TIFF_MAGIC_NUMBER = 19789;
    private static final int ORIENTATION_TAG_TYPE = 274;
    private static final int SEGMENT_SOS = 218;
    private static final int SEGMENT_START_ID = 255;
    private static final String TAG = "ImageHeaderParser";
    public static final int UNKNOWN_ORIENTATION = -1;
    private final Reader reader;
    private static final byte[] JPEG_EXIF_SEGMENT_PREAMBLE_BYTES = m5307("廸\ue2af튉ﾙ庽\ue2d7").intern().getBytes(Charset.forName(m5307("廨\ue283튦ￒ庅").intern()));
    private static final int[] BYTES_PER_FORMAT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RandomAccessReader {
        private final ByteBuffer data;

        public RandomAccessReader(byte[] bArr, int i2) {
            this.data = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i2);
        }

        /* renamed from: ٌٍٍٍٍٍََُُُِِِْٖٜٕٖٕٟٜٜٕٗٛٞٗٙ٘٘ٝٞٝٔٗٔٔٔٚ  reason: not valid java name and contains not printable characters */
        private static String m5308(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19751));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37577));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35426));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍَُِِّٕٜٟٖٟٖٟٟٜٜٟٝٙٚٞٓٙ٘ٙٛٛٚٚٝٙٓٙٓٛ  reason: not valid java name and contains not printable characters */
        private static int m5309(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & 255;
            iArr[2] = (i2 >> 16) & 255;
            iArr[1] = (i2 >> 8) & 255;
            iArr[0] = i2 & 255;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 516595912;
            }
            return (iArr[0] & 255) | ((iArr[1] & 255) << 8) | ((iArr[2] & 255) << 16) | ((iArr[3] & 255) << 24);
        }

        public short getInt16(int i2) {
            return this.data.getShort(i2);
        }

        public int getInt32(int i2) {
            return this.data.getInt(i2);
        }

        public int length() {
            return this.data.remaining();
        }

        public void order(ByteOrder byteOrder) {
            this.data.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Reader {
        /* renamed from: ًًًٌٍَِِِّّّّْْٕٖٕٟٟٜٟ٘ٞٙٓٓٓ٘ٝ٘ٗٗٞٗٗٓٗٓٓ  reason: not valid java name and contains not printable characters */
        private static int m5310(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & 255;
            iArr[2] = (i2 >> 16) & 255;
            iArr[1] = (i2 >> 8) & 255;
            iArr[0] = i2 & 255;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1534486468;
            }
            return (iArr[0] & 255) | ((iArr[1] & 255) << 8) | ((iArr[2] & 255) << 16) | ((iArr[3] & 255) << 24);
        }

        /* renamed from: ًًًًٍََُِِِّّّْْْٕٜٟٟٜٟٟٟٟٞ٘ٚٞٔٓٔٙٝٞٓٞٚ٘  reason: not valid java name and contains not printable characters */
        private static String m5311(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40054));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34698));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34224));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        int getUInt16() throws IOException;

        short getUInt8() throws IOException;

        int read(byte[] bArr, int i2) throws IOException;

        long skip(long j2) throws IOException;
    }

    /* loaded from: classes.dex */
    private static class StreamReader implements Reader {
        private final InputStream is;

        public StreamReader(InputStream inputStream) {
            this.is = inputStream;
        }

        /* renamed from: ًٌٍٍٍٍٍَََُِّّْْْٟٜٕٕٜٕٜٟٟٛ٘ٞ٘ٔٞٞٞٗٗٙ٘ٝٙ  reason: not valid java name and contains not printable characters */
        private static String m5312(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55717));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44295));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50683));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍََََُُُِِّّّّٖٖٕٖٕٜٟٟٖٕٗٔٗٔٔٓٗ٘ٓٗٓٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m5313(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & 255;
            iArr[2] = (i2 >> 16) & 255;
            iArr[1] = (i2 >> 8) & 255;
            iArr[0] = i2 & 255;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1619714428;
            }
            return (iArr[0] & 255) | ((iArr[1] & 255) << 8) | ((iArr[2] & 255) << 16) | ((iArr[3] & 255) << 24);
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public int getUInt16() throws IOException {
            return ((this.is.read() << 8) & 65280) | (this.is.read() & 255);
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public short getUInt8() throws IOException {
            return (short) (this.is.read() & 255);
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public int read(byte[] bArr, int i2) throws IOException {
            int i3 = i2;
            while (i3 > 0) {
                int read = this.is.read(bArr, i2 - i3, i3);
                if (read == -1) {
                    break;
                }
                i3 -= read;
            }
            return i2 - i3;
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public long skip(long j2) throws IOException {
            if (j2 < 0) {
                return 0L;
            }
            long j3 = j2;
            while (j3 > 0) {
                long skip = this.is.skip(j3);
                if (skip <= 0) {
                    if (this.is.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j3 -= skip;
            }
            return j2 - j3;
        }
    }

    public ImageHeaderParser(InputStream inputStream) {
        this.reader = new StreamReader(inputStream);
    }

    private static int calcTagOffset(int i2, int i3) {
        return i2 + 2 + (i3 * 12);
    }

    public static void copyExif(ExifInterface exifInterface, int i2, int i3, String str) {
        String[] strArr = {m5307("廻\ue299튕ﾒ廟\ue2b2튒").intern(), m5307("廹\ue2b6튔ﾚ廩\ue2be튍ﾚ").intern(), m5307("廹\ue2b6튔ﾚ廩\ue2be튍ﾚ廹\ue2be튇ﾖ廉\ue2be튚ﾚ廙").intern(), m5307("廸\ue2af튐ﾐ廎\ue2a2튒ﾚ廩\ue2be튍ﾚ").intern(), m5307("廻\ue2bb튁ﾌ廕").intern(), m5307("廻\ue2b8튃ﾞ廑\ue29b튅ﾑ廚\ue2a3튈").intern(), m5307("建\ue287튳ﾾ廑\ue2a3튉ﾋ廈\ue2b3튅").intern(), m5307("建\ue287튳ﾾ廑\ue2a3튉ﾋ廈\ue2b3튅ﾭ廘\ue2b1").intern(), m5307("建\ue287튳ﾻ廜\ue2a3튅ﾬ廉\ue2b6튍ﾏ").intern(), m5307("建\ue287튳ﾳ廜\ue2a3튉ﾋ廈\ue2b3튅").intern(), m5307("建\ue287튳ﾳ廜\ue2a3튉ﾋ廈\ue2b3튅ﾭ廘\ue2b1").intern(), m5307("建\ue287튳ﾳ廒\ue2b9튇ﾖ廉\ue2a2튄ﾚ").intern(), m5307("建\ue287튳ﾳ廒\ue2b9튇ﾖ廉\ue2a2튄ﾚ廯\ue2b2튆").intern(), m5307("建\ue287튳ﾯ廏\ue2b8튃ﾚ廎\ue2a4튉ﾑ廚\ue29a튅ﾋ廕\ue2b8튄").intern(), m5307("建\ue287튳ﾫ廔\ue2ba튅ﾬ廉\ue2b6튍ﾏ").intern(), m5307("廴\ue284튯ﾬ廍\ue2b2튅ﾛ廯\ue2b6튔ﾖ廓\ue2b0튓").intern(), m5307("廰\ue2b6튋ﾚ").intern(), m5307("廰\ue2b8튄ﾚ廑").intern(), m5307("廮\ue2a2튂ﾬ廘\ue2b4튴ﾖ廐\ue2b2").intern(), m5307("廮\ue2a2튂ﾬ廘\ue2b4튴ﾖ廐\ue2b2튤ﾖ廚\ue2be튔ﾖ廇\ue2b2튄").intern(), m5307("廮\ue2a2튂ﾬ廘\ue2b4튴ﾖ廐\ue2b2튯ﾍ廔\ue2b0튉ﾑ廜\ue2bb").intern(), m5307("廪\ue2bf튉ﾋ廘\ue295튁ﾓ廜\ue2b9튃ﾚ").intern()};
        try {
            ExifInterface exifInterface2 = new ExifInterface(str);
            for (String str2 : strArr) {
                String attribute = exifInterface.getAttribute(str2);
                if (!TextUtils.isEmpty(attribute)) {
                    exifInterface2.setAttribute(str2, attribute);
                }
            }
            exifInterface2.setAttribute(m5307("廴\ue2ba튁ﾘ廘\ue280튉ﾛ廉\ue2bf").intern(), String.valueOf(i2));
            exifInterface2.setAttribute(m5307("廴\ue2ba튁ﾘ廘\ue29b튅ﾑ廚\ue2a3튈").intern(), String.valueOf(i3));
            exifInterface2.setAttribute(m5307("廲\ue2a5튉ﾚ廓\ue2a3튁ﾋ廔\ue2b8튎").intern(), m5307("庍").intern());
            exifInterface2.saveAttributes();
        } catch (IOException e2) {
            Log.d(m5307("廴\ue2ba튁ﾘ廘\ue29f튅ﾞ廙\ue2b2튒ﾯ廜\ue2a5튓ﾚ廏").intern(), e2.getMessage());
        }
    }

    private static boolean handles(int i2) {
        return (i2 & EXIF_MAGIC_NUMBER) == EXIF_MAGIC_NUMBER || i2 == MOTOROLA_TIFF_MAGIC_NUMBER || i2 == INTEL_TIFF_MAGIC_NUMBER;
    }

    private boolean hasJpegExifPreamble(byte[] bArr, int i2) {
        boolean z = bArr != null && i2 > JPEG_EXIF_SEGMENT_PREAMBLE_BYTES.length;
        if (!z) {
            return z;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = JPEG_EXIF_SEGMENT_PREAMBLE_BYTES;
            if (i3 >= bArr2.length) {
                return z;
            }
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    private int moveToExifSegmentAndGetLength() throws IOException {
        String intern;
        short uInt8;
        int uInt16;
        long j2;
        long skip;
        do {
            short uInt82 = this.reader.getUInt8();
            intern = m5307("廴\ue2ba튁ﾘ廘\ue29f튅ﾞ廙\ue2b2튒ﾯ廜\ue2a5튓ﾚ廏").intern();
            if (uInt82 != 255) {
                if (Log.isLoggable(intern, 3)) {
                    Log.d(intern, m5307("廨\ue2b9튋ﾑ廒\ue2a0튎\uffdf廎\ue2b2튇ﾒ廘\ue2b9튔ﾶ廙\ue2ea").intern() + ((int) uInt82));
                }
                return -1;
            }
            uInt8 = this.reader.getUInt8();
            if (uInt8 == SEGMENT_SOS) {
                return -1;
            }
            if (uInt8 == MARKER_EOI) {
                if (Log.isLoggable(intern, 3)) {
                    Log.d(intern, m5307("廻\ue2b8튕ﾑ廙\ue2f7튭ﾾ廯\ue29c튥ﾭ廢\ue292튯ﾶ庝\ue2be튎\uffdf廘\ue2af튉ﾙ庝\ue2a4튅ﾘ廐\ue2b2튎ﾋ").intern());
                }
                return -1;
            }
            uInt16 = this.reader.getUInt16() - 2;
            if (uInt8 == EXIF_SEGMENT_TYPE) {
                return uInt16;
            }
            j2 = uInt16;
            skip = this.reader.skip(j2);
        } while (skip == j2);
        if (Log.isLoggable(intern, 3)) {
            Log.d(intern, m5307("廨\ue2b9튁ﾝ廑\ue2b2틀ﾋ廒\ue2f7튓ﾔ廔\ue2a7틀ﾚ廓\ue2b8튕ﾘ廕\ue2f7튄ﾞ廉\ue2b6틌\uffdf廉\ue2ae튐ﾚ庇\ue2f7").intern() + ((int) uInt8) + m5307("庑\ue2f7튗ﾞ廓\ue2a3튅ﾛ庝\ue2a3튏\uffdf廎\ue2bc튉ﾏ庇\ue2f7").intern() + uInt16 + m5307("庑\ue2f7튂ﾊ廉\ue2f7튁ﾜ廉\ue2a2튁ﾓ廑\ue2ae틀ﾌ廖\ue2be튐ﾏ廘\ue2b3틚\uffdf").intern() + skip);
        }
        return -1;
    }

    private int parseExifSegment(byte[] bArr, int i2) throws IOException {
        int read = this.reader.read(bArr, i2);
        String intern = m5307("廴\ue2ba튁ﾘ廘\ue29f튅ﾞ廙\ue2b2튒ﾯ廜\ue2a5튓ﾚ廏").intern();
        if (read != i2) {
            if (Log.isLoggable(intern, 3)) {
                Log.d(intern, m5307("廨\ue2b9튁ﾝ廑\ue2b2틀ﾋ廒\ue2f7튒ﾚ廜\ue2b3틀ﾚ廅\ue2be튆\uffdf廎\ue2b2튇ﾒ廘\ue2b9튔\uffdf廙\ue2b6튔ﾞ庑\ue2f7튌ﾚ廓\ue2b0튔ﾗ庇\ue2f7").intern() + i2 + m5307("庑\ue2f7튁ﾜ廉\ue2a2튁ﾓ廑\ue2ae틀ﾍ廘\ue2b6튄ￅ庝").intern() + read);
            }
            return -1;
        } else if (hasJpegExifPreamble(bArr, i2)) {
            return parseExifSegment(new RandomAccessReader(bArr, i2));
        } else {
            if (Log.isLoggable(intern, 3)) {
                Log.d(intern, m5307("廰\ue2be튓ﾌ廔\ue2b9튇\uffdf廗\ue2a7튅ﾘ庝\ue2b2튘ﾖ廛\ue2f7튐ﾍ廘\ue2b6튍ﾝ廑\ue2b2").intern());
            }
            return -1;
        }
    }

    /* renamed from: ًًًٌٌٌٍََُُِِْْْْٖٜٖٖٕٚٓٔٛٗٞٝٝٙٔٚٛٝٓٙ٘ٛٛ  reason: not valid java name and contains not printable characters */
    private static int m5306(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & 255;
        iArr[2] = (i2 >> 16) & 255;
        iArr[1] = (i2 >> 8) & 255;
        iArr[0] = i2 & 255;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1546518767);
        }
        return (iArr[0] & 255) | ((iArr[1] & 255) << 8) | ((iArr[2] & 255) << 16) | ((iArr[3] & 255) << 24);
    }

    /* renamed from: ٌٌٍٍٍٍَُُُُّْْْٜٟٜٕٕٕٖٜٕٖٞٙٛٙ٘٘ٞٚٚ٘ٓٙٞٛٔ  reason: not valid java name and contains not printable characters */
    private static String m5307(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24253));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58071));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53984));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int getOrientation() throws IOException {
        int uInt16 = this.reader.getUInt16();
        boolean handles = handles(uInt16);
        String intern = m5307("廴\ue2ba튁ﾘ廘\ue29f튅ﾞ廙\ue2b2튒ﾯ廜\ue2a5튓ﾚ廏").intern();
        if (!handles) {
            if (Log.isLoggable(intern, 3)) {
                Log.d(intern, m5307("廭\ue2b6튒ﾌ廘\ue2a5틀ﾛ廒\ue2b2튓ﾑ庚\ue2a3틀ﾗ廜\ue2b9튄ﾓ廘\ue2f7튍ﾞ廚\ue2be튃\uffdf廓\ue2a2튍ﾝ廘\ue2a5틚\uffdf").intern() + uInt16);
            }
            return -1;
        }
        int moveToExifSegmentAndGetLength = moveToExifSegmentAndGetLength();
        if (moveToExifSegmentAndGetLength != -1) {
            return parseExifSegment(new byte[moveToExifSegmentAndGetLength], moveToExifSegmentAndGetLength);
        }
        if (Log.isLoggable(intern, 3)) {
            Log.d(intern, m5307("廻\ue2b6튉ﾓ廘\ue2b3틀ﾋ廒\ue2f7튐ﾞ廏\ue2a4튅\uffdf廘\ue2af튉ﾙ庝\ue2a4튅ﾘ廐\ue2b2튎ﾋ庝\ue2bb튅ﾑ廚\ue2a3튈ￓ庝\ue2b8튒\uffdf廘\ue2af튉ﾙ庝\ue2a4튅ﾘ廐\ue2b2튎ﾋ庝\ue2b9튏ﾋ庝\ue2b1튏ﾊ廓\ue2b3").intern());
        }
        return -1;
    }

    private static int parseExifSegment(RandomAccessReader randomAccessReader) {
        ByteOrder byteOrder;
        short int16 = randomAccessReader.getInt16(6);
        String intern = m5307("廴\ue2ba튁ﾘ廘\ue29f튅ﾞ廙\ue2b2튒ﾯ廜\ue2a5튓ﾚ廏").intern();
        if (int16 == MOTOROLA_TIFF_MAGIC_NUMBER) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (int16 == INTEL_TIFF_MAGIC_NUMBER) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable(intern, 3)) {
                Log.d(intern, m5307("廨\ue2b9튋ﾑ廒\ue2a0튎\uffdf廘\ue2b9튄ﾖ廜\ue2b9튎ﾚ廎\ue2a4틀ￂ庝").intern() + ((int) int16));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        randomAccessReader.order(byteOrder);
        int int32 = randomAccessReader.getInt32(10) + 6;
        short int162 = randomAccessReader.getInt16(int32);
        for (int i2 = 0; i2 < int162; i2++) {
            int calcTagOffset = calcTagOffset(int32, i2);
            short int163 = randomAccessReader.getInt16(calcTagOffset);
            if (int163 == ORIENTATION_TAG_TYPE) {
                short int164 = randomAccessReader.getInt16(calcTagOffset + 2);
                if (int164 >= 1 && int164 <= 12) {
                    int int322 = randomAccessReader.getInt32(calcTagOffset + 4);
                    if (int322 >= 0) {
                        boolean isLoggable = Log.isLoggable(intern, 3);
                        String intern2 = m5307("庝\ue2a3튁ﾘ廩\ue2ae튐ﾚ庀").intern();
                        if (isLoggable) {
                            Log.d(intern, m5307("建\ue2b8튔\uffdf廉\ue2b6튇ﾶ廓\ue2b3튅ﾇ庀").intern() + i2 + intern2 + ((int) int163) + m5307("庝\ue2b1튏ﾍ廐\ue2b6튔ﾼ廒\ue2b3튅ￂ").intern() + ((int) int164) + m5307("庝\ue2b4튏ﾒ廍\ue2b8튎ﾚ廓\ue2a3튣ﾐ廈\ue2b9튔ￂ").intern() + int322);
                        }
                        int i3 = int322 + BYTES_PER_FORMAT[int164];
                        if (i3 <= 4) {
                            int i4 = calcTagOffset + 8;
                            if (i4 < 0 || i4 > randomAccessReader.length()) {
                                if (Log.isLoggable(intern, 3)) {
                                    Log.d(intern, m5307("廴\ue2bb튌ﾚ廚\ue2b6튌\uffdf廉\ue2b6튇ﾩ廜\ue2bb튕ﾚ廲\ue2b1튆ﾌ廘\ue2a3틝").intern() + i4 + intern2 + ((int) int163));
                                }
                            } else if (i3 >= 0 && i3 + i4 <= randomAccessReader.length()) {
                                return randomAccessReader.getInt16(i4);
                            } else {
                                if (Log.isLoggable(intern, 3)) {
                                    Log.d(intern, m5307("廴\ue2bb튌ﾚ廚\ue2b6튌\uffdf廓\ue2a2튍ﾝ廘\ue2a5틀ﾐ廛\ue2f7튂ﾆ廉\ue2b2튓\uffdf廛\ue2b8튒\uffdf廩\ue29e틀ﾋ廜\ue2b0틀ﾛ廜\ue2a3튁\uffdf廉\ue2b6튇ﾫ廄\ue2a7튅ￂ").intern() + ((int) int163));
                                }
                            }
                        } else if (Log.isLoggable(intern, 3)) {
                            Log.d(intern, m5307("建\ue2b8튔\uffdf廟\ue2ae튔ﾚ庝\ue2b4튏ﾊ廓\ue2a3틀\uffc1庝\ue2e3틌\uffdf廓\ue2b8튔\uffdf廒\ue2a5튉ﾚ廓\ue2a3튁ﾋ廔\ue2b8튎ￓ庝\ue2b4튏ﾑ廉\ue2be튎ﾊ廔\ue2b9튇ￓ庝\ue2b1튏ﾍ廐\ue2b6튔ﾼ廒\ue2b3튅ￂ").intern() + ((int) int164));
                        }
                    } else if (Log.isLoggable(intern, 3)) {
                        Log.d(intern, m5307("廳\ue2b2튇ﾞ廉\ue2be튖ﾚ庝\ue2a3튉ﾙ廛\ue2f7튃ﾐ廐\ue2a7튏ﾑ廘\ue2b9튔\uffdf廞\ue2b8튕ﾑ廉").intern());
                    }
                } else if (Log.isLoggable(intern, 3)) {
                    Log.d(intern, m5307("建\ue2b8튔\uffdf廔\ue2b9튖ﾞ廑\ue2be튄\uffdf廛\ue2b8튒ﾒ廜\ue2a3틀ﾜ廒\ue2b3튅\uffdf庀\ue2f7").intern() + ((int) int164));
                }
            }
        }
        return -1;
    }
}
