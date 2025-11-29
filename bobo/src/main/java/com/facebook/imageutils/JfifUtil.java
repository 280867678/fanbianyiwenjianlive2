package com.facebook.imageutils;

import com.facebook.common.internal.Preconditions;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.objectweb.asm.Opcodes;

public class JfifUtil {
    public static final int APP1_EXIF_MAGIC = 1165519206;
    public static final int MARKER_APP1 = 225;
    public static final int MARKER_EOI = 217;
    public static final int MARKER_ESCAPE_BYTE = 0;
    public static final int MARKER_FIRST_BYTE = 255;
    public static final int MARKER_RST0 = 208;
    public static final int MARKER_RST7 = 215;
    public static final int MARKER_SOFn = 192;
    public static final int MARKER_SOI = 216;
    public static final int MARKER_SOS = 218;
    public static final int MARKER_TEM = 1;

    private static boolean isSOFn(int i) {
        switch (i) {
            case 192:
            case Opcodes.INSTANCEOF /*{ENCODED_INT: 193}*/:
            case Opcodes.MONITORENTER /*{ENCODED_INT: 194}*/:
            case Opcodes.MONITOREXIT /*{ENCODED_INT: 195}*/:
            case Opcodes.MULTIANEWARRAY /*{ENCODED_INT: 197}*/:
            case Opcodes.IFNULL /*{ENCODED_INT: 198}*/:
            case Opcodes.IFNONNULL /*{ENCODED_INT: 199}*/:
            case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /*{ENCODED_INT: 201}*/:
            case TbsListener.ErrorCode.APK_PATH_ERROR /*{ENCODED_INT: 202}*/:
            case TbsListener.ErrorCode.APK_VERSION_ERROR /*{ENCODED_INT: 203}*/:
            case TbsListener.ErrorCode.UNZIP_DIR_ERROR /*{ENCODED_INT: 205}*/:
            case TbsListener.ErrorCode.UNZIP_IO_ERROR /*{ENCODED_INT: 206}*/:
            case TbsListener.ErrorCode.UNZIP_OTHER_ERROR /*{ENCODED_INT: 207}*/:
                return true;
            case 196:
            case 200:
            case TbsListener.ErrorCode.APK_INVALID /*{ENCODED_INT: 204}*/:
            default:
                return false;
        }
    }

    private JfifUtil() {
    }

    public static int getAutoRotateAngleFromOrientation(int i) {
        return TiffUtil.getAutoRotateAngleFromOrientation(i);
    }

    public static int getOrientation(byte[] bArr) {
        return getOrientation(new ByteArrayInputStream(bArr));
    }

    public static int getOrientation(InputStream inputStream) {
        try {
            int moveToAPP1EXIF = moveToAPP1EXIF(inputStream);
            if (moveToAPP1EXIF == 0) {
                return 0;
            }
            return TiffUtil.readOrientationFromTIFF(inputStream, moveToAPP1EXIF);
        } catch (IOException unused) {
            return 0;
        }
    }

    public static boolean moveToMarker(InputStream inputStream, int i) throws IOException {
        Preconditions.checkNotNull(inputStream);
        while (StreamProcessor.readPackedInt(inputStream, 1, false) == 255) {
            int i2 = 255;
            while (i2 == 255) {
                i2 = StreamProcessor.readPackedInt(inputStream, 1, false);
            }
            if ((i != 192 || !isSOFn(i2)) && i2 != i) {
                if (!(i2 == 216 || i2 == 1)) {
                    if (i2 == 217 || i2 == 218) {
                        break;
                    }
                    inputStream.skip((long) (StreamProcessor.readPackedInt(inputStream, 2, false) - 2));
                }
            } else {
                return true;
            }
        }
        return false;
    }

    private static int moveToAPP1EXIF(InputStream inputStream) throws IOException {
        int readPackedInt;
        if (moveToMarker(inputStream, 225) && (readPackedInt = StreamProcessor.readPackedInt(inputStream, 2, false) - 2) > 6) {
            int readPackedInt2 = StreamProcessor.readPackedInt(inputStream, 4, false);
            int readPackedInt3 = StreamProcessor.readPackedInt(inputStream, 2, false);
            int i = (readPackedInt - 4) - 2;
            if (readPackedInt2 == 1165519206 && readPackedInt3 == 0) {
                return i;
            }
            return 0;
        }
        return 0;
    }
}
