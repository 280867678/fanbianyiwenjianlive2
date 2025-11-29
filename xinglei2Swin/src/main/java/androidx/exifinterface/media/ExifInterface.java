package androidx.exifinterface.media;

import android.content.res.AssetManager.AssetInputStream;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build.VERSION;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.pack.signing.ApkSignerV2;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.eclipse.jetty.http.HttpTokens;

public class ExifInterface {
    public static final short ALTITUDE_ABOVE_SEA_LEVEL = (short) 0;
    public static final short ALTITUDE_BELOW_SEA_LEVEL = (short) 1;
    static final Charset ASCII = Charset.forName("US-ASCII");
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_1 = new int[]{4};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_2 = new int[]{8};
    public static final int[] BITS_PER_SAMPLE_RGB = new int[]{8, 8, 8};
    static final short BYTE_ALIGN_II = (short) 18761;
    static final short BYTE_ALIGN_MM = (short) 19789;
    public static final int COLOR_SPACE_S_RGB = 1;
    public static final int COLOR_SPACE_UNCALIBRATED = 65535;
    public static final short CONTRAST_HARD = (short) 2;
    public static final short CONTRAST_NORMAL = (short) 0;
    public static final short CONTRAST_SOFT = (short) 1;
    public static final int DATA_DEFLATE_ZIP = 8;
    public static final int DATA_HUFFMAN_COMPRESSED = 2;
    public static final int DATA_JPEG = 6;
    public static final int DATA_JPEG_COMPRESSED = 7;
    public static final int DATA_LOSSY_JPEG = 34892;
    public static final int DATA_PACK_BITS_COMPRESSED = 32773;
    public static final int DATA_UNCOMPRESSED = 1;
    private static final Pattern DATETIME_PRIMARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final Pattern DATETIME_SECONDARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final int DATETIME_VALUE_STRING_LENGTH = 19;
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    static final byte[] EXIF_ASCII_PREFIX = new byte[]{(byte) 65, TarConstants.LF_GNUTYPE_SPARSE, (byte) 67, (byte) 73, (byte) 73, (byte) 0, (byte) 0, (byte) 0};
    private static final ExifTag[] EXIF_POINTER_TAGS = new ExifTag[]{new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new ExifTag(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 1), new ExifTag(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 1)};
    static final ExifTag[][] EXIF_TAGS;
    public static final short EXPOSURE_MODE_AUTO = (short) 0;
    public static final short EXPOSURE_MODE_AUTO_BRACKET = (short) 2;
    public static final short EXPOSURE_MODE_MANUAL = (short) 1;
    public static final short EXPOSURE_PROGRAM_ACTION = (short) 6;
    public static final short EXPOSURE_PROGRAM_APERTURE_PRIORITY = (short) 3;
    public static final short EXPOSURE_PROGRAM_CREATIVE = (short) 5;
    public static final short EXPOSURE_PROGRAM_LANDSCAPE_MODE = (short) 8;
    public static final short EXPOSURE_PROGRAM_MANUAL = (short) 1;
    public static final short EXPOSURE_PROGRAM_NORMAL = (short) 2;
    public static final short EXPOSURE_PROGRAM_NOT_DEFINED = (short) 0;
    public static final short EXPOSURE_PROGRAM_PORTRAIT_MODE = (short) 7;
    public static final short EXPOSURE_PROGRAM_SHUTTER_PRIORITY = (short) 4;
    public static final short FILE_SOURCE_DSC = (short) 3;
    public static final short FILE_SOURCE_OTHER = (short) 0;
    public static final short FILE_SOURCE_REFLEX_SCANNER = (short) 2;
    public static final short FILE_SOURCE_TRANSPARENT_SCANNER = (short) 1;
    public static final short FLAG_FLASH_FIRED = (short) 1;
    public static final short FLAG_FLASH_MODE_AUTO = (short) 24;
    public static final short FLAG_FLASH_MODE_COMPULSORY_FIRING = (short) 8;
    public static final short FLAG_FLASH_MODE_COMPULSORY_SUPPRESSION = (short) 16;
    public static final short FLAG_FLASH_NO_FLASH_FUNCTION = (short) 32;
    public static final short FLAG_FLASH_RED_EYE_SUPPORTED = (short) 64;
    public static final short FLAG_FLASH_RETURN_LIGHT_DETECTED = (short) 6;
    public static final short FLAG_FLASH_RETURN_LIGHT_NOT_DETECTED = (short) 4;
    private static final List<Integer> FLIPPED_ROTATION_ORDER;
    public static final short FORMAT_CHUNKY = (short) 1;
    public static final short FORMAT_PLANAR = (short) 2;
    public static final short GAIN_CONTROL_HIGH_GAIN_DOWN = (short) 4;
    public static final short GAIN_CONTROL_HIGH_GAIN_UP = (short) 2;
    public static final short GAIN_CONTROL_LOW_GAIN_DOWN = (short) 3;
    public static final short GAIN_CONTROL_LOW_GAIN_UP = (short) 1;
    public static final short GAIN_CONTROL_NONE = (short) 0;
    public static final String GPS_DIRECTION_MAGNETIC = "M";
    public static final String GPS_DIRECTION_TRUE = "T";
    public static final String GPS_DISTANCE_KILOMETERS = "K";
    public static final String GPS_DISTANCE_MILES = "M";
    public static final String GPS_DISTANCE_NAUTICAL_MILES = "N";
    public static final String GPS_MEASUREMENT_2D = "2";
    public static final String GPS_MEASUREMENT_3D = "3";
    public static final short GPS_MEASUREMENT_DIFFERENTIAL_CORRECTED = (short) 1;
    public static final String GPS_MEASUREMENT_INTERRUPTED = "V";
    public static final String GPS_MEASUREMENT_IN_PROGRESS = "A";
    public static final short GPS_MEASUREMENT_NO_DIFFERENTIAL = (short) 0;
    public static final String GPS_SPEED_KILOMETERS_PER_HOUR = "K";
    public static final String GPS_SPEED_KNOTS = "N";
    public static final String GPS_SPEED_MILES_PER_HOUR = "M";
    private static final Pattern GPS_TIMESTAMP_PATTERN = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final byte[] HEIF_BRAND_HEIC = new byte[]{(byte) 104, (byte) 101, (byte) 105, (byte) 99};
    private static final byte[] HEIF_BRAND_MIF1 = new byte[]{(byte) 109, (byte) 105, (byte) 102, (byte) 49};
    private static final byte[] HEIF_TYPE_FTYP = new byte[]{(byte) 102, (byte) 116, (byte) 121, (byte) 112};
    static final byte[] IDENTIFIER_EXIF_APP1 = "Exif\u0000\u0000".getBytes(ASCII);
    private static final byte[] IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(ASCII);
    private static final ExifTag[] IFD_EXIF_TAGS = new ExifTag[]{new ExifTag(TAG_EXPOSURE_TIME, 33434, 5), new ExifTag(TAG_F_NUMBER, 33437, 5), new ExifTag(TAG_EXPOSURE_PROGRAM, 34850, 3), new ExifTag(TAG_SPECTRAL_SENSITIVITY, 34852, 2), new ExifTag(TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new ExifTag(TAG_OECF, 34856, 7), new ExifTag(TAG_SENSITIVITY_TYPE, 34864, 3), new ExifTag(TAG_STANDARD_OUTPUT_SENSITIVITY, 34865, 4), new ExifTag(TAG_RECOMMENDED_EXPOSURE_INDEX, 34866, 4), new ExifTag(TAG_ISO_SPEED, 34867, 4), new ExifTag(TAG_ISO_SPEED_LATITUDE_YYY, 34868, 4), new ExifTag(TAG_ISO_SPEED_LATITUDE_ZZZ, 34869, 4), new ExifTag(TAG_EXIF_VERSION, CpioConstants.C_ISNWK, 2), new ExifTag(TAG_DATETIME_ORIGINAL, 36867, 2), new ExifTag(TAG_DATETIME_DIGITIZED, 36868, 2), new ExifTag(TAG_OFFSET_TIME, 36880, 2), new ExifTag(TAG_OFFSET_TIME_ORIGINAL, 36881, 2), new ExifTag(TAG_OFFSET_TIME_DIGITIZED, 36882, 2), new ExifTag(TAG_COMPONENTS_CONFIGURATION, 37121, 7), new ExifTag(TAG_COMPRESSED_BITS_PER_PIXEL, 37122, 5), new ExifTag(TAG_SHUTTER_SPEED_VALUE, 37377, 10), new ExifTag(TAG_APERTURE_VALUE, 37378, 5), new ExifTag(TAG_BRIGHTNESS_VALUE, 37379, 10), new ExifTag(TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new ExifTag(TAG_MAX_APERTURE_VALUE, 37381, 5), new ExifTag(TAG_SUBJECT_DISTANCE, 37382, 5), new ExifTag(TAG_METERING_MODE, 37383, 3), new ExifTag(TAG_LIGHT_SOURCE, 37384, 3), new ExifTag(TAG_FLASH, 37385, 3), new ExifTag(TAG_FOCAL_LENGTH, 37386, 5), new ExifTag(TAG_SUBJECT_AREA, 37396, 3), new ExifTag(TAG_MAKER_NOTE, 37500, 7), new ExifTag(TAG_USER_COMMENT, 37510, 7), new ExifTag(TAG_SUBSEC_TIME, 37520, 2), new ExifTag(TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new ExifTag(TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new ExifTag(TAG_FLASHPIX_VERSION, 40960, 7), new ExifTag(TAG_COLOR_SPACE, 40961, 3), new ExifTag(TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new ExifTag(TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new ExifTag(TAG_RELATED_SOUND_FILE, 40964, 2), new ExifTag(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new ExifTag(TAG_FLASH_ENERGY, 41483, 5), new ExifTag(TAG_SPATIAL_FREQUENCY_RESPONSE, 41484, 7), new ExifTag(TAG_FOCAL_PLANE_X_RESOLUTION, 41486, 5), new ExifTag(TAG_FOCAL_PLANE_Y_RESOLUTION, 41487, 5), new ExifTag(TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new ExifTag(TAG_SUBJECT_LOCATION, 41492, 3), new ExifTag(TAG_EXPOSURE_INDEX, 41493, 5), new ExifTag(TAG_SENSING_METHOD, 41495, 3), new ExifTag(TAG_FILE_SOURCE, 41728, 7), new ExifTag(TAG_SCENE_TYPE, 41729, 7), new ExifTag(TAG_CFA_PATTERN, 41730, 7), new ExifTag(TAG_CUSTOM_RENDERED, 41985, 3), new ExifTag(TAG_EXPOSURE_MODE, 41986, 3), new ExifTag(TAG_WHITE_BALANCE, 41987, 3), new ExifTag(TAG_DIGITAL_ZOOM_RATIO, 41988, 5), new ExifTag(TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new ExifTag(TAG_SCENE_CAPTURE_TYPE, 41990, 3), new ExifTag(TAG_GAIN_CONTROL, 41991, 3), new ExifTag(TAG_CONTRAST, 41992, 3), new ExifTag(TAG_SATURATION, 41993, 3), new ExifTag(TAG_SHARPNESS, 41994, 3), new ExifTag(TAG_DEVICE_SETTING_DESCRIPTION, 41995, 7), new ExifTag(TAG_SUBJECT_DISTANCE_RANGE, 41996, 3), new ExifTag(TAG_IMAGE_UNIQUE_ID, 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag(TAG_BODY_SERIAL_NUMBER, 42033, 2), new ExifTag(TAG_LENS_SPECIFICATION, 42034, 5), new ExifTag(TAG_LENS_MAKE, 42035, 2), new ExifTag(TAG_LENS_MODEL, 42036, 2), new ExifTag(TAG_GAMMA, 42240, 5), new ExifTag(TAG_DNG_VERSION, 50706, 1), new ExifTag(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
    private static final int IFD_FORMAT_BYTE = 1;
    static final int[] IFD_FORMAT_BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final int IFD_FORMAT_DOUBLE = 12;
    private static final int IFD_FORMAT_IFD = 13;
    static final String[] IFD_FORMAT_NAMES = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    private static final int IFD_FORMAT_SBYTE = 6;
    private static final int IFD_FORMAT_SINGLE = 11;
    private static final int IFD_FORMAT_SLONG = 9;
    private static final int IFD_FORMAT_SRATIONAL = 10;
    private static final int IFD_FORMAT_SSHORT = 8;
    private static final int IFD_FORMAT_STRING = 2;
    private static final int IFD_FORMAT_ULONG = 4;
    private static final int IFD_FORMAT_UNDEFINED = 7;
    private static final int IFD_FORMAT_URATIONAL = 5;
    private static final int IFD_FORMAT_USHORT = 3;
    private static final ExifTag[] IFD_GPS_TAGS = new ExifTag[]{new ExifTag(TAG_GPS_VERSION_ID, 0, 1), new ExifTag(TAG_GPS_LATITUDE_REF, 1, 2), new ExifTag(TAG_GPS_LATITUDE, 2, 5, 10), new ExifTag(TAG_GPS_LONGITUDE_REF, 3, 2), new ExifTag(TAG_GPS_LONGITUDE, 4, 5, 10), new ExifTag(TAG_GPS_ALTITUDE_REF, 5, 1), new ExifTag(TAG_GPS_ALTITUDE, 6, 5), new ExifTag(TAG_GPS_TIMESTAMP, 7, 5), new ExifTag(TAG_GPS_SATELLITES, 8, 2), new ExifTag(TAG_GPS_STATUS, 9, 2), new ExifTag(TAG_GPS_MEASURE_MODE, 10, 2), new ExifTag(TAG_GPS_DOP, 11, 5), new ExifTag(TAG_GPS_SPEED_REF, 12, 2), new ExifTag(TAG_GPS_SPEED, 13, 5), new ExifTag(TAG_GPS_TRACK_REF, 14, 2), new ExifTag(TAG_GPS_TRACK, 15, 5), new ExifTag(TAG_GPS_IMG_DIRECTION_REF, 16, 2), new ExifTag(TAG_GPS_IMG_DIRECTION, 17, 5), new ExifTag(TAG_GPS_MAP_DATUM, 18, 2), new ExifTag(TAG_GPS_DEST_LATITUDE_REF, 19, 2), new ExifTag(TAG_GPS_DEST_LATITUDE, 20, 5), new ExifTag(TAG_GPS_DEST_LONGITUDE_REF, 21, 2), new ExifTag(TAG_GPS_DEST_LONGITUDE, 22, 5), new ExifTag(TAG_GPS_DEST_BEARING_REF, 23, 2), new ExifTag(TAG_GPS_DEST_BEARING, 24, 5), new ExifTag(TAG_GPS_DEST_DISTANCE_REF, 25, 2), new ExifTag(TAG_GPS_DEST_DISTANCE, 26, 5), new ExifTag(TAG_GPS_PROCESSING_METHOD, 27, 7), new ExifTag(TAG_GPS_AREA_INFORMATION, 28, 7), new ExifTag(TAG_GPS_DATESTAMP, 29, 2), new ExifTag(TAG_GPS_DIFFERENTIAL, 30, 3), new ExifTag(TAG_GPS_H_POSITIONING_ERROR, 31, 5)};
    private static final ExifTag[] IFD_INTEROPERABILITY_TAGS = new ExifTag[]{new ExifTag(TAG_INTEROPERABILITY_INDEX, 1, 2)};
    private static final int IFD_OFFSET = 8;
    private static final ExifTag[] IFD_THUMBNAIL_TAGS = new ExifTag[]{new ExifTag(TAG_NEW_SUBFILE_TYPE, 254, 4), new ExifTag(TAG_SUBFILE_TYPE, 255, 4), new ExifTag(TAG_THUMBNAIL_IMAGE_WIDTH, 256, 3, 4), new ExifTag(TAG_THUMBNAIL_IMAGE_LENGTH, 257, 3, 4), new ExifTag(TAG_BITS_PER_SAMPLE, 258, 3), new ExifTag(TAG_COMPRESSION, 259, 3), new ExifTag(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new ExifTag(TAG_IMAGE_DESCRIPTION, 270, 2), new ExifTag(TAG_MAKE, 271, 2), new ExifTag(TAG_MODEL, 272, 2), new ExifTag(TAG_STRIP_OFFSETS, 273, 3, 4), new ExifTag(TAG_THUMBNAIL_ORIENTATION, 274, 3), new ExifTag(TAG_SAMPLES_PER_PIXEL, 277, 3), new ExifTag(TAG_ROWS_PER_STRIP, 278, 3, 4), new ExifTag(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new ExifTag(TAG_X_RESOLUTION, 282, 5), new ExifTag(TAG_Y_RESOLUTION, 283, 5), new ExifTag(TAG_PLANAR_CONFIGURATION, 284, 3), new ExifTag(TAG_RESOLUTION_UNIT, 296, 3), new ExifTag(TAG_TRANSFER_FUNCTION, 301, 3), new ExifTag(TAG_SOFTWARE, 305, 2), new ExifTag(TAG_DATETIME, 306, 2), new ExifTag(TAG_ARTIST, 315, 2), new ExifTag(TAG_WHITE_POINT, ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new ExifTag(TAG_PRIMARY_CHROMATICITIES, ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512, 4), new ExifTag(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new ExifTag(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new ExifTag(TAG_Y_CB_CR_POSITIONING, 531, 3), new ExifTag(TAG_REFERENCE_BLACK_WHITE, 532, 5), new ExifTag(TAG_COPYRIGHT, 33432, 2), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_DNG_VERSION, 50706, 1), new ExifTag(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
    private static final ExifTag[] IFD_TIFF_TAGS = new ExifTag[]{new ExifTag(TAG_NEW_SUBFILE_TYPE, 254, 4), new ExifTag(TAG_SUBFILE_TYPE, 255, 4), new ExifTag(TAG_IMAGE_WIDTH, 256, 3, 4), new ExifTag(TAG_IMAGE_LENGTH, 257, 3, 4), new ExifTag(TAG_BITS_PER_SAMPLE, 258, 3), new ExifTag(TAG_COMPRESSION, 259, 3), new ExifTag(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new ExifTag(TAG_IMAGE_DESCRIPTION, 270, 2), new ExifTag(TAG_MAKE, 271, 2), new ExifTag(TAG_MODEL, 272, 2), new ExifTag(TAG_STRIP_OFFSETS, 273, 3, 4), new ExifTag(TAG_ORIENTATION, 274, 3), new ExifTag(TAG_SAMPLES_PER_PIXEL, 277, 3), new ExifTag(TAG_ROWS_PER_STRIP, 278, 3, 4), new ExifTag(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new ExifTag(TAG_X_RESOLUTION, 282, 5), new ExifTag(TAG_Y_RESOLUTION, 283, 5), new ExifTag(TAG_PLANAR_CONFIGURATION, 284, 3), new ExifTag(TAG_RESOLUTION_UNIT, 296, 3), new ExifTag(TAG_TRANSFER_FUNCTION, 301, 3), new ExifTag(TAG_SOFTWARE, 305, 2), new ExifTag(TAG_DATETIME, 306, 2), new ExifTag(TAG_ARTIST, 315, 2), new ExifTag(TAG_WHITE_POINT, ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new ExifTag(TAG_PRIMARY_CHROMATICITIES, ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512, 4), new ExifTag(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new ExifTag(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new ExifTag(TAG_Y_CB_CR_POSITIONING, 531, 3), new ExifTag(TAG_REFERENCE_BLACK_WHITE, 532, 5), new ExifTag(TAG_COPYRIGHT, 33432, 2), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_RW2_SENSOR_TOP_BORDER, 4, 4), new ExifTag(TAG_RW2_SENSOR_LEFT_BORDER, 5, 4), new ExifTag(TAG_RW2_SENSOR_BOTTOM_BORDER, 6, 4), new ExifTag(TAG_RW2_SENSOR_RIGHT_BORDER, 7, 4), new ExifTag(TAG_RW2_ISO, 23, 3), new ExifTag(TAG_RW2_JPG_FROM_RAW, 46, 7), new ExifTag(TAG_XMP, 700, 1)};
    private static final int IFD_TYPE_EXIF = 1;
    private static final int IFD_TYPE_GPS = 2;
    private static final int IFD_TYPE_INTEROPERABILITY = 3;
    private static final int IFD_TYPE_ORF_CAMERA_SETTINGS = 7;
    private static final int IFD_TYPE_ORF_IMAGE_PROCESSING = 8;
    private static final int IFD_TYPE_ORF_MAKER_NOTE = 6;
    private static final int IFD_TYPE_PEF = 9;
    static final int IFD_TYPE_PREVIEW = 5;
    static final int IFD_TYPE_PRIMARY = 0;
    static final int IFD_TYPE_THUMBNAIL = 4;
    private static final int IMAGE_TYPE_ARW = 1;
    private static final int IMAGE_TYPE_CR2 = 2;
    private static final int IMAGE_TYPE_DNG = 3;
    private static final int IMAGE_TYPE_HEIF = 12;
    private static final int IMAGE_TYPE_JPEG = 4;
    private static final int IMAGE_TYPE_NEF = 5;
    private static final int IMAGE_TYPE_NRW = 6;
    private static final int IMAGE_TYPE_ORF = 7;
    private static final int IMAGE_TYPE_PEF = 8;
    private static final int IMAGE_TYPE_PNG = 13;
    private static final int IMAGE_TYPE_RAF = 9;
    private static final int IMAGE_TYPE_RW2 = 10;
    private static final int IMAGE_TYPE_SRW = 11;
    private static final int IMAGE_TYPE_UNKNOWN = 0;
    private static final int IMAGE_TYPE_WEBP = 14;
    private static final ExifTag JPEG_INTERCHANGE_FORMAT_LENGTH_TAG = new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512, 4);
    private static final ExifTag JPEG_INTERCHANGE_FORMAT_TAG = new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4);
    static final byte[] JPEG_SIGNATURE = new byte[]{(byte) -1, MARKER_SOI, (byte) -1};
    public static final String LATITUDE_NORTH = "N";
    public static final String LATITUDE_SOUTH = "S";
    public static final short LIGHT_SOURCE_CLOUDY_WEATHER = (short) 10;
    public static final short LIGHT_SOURCE_COOL_WHITE_FLUORESCENT = (short) 14;
    public static final short LIGHT_SOURCE_D50 = (short) 23;
    public static final short LIGHT_SOURCE_D55 = (short) 20;
    public static final short LIGHT_SOURCE_D65 = (short) 21;
    public static final short LIGHT_SOURCE_D75 = (short) 22;
    public static final short LIGHT_SOURCE_DAYLIGHT = (short) 1;
    public static final short LIGHT_SOURCE_DAYLIGHT_FLUORESCENT = (short) 12;
    public static final short LIGHT_SOURCE_DAY_WHITE_FLUORESCENT = (short) 13;
    public static final short LIGHT_SOURCE_FINE_WEATHER = (short) 9;
    public static final short LIGHT_SOURCE_FLASH = (short) 4;
    public static final short LIGHT_SOURCE_FLUORESCENT = (short) 2;
    public static final short LIGHT_SOURCE_ISO_STUDIO_TUNGSTEN = (short) 24;
    public static final short LIGHT_SOURCE_OTHER = (short) 255;
    public static final short LIGHT_SOURCE_SHADE = (short) 11;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_A = (short) 17;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_B = (short) 18;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_C = (short) 19;
    public static final short LIGHT_SOURCE_TUNGSTEN = (short) 3;
    public static final short LIGHT_SOURCE_UNKNOWN = (short) 0;
    public static final short LIGHT_SOURCE_WARM_WHITE_FLUORESCENT = (short) 16;
    public static final short LIGHT_SOURCE_WHITE_FLUORESCENT = (short) 15;
    public static final String LONGITUDE_EAST = "E";
    public static final String LONGITUDE_WEST = "W";
    static final byte MARKER = (byte) -1;
    static final byte MARKER_APP1 = (byte) -31;
    private static final byte MARKER_COM = (byte) -2;
    static final byte MARKER_EOI = (byte) -39;
    private static final byte MARKER_SOF0 = (byte) -64;
    private static final byte MARKER_SOF1 = (byte) -63;
    private static final byte MARKER_SOF10 = (byte) -54;
    private static final byte MARKER_SOF11 = (byte) -53;
    private static final byte MARKER_SOF13 = (byte) -51;
    private static final byte MARKER_SOF14 = (byte) -50;
    private static final byte MARKER_SOF15 = (byte) -49;
    private static final byte MARKER_SOF2 = (byte) -62;
    private static final byte MARKER_SOF3 = (byte) -61;
    private static final byte MARKER_SOF5 = (byte) -59;
    private static final byte MARKER_SOF6 = (byte) -58;
    private static final byte MARKER_SOF7 = (byte) -57;
    private static final byte MARKER_SOF9 = (byte) -55;
    private static final byte MARKER_SOI = (byte) -40;
    private static final byte MARKER_SOS = (byte) -38;
    private static final int MAX_THUMBNAIL_SIZE = 512;
    public static final short METERING_MODE_AVERAGE = (short) 1;
    public static final short METERING_MODE_CENTER_WEIGHT_AVERAGE = (short) 2;
    public static final short METERING_MODE_MULTI_SPOT = (short) 4;
    public static final short METERING_MODE_OTHER = (short) 255;
    public static final short METERING_MODE_PARTIAL = (short) 6;
    public static final short METERING_MODE_PATTERN = (short) 5;
    public static final short METERING_MODE_SPOT = (short) 3;
    public static final short METERING_MODE_UNKNOWN = (short) 0;
    private static final Pattern NON_ZERO_TIME_PATTERN = Pattern.compile(".*[1-9].*");
    private static final ExifTag[] ORF_CAMERA_SETTINGS_TAGS = new ExifTag[]{new ExifTag(TAG_ORF_PREVIEW_IMAGE_START, 257, 4), new ExifTag(TAG_ORF_PREVIEW_IMAGE_LENGTH, 258, 4)};
    private static final ExifTag[] ORF_IMAGE_PROCESSING_TAGS = new ExifTag[]{new ExifTag(TAG_ORF_ASPECT_FRAME, 4371, 3)};
    private static final byte[] ORF_MAKER_NOTE_HEADER_1 = new byte[]{(byte) 79, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 89, (byte) 77, (byte) 80, (byte) 0};
    private static final int ORF_MAKER_NOTE_HEADER_1_SIZE = 8;
    private static final byte[] ORF_MAKER_NOTE_HEADER_2 = new byte[]{(byte) 79, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 89, (byte) 77, (byte) 80, (byte) 85, TarConstants.LF_GNUTYPE_SPARSE, (byte) 0, (byte) 73, (byte) 73};
    private static final int ORF_MAKER_NOTE_HEADER_2_SIZE = 12;
    private static final ExifTag[] ORF_MAKER_NOTE_TAGS = new ExifTag[]{new ExifTag(TAG_ORF_THUMBNAIL_IMAGE, 256, 7), new ExifTag(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 4), new ExifTag(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 4)};
    private static final short ORF_SIGNATURE_1 = (short) 20306;
    private static final short ORF_SIGNATURE_2 = (short) 21330;
    public static final int ORIENTATION_FLIP_HORIZONTAL = 2;
    public static final int ORIENTATION_FLIP_VERTICAL = 4;
    public static final int ORIENTATION_NORMAL = 1;
    public static final int ORIENTATION_ROTATE_180 = 3;
    public static final int ORIENTATION_ROTATE_270 = 8;
    public static final int ORIENTATION_ROTATE_90 = 6;
    public static final int ORIENTATION_TRANSPOSE = 5;
    public static final int ORIENTATION_TRANSVERSE = 7;
    public static final int ORIENTATION_UNDEFINED = 0;
    public static final int ORIGINAL_RESOLUTION_IMAGE = 0;
    private static final int PEF_MAKER_NOTE_SKIP_SIZE = 6;
    private static final String PEF_SIGNATURE = "PENTAX";
    private static final ExifTag[] PEF_TAGS = new ExifTag[]{new ExifTag(TAG_COLOR_SPACE, 55, 3)};
    public static final int PHOTOMETRIC_INTERPRETATION_BLACK_IS_ZERO = 1;
    public static final int PHOTOMETRIC_INTERPRETATION_RGB = 2;
    public static final int PHOTOMETRIC_INTERPRETATION_WHITE_IS_ZERO = 0;
    public static final int PHOTOMETRIC_INTERPRETATION_YCBCR = 6;
    private static final int PNG_CHUNK_CRC_BYTE_LENGTH = 4;
    private static final int PNG_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] PNG_CHUNK_TYPE_EXIF = new byte[]{(byte) 101, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 73, (byte) 102};
    private static final byte[] PNG_CHUNK_TYPE_IEND = new byte[]{(byte) 73, (byte) 69, (byte) 78, (byte) 68};
    private static final byte[] PNG_CHUNK_TYPE_IHDR = new byte[]{(byte) 73, (byte) 72, (byte) 68, (byte) 82};
    private static final byte[] PNG_SIGNATURE = new byte[]{(byte) -119, (byte) 80, (byte) 78, (byte) 71, HttpTokens.CARRIAGE_RETURN, (byte) 10, (byte) 26, (byte) 10};
    private static final int RAF_OFFSET_TO_JPEG_IMAGE_OFFSET = 84;
    private static final String RAF_SIGNATURE = "FUJIFILMCCD-RAW";
    public static final int REDUCED_RESOLUTION_IMAGE = 1;
    public static final short RENDERED_PROCESS_CUSTOM = (short) 1;
    public static final short RENDERED_PROCESS_NORMAL = (short) 0;
    public static final short RESOLUTION_UNIT_CENTIMETERS = (short) 3;
    public static final short RESOLUTION_UNIT_INCHES = (short) 2;
    private static final List<Integer> ROTATION_ORDER;
    private static final short RW2_SIGNATURE = (short) 85;
    public static final short SATURATION_HIGH = (short) 0;
    public static final short SATURATION_LOW = (short) 0;
    public static final short SATURATION_NORMAL = (short) 0;
    public static final short SCENE_CAPTURE_TYPE_LANDSCAPE = (short) 1;
    public static final short SCENE_CAPTURE_TYPE_NIGHT = (short) 3;
    public static final short SCENE_CAPTURE_TYPE_PORTRAIT = (short) 2;
    public static final short SCENE_CAPTURE_TYPE_STANDARD = (short) 0;
    public static final short SCENE_TYPE_DIRECTLY_PHOTOGRAPHED = (short) 1;
    public static final short SENSITIVITY_TYPE_ISO_SPEED = (short) 3;
    public static final short SENSITIVITY_TYPE_REI = (short) 2;
    public static final short SENSITIVITY_TYPE_REI_AND_ISO = (short) 6;
    public static final short SENSITIVITY_TYPE_SOS = (short) 1;
    public static final short SENSITIVITY_TYPE_SOS_AND_ISO = (short) 5;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI = (short) 4;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI_AND_ISO = (short) 7;
    public static final short SENSITIVITY_TYPE_UNKNOWN = (short) 0;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL = (short) 5;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL_LINEAR = (short) 8;
    public static final short SENSOR_TYPE_NOT_DEFINED = (short) 1;
    public static final short SENSOR_TYPE_ONE_CHIP = (short) 2;
    public static final short SENSOR_TYPE_THREE_CHIP = (short) 4;
    public static final short SENSOR_TYPE_TRILINEAR = (short) 7;
    public static final short SENSOR_TYPE_TWO_CHIP = (short) 3;
    public static final short SHARPNESS_HARD = (short) 2;
    public static final short SHARPNESS_NORMAL = (short) 0;
    public static final short SHARPNESS_SOFT = (short) 1;
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    static final byte START_CODE = (byte) 42;
    public static final int STREAM_TYPE_EXIF_DATA_ONLY = 1;
    public static final int STREAM_TYPE_FULL_IMAGE_DATA = 0;
    public static final short SUBJECT_DISTANCE_RANGE_CLOSE_VIEW = (short) 2;
    public static final short SUBJECT_DISTANCE_RANGE_DISTANT_VIEW = (short) 3;
    public static final short SUBJECT_DISTANCE_RANGE_MACRO = (short) 1;
    public static final short SUBJECT_DISTANCE_RANGE_UNKNOWN = (short) 0;
    private static final String TAG = "ExifInterface";
    public static final String TAG_APERTURE_VALUE = "ApertureValue";
    public static final String TAG_ARTIST = "Artist";
    public static final String TAG_BITS_PER_SAMPLE = "BitsPerSample";
    public static final String TAG_BODY_SERIAL_NUMBER = "BodySerialNumber";
    public static final String TAG_BRIGHTNESS_VALUE = "BrightnessValue";
    @Deprecated
    public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CAMERA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CFA_PATTERN = "CFAPattern";
    public static final String TAG_COLOR_SPACE = "ColorSpace";
    public static final String TAG_COMPONENTS_CONFIGURATION = "ComponentsConfiguration";
    public static final String TAG_COMPRESSED_BITS_PER_PIXEL = "CompressedBitsPerPixel";
    public static final String TAG_COMPRESSION = "Compression";
    public static final String TAG_CONTRAST = "Contrast";
    public static final String TAG_COPYRIGHT = "Copyright";
    public static final String TAG_CUSTOM_RENDERED = "CustomRendered";
    public static final String TAG_DATETIME = "DateTime";
    public static final String TAG_DATETIME_DIGITIZED = "DateTimeDigitized";
    public static final String TAG_DATETIME_ORIGINAL = "DateTimeOriginal";
    public static final String TAG_DEFAULT_CROP_SIZE = "DefaultCropSize";
    public static final String TAG_DEVICE_SETTING_DESCRIPTION = "DeviceSettingDescription";
    public static final String TAG_DIGITAL_ZOOM_RATIO = "DigitalZoomRatio";
    public static final String TAG_DNG_VERSION = "DNGVersion";
    private static final String TAG_EXIF_IFD_POINTER = "ExifIFDPointer";
    public static final String TAG_EXIF_VERSION = "ExifVersion";
    public static final String TAG_EXPOSURE_BIAS_VALUE = "ExposureBiasValue";
    public static final String TAG_EXPOSURE_INDEX = "ExposureIndex";
    public static final String TAG_EXPOSURE_MODE = "ExposureMode";
    public static final String TAG_EXPOSURE_PROGRAM = "ExposureProgram";
    public static final String TAG_EXPOSURE_TIME = "ExposureTime";
    public static final String TAG_FILE_SOURCE = "FileSource";
    public static final String TAG_FLASH = "Flash";
    public static final String TAG_FLASHPIX_VERSION = "FlashpixVersion";
    public static final String TAG_FLASH_ENERGY = "FlashEnergy";
    public static final String TAG_FOCAL_LENGTH = "FocalLength";
    public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM = "FocalLengthIn35mmFilm";
    public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT = "FocalPlaneResolutionUnit";
    public static final String TAG_FOCAL_PLANE_X_RESOLUTION = "FocalPlaneXResolution";
    public static final String TAG_FOCAL_PLANE_Y_RESOLUTION = "FocalPlaneYResolution";
    public static final String TAG_F_NUMBER = "FNumber";
    public static final String TAG_GAIN_CONTROL = "GainControl";
    public static final String TAG_GAMMA = "Gamma";
    public static final String TAG_GPS_ALTITUDE = "GPSAltitude";
    public static final String TAG_GPS_ALTITUDE_REF = "GPSAltitudeRef";
    public static final String TAG_GPS_AREA_INFORMATION = "GPSAreaInformation";
    public static final String TAG_GPS_DATESTAMP = "GPSDateStamp";
    public static final String TAG_GPS_DEST_BEARING = "GPSDestBearing";
    public static final String TAG_GPS_DEST_BEARING_REF = "GPSDestBearingRef";
    public static final String TAG_GPS_DEST_DISTANCE = "GPSDestDistance";
    public static final String TAG_GPS_DEST_DISTANCE_REF = "GPSDestDistanceRef";
    public static final String TAG_GPS_DEST_LATITUDE = "GPSDestLatitude";
    public static final String TAG_GPS_DEST_LATITUDE_REF = "GPSDestLatitudeRef";
    public static final String TAG_GPS_DEST_LONGITUDE = "GPSDestLongitude";
    public static final String TAG_GPS_DEST_LONGITUDE_REF = "GPSDestLongitudeRef";
    public static final String TAG_GPS_DIFFERENTIAL = "GPSDifferential";
    public static final String TAG_GPS_DOP = "GPSDOP";
    public static final String TAG_GPS_H_POSITIONING_ERROR = "GPSHPositioningError";
    public static final String TAG_GPS_IMG_DIRECTION = "GPSImgDirection";
    public static final String TAG_GPS_IMG_DIRECTION_REF = "GPSImgDirectionRef";
    private static final String TAG_GPS_INFO_IFD_POINTER = "GPSInfoIFDPointer";
    public static final String TAG_GPS_LATITUDE = "GPSLatitude";
    public static final String TAG_GPS_LATITUDE_REF = "GPSLatitudeRef";
    public static final String TAG_GPS_LONGITUDE = "GPSLongitude";
    public static final String TAG_GPS_LONGITUDE_REF = "GPSLongitudeRef";
    public static final String TAG_GPS_MAP_DATUM = "GPSMapDatum";
    public static final String TAG_GPS_MEASURE_MODE = "GPSMeasureMode";
    public static final String TAG_GPS_PROCESSING_METHOD = "GPSProcessingMethod";
    public static final String TAG_GPS_SATELLITES = "GPSSatellites";
    public static final String TAG_GPS_SPEED = "GPSSpeed";
    public static final String TAG_GPS_SPEED_REF = "GPSSpeedRef";
    public static final String TAG_GPS_STATUS = "GPSStatus";
    public static final String TAG_GPS_TIMESTAMP = "GPSTimeStamp";
    public static final String TAG_GPS_TRACK = "GPSTrack";
    public static final String TAG_GPS_TRACK_REF = "GPSTrackRef";
    public static final String TAG_GPS_VERSION_ID = "GPSVersionID";
    public static final String TAG_IMAGE_DESCRIPTION = "ImageDescription";
    public static final String TAG_IMAGE_LENGTH = "ImageLength";
    public static final String TAG_IMAGE_UNIQUE_ID = "ImageUniqueID";
    public static final String TAG_IMAGE_WIDTH = "ImageWidth";
    private static final String TAG_INTEROPERABILITY_IFD_POINTER = "InteroperabilityIFDPointer";
    public static final String TAG_INTEROPERABILITY_INDEX = "InteroperabilityIndex";
    public static final String TAG_ISO_SPEED = "ISOSpeed";
    public static final String TAG_ISO_SPEED_LATITUDE_YYY = "ISOSpeedLatitudeyyy";
    public static final String TAG_ISO_SPEED_LATITUDE_ZZZ = "ISOSpeedLatitudezzz";
    @Deprecated
    public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT = "JPEGInterchangeFormat";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH = "JPEGInterchangeFormatLength";
    public static final String TAG_LENS_MAKE = "LensMake";
    public static final String TAG_LENS_MODEL = "LensModel";
    public static final String TAG_LENS_SERIAL_NUMBER = "LensSerialNumber";
    public static final String TAG_LENS_SPECIFICATION = "LensSpecification";
    public static final String TAG_LIGHT_SOURCE = "LightSource";
    public static final String TAG_MAKE = "Make";
    public static final String TAG_MAKER_NOTE = "MakerNote";
    public static final String TAG_MAX_APERTURE_VALUE = "MaxApertureValue";
    public static final String TAG_METERING_MODE = "MeteringMode";
    public static final String TAG_MODEL = "Model";
    public static final String TAG_NEW_SUBFILE_TYPE = "NewSubfileType";
    public static final String TAG_OECF = "OECF";
    public static final String TAG_OFFSET_TIME = "OffsetTime";
    public static final String TAG_OFFSET_TIME_DIGITIZED = "OffsetTimeDigitized";
    public static final String TAG_OFFSET_TIME_ORIGINAL = "OffsetTimeOriginal";
    public static final String TAG_ORF_ASPECT_FRAME = "AspectFrame";
    private static final String TAG_ORF_CAMERA_SETTINGS_IFD_POINTER = "CameraSettingsIFDPointer";
    private static final String TAG_ORF_IMAGE_PROCESSING_IFD_POINTER = "ImageProcessingIFDPointer";
    public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH = "PreviewImageLength";
    public static final String TAG_ORF_PREVIEW_IMAGE_START = "PreviewImageStart";
    public static final String TAG_ORF_THUMBNAIL_IMAGE = "ThumbnailImage";
    public static final String TAG_ORIENTATION = "Orientation";
    public static final String TAG_PHOTOGRAPHIC_SENSITIVITY = "PhotographicSensitivity";
    public static final String TAG_PHOTOMETRIC_INTERPRETATION = "PhotometricInterpretation";
    public static final String TAG_PIXEL_X_DIMENSION = "PixelXDimension";
    public static final String TAG_PIXEL_Y_DIMENSION = "PixelYDimension";
    public static final String TAG_PLANAR_CONFIGURATION = "PlanarConfiguration";
    public static final String TAG_PRIMARY_CHROMATICITIES = "PrimaryChromaticities";
    private static final ExifTag TAG_RAF_IMAGE_SIZE = new ExifTag(TAG_STRIP_OFFSETS, 273, 3);
    public static final String TAG_RECOMMENDED_EXPOSURE_INDEX = "RecommendedExposureIndex";
    public static final String TAG_REFERENCE_BLACK_WHITE = "ReferenceBlackWhite";
    public static final String TAG_RELATED_SOUND_FILE = "RelatedSoundFile";
    public static final String TAG_RESOLUTION_UNIT = "ResolutionUnit";
    public static final String TAG_ROWS_PER_STRIP = "RowsPerStrip";
    public static final String TAG_RW2_ISO = "ISO";
    public static final String TAG_RW2_JPG_FROM_RAW = "JpgFromRaw";
    public static final String TAG_RW2_SENSOR_BOTTOM_BORDER = "SensorBottomBorder";
    public static final String TAG_RW2_SENSOR_LEFT_BORDER = "SensorLeftBorder";
    public static final String TAG_RW2_SENSOR_RIGHT_BORDER = "SensorRightBorder";
    public static final String TAG_RW2_SENSOR_TOP_BORDER = "SensorTopBorder";
    public static final String TAG_SAMPLES_PER_PIXEL = "SamplesPerPixel";
    public static final String TAG_SATURATION = "Saturation";
    public static final String TAG_SCENE_CAPTURE_TYPE = "SceneCaptureType";
    public static final String TAG_SCENE_TYPE = "SceneType";
    public static final String TAG_SENSING_METHOD = "SensingMethod";
    public static final String TAG_SENSITIVITY_TYPE = "SensitivityType";
    public static final String TAG_SHARPNESS = "Sharpness";
    public static final String TAG_SHUTTER_SPEED_VALUE = "ShutterSpeedValue";
    public static final String TAG_SOFTWARE = "Software";
    public static final String TAG_SPATIAL_FREQUENCY_RESPONSE = "SpatialFrequencyResponse";
    public static final String TAG_SPECTRAL_SENSITIVITY = "SpectralSensitivity";
    public static final String TAG_STANDARD_OUTPUT_SENSITIVITY = "StandardOutputSensitivity";
    public static final String TAG_STRIP_BYTE_COUNTS = "StripByteCounts";
    public static final String TAG_STRIP_OFFSETS = "StripOffsets";
    public static final String TAG_SUBFILE_TYPE = "SubfileType";
    public static final String TAG_SUBJECT_AREA = "SubjectArea";
    public static final String TAG_SUBJECT_DISTANCE = "SubjectDistance";
    public static final String TAG_SUBJECT_DISTANCE_RANGE = "SubjectDistanceRange";
    public static final String TAG_SUBJECT_LOCATION = "SubjectLocation";
    public static final String TAG_SUBSEC_TIME = "SubSecTime";
    public static final String TAG_SUBSEC_TIME_DIGITIZED = "SubSecTimeDigitized";
    public static final String TAG_SUBSEC_TIME_ORIGINAL = "SubSecTimeOriginal";
    private static final String TAG_SUB_IFD_POINTER = "SubIFDPointer";
    public static final String TAG_THUMBNAIL_IMAGE_LENGTH = "ThumbnailImageLength";
    public static final String TAG_THUMBNAIL_IMAGE_WIDTH = "ThumbnailImageWidth";
    @RestrictTo({Scope.LIBRARY})
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
    public static final String TAG_TRANSFER_FUNCTION = "TransferFunction";
    public static final String TAG_USER_COMMENT = "UserComment";
    public static final String TAG_WHITE_BALANCE = "WhiteBalance";
    public static final String TAG_WHITE_POINT = "WhitePoint";
    public static final String TAG_XMP = "Xmp";
    public static final String TAG_X_RESOLUTION = "XResolution";
    public static final String TAG_Y_CB_CR_COEFFICIENTS = "YCbCrCoefficients";
    public static final String TAG_Y_CB_CR_POSITIONING = "YCbCrPositioning";
    public static final String TAG_Y_CB_CR_SUB_SAMPLING = "YCbCrSubSampling";
    public static final String TAG_Y_RESOLUTION = "YResolution";
    private static final int WEBP_CHUNK_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_ANIM = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_ANMF = "ANMF".getBytes(Charset.defaultCharset());
    private static final int WEBP_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_EXIF = new byte[]{(byte) 69, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 73, (byte) 70};
    private static final byte[] WEBP_CHUNK_TYPE_VP8 = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8L = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] WEBP_CHUNK_TYPE_VP8X = "VP8X".getBytes(Charset.defaultCharset());
    private static final int WEBP_CHUNK_TYPE_VP8X_DEFAULT_LENGTH = 10;
    private static final int WEBP_FILE_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_SIGNATURE_1 = new byte[]{(byte) 82, (byte) 73, (byte) 70, (byte) 70};
    private static final byte[] WEBP_SIGNATURE_2 = new byte[]{(byte) 87, (byte) 69, (byte) 66, (byte) 80};
    private static final byte WEBP_VP8L_SIGNATURE = (byte) 47;
    private static final byte[] WEBP_VP8_SIGNATURE = new byte[]{(byte) -99, (byte) 1, START_CODE};
    @Deprecated
    public static final int WHITEBALANCE_AUTO = 0;
    @Deprecated
    public static final int WHITEBALANCE_MANUAL = 1;
    public static final short WHITE_BALANCE_AUTO = (short) 0;
    public static final short WHITE_BALANCE_MANUAL = (short) 1;
    public static final short Y_CB_CR_POSITIONING_CENTERED = (short) 1;
    public static final short Y_CB_CR_POSITIONING_CO_SITED = (short) 2;
    private static final HashMap<Integer, Integer> sExifPointerTagMap = new HashMap();
    private static final HashMap<Integer, ExifTag>[] sExifTagMapsForReading;
    private static final HashMap<String, ExifTag>[] sExifTagMapsForWriting;
    private static SimpleDateFormat sFormatterPrimary = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
    private static SimpleDateFormat sFormatterSecondary = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static final HashSet<String> sTagSetForCompatibility = new HashSet(Arrays.asList(new String[]{TAG_F_NUMBER, TAG_DIGITAL_ZOOM_RATIO, TAG_EXPOSURE_TIME, TAG_SUBJECT_DISTANCE, TAG_GPS_TIMESTAMP}));
    private boolean mAreThumbnailStripsConsecutive;
    private AssetInputStream mAssetInputStream;
    private final HashMap<String, ExifAttribute>[] mAttributes;
    private Set<Integer> mAttributesOffsets;
    private ByteOrder mExifByteOrder;
    private String mFilename;
    private boolean mHasThumbnail;
    private boolean mHasThumbnailStrips;
    private boolean mIsExifDataOnly;
    private int mMimeType;
    private boolean mModified;
    private int mOffsetToExifData;
    private int mOrfMakerNoteOffset;
    private int mOrfThumbnailLength;
    private int mOrfThumbnailOffset;
    private FileDescriptor mSeekableFileDescriptor;
    private byte[] mThumbnailBytes;
    private int mThumbnailCompression;
    private int mThumbnailLength;
    private int mThumbnailOffset;
    private boolean mXmpIsFromSeparateMarker;

    private static class ByteOrderedDataInputStream extends InputStream implements DataInput {
        private static final ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
        private static final ByteOrder LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
        private ByteOrder mByteOrder;
        private DataInputStream mDataInputStream;
        final int mLength;
        int mPosition;

        public ByteOrderedDataInputStream(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.mByteOrder = ByteOrder.BIG_ENDIAN;
            this.mDataInputStream = new DataInputStream(inputStream);
            this.mLength = this.mDataInputStream.available();
            this.mPosition = null;
            this.mDataInputStream.mark(this.mLength);
            this.mByteOrder = byteOrder;
        }

        public ByteOrderedDataInputStream(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.mByteOrder = byteOrder;
        }

        public void seek(long j) throws IOException {
            int i = this.mPosition;
            if (((long) i) > j) {
                this.mPosition = 0;
                this.mDataInputStream.reset();
                this.mDataInputStream.mark(this.mLength);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        public int peek() {
            return this.mPosition;
        }

        public int available() throws IOException {
            return this.mDataInputStream.available();
        }

        public int read() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.read();
        }

        public int read(byte[] bArr, int i, int i2) throws IOException {
            bArr = this.mDataInputStream.read(bArr, i, i2);
            this.mPosition += bArr;
            return bArr;
        }

        public int readUnsignedByte() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.readUnsignedByte();
        }

        public String readLine() throws IOException {
            Log.d(ExifInterface.TAG, "Currently unsupported");
            return null;
        }

        public boolean readBoolean() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.readBoolean();
        }

        public char readChar() throws IOException {
            this.mPosition += 2;
            return this.mDataInputStream.readChar();
        }

        public String readUTF() throws IOException {
            this.mPosition += 2;
            return this.mDataInputStream.readUTF();
        }

        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.mPosition += i2;
            if (this.mPosition > this.mLength) {
                throw new EOFException();
            } else if (this.mDataInputStream.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        public void readFully(byte[] bArr) throws IOException {
            this.mPosition += bArr.length;
            if (this.mPosition > this.mLength) {
                throw new EOFException();
            } else if (this.mDataInputStream.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        public byte readByte() throws IOException {
            this.mPosition++;
            if (this.mPosition <= this.mLength) {
                int read = this.mDataInputStream.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public short readShort() throws IOException {
            this.mPosition += 2;
            if (this.mPosition <= this.mLength) {
                int read = this.mDataInputStream.read();
                int read2 = this.mDataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.mByteOrder;
                    if (byteOrder == LITTLE_ENDIAN) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == BIG_ENDIAN) {
                        return (short) ((read << 8) + read2);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid byte order: ");
                    stringBuilder.append(this.mByteOrder);
                    throw new IOException(stringBuilder.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public int readInt() throws IOException {
            this.mPosition += 4;
            if (this.mPosition <= this.mLength) {
                int read = this.mDataInputStream.read();
                int read2 = this.mDataInputStream.read();
                int read3 = this.mDataInputStream.read();
                int read4 = this.mDataInputStream.read();
                if ((((read | read2) | read3) | read4) >= 0) {
                    ByteOrder byteOrder = this.mByteOrder;
                    if (byteOrder == LITTLE_ENDIAN) {
                        return (((read4 << 24) + (read3 << 16)) + (read2 << 8)) + read;
                    }
                    if (byteOrder == BIG_ENDIAN) {
                        return (((read << 24) + (read2 << 16)) + (read3 << 8)) + read4;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid byte order: ");
                    stringBuilder.append(this.mByteOrder);
                    throw new IOException(stringBuilder.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public int skipBytes(int i) throws IOException {
            i = Math.min(i, this.mLength - this.mPosition);
            int i2 = 0;
            while (i2 < i) {
                i2 += this.mDataInputStream.skipBytes(i - i2);
            }
            this.mPosition += i2;
            return i2;
        }

        public int readUnsignedShort() throws IOException {
            this.mPosition += 2;
            if (this.mPosition <= this.mLength) {
                int read = this.mDataInputStream.read();
                int read2 = this.mDataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.mByteOrder;
                    if (byteOrder == LITTLE_ENDIAN) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == BIG_ENDIAN) {
                        return (read << 8) + read2;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid byte order: ");
                    stringBuilder.append(this.mByteOrder);
                    throw new IOException(stringBuilder.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public long readUnsignedInt() throws IOException {
            return ((long) readInt()) & BodyPartID.bodyIdMax;
        }

        public long readLong() throws IOException {
            this.mPosition += 8;
            if (this.mPosition <= this.mLength) {
                int read = r0.mDataInputStream.read();
                int read2 = r0.mDataInputStream.read();
                int read3 = r0.mDataInputStream.read();
                int read4 = r0.mDataInputStream.read();
                int read5 = r0.mDataInputStream.read();
                int read6 = r0.mDataInputStream.read();
                int read7 = r0.mDataInputStream.read();
                int read8 = r0.mDataInputStream.read();
                if ((((((((read | read2) | read3) | read4) | read5) | read6) | read7) | read8) >= 0) {
                    ByteOrder byteOrder = r0.mByteOrder;
                    if (byteOrder == LITTLE_ENDIAN) {
                        return (((((((((long) read8) << 56) + (((long) read7) << 48)) + (((long) read6) << 40)) + (((long) read5) << 32)) + (((long) read4) << 24)) + (((long) read3) << 16)) + (((long) read2) << 8)) + ((long) read);
                    }
                    int i = read2;
                    if (byteOrder == BIG_ENDIAN) {
                        return (((((((((long) read) << 56) + (((long) i) << 48)) + (((long) read3) << 40)) + (((long) read4) << 32)) + (((long) read5) << 24)) + (((long) read6) << 16)) + (((long) read7) << 8)) + ((long) read8);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid byte order: ");
                    stringBuilder.append(r0.mByteOrder);
                    throw new IOException(stringBuilder.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        public synchronized void mark(int i) {
            this.mDataInputStream.mark(i);
        }

        public int getLength() {
            return this.mLength;
        }
    }

    private static class ByteOrderedDataOutputStream extends FilterOutputStream {
        private ByteOrder mByteOrder;
        final OutputStream mOutputStream;

        public ByteOrderedDataOutputStream(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.mOutputStream = outputStream;
            this.mByteOrder = byteOrder;
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.mByteOrder = byteOrder;
        }

        public void write(byte[] bArr) throws IOException {
            this.mOutputStream.write(bArr);
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.mOutputStream.write(bArr, i, i2);
        }

        public void writeByte(int i) throws IOException {
            this.mOutputStream.write(i);
        }

        public void writeShort(short s) throws IOException {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.mOutputStream.write((s >>> 0) & 255);
                this.mOutputStream.write((s >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.mOutputStream.write((s >>> 8) & 255);
                this.mOutputStream.write((s >>> 0) & 255);
            }
        }

        public void writeInt(int i) throws IOException {
            ByteOrder byteOrder = this.mByteOrder;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.mOutputStream.write((i >>> 0) & 255);
                this.mOutputStream.write((i >>> 8) & 255);
                this.mOutputStream.write((i >>> 16) & 255);
                this.mOutputStream.write((i >>> 24) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.mOutputStream.write((i >>> 24) & 255);
                this.mOutputStream.write((i >>> 16) & 255);
                this.mOutputStream.write((i >>> 8) & 255);
                this.mOutputStream.write((i >>> 0) & 255);
            }
        }

        public void writeUnsignedShort(int i) throws IOException {
            writeShort((short) i);
        }

        public void writeUnsignedInt(long j) throws IOException {
            writeInt((int) j);
        }
    }

    private static class ExifAttribute {
        public static final long BYTES_OFFSET_UNKNOWN = -1;
        public final byte[] bytes;
        public final long bytesOffset;
        public final int format;
        public final int numberOfComponents;

        ExifAttribute(int i, int i2, byte[] bArr) {
            this(i, i2, -1, bArr);
        }

        ExifAttribute(int i, int i2, long j, byte[] bArr) {
            this.format = i;
            this.numberOfComponents = i2;
            this.bytesOffset = j;
            this.bytes = bArr;
        }

        public static ExifAttribute createUShort(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[3] * iArr.length)]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new ExifAttribute(3, iArr.length, wrap.array());
        }

        public static ExifAttribute createUShort(int i, ByteOrder byteOrder) {
            return createUShort(new int[]{i}, byteOrder);
        }

        public static ExifAttribute createULong(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[4] * jArr.length)]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new ExifAttribute(4, jArr.length, wrap.array());
        }

        public static ExifAttribute createULong(long j, ByteOrder byteOrder) {
            return createULong(new long[]{j}, byteOrder);
        }

        public static ExifAttribute createSLong(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[9] * iArr.length)]);
            wrap.order(byteOrder);
            for (int putInt : iArr) {
                wrap.putInt(putInt);
            }
            return new ExifAttribute(9, iArr.length, wrap.array());
        }

        public static ExifAttribute createSLong(int i, ByteOrder byteOrder) {
            return createSLong(new int[]{i}, byteOrder);
        }

        public static ExifAttribute createByte(String str) {
            if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
                str = str.getBytes(ExifInterface.ASCII);
                return new ExifAttribute(1, str.length, str);
            }
            byte[] bArr = new byte[]{(byte) (str.charAt(0) - 48)};
            return new ExifAttribute(1, bArr.length, bArr);
        }

        public static ExifAttribute createString(String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(null);
            str = stringBuilder.toString().getBytes(ExifInterface.ASCII);
            return new ExifAttribute(2, str.length, str);
        }

        public static ExifAttribute createURational(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[5] * rationalArr.length)]);
            wrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                wrap.putInt((int) rational.numerator);
                wrap.putInt((int) rational.denominator);
            }
            return new ExifAttribute(5, rationalArr.length, wrap.array());
        }

        public static ExifAttribute createURational(Rational rational, ByteOrder byteOrder) {
            return createURational(new Rational[]{rational}, byteOrder);
        }

        public static ExifAttribute createSRational(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[10] * rationalArr.length)]);
            wrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                wrap.putInt((int) rational.numerator);
                wrap.putInt((int) rational.denominator);
            }
            return new ExifAttribute(10, rationalArr.length, wrap.array());
        }

        public static ExifAttribute createSRational(Rational rational, ByteOrder byteOrder) {
            return createSRational(new Rational[]{rational}, byteOrder);
        }

        public static ExifAttribute createDouble(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[(ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[12] * dArr.length)]);
            wrap.order(byteOrder);
            for (double putDouble : dArr) {
                wrap.putDouble(putDouble);
            }
            return new ExifAttribute(12, dArr.length, wrap.array());
        }

        public static ExifAttribute createDouble(double d, ByteOrder byteOrder) {
            return createDouble(new double[]{d}, byteOrder);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("(");
            stringBuilder.append(ExifInterface.IFD_FORMAT_NAMES[this.format]);
            stringBuilder.append(", data length:");
            stringBuilder.append(this.bytes.length);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        Object getValue(ByteOrder byteOrder) {
            InputStream byteOrderedDataInputStream;
            String str = "IOException occurred while closing InputStream";
            String str2 = ExifInterface.TAG;
            try {
                byteOrderedDataInputStream = new ByteOrderedDataInputStream(this.bytes);
                try {
                    byteOrderedDataInputStream.setByteOrder(byteOrder);
                    int i = 1;
                    int i2 = 0;
                    switch (this.format) {
                        case 1:
                        case 6:
                            if (this.bytes.length != 1 || this.bytes[0] < null || this.bytes[0] > 1) {
                                byteOrder = new String(this.bytes, ExifInterface.ASCII);
                                try {
                                    byteOrderedDataInputStream.close();
                                } catch (Throwable e) {
                                    Log.e(str2, str, e);
                                }
                                return byteOrder;
                            }
                            byteOrder = new String(new char[]{(char) (this.bytes[0] + 48)});
                            try {
                                byteOrderedDataInputStream.close();
                            } catch (Throwable e2) {
                                Log.e(str2, str, e2);
                            }
                            return byteOrder;
                        case 2:
                        case 7:
                            if (this.numberOfComponents >= ExifInterface.EXIF_ASCII_PREFIX.length) {
                                byteOrder = null;
                                while (byteOrder < ExifInterface.EXIF_ASCII_PREFIX.length) {
                                    if (this.bytes[byteOrder] != ExifInterface.EXIF_ASCII_PREFIX[byteOrder]) {
                                        i = 0;
                                        if (i != 0) {
                                            i2 = ExifInterface.EXIF_ASCII_PREFIX.length;
                                        }
                                    } else {
                                        byteOrder++;
                                    }
                                }
                                if (i != 0) {
                                    i2 = ExifInterface.EXIF_ASCII_PREFIX.length;
                                }
                            }
                            byteOrder = new StringBuilder();
                            for (i2 = 
/*
Method generation error in method: androidx.exifinterface.media.ExifInterface.ExifAttribute.getValue(java.nio.ByteOrder):java.lang.Object
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r5_18 'i2' int) = (r5_0 'i2' int), (r5_0 'i2' int), (r5_17 'i2' int) binds: {(r5_17 'i2' int)=B:113:0x011b, (r5_0 'i2' int)=B:104:0x0102, (r5_0 'i2' int)=B:112:0x0119} in method: androidx.exifinterface.media.ExifInterface.ExifAttribute.getValue(java.nio.ByteOrder):java.lang.Object
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:264)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:59)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:277)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:277)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 33 more

*/

                            public double getDoubleValue(ByteOrder byteOrder) {
                                byteOrder = getValue(byteOrder);
                                if (byteOrder == null) {
                                    throw new NumberFormatException("NULL can't be converted to a double value");
                                } else if (byteOrder instanceof String) {
                                    return Double.parseDouble((String) byteOrder);
                                } else {
                                    String str = "There are more than one component";
                                    if (byteOrder instanceof long[]) {
                                        long[] jArr = (long[]) byteOrder;
                                        if (jArr.length == 1) {
                                            return (double) jArr[0];
                                        }
                                        throw new NumberFormatException(str);
                                    } else if (byteOrder instanceof int[]) {
                                        int[] iArr = (int[]) byteOrder;
                                        if (iArr.length == 1) {
                                            return (double) iArr[0];
                                        }
                                        throw new NumberFormatException(str);
                                    } else if (byteOrder instanceof double[]) {
                                        double[] dArr = (double[]) byteOrder;
                                        if (dArr.length == 1) {
                                            return dArr[0];
                                        }
                                        throw new NumberFormatException(str);
                                    } else if (byteOrder instanceof Rational[]) {
                                        Rational[] rationalArr = (Rational[]) byteOrder;
                                        if (rationalArr.length == 1) {
                                            return rationalArr[0].calculate();
                                        }
                                        throw new NumberFormatException(str);
                                    } else {
                                        throw new NumberFormatException("Couldn't find a double value");
                                    }
                                }
                            }

                            public int getIntValue(ByteOrder byteOrder) {
                                byteOrder = getValue(byteOrder);
                                if (byteOrder == null) {
                                    throw new NumberFormatException("NULL can't be converted to a integer value");
                                } else if (byteOrder instanceof String) {
                                    return Integer.parseInt((String) byteOrder);
                                } else {
                                    String str = "There are more than one component";
                                    if (byteOrder instanceof long[]) {
                                        long[] jArr = (long[]) byteOrder;
                                        if (jArr.length == 1) {
                                            return (int) jArr[0];
                                        }
                                        throw new NumberFormatException(str);
                                    } else if (byteOrder instanceof int[]) {
                                        int[] iArr = (int[]) byteOrder;
                                        if (iArr.length == 1) {
                                            return iArr[0];
                                        }
                                        throw new NumberFormatException(str);
                                    } else {
                                        throw new NumberFormatException("Couldn't find a integer value");
                                    }
                                }
                            }

                            public String getStringValue(ByteOrder byteOrder) {
                                byteOrder = getValue(byteOrder);
                                if (byteOrder == null) {
                                    return null;
                                }
                                if (byteOrder instanceof String) {
                                    return (String) byteOrder;
                                }
                                StringBuilder stringBuilder = new StringBuilder();
                                String str = ",";
                                int i = 0;
                                if (byteOrder instanceof long[]) {
                                    long[] jArr = (long[]) byteOrder;
                                    while (i < jArr.length) {
                                        stringBuilder.append(jArr[i]);
                                        i++;
                                        if (i != jArr.length) {
                                            stringBuilder.append(str);
                                        }
                                    }
                                    return stringBuilder.toString();
                                } else if (byteOrder instanceof int[]) {
                                    int[] iArr = (int[]) byteOrder;
                                    while (i < iArr.length) {
                                        stringBuilder.append(iArr[i]);
                                        i++;
                                        if (i != iArr.length) {
                                            stringBuilder.append(str);
                                        }
                                    }
                                    return stringBuilder.toString();
                                } else if (byteOrder instanceof double[]) {
                                    double[] dArr = (double[]) byteOrder;
                                    while (i < dArr.length) {
                                        stringBuilder.append(dArr[i]);
                                        i++;
                                        if (i != dArr.length) {
                                            stringBuilder.append(str);
                                        }
                                    }
                                    return stringBuilder.toString();
                                } else if (!(byteOrder instanceof Rational[])) {
                                    return null;
                                } else {
                                    Rational[] rationalArr = (Rational[]) byteOrder;
                                    while (i < rationalArr.length) {
                                        stringBuilder.append(rationalArr[i].numerator);
                                        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
                                        stringBuilder.append(rationalArr[i].denominator);
                                        i++;
                                        if (i != rationalArr.length) {
                                            stringBuilder.append(str);
                                        }
                                    }
                                    return stringBuilder.toString();
                                }
                            }

                            public int size() {
                                return ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[this.format] * this.numberOfComponents;
                            }
                        }

                        @RestrictTo({Scope.LIBRARY})
                        @Retention(RetentionPolicy.SOURCE)
                        public @interface ExifStreamType {
                        }

                        static class ExifTag {
                            public final String name;
                            public final int number;
                            public final int primaryFormat;
                            public final int secondaryFormat;

                            ExifTag(String str, int i, int i2) {
                                this.name = str;
                                this.number = i;
                                this.primaryFormat = i2;
                                this.secondaryFormat = -1;
                            }

                            ExifTag(String str, int i, int i2, int i3) {
                                this.name = str;
                                this.number = i;
                                this.primaryFormat = i2;
                                this.secondaryFormat = i3;
                            }

                            boolean isFormatCompatible(int i) {
                                int i2 = this.primaryFormat;
                                if (i2 != 7) {
                                    if (i != 7) {
                                        if (i2 != i) {
                                            int i3 = this.secondaryFormat;
                                            if (i3 != i) {
                                                if ((i2 == 4 || i3 == 4) && i == 3) {
                                                    return true;
                                                }
                                                if ((this.primaryFormat == 9 || this.secondaryFormat == 9) && i == 8) {
                                                    return true;
                                                }
                                                if ((this.primaryFormat == 12 || this.secondaryFormat == 12) && i == 11) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        }

                        @RestrictTo({Scope.LIBRARY})
                        @Retention(RetentionPolicy.SOURCE)
                        public @interface IfdType {
                        }

                        private static class Rational {
                            public final long denominator;
                            public final long numerator;

                            Rational(double d) {
                                this((long) (d * 10000.0d), 10000);
                            }

                            Rational(long j, long j2) {
                                if (j2 == 0) {
                                    this.numerator = 0;
                                    this.denominator = 1;
                                    return;
                                }
                                this.numerator = j;
                                this.denominator = j2;
                            }

                            public String toString() {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this.numerator);
                                stringBuilder.append("/");
                                stringBuilder.append(this.denominator);
                                return stringBuilder.toString();
                            }

                            public double calculate() {
                                double d = (double) this.numerator;
                                double d2 = (double) this.denominator;
                                Double.isNaN(d);
                                Double.isNaN(d2);
                                return d / d2;
                            }
                        }

                        private boolean isOrfFormat(byte[] r1) throws java.io.IOException {
                            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.exifinterface.media.ExifInterface.isOrfFormat(byte[]):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
                            /*
                            r0 = this;
                            r0 = 0;
                            r1 = 0;
                            r2 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream;
                            r2.<init>(r4);
                            r4 = r3.readByteOrder(r2);
                            r3.mExifByteOrder = r4;
                            r4 = r3.mExifByteOrder;
                            r2.setByteOrder(r4);
                            r4 = r2.readShort();
                            r1 = 20306; // 0x4f52 float:2.8455E-41 double:1.00325E-319;
                            if (r4 == r1) goto L_0x001e;
                            r1 = 21330; // 0x5352 float:2.989E-41 double:1.05384E-319;
                            if (r4 != r1) goto L_0x001f;
                            r0 = 1;
                            r2.close();
                            return r0;
                            r4 = move-exception;
                            goto L_0x0029;
                            goto L_0x0030;
                        L_0x0027:
                            r4 = move-exception;
                            r2 = r1;
                            if (r2 == 0) goto L_0x002e;
                            r2.close();
                            throw r4;
                        L_0x002f:
                            r2 = r1;
                            if (r2 == 0) goto L_0x0035;
                            r2.close();
                            return r0;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.isOrfFormat(byte[]):boolean");
                        }

                        private boolean isRw2Format(byte[] r1) throws java.io.IOException {
                            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.exifinterface.media.ExifInterface.isRw2Format(byte[]):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
                            /*
                            r0 = this;
                            r0 = 0;
                            r1 = 0;
                            r2 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream;
                            r2.<init>(r4);
                            r4 = r3.readByteOrder(r2);
                            r3.mExifByteOrder = r4;
                            r4 = r3.mExifByteOrder;
                            r2.setByteOrder(r4);
                            r4 = r2.readShort();
                            r1 = 85;
                            if (r4 != r1) goto L_0x001b;
                            r0 = 1;
                            r2.close();
                            return r0;
                            r4 = move-exception;
                            goto L_0x0025;
                            goto L_0x002c;
                        L_0x0023:
                            r4 = move-exception;
                            r2 = r1;
                            if (r2 == 0) goto L_0x002a;
                            r2.close();
                            throw r4;
                        L_0x002b:
                            r2 = r1;
                            if (r2 == 0) goto L_0x0031;
                            r2.close();
                            return r0;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.isRw2Format(byte[]):boolean");
                        }

                        private static boolean isSeekableFD(java.io.FileDescriptor r1) {
                            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.exifinterface.media.ExifInterface.isSeekableFD(java.io.FileDescriptor):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
                            /*
                            r0 = android.os.Build.VERSION.SDK_INT;
                            r1 = 0;
                            r2 = 21;
                            if (r0 < r2) goto L_0x001c;
                            r2 = 0;
                            r0 = android.system.OsConstants.SEEK_CUR;
                            android.system.Os.lseek(r4, r2, r0);
                            r4 = 1;
                            return r4;
                            r4 = DEBUG;
                            if (r4 == 0) goto L_0x001c;
                            r4 = "ExifInterface";
                            r0 = "The file descriptor for the given input is not seekable";
                            android.util.Log.d(r4, r0);
                            return r1;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.isSeekableFD(java.io.FileDescriptor):boolean");
                        }

                        static {
                            Integer valueOf = Integer.valueOf(3);
                            Integer[] numArr = new Integer[4];
                            Integer valueOf2 = Integer.valueOf(1);
                            numArr[0] = valueOf2;
                            numArr[1] = Integer.valueOf(6);
                            Integer valueOf3 = Integer.valueOf(2);
                            numArr[2] = valueOf;
                            Integer valueOf4 = Integer.valueOf(8);
                            numArr[3] = valueOf4;
                            ROTATION_ORDER = Arrays.asList(numArr);
                            numArr = new Integer[4];
                            Integer valueOf5 = Integer.valueOf(7);
                            numArr[1] = valueOf5;
                            numArr[2] = Integer.valueOf(4);
                            Integer valueOf6 = Integer.valueOf(5);
                            numArr[3] = valueOf6;
                            FLIPPED_ROTATION_ORDER = Arrays.asList(numArr);
                            r3 = new ExifTag[10][];
                            ExifTag[] exifTagArr = IFD_TIFF_TAGS;
                            r3[0] = exifTagArr;
                            r3[1] = IFD_EXIF_TAGS;
                            r3[2] = IFD_GPS_TAGS;
                            r3[3] = IFD_INTEROPERABILITY_TAGS;
                            r3[4] = IFD_THUMBNAIL_TAGS;
                            r3[5] = exifTagArr;
                            r3[6] = ORF_MAKER_NOTE_TAGS;
                            r3[7] = ORF_CAMERA_SETTINGS_TAGS;
                            r3[8] = ORF_IMAGE_PROCESSING_TAGS;
                            r3[9] = PEF_TAGS;
                            EXIF_TAGS = r3;
                            r3 = EXIF_TAGS;
                            sExifTagMapsForReading = new HashMap[r3.length];
                            sExifTagMapsForWriting = new HashMap[r3.length];
                            sFormatterPrimary.setTimeZone(TimeZone.getTimeZone("UTC"));
                            sFormatterSecondary.setTimeZone(TimeZone.getTimeZone("UTC"));
                            for (int i = 0; i < EXIF_TAGS.length; i++) {
                                sExifTagMapsForReading[i] = new HashMap();
                                sExifTagMapsForWriting[i] = new HashMap();
                                for (ExifTag exifTag : EXIF_TAGS[i]) {
                                    sExifTagMapsForReading[i].put(Integer.valueOf(exifTag.number), exifTag);
                                    sExifTagMapsForWriting[i].put(exifTag.name, exifTag);
                                }
                            }
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[0].number), valueOf6);
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[1].number), valueOf2);
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[2].number), valueOf3);
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[3].number), valueOf);
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[4].number), valueOf5);
                            sExifPointerTagMap.put(Integer.valueOf(EXIF_POINTER_TAGS[5].number), valueOf4);
                        }

                        public ExifInterface(@NonNull File file) throws IOException {
                            ExifTag[][] exifTagArr = EXIF_TAGS;
                            this.mAttributes = new HashMap[exifTagArr.length];
                            this.mAttributesOffsets = new HashSet(exifTagArr.length);
                            this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
                            if (file != null) {
                                initForFilename(file.getAbsolutePath());
                                return;
                            }
                            throw new NullPointerException("file cannot be null");
                        }

                        public ExifInterface(@NonNull String str) throws IOException {
                            ExifTag[][] exifTagArr = EXIF_TAGS;
                            this.mAttributes = new HashMap[exifTagArr.length];
                            this.mAttributesOffsets = new HashSet(exifTagArr.length);
                            this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
                            if (str != null) {
                                initForFilename(str);
                                return;
                            }
                            throw new NullPointerException("filename cannot be null");
                        }

                        public ExifInterface(@NonNull FileDescriptor fileDescriptor) throws IOException {
                            Throwable th;
                            ExifTag[][] exifTagArr = EXIF_TAGS;
                            this.mAttributes = new HashMap[exifTagArr.length];
                            this.mAttributesOffsets = new HashSet(exifTagArr.length);
                            this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
                            if (fileDescriptor != null) {
                                Closeable closeable = null;
                                this.mAssetInputStream = null;
                                this.mFilename = null;
                                Object obj = null;
                                if (VERSION.SDK_INT < 21 || !isSeekableFD(fileDescriptor)) {
                                    this.mSeekableFileDescriptor = null;
                                } else {
                                    this.mSeekableFileDescriptor = fileDescriptor;
                                    try {
                                        fileDescriptor = Os.dup(fileDescriptor);
                                        obj = 1;
                                    } catch (FileDescriptor fileDescriptor2) {
                                        throw new IOException("Failed to duplicate file descriptor", fileDescriptor2);
                                    }
                                }
                                try {
                                    Closeable fileInputStream = new FileInputStream(fileDescriptor2);
                                    try {
                                        loadAttributes(fileInputStream);
                                        closeQuietly(fileInputStream);
                                        if (obj != null) {
                                            closeFileDescriptor(fileDescriptor2);
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th2) {
                                        Closeable closeable2 = fileInputStream;
                                        th = th2;
                                        closeable = closeable2;
                                        closeQuietly(closeable);
                                        if (obj != null) {
                                            closeFileDescriptor(fileDescriptor2);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    closeQuietly(closeable);
                                    if (obj != null) {
                                        closeFileDescriptor(fileDescriptor2);
                                    }
                                    throw th;
                                }
                            }
                            throw new NullPointerException("fileDescriptor cannot be null");
                        }

                        public ExifInterface(@NonNull InputStream inputStream) throws IOException {
                            this(inputStream, 0);
                        }

                        public ExifInterface(@NonNull InputStream inputStream, int i) throws IOException {
                            ExifTag[][] exifTagArr = EXIF_TAGS;
                            this.mAttributes = new HashMap[exifTagArr.length];
                            this.mAttributesOffsets = new HashSet(exifTagArr.length);
                            this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
                            if (inputStream != null) {
                                this.mFilename = null;
                                if ((i == 1 ? 1 : 0) != 0) {
                                    i = new BufferedInputStream(inputStream, 5000);
                                    if (isExifDataOnly(i) == null) {
                                        Log.w(TAG, "Given data does not follow the structure of an Exif-only data.");
                                        return;
                                    }
                                    this.mIsExifDataOnly = true;
                                    this.mAssetInputStream = null;
                                    this.mSeekableFileDescriptor = null;
                                    inputStream = i;
                                } else if ((inputStream instanceof AssetInputStream) != 0) {
                                    this.mAssetInputStream = (AssetInputStream) inputStream;
                                    this.mSeekableFileDescriptor = null;
                                } else {
                                    if ((inputStream instanceof FileInputStream) != 0) {
                                        FileInputStream fileInputStream = (FileInputStream) inputStream;
                                        if (isSeekableFD(fileInputStream.getFD())) {
                                            this.mAssetInputStream = null;
                                            this.mSeekableFileDescriptor = fileInputStream.getFD();
                                        }
                                    }
                                    this.mAssetInputStream = null;
                                    this.mSeekableFileDescriptor = null;
                                }
                                loadAttributes(inputStream);
                                return;
                            }
                            throw new NullPointerException("inputStream cannot be null");
                        }

                        public static boolean isSupportedMimeType(@NonNull String str) {
                            if (str != null) {
                                str = str.toLowerCase(Locale.ROOT);
                                Object obj = -1;
                                switch (str.hashCode()) {
                                    case -1875291391:
                                        if (str.equals("image/x-fuji-raf") != null) {
                                            obj = 10;
                                            break;
                                        }
                                        break;
                                    case -1635437028:
                                        if (str.equals("image/x-samsung-srw") != null) {
                                            obj = 9;
                                            break;
                                        }
                                        break;
                                    case -1594371159:
                                        if (str.equals("image/x-sony-arw") != null) {
                                            obj = 5;
                                            break;
                                        }
                                        break;
                                    case -1487464693:
                                        if (str.equals("image/heic") != null) {
                                            obj = 11;
                                            break;
                                        }
                                        break;
                                    case -1487464690:
                                        if (str.equals("image/heif") != null) {
                                            obj = 12;
                                            break;
                                        }
                                        break;
                                    case -1487394660:
                                        if (str.equals("image/jpeg") != null) {
                                            obj = null;
                                            break;
                                        }
                                        break;
                                    case -1487018032:
                                        if (str.equals("image/webp") != null) {
                                            obj = 14;
                                            break;
                                        }
                                        break;
                                    case -1423313290:
                                        if (str.equals("image/x-adobe-dng") != null) {
                                            obj = 1;
                                            break;
                                        }
                                        break;
                                    case -985160897:
                                        if (str.equals("image/x-panasonic-rw2") != null) {
                                            obj = 6;
                                            break;
                                        }
                                        break;
                                    case -879258763:
                                        if (str.equals("image/png") != null) {
                                            obj = 13;
                                            break;
                                        }
                                        break;
                                    case -332763809:
                                        if (str.equals("image/x-pentax-pef") != null) {
                                            obj = 8;
                                            break;
                                        }
                                        break;
                                    case 1378106698:
                                        if (str.equals("image/x-olympus-orf") != null) {
                                            obj = 7;
                                            break;
                                        }
                                        break;
                                    case 2099152104:
                                        if (str.equals("image/x-nikon-nef") != null) {
                                            obj = 3;
                                            break;
                                        }
                                        break;
                                    case 2099152524:
                                        if (str.equals("image/x-nikon-nrw") != null) {
                                            obj = 4;
                                            break;
                                        }
                                        break;
                                    case 2111234748:
                                        if (str.equals("image/x-canon-cr2") != null) {
                                            obj = 2;
                                            break;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                                switch (obj) {
                                    case null:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                        return true;
                                    default:
                                        return false;
                                }
                            }
                            throw new NullPointerException("mimeType shouldn't be null");
                        }

                        @Nullable
                        private ExifAttribute getExifAttribute(@NonNull String str) {
                            if (str != null) {
                                if (TAG_ISO_SPEED_RATINGS.equals(str)) {
                                    if (DEBUG != null) {
                                        Log.d(TAG, "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                                    }
                                    str = TAG_PHOTOGRAPHIC_SENSITIVITY;
                                }
                                for (int i = 0; i < EXIF_TAGS.length; i++) {
                                    ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[i].get(str);
                                    if (exifAttribute != null) {
                                        return exifAttribute;
                                    }
                                }
                                return null;
                            }
                            throw new NullPointerException("tag shouldn't be null");
                        }

                        @androidx.annotation.Nullable
                        public java.lang.String getAttribute(@androidx.annotation.NonNull java.lang.String r6) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r5 = this;
                            if (r6 == 0) goto L_0x00b8;
                        L_0x0002:
                            r0 = r5.getExifAttribute(r6);
                            r1 = 0;
                            if (r0 == 0) goto L_0x00b7;
                        L_0x0009:
                            r2 = sTagSetForCompatibility;
                            r2 = r2.contains(r6);
                            if (r2 != 0) goto L_0x0018;
                        L_0x0011:
                            r6 = r5.mExifByteOrder;
                            r6 = r0.getStringValue(r6);
                            return r6;
                        L_0x0018:
                            r2 = "GPSTimeStamp";
                            r6 = r6.equals(r2);
                            if (r6 == 0) goto L_0x00ac;
                        L_0x0020:
                            r6 = r0.format;
                            r2 = 5;
                            r3 = "ExifInterface";
                            if (r6 == r2) goto L_0x0042;
                        L_0x0027:
                            r2 = 10;
                            if (r6 == r2) goto L_0x0042;
                        L_0x002b:
                            r6 = new java.lang.StringBuilder;
                            r6.<init>();
                            r2 = "GPS Timestamp format is not rational. format=";
                            r6.append(r2);
                            r0 = r0.format;
                            r6.append(r0);
                            r6 = r6.toString();
                            android.util.Log.w(r3, r6);
                            return r1;
                        L_0x0042:
                            r6 = r5.mExifByteOrder;
                            r6 = r0.getValue(r6);
                            r6 = (androidx.exifinterface.media.ExifInterface.Rational[]) r6;
                            if (r6 == 0) goto L_0x0093;
                        L_0x004c:
                            r0 = r6.length;
                            r2 = 3;
                            if (r0 == r2) goto L_0x0051;
                        L_0x0050:
                            goto L_0x0093;
                        L_0x0051:
                            r0 = new java.lang.Object[r2];
                            r1 = 0;
                            r2 = r6[r1];
                            r2 = r2.numerator;
                            r2 = (float) r2;
                            r3 = r6[r1];
                            r3 = r3.denominator;
                            r3 = (float) r3;
                            r2 = r2 / r3;
                            r2 = (int) r2;
                            r2 = java.lang.Integer.valueOf(r2);
                            r0[r1] = r2;
                            r1 = 1;
                            r2 = r6[r1];
                            r2 = r2.numerator;
                            r2 = (float) r2;
                            r3 = r6[r1];
                            r3 = r3.denominator;
                            r3 = (float) r3;
                            r2 = r2 / r3;
                            r2 = (int) r2;
                            r2 = java.lang.Integer.valueOf(r2);
                            r0[r1] = r2;
                            r1 = 2;
                            r2 = r6[r1];
                            r2 = r2.numerator;
                            r2 = (float) r2;
                            r6 = r6[r1];
                            r3 = r6.denominator;
                            r6 = (float) r3;
                            r2 = r2 / r6;
                            r6 = (int) r2;
                            r6 = java.lang.Integer.valueOf(r6);
                            r0[r1] = r6;
                            r6 = "%02d:%02d:%02d";
                            r6 = java.lang.String.format(r6, r0);
                            return r6;
                        L_0x0093:
                            r0 = new java.lang.StringBuilder;
                            r0.<init>();
                            r2 = "Invalid GPS Timestamp array. array=";
                            r0.append(r2);
                            r6 = java.util.Arrays.toString(r6);
                            r0.append(r6);
                            r6 = r0.toString();
                            android.util.Log.w(r3, r6);
                            return r1;
                        L_0x00ac:
                            r6 = r5.mExifByteOrder;	 Catch:{ NumberFormatException -> 0x00b7 }
                            r2 = r0.getDoubleValue(r6);	 Catch:{ NumberFormatException -> 0x00b7 }
                            r6 = java.lang.Double.toString(r2);	 Catch:{ NumberFormatException -> 0x00b7 }
                            return r6;
                        L_0x00b7:
                            return r1;
                        L_0x00b8:
                            r6 = new java.lang.NullPointerException;
                            r0 = "tag shouldn't be null";
                            r6.<init>(r0);
                            throw r6;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getAttribute(java.lang.String):java.lang.String");
                        }

                        public int getAttributeInt(@androidx.annotation.NonNull java.lang.String r2, int r3) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r1 = this;
                            if (r2 == 0) goto L_0x0011;
                        L_0x0002:
                            r2 = r1.getExifAttribute(r2);
                            if (r2 != 0) goto L_0x0009;
                        L_0x0008:
                            return r3;
                        L_0x0009:
                            r0 = r1.mExifByteOrder;	 Catch:{ NumberFormatException -> 0x0010 }
                            r2 = r2.getIntValue(r0);	 Catch:{ NumberFormatException -> 0x0010 }
                            return r2;
                        L_0x0010:
                            return r3;
                        L_0x0011:
                            r2 = new java.lang.NullPointerException;
                            r3 = "tag shouldn't be null";
                            r2.<init>(r3);
                            throw r2;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getAttributeInt(java.lang.String, int):int");
                        }

                        public double getAttributeDouble(@androidx.annotation.NonNull java.lang.String r2, double r3) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r1 = this;
                            if (r2 == 0) goto L_0x0011;
                        L_0x0002:
                            r2 = r1.getExifAttribute(r2);
                            if (r2 != 0) goto L_0x0009;
                        L_0x0008:
                            return r3;
                        L_0x0009:
                            r0 = r1.mExifByteOrder;	 Catch:{ NumberFormatException -> 0x0010 }
                            r2 = r2.getDoubleValue(r0);	 Catch:{ NumberFormatException -> 0x0010 }
                            return r2;
                        L_0x0010:
                            return r3;
                        L_0x0011:
                            r2 = new java.lang.NullPointerException;
                            r3 = "tag shouldn't be null";
                            r2.<init>(r3);
                            throw r2;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getAttributeDouble(java.lang.String, double):double");
                        }

                        public void setAttribute(@androidx.annotation.NonNull java.lang.String r18, @androidx.annotation.Nullable java.lang.String r19) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r17 = this;
                            r0 = r17;
                            r1 = r18;
                            r2 = r19;
                            if (r1 == 0) goto L_0x036e;
                        L_0x0008:
                            r3 = "DateTime";
                            r3 = r3.equals(r1);
                            r4 = " : ";
                            r5 = "Invalid value for ";
                            r6 = "ExifInterface";
                            if (r3 != 0) goto L_0x0026;
                        L_0x0016:
                            r3 = "DateTimeOriginal";
                            r3 = r3.equals(r1);
                            if (r3 != 0) goto L_0x0026;
                        L_0x001e:
                            r3 = "DateTimeDigitized";
                            r3 = r3.equals(r1);
                            if (r3 == 0) goto L_0x006d;
                        L_0x0026:
                            if (r2 == 0) goto L_0x006d;
                        L_0x0028:
                            r3 = DATETIME_PRIMARY_FORMAT_PATTERN;
                            r3 = r3.matcher(r2);
                            r3 = r3.find();
                            r7 = DATETIME_SECONDARY_FORMAT_PATTERN;
                            r7 = r7.matcher(r2);
                            r7 = r7.find();
                            r8 = r19.length();
                            r9 = 19;
                            if (r8 != r9) goto L_0x0054;
                        L_0x0044:
                            if (r3 != 0) goto L_0x0049;
                        L_0x0046:
                            if (r7 != 0) goto L_0x0049;
                        L_0x0048:
                            goto L_0x0054;
                        L_0x0049:
                            if (r7 == 0) goto L_0x006d;
                        L_0x004b:
                            r3 = "-";
                            r7 = ":";
                            r2 = r2.replaceAll(r3, r7);
                            goto L_0x006d;
                        L_0x0054:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r3.append(r5);
                            r3.append(r1);
                            r3.append(r4);
                            r3.append(r2);
                            r1 = r3.toString();
                            android.util.Log.w(r6, r1);
                            return;
                        L_0x006d:
                            r3 = "ISOSpeedRatings";
                            r3 = r3.equals(r1);
                            if (r3 == 0) goto L_0x0080;
                        L_0x0075:
                            r1 = DEBUG;
                            if (r1 == 0) goto L_0x007e;
                        L_0x0079:
                            r1 = "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.";
                            android.util.Log.d(r6, r1);
                        L_0x007e:
                            r1 = "PhotographicSensitivity";
                        L_0x0080:
                            r3 = 2;
                            r7 = 1;
                            if (r2 == 0) goto L_0x0119;
                        L_0x0084:
                            r8 = sTagSetForCompatibility;
                            r8 = r8.contains(r1);
                            if (r8 == 0) goto L_0x0119;
                        L_0x008c:
                            r8 = "GPSTimeStamp";
                            r8 = r1.equals(r8);
                            if (r8 == 0) goto L_0x00f2;
                        L_0x0094:
                            r8 = GPS_TIMESTAMP_PATTERN;
                            r8 = r8.matcher(r2);
                            r9 = r8.find();
                            if (r9 != 0) goto L_0x00b9;
                        L_0x00a0:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r3.append(r5);
                            r3.append(r1);
                            r3.append(r4);
                            r3.append(r2);
                            r1 = r3.toString();
                            android.util.Log.w(r6, r1);
                            return;
                        L_0x00b9:
                            r2 = new java.lang.StringBuilder;
                            r2.<init>();
                            r4 = r8.group(r7);
                            r4 = java.lang.Integer.parseInt(r4);
                            r2.append(r4);
                            r4 = "/1,";
                            r2.append(r4);
                            r5 = r8.group(r3);
                            r5 = java.lang.Integer.parseInt(r5);
                            r2.append(r5);
                            r2.append(r4);
                            r4 = 3;
                            r4 = r8.group(r4);
                            r4 = java.lang.Integer.parseInt(r4);
                            r2.append(r4);
                            r4 = "/1";
                            r2.append(r4);
                            r2 = r2.toString();
                            goto L_0x0119;
                        L_0x00f2:
                            r8 = java.lang.Double.parseDouble(r2);	 Catch:{ NumberFormatException -> 0x0100 }
                            r10 = new androidx.exifinterface.media.ExifInterface$Rational;	 Catch:{ NumberFormatException -> 0x0100 }
                            r10.<init>(r8);	 Catch:{ NumberFormatException -> 0x0100 }
                            r2 = r10.toString();	 Catch:{ NumberFormatException -> 0x0100 }
                            goto L_0x0119;
                        L_0x0100:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r3.append(r5);
                            r3.append(r1);
                            r3.append(r4);
                            r3.append(r2);
                            r1 = r3.toString();
                            android.util.Log.w(r6, r1);
                            return;
                        L_0x0119:
                            r4 = 0;
                            r5 = 0;
                        L_0x011b:
                            r8 = EXIF_TAGS;
                            r8 = r8.length;
                            if (r5 >= r8) goto L_0x036d;
                        L_0x0120:
                            r8 = 4;
                            if (r5 != r8) goto L_0x0129;
                        L_0x0123:
                            r8 = r0.mHasThumbnail;
                            if (r8 != 0) goto L_0x0129;
                        L_0x0127:
                            goto L_0x0365;
                        L_0x0129:
                            r8 = sExifTagMapsForWriting;
                            r8 = r8[r5];
                            r8 = r8.get(r1);
                            r8 = (androidx.exifinterface.media.ExifInterface.ExifTag) r8;
                            if (r8 == 0) goto L_0x0365;
                        L_0x0135:
                            if (r2 != 0) goto L_0x0140;
                        L_0x0137:
                            r8 = r0.mAttributes;
                            r8 = r8[r5];
                            r8.remove(r1);
                            goto L_0x0365;
                        L_0x0140:
                            r9 = guessDataFormat(r2);
                            r10 = r8.primaryFormat;
                            r11 = r9.first;
                            r11 = (java.lang.Integer) r11;
                            r11 = r11.intValue();
                            r12 = -1;
                            if (r10 == r11) goto L_0x0217;
                        L_0x0151:
                            r10 = r8.primaryFormat;
                            r11 = r9.second;
                            r11 = (java.lang.Integer) r11;
                            r11 = r11.intValue();
                            if (r10 != r11) goto L_0x015f;
                        L_0x015d:
                            goto L_0x0217;
                        L_0x015f:
                            r10 = r8.secondaryFormat;
                            if (r10 == r12) goto L_0x017d;
                        L_0x0163:
                            r11 = r9.first;
                            r11 = (java.lang.Integer) r11;
                            r11 = r11.intValue();
                            if (r10 == r11) goto L_0x0179;
                        L_0x016d:
                            r10 = r8.secondaryFormat;
                            r11 = r9.second;
                            r11 = (java.lang.Integer) r11;
                            r11 = r11.intValue();
                            if (r10 != r11) goto L_0x017d;
                        L_0x0179:
                            r8 = r8.secondaryFormat;
                            goto L_0x0219;
                        L_0x017d:
                            r10 = r8.primaryFormat;
                            if (r10 == r7) goto L_0x0214;
                        L_0x0181:
                            r11 = 7;
                            if (r10 == r11) goto L_0x0214;
                        L_0x0184:
                            if (r10 != r3) goto L_0x0188;
                        L_0x0186:
                            goto L_0x0214;
                        L_0x0188:
                            r10 = DEBUG;
                            if (r10 == 0) goto L_0x0365;
                        L_0x018c:
                            r10 = new java.lang.StringBuilder;
                            r10.<init>();
                            r11 = "Given tag (";
                            r10.append(r11);
                            r10.append(r1);
                            r11 = ") value didn't match with one of expected formats: ";
                            r10.append(r11);
                            r11 = IFD_FORMAT_NAMES;
                            r13 = r8.primaryFormat;
                            r11 = r11[r13];
                            r10.append(r11);
                            r11 = r8.secondaryFormat;
                            r13 = "";
                            r14 = ", ";
                            if (r11 != r12) goto L_0x01b1;
                        L_0x01af:
                            r8 = r13;
                            goto L_0x01c6;
                        L_0x01b1:
                            r11 = new java.lang.StringBuilder;
                            r11.<init>();
                            r11.append(r14);
                            r15 = IFD_FORMAT_NAMES;
                            r8 = r8.secondaryFormat;
                            r8 = r15[r8];
                            r11.append(r8);
                            r8 = r11.toString();
                        L_0x01c6:
                            r10.append(r8);
                            r8 = " (guess: ";
                            r10.append(r8);
                            r8 = IFD_FORMAT_NAMES;
                            r11 = r9.first;
                            r11 = (java.lang.Integer) r11;
                            r11 = r11.intValue();
                            r8 = r8[r11];
                            r10.append(r8);
                            r8 = r9.second;
                            r8 = (java.lang.Integer) r8;
                            r8 = r8.intValue();
                            if (r8 != r12) goto L_0x01e8;
                        L_0x01e7:
                            goto L_0x0203;
                        L_0x01e8:
                            r8 = new java.lang.StringBuilder;
                            r8.<init>();
                            r8.append(r14);
                            r11 = IFD_FORMAT_NAMES;
                            r9 = r9.second;
                            r9 = (java.lang.Integer) r9;
                            r9 = r9.intValue();
                            r9 = r11[r9];
                            r8.append(r9);
                            r13 = r8.toString();
                        L_0x0203:
                            r10.append(r13);
                            r8 = ")";
                            r10.append(r8);
                            r8 = r10.toString();
                            android.util.Log.d(r6, r8);
                            goto L_0x0365;
                        L_0x0214:
                            r8 = r8.primaryFormat;
                            goto L_0x0219;
                        L_0x0217:
                            r8 = r8.primaryFormat;
                        L_0x0219:
                            r9 = "/";
                            r10 = ",";
                            switch(r8) {
                                case 1: goto L_0x0358;
                                case 2: goto L_0x034b;
                                case 3: goto L_0x0325;
                                case 4: goto L_0x02ff;
                                case 5: goto L_0x02c4;
                                case 6: goto L_0x0220;
                                case 7: goto L_0x034b;
                                case 8: goto L_0x0220;
                                case 9: goto L_0x029f;
                                case 10: goto L_0x0260;
                                case 11: goto L_0x0220;
                                case 12: goto L_0x023b;
                                default: goto L_0x0220;
                            };
                        L_0x0220:
                            r15 = 1;
                            r3 = DEBUG;
                            if (r3 == 0) goto L_0x0366;
                        L_0x0225:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r4 = "Data format isn't one of expected formats: ";
                            r3.append(r4);
                            r3.append(r8);
                            r3 = r3.toString();
                            android.util.Log.d(r6, r3);
                            goto L_0x0366;
                        L_0x023b:
                            r8 = r2.split(r10, r12);
                            r9 = r8.length;
                            r9 = new double[r9];
                            r10 = 0;
                        L_0x0243:
                            r11 = r8.length;
                            if (r10 >= r11) goto L_0x0251;
                        L_0x0246:
                            r11 = r8[r10];
                            r11 = java.lang.Double.parseDouble(r11);
                            r9[r10] = r11;
                            r10 = r10 + 1;
                            goto L_0x0243;
                        L_0x0251:
                            r8 = r0.mAttributes;
                            r8 = r8[r5];
                            r10 = r0.mExifByteOrder;
                            r9 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createDouble(r9, r10);
                            r8.put(r1, r9);
                            goto L_0x0365;
                        L_0x0260:
                            r8 = r2.split(r10, r12);
                            r10 = r8.length;
                            r10 = new androidx.exifinterface.media.ExifInterface.Rational[r10];
                            r11 = 0;
                        L_0x0268:
                            r13 = r8.length;
                            if (r11 >= r13) goto L_0x0290;
                        L_0x026b:
                            r13 = r8[r11];
                            r13 = r13.split(r9, r12);
                            r14 = new androidx.exifinterface.media.ExifInterface$Rational;
                            r15 = r13[r4];
                            r3 = java.lang.Double.parseDouble(r15);
                            r3 = (long) r3;
                            r13 = r13[r7];
                            r16 = r8;
                            r7 = java.lang.Double.parseDouble(r13);
                            r7 = (long) r7;
                            r14.<init>(r3, r7);
                            r10[r11] = r14;
                            r11 = r11 + 1;
                            r8 = r16;
                            r3 = 2;
                            r4 = 0;
                            r7 = 1;
                            goto L_0x0268;
                        L_0x0290:
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r4 = r0.mExifByteOrder;
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createSRational(r10, r4);
                            r3.put(r1, r4);
                            goto L_0x0365;
                        L_0x029f:
                            r3 = r2.split(r10, r12);
                            r4 = r3.length;
                            r4 = new int[r4];
                            r7 = 0;
                        L_0x02a7:
                            r8 = r3.length;
                            if (r7 >= r8) goto L_0x02b5;
                        L_0x02aa:
                            r8 = r3[r7];
                            r8 = java.lang.Integer.parseInt(r8);
                            r4[r7] = r8;
                            r7 = r7 + 1;
                            goto L_0x02a7;
                        L_0x02b5:
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r7 = r0.mExifByteOrder;
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createSLong(r4, r7);
                            r3.put(r1, r4);
                            goto L_0x0365;
                        L_0x02c4:
                            r3 = r2.split(r10, r12);
                            r4 = r3.length;
                            r4 = new androidx.exifinterface.media.ExifInterface.Rational[r4];
                            r7 = 0;
                        L_0x02cc:
                            r8 = r3.length;
                            if (r7 >= r8) goto L_0x02f0;
                        L_0x02cf:
                            r8 = r3[r7];
                            r8 = r8.split(r9, r12);
                            r10 = new androidx.exifinterface.media.ExifInterface$Rational;
                            r11 = 0;
                            r13 = r8[r11];
                            r13 = java.lang.Double.parseDouble(r13);
                            r13 = (long) r13;
                            r15 = 1;
                            r8 = r8[r15];
                            r11 = java.lang.Double.parseDouble(r8);
                            r11 = (long) r11;
                            r10.<init>(r13, r11);
                            r4[r7] = r10;
                            r7 = r7 + 1;
                            r12 = -1;
                            goto L_0x02cc;
                        L_0x02f0:
                            r15 = 1;
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r7 = r0.mExifByteOrder;
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createURational(r4, r7);
                            r3.put(r1, r4);
                            goto L_0x0366;
                        L_0x02ff:
                            r3 = -1;
                            r15 = 1;
                            r3 = r2.split(r10, r3);
                            r4 = r3.length;
                            r4 = new long[r4];
                            r7 = 0;
                        L_0x0309:
                            r8 = r3.length;
                            if (r7 >= r8) goto L_0x0317;
                        L_0x030c:
                            r8 = r3[r7];
                            r8 = java.lang.Long.parseLong(r8);
                            r4[r7] = r8;
                            r7 = r7 + 1;
                            goto L_0x0309;
                        L_0x0317:
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r7 = r0.mExifByteOrder;
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createULong(r4, r7);
                            r3.put(r1, r4);
                            goto L_0x0366;
                        L_0x0325:
                            r3 = -1;
                            r15 = 1;
                            r3 = r2.split(r10, r3);
                            r4 = r3.length;
                            r4 = new int[r4];
                            r7 = 0;
                        L_0x032f:
                            r8 = r3.length;
                            if (r7 >= r8) goto L_0x033d;
                        L_0x0332:
                            r8 = r3[r7];
                            r8 = java.lang.Integer.parseInt(r8);
                            r4[r7] = r8;
                            r7 = r7 + 1;
                            goto L_0x032f;
                        L_0x033d:
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r7 = r0.mExifByteOrder;
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createUShort(r4, r7);
                            r3.put(r1, r4);
                            goto L_0x0366;
                        L_0x034b:
                            r15 = 1;
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createString(r2);
                            r3.put(r1, r4);
                            goto L_0x0366;
                        L_0x0358:
                            r15 = 1;
                            r3 = r0.mAttributes;
                            r3 = r3[r5];
                            r4 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createByte(r2);
                            r3.put(r1, r4);
                            goto L_0x0366;
                        L_0x0365:
                            r15 = 1;
                        L_0x0366:
                            r5 = r5 + 1;
                            r3 = 2;
                            r4 = 0;
                            r7 = 1;
                            goto L_0x011b;
                        L_0x036d:
                            return;
                        L_0x036e:
                            r1 = new java.lang.NullPointerException;
                            r2 = "tag shouldn't be null";
                            r1.<init>(r2);
                            goto L_0x0377;
                        L_0x0376:
                            throw r1;
                        L_0x0377:
                            goto L_0x0376;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.setAttribute(java.lang.String, java.lang.String):void");
                        }

                        public void resetOrientation() {
                            setAttribute(TAG_ORIENTATION, Integer.toString(1));
                        }

                        public void rotate(int i) {
                            if (i % 90 == 0) {
                                String str = TAG_ORIENTATION;
                                int attributeInt = getAttributeInt(str, 1);
                                int i2 = 0;
                                if (ROTATION_ORDER.contains(Integer.valueOf(attributeInt))) {
                                    attributeInt = (ROTATION_ORDER.indexOf(Integer.valueOf(attributeInt)) + (i / 90)) % 4;
                                    if (attributeInt < 0) {
                                        i2 = 4;
                                    }
                                    i2 = ((Integer) ROTATION_ORDER.get(attributeInt + i2)).intValue();
                                } else if (FLIPPED_ROTATION_ORDER.contains(Integer.valueOf(attributeInt))) {
                                    attributeInt = (FLIPPED_ROTATION_ORDER.indexOf(Integer.valueOf(attributeInt)) + (i / 90)) % 4;
                                    if (attributeInt < 0) {
                                        i2 = 4;
                                    }
                                    i2 = ((Integer) FLIPPED_ROTATION_ORDER.get(attributeInt + i2)).intValue();
                                }
                                setAttribute(str, Integer.toString(i2));
                                return;
                            }
                            throw new IllegalArgumentException("degree should be a multiple of 90");
                        }

                        public void flipVertically() {
                            int i = 1;
                            String str = TAG_ORIENTATION;
                            switch (getAttributeInt(str, 1)) {
                                case 1:
                                    i = 4;
                                    break;
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                    i = 2;
                                    break;
                                case 4:
                                    break;
                                case 5:
                                    i = 8;
                                    break;
                                case 6:
                                    i = 7;
                                    break;
                                case 7:
                                    i = 6;
                                    break;
                                case 8:
                                    i = 5;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            setAttribute(str, Integer.toString(i));
                        }

                        public void flipHorizontally() {
                            int i = 1;
                            String str = TAG_ORIENTATION;
                            switch (getAttributeInt(str, 1)) {
                                case 1:
                                    i = 2;
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    i = 4;
                                    break;
                                case 4:
                                    i = 3;
                                    break;
                                case 5:
                                    i = 6;
                                    break;
                                case 6:
                                    i = 5;
                                    break;
                                case 7:
                                    i = 8;
                                    break;
                                case 8:
                                    i = 7;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            setAttribute(str, Integer.toString(i));
                        }

                        public boolean isFlipped() {
                            int attributeInt = getAttributeInt(TAG_ORIENTATION, 1);
                            return attributeInt == 2 || attributeInt == 7 || attributeInt == 4 || attributeInt == 5;
                        }

                        public int getRotationDegrees() {
                            switch (getAttributeInt(TAG_ORIENTATION, 1)) {
                                case 3:
                                case 4:
                                    return 180;
                                case 5:
                                case 8:
                                    return 270;
                                case 6:
                                case 7:
                                    return 90;
                                default:
                                    return 0;
                            }
                        }

                        private void removeAttribute(String str) {
                            for (int i = 0; i < EXIF_TAGS.length; i++) {
                                this.mAttributes[i].remove(str);
                            }
                        }

                        /* JADX WARNING: inconsistent code. */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private void loadAttributes(@androidx.annotation.NonNull java.io.InputStream r5) {
                            /*
                            r4 = this;
                            if (r5 == 0) goto L_0x00c0;
                        L_0x0002:
                            r0 = 0;
                            r1 = 0;
                        L_0x0004:
                            r2 = EXIF_TAGS;	 Catch:{ IOException -> 0x009e }
                            r2 = r2.length;	 Catch:{ IOException -> 0x009e }
                            if (r1 >= r2) goto L_0x0015;
                        L_0x0009:
                            r2 = r4.mAttributes;	 Catch:{ IOException -> 0x009e }
                            r3 = new java.util.HashMap;	 Catch:{ IOException -> 0x009e }
                            r3.<init>();	 Catch:{ IOException -> 0x009e }
                            r2[r1] = r3;	 Catch:{ IOException -> 0x009e }
                            r1 = r1 + 1;
                            goto L_0x0004;
                        L_0x0015:
                            r1 = r4.mIsExifDataOnly;	 Catch:{ IOException -> 0x009e }
                            if (r1 != 0) goto L_0x0027;
                        L_0x0019:
                            r1 = new java.io.BufferedInputStream;	 Catch:{ IOException -> 0x009e }
                            r2 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
                            r1.<init>(r5, r2);	 Catch:{ IOException -> 0x009e }
                            r5 = r4.getMimeType(r1);	 Catch:{ IOException -> 0x009e }
                            r4.mMimeType = r5;	 Catch:{ IOException -> 0x009e }
                            r5 = r1;
                        L_0x0027:
                            r1 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream;	 Catch:{ IOException -> 0x009e }
                            r1.<init>(r5);	 Catch:{ IOException -> 0x009e }
                            r5 = r4.mIsExifDataOnly;	 Catch:{ IOException -> 0x009e }
                            if (r5 != 0) goto L_0x0088;
                        L_0x0030:
                            r5 = r4.mMimeType;	 Catch:{ IOException -> 0x009e }
                            switch(r5) {
                                case 0: goto L_0x0084;
                                case 1: goto L_0x0084;
                                case 2: goto L_0x0084;
                                case 3: goto L_0x0084;
                                case 4: goto L_0x0076;
                                case 5: goto L_0x0084;
                                case 6: goto L_0x0084;
                                case 7: goto L_0x0072;
                                case 8: goto L_0x0084;
                                case 9: goto L_0x0064;
                                case 10: goto L_0x0056;
                                case 11: goto L_0x0084;
                                case 12: goto L_0x0052;
                                case 13: goto L_0x0044;
                                case 14: goto L_0x0036;
                                default: goto L_0x0035;
                            };	 Catch:{ IOException -> 0x009e }
                        L_0x0035:
                            goto L_0x008b;
                        L_0x0036:
                            r4.getWebpAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0043;
                        L_0x0040:
                            r4.printAttributes();
                        L_0x0043:
                            return;
                        L_0x0044:
                            r4.getPngAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0051;
                        L_0x004e:
                            r4.printAttributes();
                        L_0x0051:
                            return;
                        L_0x0052:
                            r4.getHeifAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            goto L_0x008b;
                        L_0x0056:
                            r4.getRw2Attributes(r1);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0063;
                        L_0x0060:
                            r4.printAttributes();
                        L_0x0063:
                            return;
                        L_0x0064:
                            r4.getRafAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0071;
                        L_0x006e:
                            r4.printAttributes();
                        L_0x0071:
                            return;
                        L_0x0072:
                            r4.getOrfAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            goto L_0x008b;
                        L_0x0076:
                            r4.getJpegAttributes(r1, r0, r0);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0083;
                        L_0x0080:
                            r4.printAttributes();
                        L_0x0083:
                            return;
                        L_0x0084:
                            r4.getRawAttributes(r1);	 Catch:{ IOException -> 0x009e }
                            goto L_0x008b;
                        L_0x0088:
                            r4.getStandaloneAttributes(r1);	 Catch:{ IOException -> 0x009e }
                        L_0x008b:
                            r5 = r4.mOffsetToExifData;	 Catch:{ IOException -> 0x009e }
                            r2 = (long) r5;	 Catch:{ IOException -> 0x009e }
                            r1.seek(r2);	 Catch:{ IOException -> 0x009e }
                            r4.setThumbnailData(r1);	 Catch:{ IOException -> 0x009e }
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x00b4;
                        L_0x009b:
                            goto L_0x00b1;
                        L_0x009c:
                            r5 = move-exception;
                            goto L_0x00b5;
                        L_0x009e:
                            r5 = move-exception;
                            r0 = DEBUG;	 Catch:{ all -> 0x009c }
                            if (r0 == 0) goto L_0x00aa;
                        L_0x00a3:
                            r0 = "ExifInterface";
                            r1 = "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.";
                            android.util.Log.w(r0, r1, r5);	 Catch:{ all -> 0x009c }
                        L_0x00aa:
                            r4.addDefaultValuesForCompatibility();
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x00b4;
                        L_0x00b1:
                            r4.printAttributes();
                        L_0x00b4:
                            return;
                        L_0x00b5:
                            r4.addDefaultValuesForCompatibility();
                            r0 = DEBUG;
                            if (r0 == 0) goto L_0x00bf;
                        L_0x00bc:
                            r4.printAttributes();
                        L_0x00bf:
                            throw r5;
                        L_0x00c0:
                            r5 = new java.lang.NullPointerException;
                            r0 = "inputstream shouldn't be null";
                            r5.<init>(r0);
                            goto L_0x00c9;
                        L_0x00c8:
                            throw r5;
                        L_0x00c9:
                            goto L_0x00c8;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.loadAttributes(java.io.InputStream):void");
                        }

                        private void printAttributes() {
                            for (int i = 0; i < this.mAttributes.length; i++) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("The size of tag group[");
                                stringBuilder.append(i);
                                stringBuilder.append("]: ");
                                stringBuilder.append(this.mAttributes[i].size());
                                String stringBuilder2 = stringBuilder.toString();
                                String str = TAG;
                                Log.d(str, stringBuilder2);
                                for (Entry entry : this.mAttributes[i].entrySet()) {
                                    ExifAttribute exifAttribute = (ExifAttribute) entry.getValue();
                                    StringBuilder stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append("tagName: ");
                                    stringBuilder3.append((String) entry.getKey());
                                    stringBuilder3.append(", tagType: ");
                                    stringBuilder3.append(exifAttribute.toString());
                                    stringBuilder3.append(", tagValue: '");
                                    stringBuilder3.append(exifAttribute.getStringValue(this.mExifByteOrder));
                                    stringBuilder3.append("'");
                                    Log.d(str, stringBuilder3.toString());
                                }
                            }
                        }

                        /* JADX WARNING: inconsistent code. */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public void saveAttributes() throws java.io.IOException {
                            /*
                            r14 = this;
                            r0 = r14.isSupportedFormatForSavingAttributes();
                            if (r0 == 0) goto L_0x0164;
                        L_0x0006:
                            r0 = r14.mSeekableFileDescriptor;
                            if (r0 != 0) goto L_0x0017;
                        L_0x000a:
                            r0 = r14.mFilename;
                            if (r0 == 0) goto L_0x000f;
                        L_0x000e:
                            goto L_0x0017;
                        L_0x000f:
                            r0 = new java.io.IOException;
                            r1 = "ExifInterface does not support saving attributes for the current input.";
                            r0.<init>(r1);
                            throw r0;
                        L_0x0017:
                            r0 = 1;
                            r14.mModified = r0;
                            r1 = r14.getThumbnail();
                            r14.mThumbnailBytes = r1;
                            r1 = 0;
                            r2 = "temp";
                            r3 = "tmp";
                            r2 = java.io.File.createTempFile(r2, r3);	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r3 = r14.mFilename;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r4 = 0;
                            r6 = 21;
                            if (r3 == 0) goto L_0x0039;
                        L_0x0031:
                            r3 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r7 = r14.mFilename;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r3.<init>(r7);	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            goto L_0x004d;
                        L_0x0039:
                            r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            if (r3 < r6) goto L_0x004c;
                        L_0x003d:
                            r3 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r7 = android.system.OsConstants.SEEK_SET;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            android.system.Os.lseek(r3, r4, r7);	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r3 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r7 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            r3.<init>(r7);	 Catch:{ Exception -> 0x0152, all -> 0x014f }
                            goto L_0x004d;
                        L_0x004c:
                            r3 = r1;
                        L_0x004d:
                            r7 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x014b, all -> 0x0147 }
                            r7.<init>(r2);	 Catch:{ Exception -> 0x014b, all -> 0x0147 }
                            copy(r3, r7);	 Catch:{ Exception -> 0x0145, all -> 0x0143 }
                            closeQuietly(r3);
                            closeQuietly(r7);
                            r3 = 0;
                            r7 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x00ce, all -> 0x00ca }
                            r7.<init>(r2);	 Catch:{ Exception -> 0x00ce, all -> 0x00ca }
                            r8 = r14.mFilename;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            if (r8 == 0) goto L_0x006d;
                        L_0x0065:
                            r8 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r9 = r14.mFilename;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r8.<init>(r9);	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            goto L_0x0081;
                        L_0x006d:
                            r8 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            if (r8 < r6) goto L_0x0080;
                        L_0x0071:
                            r8 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r9 = android.system.OsConstants.SEEK_SET;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            android.system.Os.lseek(r8, r4, r9);	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r8 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r9 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            r8.<init>(r9);	 Catch:{ Exception -> 0x00c7, all -> 0x00ca }
                            goto L_0x0081;
                        L_0x0080:
                            r8 = r1;
                        L_0x0081:
                            r9 = new java.io.BufferedInputStream;	 Catch:{ Exception -> 0x00c1, all -> 0x00ca }
                            r9.<init>(r7);	 Catch:{ Exception -> 0x00c1, all -> 0x00ca }
                            r10 = new java.io.BufferedOutputStream;	 Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
                            r10.<init>(r8);	 Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
                            r11 = r14.mMimeType;	 Catch:{ Exception -> 0x00b3 }
                            r12 = 4;
                            if (r11 != r12) goto L_0x0094;
                        L_0x0090:
                            r14.saveJpegAttributes(r9, r10);	 Catch:{ Exception -> 0x00b3 }
                            goto L_0x00a7;
                        L_0x0094:
                            r11 = r14.mMimeType;	 Catch:{ Exception -> 0x00b3 }
                            r12 = 13;
                            if (r11 != r12) goto L_0x009e;
                        L_0x009a:
                            r14.savePngAttributes(r9, r10);	 Catch:{ Exception -> 0x00b3 }
                            goto L_0x00a7;
                        L_0x009e:
                            r11 = r14.mMimeType;	 Catch:{ Exception -> 0x00b3 }
                            r12 = 14;
                            if (r11 != r12) goto L_0x00a7;
                        L_0x00a4:
                            r14.saveWebpAttributes(r9, r10);	 Catch:{ Exception -> 0x00b3 }
                        L_0x00a7:
                            closeQuietly(r9);
                            closeQuietly(r10);
                            r2.delete();
                            r14.mThumbnailBytes = r1;
                            return;
                        L_0x00b3:
                            r1 = move-exception;
                            r13 = r8;
                            r8 = r1;
                            r1 = r13;
                            goto L_0x00d2;
                        L_0x00b8:
                            r0 = move-exception;
                            goto L_0x0137;
                        L_0x00bb:
                            r10 = move-exception;
                            r13 = r10;
                            r10 = r1;
                            r1 = r8;
                            r8 = r13;
                            goto L_0x00d2;
                        L_0x00c1:
                            r9 = move-exception;
                            r10 = r1;
                            r1 = r8;
                            r8 = r9;
                            r9 = r10;
                            goto L_0x00d2;
                        L_0x00c7:
                            r8 = move-exception;
                            r9 = r1;
                            goto L_0x00d1;
                        L_0x00ca:
                            r0 = move-exception;
                            r9 = r1;
                            goto L_0x0137;
                        L_0x00ce:
                            r8 = move-exception;
                            r7 = r1;
                            r9 = r7;
                        L_0x00d1:
                            r10 = r9;
                        L_0x00d2:
                            r11 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x010f, all -> 0x010d }
                            r11.<init>(r2);	 Catch:{ Exception -> 0x010f, all -> 0x010d }
                            r7 = r14.mFilename;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            if (r7 != 0) goto L_0x00ee;
                        L_0x00db:
                            r7 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            if (r7 < r6) goto L_0x00f6;
                        L_0x00df:
                            r6 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r7 = android.system.OsConstants.SEEK_SET;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            android.system.Os.lseek(r6, r4, r7);	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r4 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r5 = r14.mSeekableFileDescriptor;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r4.<init>(r5);	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            goto L_0x00f5;
                        L_0x00ee:
                            r4 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r5 = r14.mFilename;	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            r4.<init>(r5);	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                        L_0x00f5:
                            r1 = r4;
                        L_0x00f6:
                            copy(r11, r1);	 Catch:{ Exception -> 0x010a, all -> 0x0107 }
                            closeQuietly(r11);	 Catch:{ all -> 0x0135 }
                            closeQuietly(r1);	 Catch:{ all -> 0x0135 }
                            r0 = new java.io.IOException;	 Catch:{ all -> 0x0135 }
                            r1 = "Failed to save new file";
                            r0.<init>(r1, r8);	 Catch:{ all -> 0x0135 }
                            throw r0;	 Catch:{ all -> 0x0135 }
                        L_0x0107:
                            r0 = move-exception;
                            r7 = r11;
                            goto L_0x012e;
                        L_0x010a:
                            r3 = move-exception;
                            r7 = r11;
                            goto L_0x0110;
                        L_0x010d:
                            r0 = move-exception;
                            goto L_0x012e;
                        L_0x010f:
                            r3 = move-exception;
                        L_0x0110:
                            r4 = new java.io.IOException;	 Catch:{ all -> 0x012b }
                            r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x012b }
                            r5.<init>();	 Catch:{ all -> 0x012b }
                            r6 = "Failed to save new file. Original file is stored in ";
                            r5.append(r6);	 Catch:{ all -> 0x012b }
                            r6 = r2.getAbsolutePath();	 Catch:{ all -> 0x012b }
                            r5.append(r6);	 Catch:{ all -> 0x012b }
                            r5 = r5.toString();	 Catch:{ all -> 0x012b }
                            r4.<init>(r5, r3);	 Catch:{ all -> 0x012b }
                            throw r4;	 Catch:{ all -> 0x012b }
                        L_0x012b:
                            r3 = move-exception;
                            r0 = r3;
                            r3 = 1;
                        L_0x012e:
                            closeQuietly(r7);	 Catch:{ all -> 0x0135 }
                            closeQuietly(r1);	 Catch:{ all -> 0x0135 }
                            throw r0;	 Catch:{ all -> 0x0135 }
                        L_0x0135:
                            r0 = move-exception;
                            r1 = r10;
                        L_0x0137:
                            closeQuietly(r9);
                            closeQuietly(r1);
                            if (r3 != 0) goto L_0x0142;
                        L_0x013f:
                            r2.delete();
                        L_0x0142:
                            throw r0;
                        L_0x0143:
                            r0 = move-exception;
                            goto L_0x0149;
                        L_0x0145:
                            r0 = move-exception;
                            goto L_0x014d;
                        L_0x0147:
                            r0 = move-exception;
                            r7 = r1;
                        L_0x0149:
                            r1 = r3;
                            goto L_0x015d;
                        L_0x014b:
                            r0 = move-exception;
                            r7 = r1;
                        L_0x014d:
                            r1 = r3;
                            goto L_0x0154;
                        L_0x014f:
                            r0 = move-exception;
                            r7 = r1;
                            goto L_0x015d;
                        L_0x0152:
                            r0 = move-exception;
                            r7 = r1;
                        L_0x0154:
                            r2 = new java.io.IOException;	 Catch:{ all -> 0x015c }
                            r3 = "Failed to copy original file to temp file";
                            r2.<init>(r3, r0);	 Catch:{ all -> 0x015c }
                            throw r2;	 Catch:{ all -> 0x015c }
                        L_0x015c:
                            r0 = move-exception;
                        L_0x015d:
                            closeQuietly(r1);
                            closeQuietly(r7);
                            throw r0;
                        L_0x0164:
                            r0 = new java.io.IOException;
                            r1 = "ExifInterface only supports saving attributes on JPEG, PNG, or WebP formats.";
                            r0.<init>(r1);
                            throw r0;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.saveAttributes():void");
                        }

                        public boolean hasThumbnail() {
                            return this.mHasThumbnail;
                        }

                        public boolean hasAttribute(@NonNull String str) {
                            return getExifAttribute(str) != null ? true : null;
                        }

                        @Nullable
                        public byte[] getThumbnail() {
                            int i = this.mThumbnailCompression;
                            if (i != 6) {
                                if (i != 7) {
                                    return null;
                                }
                            }
                            return getThumbnailBytes();
                        }

                        @Nullable
                        public byte[] getThumbnailBytes() {
                            Throwable th;
                            FileDescriptor fileDescriptor;
                            Throwable th2;
                            String str = TAG;
                            if (!this.mHasThumbnail) {
                                return null;
                            }
                            byte[] bArr = this.mThumbnailBytes;
                            if (bArr != null) {
                                return bArr;
                            }
                            Closeable closeable;
                            try {
                                String str2;
                                byte[] bArr2;
                                if (this.mAssetInputStream != null) {
                                    closeable = this.mAssetInputStream;
                                    try {
                                        if (closeable.markSupported()) {
                                            closeable.reset();
                                        } else {
                                            Log.d(str, "Cannot read thumbnail from inputstream without mark/reset support");
                                            closeQuietly(closeable);
                                            return null;
                                        }
                                    } catch (Throwable e) {
                                        th = e;
                                        fileDescriptor = null;
                                        try {
                                            Log.d(str, "Encountered exception while getting thumbnail", th);
                                            closeQuietly(closeable);
                                            if (fileDescriptor != null) {
                                                closeFileDescriptor(fileDescriptor);
                                            }
                                            return null;
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            closeQuietly(closeable);
                                            if (fileDescriptor != null) {
                                                closeFileDescriptor(fileDescriptor);
                                            }
                                            throw th2;
                                        }
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        fileDescriptor = null;
                                        closeQuietly(closeable);
                                        if (fileDescriptor != null) {
                                            closeFileDescriptor(fileDescriptor);
                                        }
                                        throw th2;
                                    }
                                } else if (this.mFilename != null) {
                                    closeable = new FileInputStream(this.mFilename);
                                } else {
                                    if (VERSION.SDK_INT >= 21) {
                                        FileDescriptor dup = Os.dup(this.mSeekableFileDescriptor);
                                        try {
                                            Os.lseek(dup, 0, OsConstants.SEEK_SET);
                                            FileInputStream fileInputStream = new FileInputStream(dup);
                                            fileDescriptor = dup;
                                            closeable = fileInputStream;
                                        } catch (Throwable e2) {
                                            th = e2;
                                            fileDescriptor = dup;
                                            closeable = null;
                                            Log.d(str, "Encountered exception while getting thumbnail", th);
                                            closeQuietly(closeable);
                                            if (fileDescriptor != null) {
                                                closeFileDescriptor(fileDescriptor);
                                            }
                                            return null;
                                        } catch (Throwable th5) {
                                            th2 = th5;
                                            fileDescriptor = dup;
                                            closeable = null;
                                            closeQuietly(closeable);
                                            if (fileDescriptor != null) {
                                                closeFileDescriptor(fileDescriptor);
                                            }
                                            throw th2;
                                        }
                                    }
                                    closeable = null;
                                    fileDescriptor = closeable;
                                    if (closeable == null) {
                                        try {
                                            str2 = "Corrupted image";
                                            if (closeable.skip((long) (this.mThumbnailOffset + this.mOffsetToExifData)) != ((long) (this.mThumbnailOffset + this.mOffsetToExifData))) {
                                                bArr2 = new byte[this.mThumbnailLength];
                                                if (closeable.read(bArr2) != this.mThumbnailLength) {
                                                    this.mThumbnailBytes = bArr2;
                                                    closeQuietly(closeable);
                                                    if (fileDescriptor != null) {
                                                        closeFileDescriptor(fileDescriptor);
                                                    }
                                                    return bArr2;
                                                }
                                                throw new IOException(str2);
                                            }
                                            throw new IOException(str2);
                                        } catch (Exception e3) {
                                            th = e3;
                                            Log.d(str, "Encountered exception while getting thumbnail", th);
                                            closeQuietly(closeable);
                                            if (fileDescriptor != null) {
                                                closeFileDescriptor(fileDescriptor);
                                            }
                                            return null;
                                        }
                                    }
                                    throw new FileNotFoundException();
                                }
                                fileDescriptor = null;
                                if (closeable == null) {
                                    throw new FileNotFoundException();
                                }
                                str2 = "Corrupted image";
                                if (closeable.skip((long) (this.mThumbnailOffset + this.mOffsetToExifData)) != ((long) (this.mThumbnailOffset + this.mOffsetToExifData))) {
                                    throw new IOException(str2);
                                }
                                bArr2 = new byte[this.mThumbnailLength];
                                if (closeable.read(bArr2) != this.mThumbnailLength) {
                                    throw new IOException(str2);
                                }
                                this.mThumbnailBytes = bArr2;
                                closeQuietly(closeable);
                                if (fileDescriptor != null) {
                                    closeFileDescriptor(fileDescriptor);
                                }
                                return bArr2;
                            } catch (Throwable e22) {
                                closeable = null;
                                th = e22;
                                fileDescriptor = closeable;
                                Log.d(str, "Encountered exception while getting thumbnail", th);
                                closeQuietly(closeable);
                                if (fileDescriptor != null) {
                                    closeFileDescriptor(fileDescriptor);
                                }
                                return null;
                            } catch (Throwable th6) {
                                th2 = th6;
                                closeable = null;
                                fileDescriptor = closeable;
                                closeQuietly(closeable);
                                if (fileDescriptor != null) {
                                    closeFileDescriptor(fileDescriptor);
                                }
                                throw th2;
                            }
                        }

                        @Nullable
                        public Bitmap getThumbnailBitmap() {
                            if (!this.mHasThumbnail) {
                                return null;
                            }
                            if (this.mThumbnailBytes == null) {
                                this.mThumbnailBytes = getThumbnailBytes();
                            }
                            int i = this.mThumbnailCompression;
                            if (i != 6) {
                                if (i != 7) {
                                    if (i == 1) {
                                        int[] iArr = new int[(this.mThumbnailBytes.length / 3)];
                                        for (int i2 = 0; i2 < iArr.length; i2++) {
                                            byte[] bArr = this.mThumbnailBytes;
                                            int i3 = i2 * 3;
                                            iArr[i2] = (((bArr[i3] << 16) + 0) + (bArr[i3 + 1] << 8)) + bArr[i3 + 2];
                                        }
                                        ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[4].get(TAG_IMAGE_LENGTH);
                                        ExifAttribute exifAttribute2 = (ExifAttribute) this.mAttributes[4].get(TAG_IMAGE_WIDTH);
                                        if (!(exifAttribute == null || exifAttribute2 == null)) {
                                            return Bitmap.createBitmap(iArr, exifAttribute2.getIntValue(this.mExifByteOrder), exifAttribute.getIntValue(this.mExifByteOrder), Config.ARGB_8888);
                                        }
                                    }
                                    return null;
                                }
                            }
                            return BitmapFactory.decodeByteArray(this.mThumbnailBytes, 0, this.mThumbnailLength);
                        }

                        public boolean isThumbnailCompressed() {
                            if (!this.mHasThumbnail) {
                                return false;
                            }
                            int i = this.mThumbnailCompression;
                            if (i != 6) {
                                if (i != 7) {
                                    return false;
                                }
                            }
                            return true;
                        }

                        @Nullable
                        public long[] getThumbnailRange() {
                            if (this.mModified) {
                                throw new IllegalStateException("The underlying file has been modified since being parsed");
                            } else if (!this.mHasThumbnail) {
                                return null;
                            } else {
                                if (this.mHasThumbnailStrips && !this.mAreThumbnailStripsConsecutive) {
                                    return null;
                                }
                                return new long[]{(long) (this.mThumbnailOffset + this.mOffsetToExifData), (long) this.mThumbnailLength};
                            }
                        }

                        @Nullable
                        public long[] getAttributeRange(@NonNull String str) {
                            if (str == null) {
                                throw new NullPointerException("tag shouldn't be null");
                            } else if (this.mModified) {
                                throw new IllegalStateException("The underlying file has been modified since being parsed");
                            } else {
                                if (getExifAttribute(str) == null) {
                                    return null;
                                }
                                return new long[]{getExifAttribute(str).bytesOffset, (long) getExifAttribute(str).bytes.length};
                            }
                        }

                        @Nullable
                        public byte[] getAttributeBytes(@NonNull String str) {
                            if (str != null) {
                                str = getExifAttribute(str);
                                return str != null ? str.bytes : null;
                            } else {
                                throw new NullPointerException("tag shouldn't be null");
                            }
                        }

                        @Deprecated
                        public boolean getLatLong(float[] fArr) {
                            double[] latLong = getLatLong();
                            if (latLong == null) {
                                return false;
                            }
                            fArr[0] = (float) latLong[0];
                            fArr[1] = (float) latLong[1];
                            return true;
                        }

                        @androidx.annotation.Nullable
                        public double[] getLatLong() {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r12 = this;
                            r0 = "GPSLatitude";
                            r0 = r12.getAttribute(r0);
                            r1 = "GPSLatitudeRef";
                            r1 = r12.getAttribute(r1);
                            r2 = "GPSLongitude";
                            r2 = r12.getAttribute(r2);
                            r3 = "GPSLongitudeRef";
                            r3 = r12.getAttribute(r3);
                            if (r0 == 0) goto L_0x005a;
                        L_0x001a:
                            if (r1 == 0) goto L_0x005a;
                        L_0x001c:
                            if (r2 == 0) goto L_0x005a;
                        L_0x001e:
                            if (r3 == 0) goto L_0x005a;
                        L_0x0020:
                            r4 = 2;
                            r5 = 1;
                            r6 = 0;
                            r7 = convertRationalLatLonToDouble(r0, r1);	 Catch:{ IllegalArgumentException -> 0x0032 }
                            r9 = convertRationalLatLonToDouble(r2, r3);	 Catch:{ IllegalArgumentException -> 0x0032 }
                            r11 = new double[r4];	 Catch:{ IllegalArgumentException -> 0x0032 }
                            r11[r6] = r7;	 Catch:{ IllegalArgumentException -> 0x0032 }
                            r11[r5] = r9;	 Catch:{ IllegalArgumentException -> 0x0032 }
                            return r11;
                        L_0x0032:
                            r7 = new java.lang.StringBuilder;
                            r7.<init>();
                            r8 = "Latitude/longitude values are not parsable. ";
                            r7.append(r8);
                            r8 = 4;
                            r8 = new java.lang.Object[r8];
                            r8[r6] = r0;
                            r8[r5] = r1;
                            r8[r4] = r2;
                            r0 = 3;
                            r8[r0] = r3;
                            r0 = "latValue=%s, latRef=%s, lngValue=%s, lngRef=%s";
                            r0 = java.lang.String.format(r0, r8);
                            r7.append(r0);
                            r0 = r7.toString();
                            r1 = "ExifInterface";
                            android.util.Log.w(r1, r0);
                        L_0x005a:
                            r0 = 0;
                            return r0;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getLatLong():double[]");
                        }

                        public void setGpsInfo(Location location) {
                            if (location != null) {
                                setAttribute(TAG_GPS_PROCESSING_METHOD, location.getProvider());
                                setLatLong(location.getLatitude(), location.getLongitude());
                                setAltitude(location.getAltitude());
                                setAttribute(TAG_GPS_SPEED_REF, "K");
                                setAttribute(TAG_GPS_SPEED, new Rational((double) ((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1))) / 1000.0f)).toString());
                                location = sFormatterPrimary.format(new Date(location.getTime())).split("\\s+", -1);
                                setAttribute(TAG_GPS_DATESTAMP, location[0]);
                                setAttribute(TAG_GPS_TIMESTAMP, location[1]);
                            }
                        }

                        public void setLatLong(double d, double d2) {
                            String str = " is not valid.";
                            if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Latitude value ");
                                stringBuilder.append(d);
                                stringBuilder.append(str);
                                throw new IllegalArgumentException(stringBuilder.toString());
                            } else if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("Longitude value ");
                                stringBuilder2.append(d2);
                                stringBuilder2.append(str);
                                throw new IllegalArgumentException(stringBuilder2.toString());
                            } else {
                                setAttribute(TAG_GPS_LATITUDE_REF, d >= 0.0d ? "N" : LATITUDE_SOUTH);
                                setAttribute(TAG_GPS_LATITUDE, convertDecimalDegree(Math.abs(d)));
                                setAttribute(TAG_GPS_LONGITUDE_REF, d2 >= 0.0d ? LONGITUDE_EAST : LONGITUDE_WEST);
                                setAttribute(TAG_GPS_LONGITUDE, convertDecimalDegree(Math.abs(d2)));
                            }
                        }

                        public double getAltitude(double d) {
                            double attributeDouble = getAttributeDouble(TAG_GPS_ALTITUDE, -1.0d);
                            int attributeInt = getAttributeInt(TAG_GPS_ALTITUDE_REF, -1);
                            if (attributeDouble < 0.0d || attributeInt < 0) {
                                return d;
                            }
                            d = 1;
                            if (attributeInt == 1) {
                                d = -1;
                            }
                            d = (double) d;
                            Double.isNaN(d);
                            return attributeDouble * d;
                        }

                        public void setAltitude(double d) {
                            String str = d >= 0.0d ? "0" : "1";
                            setAttribute(TAG_GPS_ALTITUDE, new Rational(Math.abs(d)).toString());
                            setAttribute(TAG_GPS_ALTITUDE_REF, str);
                        }

                        @RestrictTo({Scope.LIBRARY})
                        public void setDateTime(@NonNull Long l) {
                            long longValue = l.longValue() % 1000;
                            setAttribute(TAG_DATETIME, sFormatterPrimary.format(new Date(l.longValue())));
                            setAttribute(TAG_SUBSEC_TIME, Long.toString(longValue));
                        }

                        @Nullable
                        @RestrictTo({Scope.LIBRARY})
                        public Long getDateTime() {
                            return parseDateTime(getAttribute(TAG_DATETIME), getAttribute(TAG_SUBSEC_TIME), getAttribute(TAG_OFFSET_TIME));
                        }

                        @Nullable
                        @RestrictTo({Scope.LIBRARY})
                        public Long getDateTimeDigitized() {
                            return parseDateTime(getAttribute(TAG_DATETIME_DIGITIZED), getAttribute(TAG_SUBSEC_TIME_DIGITIZED), getAttribute(TAG_OFFSET_TIME_DIGITIZED));
                        }

                        @Nullable
                        @RestrictTo({Scope.LIBRARY})
                        public Long getDateTimeOriginal() {
                            return parseDateTime(getAttribute(TAG_DATETIME_ORIGINAL), getAttribute(TAG_SUBSEC_TIME_ORIGINAL), getAttribute(TAG_OFFSET_TIME_ORIGINAL));
                        }

                        private static java.lang.Long parseDateTime(@androidx.annotation.Nullable java.lang.String r10, @androidx.annotation.Nullable java.lang.String r11, @androidx.annotation.Nullable java.lang.String r12) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r0 = 0;
                            if (r10 == 0) goto L_0x008f;
                        L_0x0003:
                            r1 = NON_ZERO_TIME_PATTERN;
                            r1 = r1.matcher(r10);
                            r1 = r1.matches();
                            if (r1 != 0) goto L_0x0011;
                        L_0x000f:
                            goto L_0x008f;
                        L_0x0011:
                            r1 = new java.text.ParsePosition;
                            r2 = 0;
                            r1.<init>(r2);
                            r3 = sFormatterPrimary;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r3 = r3.parse(r10, r1);	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r3 != 0) goto L_0x0028;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x001f:
                            r3 = sFormatterSecondary;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r3 = r3.parse(r10, r1);	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r3 != 0) goto L_0x0028;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x0027:
                            return r0;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x0028:
                            r3 = r3.getTime();	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r12 == 0) goto L_0x0079;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x002e:
                            r10 = 1;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r1 = r12.substring(r2, r10);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r2 = 3;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r5 = r12.substring(r10, r2);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r5 = java.lang.Integer.parseInt(r5);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r6 = 6;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r7 = 4;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r6 = r12.substring(r7, r6);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r6 = java.lang.Integer.parseInt(r6);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r8 = "+";	 Catch:{ IllegalArgumentException -> 0x008f }
                            r8 = r8.equals(r1);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r9 = "-";
                            if (r8 != 0) goto L_0x0056;
                        L_0x0050:
                            r8 = r9.equals(r1);	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r8 == 0) goto L_0x0079;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x0056:
                            r8 = ":";	 Catch:{ IllegalArgumentException -> 0x008f }
                            r12 = r12.substring(r2, r7);	 Catch:{ IllegalArgumentException -> 0x008f }
                            r12 = r8.equals(r12);	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r12 == 0) goto L_0x0079;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x0062:
                            r12 = 14;	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r5 > r12) goto L_0x0079;	 Catch:{ IllegalArgumentException -> 0x008f }
                        L_0x0066:
                            r5 = r5 * 60;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r5 = r5 + r6;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r5 = r5 * 60;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r5 = r5 * 1000;	 Catch:{ IllegalArgumentException -> 0x008f }
                            r12 = r9.equals(r1);	 Catch:{ IllegalArgumentException -> 0x008f }
                            if (r12 == 0) goto L_0x0074;
                        L_0x0073:
                            goto L_0x0075;
                        L_0x0074:
                            r10 = -1;
                        L_0x0075:
                            r5 = r5 * r10;
                            r1 = (long) r5;
                            r3 = r3 + r1;
                        L_0x0079:
                            if (r11 == 0) goto L_0x008a;
                        L_0x007b:
                            r10 = java.lang.Long.parseLong(r11);	 Catch:{ NumberFormatException -> 0x008a }
                        L_0x007f:
                            r1 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ NumberFormatException -> 0x008a }
                            r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x008a }
                            if (r12 <= 0) goto L_0x0089;	 Catch:{ NumberFormatException -> 0x008a }
                        L_0x0085:
                            r1 = 10;	 Catch:{ NumberFormatException -> 0x008a }
                            r10 = r10 / r1;	 Catch:{ NumberFormatException -> 0x008a }
                            goto L_0x007f;
                        L_0x0089:
                            r3 = r3 + r10;
                        L_0x008a:
                            r10 = java.lang.Long.valueOf(r3);	 Catch:{ IllegalArgumentException -> 0x008f }
                            return r10;
                        L_0x008f:
                            return r0;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.parseDateTime(java.lang.String, java.lang.String, java.lang.String):java.lang.Long");
                        }

                        @android.annotation.SuppressLint({"AutoBoxing"})
                        @androidx.annotation.Nullable
                        public java.lang.Long getGpsDateTime() {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r4 = this;
                            r0 = "GPSDateStamp";
                            r0 = r4.getAttribute(r0);
                            r1 = "GPSTimeStamp";
                            r1 = r4.getAttribute(r1);
                            r2 = 0;
                            if (r0 == 0) goto L_0x005e;
                        L_0x000f:
                            if (r1 == 0) goto L_0x005e;
                        L_0x0011:
                            r3 = NON_ZERO_TIME_PATTERN;
                            r3 = r3.matcher(r0);
                            r3 = r3.matches();
                            if (r3 != 0) goto L_0x002a;
                        L_0x001d:
                            r3 = NON_ZERO_TIME_PATTERN;
                            r3 = r3.matcher(r1);
                            r3 = r3.matches();
                            if (r3 != 0) goto L_0x002a;
                        L_0x0029:
                            goto L_0x005e;
                        L_0x002a:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r3.append(r0);
                            r0 = 32;
                            r3.append(r0);
                            r3.append(r1);
                            r0 = r3.toString();
                            r1 = new java.text.ParsePosition;
                            r3 = 0;
                            r1.<init>(r3);
                            r3 = sFormatterPrimary;	 Catch:{ IllegalArgumentException -> 0x005e }
                            r3 = r3.parse(r0, r1);	 Catch:{ IllegalArgumentException -> 0x005e }
                            if (r3 != 0) goto L_0x0055;	 Catch:{ IllegalArgumentException -> 0x005e }
                        L_0x004c:
                            r3 = sFormatterSecondary;	 Catch:{ IllegalArgumentException -> 0x005e }
                            r3 = r3.parse(r0, r1);	 Catch:{ IllegalArgumentException -> 0x005e }
                            if (r3 != 0) goto L_0x0055;	 Catch:{ IllegalArgumentException -> 0x005e }
                        L_0x0054:
                            return r2;	 Catch:{ IllegalArgumentException -> 0x005e }
                        L_0x0055:
                            r0 = r3.getTime();	 Catch:{ IllegalArgumentException -> 0x005e }
                            r0 = java.lang.Long.valueOf(r0);	 Catch:{ IllegalArgumentException -> 0x005e }
                            return r0;
                        L_0x005e:
                            return r2;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getGpsDateTime():java.lang.Long");
                        }

                        private void initForFilename(String str) throws IOException {
                            Closeable fileInputStream;
                            if (str != null) {
                                this.mAssetInputStream = null;
                                this.mFilename = str;
                                try {
                                    fileInputStream = new FileInputStream(str);
                                    try {
                                        if (isSeekableFD(fileInputStream.getFD()) != null) {
                                            this.mSeekableFileDescriptor = fileInputStream.getFD();
                                        } else {
                                            this.mSeekableFileDescriptor = null;
                                        }
                                        loadAttributes(fileInputStream);
                                        closeQuietly(fileInputStream);
                                        return;
                                    } catch (Throwable th) {
                                        str = th;
                                        closeQuietly(fileInputStream);
                                        throw str;
                                    }
                                } catch (Throwable th2) {
                                    str = th2;
                                    fileInputStream = null;
                                    closeQuietly(fileInputStream);
                                    throw str;
                                }
                            }
                            throw new NullPointerException("filename cannot be null");
                        }

                        private static double convertRationalLatLonToDouble(java.lang.String r11, java.lang.String r12) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r0 = "/";
                            r1 = ",";	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r2 = -1;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r11.split(r1, r2);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r1 = 0;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r11[r1];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3.split(r0, r2);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = r3[r1];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = r4.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = java.lang.Double.parseDouble(r4);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r6 = 1;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3[r6];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = java.lang.Double.parseDouble(r3);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = r4 / r7;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r11[r6];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3.split(r0, r2);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = r3[r1];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = r7.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = java.lang.Double.parseDouble(r7);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3[r6];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = r3.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r9 = java.lang.Double.parseDouble(r3);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = r7 / r9;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r3 = 2;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r11[r3];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r11.split(r0, r2);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r0 = r11[r1];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r0 = r0.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r0 = java.lang.Double.parseDouble(r0);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r11[r6];	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r11.trim();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r2 = java.lang.Double.parseDouble(r11);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r0 = r0 / r2;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r2 = 4633641066610819072; // 0x404e000000000000 float:0.0 double:60.0;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r7 = r7 / r2;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = r4 + r7;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r2 = 4660134898793709568; // 0x40ac200000000000 float:0.0 double:3600.0;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r0 = r0 / r2;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r4 = r4 + r0;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = "S";	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r12.equals(r11);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            if (r11 != 0) goto L_0x0091;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0070:
                            r11 = "W";	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r12.equals(r11);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            if (r11 == 0) goto L_0x0079;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0078:
                            goto L_0x0091;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0079:
                            r11 = "N";	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r12.equals(r11);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            if (r11 != 0) goto L_0x0090;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0081:
                            r11 = "E";	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11 = r12.equals(r11);	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            if (r11 == 0) goto L_0x008a;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0089:
                            goto L_0x0090;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x008a:
                            r11 = new java.lang.IllegalArgumentException;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            r11.<init>();	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                            throw r11;	 Catch:{ NumberFormatException -> 0x0093, NumberFormatException -> 0x0093 }
                        L_0x0090:
                            return r4;
                        L_0x0091:
                            r11 = -r4;
                            return r11;
                        L_0x0093:
                            r11 = new java.lang.IllegalArgumentException;
                            r11.<init>();
                            throw r11;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.convertRationalLatLonToDouble(java.lang.String, java.lang.String):double");
                        }

                        private String convertDecimalDegree(double d) {
                            long j = (long) d;
                            double d2 = (double) j;
                            Double.isNaN(d2);
                            d -= d2;
                            long j2 = (long) (d * 60.0d);
                            double d3 = (double) j2;
                            Double.isNaN(d3);
                            d = Math.round(((d - (d3 / 60.0d)) * 3600.0d) * 1.0E7d);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(j);
                            String str = "/1,";
                            stringBuilder.append(str);
                            stringBuilder.append(j2);
                            stringBuilder.append(str);
                            stringBuilder.append(d);
                            stringBuilder.append("/10000000");
                            return stringBuilder.toString();
                        }

                        private int getMimeType(BufferedInputStream bufferedInputStream) throws IOException {
                            bufferedInputStream.mark(5000);
                            byte[] bArr = new byte[5000];
                            bufferedInputStream.read(bArr);
                            bufferedInputStream.reset();
                            if (isJpegFormat(bArr) != null) {
                                return 4;
                            }
                            if (isRafFormat(bArr) != null) {
                                return 9;
                            }
                            if (isHeifFormat(bArr) != null) {
                                return 12;
                            }
                            if (isOrfFormat(bArr) != null) {
                                return 7;
                            }
                            if (isRw2Format(bArr) != null) {
                                return 10;
                            }
                            if (isPngFormat(bArr) != null) {
                                return 13;
                            }
                            return isWebpFormat(bArr) != null ? 14 : null;
                        }

                        private static boolean isJpegFormat(byte[] bArr) throws IOException {
                            int i = 0;
                            while (true) {
                                byte[] bArr2 = JPEG_SIGNATURE;
                                if (i >= bArr2.length) {
                                    return 1;
                                }
                                if (bArr[i] != bArr2[i]) {
                                    return false;
                                }
                                i++;
                            }
                        }

                        private boolean isRafFormat(byte[] bArr) throws IOException {
                            byte[] bytes = RAF_SIGNATURE.getBytes(Charset.defaultCharset());
                            for (int i = 0; i < bytes.length; i++) {
                                if (bArr[i] != bytes[i]) {
                                    return false;
                                }
                            }
                            return 1;
                        }

                        private boolean isHeifFormat(byte[] bArr) throws IOException {
                            InputStream byteOrderedDataInputStream;
                            InputStream inputStream = null;
                            try {
                                byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
                                try {
                                    long readInt = (long) byteOrderedDataInputStream.readInt();
                                    byte[] bArr2 = new byte[4];
                                    byteOrderedDataInputStream.read(bArr2);
                                    if (Arrays.equals(bArr2, HEIF_TYPE_FTYP)) {
                                        long j = 16;
                                        if (readInt == 1) {
                                            readInt = byteOrderedDataInputStream.readLong();
                                            if (readInt < 16) {
                                                byteOrderedDataInputStream.close();
                                                return false;
                                            }
                                        }
                                        j = 8;
                                        if (readInt > ((long) bArr.length)) {
                                            readInt = (long) bArr.length;
                                        }
                                        readInt -= j;
                                        if (readInt < 8) {
                                            byteOrderedDataInputStream.close();
                                            return false;
                                        }
                                        bArr = new byte[4];
                                        Object obj = null;
                                        Object obj2 = null;
                                        for (j = 0; j < readInt / 4; j++) {
                                            if (byteOrderedDataInputStream.read(bArr) != bArr.length) {
                                                byteOrderedDataInputStream.close();
                                                return false;
                                            }
                                            if (j != 1) {
                                                if (Arrays.equals(bArr, HEIF_BRAND_MIF1)) {
                                                    obj = 1;
                                                } else if (Arrays.equals(bArr, HEIF_BRAND_HEIC)) {
                                                    obj2 = 1;
                                                }
                                                if (!(obj == null || r7 == null)) {
                                                    byteOrderedDataInputStream.close();
                                                    return true;
                                                }
                                            }
                                        }
                                        byteOrderedDataInputStream.close();
                                        return false;
                                    }
                                    byteOrderedDataInputStream.close();
                                    return false;
                                } catch (Exception e) {
                                    bArr = e;
                                    inputStream = byteOrderedDataInputStream;
                                } catch (Throwable th) {
                                    bArr = th;
                                }
                            } catch (Exception e2) {
                                bArr = e2;
                                try {
                                    if (DEBUG) {
                                        Log.d(TAG, "Exception parsing HEIF file type box.", bArr);
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    return false;
                                } catch (Throwable th2) {
                                    bArr = th2;
                                    byteOrderedDataInputStream = inputStream;
                                    if (byteOrderedDataInputStream != null) {
                                        byteOrderedDataInputStream.close();
                                    }
                                    throw bArr;
                                }
                            }
                        }

                        private boolean isPngFormat(byte[] bArr) throws IOException {
                            int i = 0;
                            while (true) {
                                byte[] bArr2 = PNG_SIGNATURE;
                                if (i >= bArr2.length) {
                                    return 1;
                                }
                                if (bArr[i] != bArr2[i]) {
                                    return false;
                                }
                                i++;
                            }
                        }

                        private boolean isWebpFormat(byte[] bArr) throws IOException {
                            int i = 0;
                            while (true) {
                                byte[] bArr2 = WEBP_SIGNATURE_1;
                                if (i >= bArr2.length) {
                                    break;
                                } else if (bArr[i] != bArr2[i]) {
                                    return false;
                                } else {
                                    i++;
                                }
                            }
                            i = 0;
                            while (true) {
                                bArr2 = WEBP_SIGNATURE_2;
                                if (i >= bArr2.length) {
                                    return 1;
                                }
                                if (bArr[(WEBP_SIGNATURE_1.length + i) + 4] != bArr2[i]) {
                                    return false;
                                }
                                i++;
                            }
                        }

                        private static boolean isExifDataOnly(BufferedInputStream bufferedInputStream) throws IOException {
                            bufferedInputStream.mark(IDENTIFIER_EXIF_APP1.length);
                            byte[] bArr = new byte[IDENTIFIER_EXIF_APP1.length];
                            bufferedInputStream.read(bArr);
                            bufferedInputStream.reset();
                            int i = 0;
                            while (true) {
                                byte[] bArr2 = IDENTIFIER_EXIF_APP1;
                                if (i >= bArr2.length) {
                                    return true;
                                }
                                if (bArr[i] != bArr2[i]) {
                                    return null;
                                }
                                i++;
                            }
                        }

                        private void getJpegAttributes(ByteOrderedDataInputStream byteOrderedDataInputStream, int i, int i2) throws IOException {
                            ExifInterface exifInterface = this;
                            InputStream inputStream = byteOrderedDataInputStream;
                            int i3 = i2;
                            boolean z = DEBUG;
                            String str = TAG;
                            if (z) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("getJpegAttributes starting with: ");
                                stringBuilder.append(inputStream);
                                Log.d(str, stringBuilder.toString());
                            }
                            int i4 = 0;
                            inputStream.mark(0);
                            inputStream.setByteOrder(ByteOrder.BIG_ENDIAN);
                            byte readByte = byteOrderedDataInputStream.readByte();
                            String str2 = "Invalid marker: ";
                            StringBuilder stringBuilder2;
                            if (readByte != (byte) -1) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str2);
                                stringBuilder2.append(Integer.toHexString(readByte & 255));
                                throw new IOException(stringBuilder2.toString());
                            } else if (byteOrderedDataInputStream.readByte() == MARKER_SOI) {
                                int i5 = 2;
                                int i6 = 2;
                                while (true) {
                                    byte readByte2 = byteOrderedDataInputStream.readByte();
                                    if (readByte2 == (byte) -1) {
                                        i6++;
                                        byte readByte3 = byteOrderedDataInputStream.readByte();
                                        if (DEBUG) {
                                            StringBuilder stringBuilder3 = new StringBuilder();
                                            stringBuilder3.append("Found JPEG segment indicator: ");
                                            stringBuilder3.append(Integer.toHexString(readByte3 & 255));
                                            Log.d(str, stringBuilder3.toString());
                                        }
                                        i6++;
                                        if (readByte3 != MARKER_EOI) {
                                            if (readByte3 != MARKER_SOS) {
                                                int readUnsignedShort = byteOrderedDataInputStream.readUnsignedShort() - i5;
                                                i6 += i5;
                                                if (DEBUG) {
                                                    StringBuilder stringBuilder4 = new StringBuilder();
                                                    stringBuilder4.append("JPEG segment: ");
                                                    stringBuilder4.append(Integer.toHexString(readByte3 & 255));
                                                    stringBuilder4.append(" (length: ");
                                                    stringBuilder4.append(readUnsignedShort + 2);
                                                    stringBuilder4.append(")");
                                                    Log.d(str, stringBuilder4.toString());
                                                }
                                                String str3 = "Invalid length";
                                                if (readUnsignedShort >= 0) {
                                                    String str4;
                                                    byte[] bArr;
                                                    if (readByte3 == MARKER_APP1) {
                                                        bArr = new byte[readUnsignedShort];
                                                        inputStream.readFully(bArr);
                                                        readUnsignedShort += i6;
                                                        if (startsWith(bArr, IDENTIFIER_EXIF_APP1)) {
                                                            byte[] copyOfRange = Arrays.copyOfRange(bArr, IDENTIFIER_EXIF_APP1.length, bArr.length);
                                                            exifInterface.mOffsetToExifData = (i + i6) + IDENTIFIER_EXIF_APP1.length;
                                                            readExifSegment(copyOfRange, i3);
                                                            setThumbnailData(new ByteOrderedDataInputStream(copyOfRange));
                                                        } else if (startsWith(bArr, IDENTIFIER_XMP_APP1)) {
                                                            byte[] bArr2 = IDENTIFIER_XMP_APP1;
                                                            i6 += bArr2.length;
                                                            bArr = Arrays.copyOfRange(bArr, bArr2.length, bArr.length);
                                                            String str5 = TAG_XMP;
                                                            if (getAttribute(str5) == null) {
                                                                HashMap hashMap = exifInterface.mAttributes[i4];
                                                                str4 = str;
                                                                ExifAttribute exifAttribute = r14;
                                                                ExifAttribute exifAttribute2 = new ExifAttribute(1, bArr.length, (long) i6, bArr);
                                                                hashMap.put(str5, exifAttribute);
                                                                exifInterface.mXmpIsFromSeparateMarker = true;
                                                                i6 = readUnsignedShort;
                                                                i4 = 0;
                                                            }
                                                        }
                                                        str4 = str;
                                                        i6 = readUnsignedShort;
                                                        i4 = 0;
                                                    } else if (readByte3 != MARKER_COM) {
                                                        switch (readByte3) {
                                                            case (byte) -64:
                                                            case (byte) -63:
                                                            case (byte) -62:
                                                            case (byte) -61:
                                                                if (inputStream.skipBytes(1) == 1) {
                                                                    exifInterface.mAttributes[i3].put(TAG_IMAGE_LENGTH, ExifAttribute.createULong((long) byteOrderedDataInputStream.readUnsignedShort(), exifInterface.mExifByteOrder));
                                                                    exifInterface.mAttributes[i3].put(TAG_IMAGE_WIDTH, ExifAttribute.createULong((long) byteOrderedDataInputStream.readUnsignedShort(), exifInterface.mExifByteOrder));
                                                                    str4 = str;
                                                                    i4 = readUnsignedShort - 5;
                                                                    break;
                                                                }
                                                                throw new IOException("Invalid SOFx");
                                                            default:
                                                                switch (readByte3) {
                                                                    case (byte) -59:
                                                                    case (byte) -58:
                                                                    case (byte) -57:
                                                                        break;
                                                                    default:
                                                                        switch (readByte3) {
                                                                            case (byte) -55:
                                                                            case (byte) -54:
                                                                            case (byte) -53:
                                                                                break;
                                                                            default:
                                                                                switch (readByte3) {
                                                                                    case (byte) -51:
                                                                                    case (byte) -50:
                                                                                    case (byte) -49:
                                                                                        break;
                                                                                    default:
                                                                                        str4 = str;
                                                                                        i4 = readUnsignedShort;
                                                                                        break;
                                                                                }
                                                                        }
                                                                }
                                                                if (inputStream.skipBytes(1) == 1) {
                                                                    exifInterface.mAttributes[i3].put(TAG_IMAGE_LENGTH, ExifAttribute.createULong((long) byteOrderedDataInputStream.readUnsignedShort(), exifInterface.mExifByteOrder));
                                                                    exifInterface.mAttributes[i3].put(TAG_IMAGE_WIDTH, ExifAttribute.createULong((long) byteOrderedDataInputStream.readUnsignedShort(), exifInterface.mExifByteOrder));
                                                                    str4 = str;
                                                                    i4 = readUnsignedShort - 5;
                                                                    break;
                                                                }
                                                                throw new IOException("Invalid SOFx");
                                                        }
                                                    } else {
                                                        bArr = new byte[readUnsignedShort];
                                                        if (inputStream.read(bArr) == readUnsignedShort) {
                                                            String str6 = TAG_USER_COMMENT;
                                                            if (getAttribute(str6) == null) {
                                                                exifInterface.mAttributes[1].put(str6, ExifAttribute.createString(new String(bArr, ASCII)));
                                                            }
                                                            str4 = str;
                                                        } else {
                                                            throw new IOException("Invalid exif");
                                                        }
                                                    }
                                                    if (i4 < 0) {
                                                        throw new IOException(str3);
                                                    } else if (inputStream.skipBytes(i4) == i4) {
                                                        i6 += i4;
                                                        str = str4;
                                                        i4 = 0;
                                                        i5 = 2;
                                                    } else {
                                                        throw new IOException("Invalid JPEG segment");
                                                    }
                                                }
                                                throw new IOException(str3);
                                            }
                                        }
                                        inputStream.setByteOrder(exifInterface.mExifByteOrder);
                                        return;
                                    }
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("Invalid marker:");
                                    stringBuilder2.append(Integer.toHexString(readByte2 & 255));
                                    throw new IOException(stringBuilder2.toString());
                                }
                            } else {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str2);
                                stringBuilder2.append(Integer.toHexString(readByte & 255));
                                throw new IOException(stringBuilder2.toString());
                            }
                        }

                        private void getRawAttributes(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            parseTiffHeaders(byteOrderedDataInputStream, byteOrderedDataInputStream.available());
                            readImageFileDirectory(byteOrderedDataInputStream, 0);
                            updateImageSizeValues(byteOrderedDataInputStream, 0);
                            updateImageSizeValues(byteOrderedDataInputStream, 5);
                            updateImageSizeValues(byteOrderedDataInputStream, 4);
                            validateImages();
                            if (this.mMimeType == 8) {
                                ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[1].get(TAG_MAKER_NOTE);
                                if (exifAttribute != null) {
                                    ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(exifAttribute.bytes);
                                    byteOrderedDataInputStream2.setByteOrder(this.mExifByteOrder);
                                    byteOrderedDataInputStream2.seek(6);
                                    readImageFileDirectory(byteOrderedDataInputStream2, 9);
                                    byteOrderedDataInputStream = this.mAttributes[9];
                                    String str = TAG_COLOR_SPACE;
                                    exifAttribute = (ExifAttribute) byteOrderedDataInputStream.get(str);
                                    if (exifAttribute != null) {
                                        this.mAttributes[1].put(str, exifAttribute);
                                    }
                                }
                            }
                        }

                        private void getRafAttributes(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            boolean z = DEBUG;
                            String str = TAG;
                            if (z) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("getRafAttributes starting with: ");
                                stringBuilder.append(byteOrderedDataInputStream);
                                Log.d(str, stringBuilder.toString());
                            }
                            byteOrderedDataInputStream.mark(0);
                            byteOrderedDataInputStream.skipBytes(84);
                            byte[] bArr = new byte[4];
                            byte[] bArr2 = new byte[4];
                            byte[] bArr3 = new byte[4];
                            byteOrderedDataInputStream.read(bArr);
                            byteOrderedDataInputStream.read(bArr2);
                            byteOrderedDataInputStream.read(bArr3);
                            int i = ByteBuffer.wrap(bArr).getInt();
                            int i2 = ByteBuffer.wrap(bArr2).getInt();
                            int i3 = ByteBuffer.wrap(bArr3).getInt();
                            bArr2 = new byte[i2];
                            byteOrderedDataInputStream.seek((long) i);
                            byteOrderedDataInputStream.read(bArr2);
                            getJpegAttributes(new ByteOrderedDataInputStream(bArr2), i, 5);
                            byteOrderedDataInputStream.seek((long) i3);
                            byteOrderedDataInputStream.setByteOrder(ByteOrder.BIG_ENDIAN);
                            i3 = byteOrderedDataInputStream.readInt();
                            if (DEBUG) {
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("numberOfDirectoryEntry: ");
                                stringBuilder2.append(i3);
                                Log.d(str, stringBuilder2.toString());
                            }
                            for (i = 0; i < i3; i++) {
                                i2 = byteOrderedDataInputStream.readUnsignedShort();
                                int readUnsignedShort = byteOrderedDataInputStream.readUnsignedShort();
                                if (i2 == TAG_RAF_IMAGE_SIZE.number) {
                                    i3 = byteOrderedDataInputStream.readShort();
                                    int readShort = byteOrderedDataInputStream.readShort();
                                    ExifAttribute createUShort = ExifAttribute.createUShort(i3, this.mExifByteOrder);
                                    ExifAttribute createUShort2 = ExifAttribute.createUShort(readShort, this.mExifByteOrder);
                                    this.mAttributes[0].put(TAG_IMAGE_LENGTH, createUShort);
                                    this.mAttributes[0].put(TAG_IMAGE_WIDTH, createUShort2);
                                    if (DEBUG) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("Updated to length: ");
                                        stringBuilder.append(i3);
                                        stringBuilder.append(", width: ");
                                        stringBuilder.append(readShort);
                                        Log.d(str, stringBuilder.toString());
                                    }
                                    return;
                                }
                                byteOrderedDataInputStream.skipBytes(readUnsignedShort);
                            }
                        }

                        private void getHeifAttributes(final ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            String str = "yes";
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                if (VERSION.SDK_INT >= 23) {
                                    mediaMetadataRetriever.setDataSource(new MediaDataSource() {
                                        long mPosition;

                                        public void close() throws IOException {
                                        }

                                        public long getSize() throws IOException {
                                            return -1;
                                        }

                                        public int readAt(long r7, byte[] r9, int r10, int r11) throws java.io.IOException {
                                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                                            /*
                                            r6 = this;
                                            if (r11 != 0) goto L_0x0004;
                                        L_0x0002:
                                            r7 = 0;
                                            return r7;
                                        L_0x0004:
                                            r0 = 0;
                                            r2 = -1;
                                            r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
                                            if (r3 >= 0) goto L_0x000c;
                                        L_0x000b:
                                            return r2;
                                        L_0x000c:
                                            r3 = r6.mPosition;	 Catch:{ IOException -> 0x004b }
                                            r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));	 Catch:{ IOException -> 0x004b }
                                            if (r5 == 0) goto L_0x002e;	 Catch:{ IOException -> 0x004b }
                                        L_0x0012:
                                            r3 = r6.mPosition;	 Catch:{ IOException -> 0x004b }
                                            r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1));	 Catch:{ IOException -> 0x004b }
                                            if (r5 < 0) goto L_0x0027;	 Catch:{ IOException -> 0x004b }
                                        L_0x0018:
                                            r0 = r6.mPosition;	 Catch:{ IOException -> 0x004b }
                                            r3 = r13;	 Catch:{ IOException -> 0x004b }
                                            r3 = r3.available();	 Catch:{ IOException -> 0x004b }
                                            r3 = (long) r3;	 Catch:{ IOException -> 0x004b }
                                            r0 = r0 + r3;	 Catch:{ IOException -> 0x004b }
                                            r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));	 Catch:{ IOException -> 0x004b }
                                            if (r3 < 0) goto L_0x0027;	 Catch:{ IOException -> 0x004b }
                                        L_0x0026:
                                            return r2;	 Catch:{ IOException -> 0x004b }
                                        L_0x0027:
                                            r0 = r13;	 Catch:{ IOException -> 0x004b }
                                            r0.seek(r7);	 Catch:{ IOException -> 0x004b }
                                            r6.mPosition = r7;	 Catch:{ IOException -> 0x004b }
                                        L_0x002e:
                                            r7 = r13;	 Catch:{ IOException -> 0x004b }
                                            r7 = r7.available();	 Catch:{ IOException -> 0x004b }
                                            if (r11 <= r7) goto L_0x003c;	 Catch:{ IOException -> 0x004b }
                                        L_0x0036:
                                            r7 = r13;	 Catch:{ IOException -> 0x004b }
                                            r11 = r7.available();	 Catch:{ IOException -> 0x004b }
                                        L_0x003c:
                                            r7 = r13;	 Catch:{ IOException -> 0x004b }
                                            r7 = r7.read(r9, r10, r11);	 Catch:{ IOException -> 0x004b }
                                            if (r7 < 0) goto L_0x004b;	 Catch:{ IOException -> 0x004b }
                                        L_0x0044:
                                            r8 = r6.mPosition;	 Catch:{ IOException -> 0x004b }
                                            r10 = (long) r7;	 Catch:{ IOException -> 0x004b }
                                            r8 = r8 + r10;	 Catch:{ IOException -> 0x004b }
                                            r6.mPosition = r8;	 Catch:{ IOException -> 0x004b }
                                            return r7;
                                        L_0x004b:
                                            r7 = -1;
                                            r6.mPosition = r7;
                                            return r2;
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.1.readAt(long, byte[], int, int):int");
                                        }
                                    });
                                } else if (this.mSeekableFileDescriptor != null) {
                                    mediaMetadataRetriever.setDataSource(this.mSeekableFileDescriptor);
                                } else if (this.mFilename != null) {
                                    mediaMetadataRetriever.setDataSource(this.mFilename);
                                } else {
                                    mediaMetadataRetriever.release();
                                    return;
                                }
                                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                                String str2 = null;
                                if (str.equals(extractMetadata3)) {
                                    str2 = mediaMetadataRetriever.extractMetadata(29);
                                    str = mediaMetadataRetriever.extractMetadata(30);
                                    extractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                                } else if (str.equals(extractMetadata4)) {
                                    str2 = mediaMetadataRetriever.extractMetadata(18);
                                    str = mediaMetadataRetriever.extractMetadata(19);
                                    extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                                } else {
                                    str = null;
                                    extractMetadata3 = str;
                                }
                                if (str2 != null) {
                                    this.mAttributes[0].put(TAG_IMAGE_WIDTH, ExifAttribute.createUShort(Integer.parseInt(str2), this.mExifByteOrder));
                                }
                                if (str != null) {
                                    this.mAttributes[0].put(TAG_IMAGE_LENGTH, ExifAttribute.createUShort(Integer.parseInt(str), this.mExifByteOrder));
                                }
                                if (extractMetadata3 != null) {
                                    int i = 1;
                                    int parseInt = Integer.parseInt(extractMetadata3);
                                    if (parseInt == 90) {
                                        i = 6;
                                    } else if (parseInt == 180) {
                                        i = 3;
                                    } else if (parseInt == 270) {
                                        i = 8;
                                    }
                                    this.mAttributes[0].put(TAG_ORIENTATION, ExifAttribute.createUShort(i, this.mExifByteOrder));
                                }
                                if (!(extractMetadata == null || extractMetadata2 == null)) {
                                    int parseInt2 = Integer.parseInt(extractMetadata);
                                    int parseInt3 = Integer.parseInt(extractMetadata2);
                                    if (parseInt3 > 6) {
                                        byteOrderedDataInputStream.seek((long) parseInt2);
                                        byte[] bArr = new byte[6];
                                        if (byteOrderedDataInputStream.read(bArr) == 6) {
                                            parseInt2 += 6;
                                            parseInt3 -= 6;
                                            if (Arrays.equals(bArr, IDENTIFIER_EXIF_APP1)) {
                                                byte[] bArr2 = new byte[parseInt3];
                                                if (byteOrderedDataInputStream.read(bArr2) == parseInt3) {
                                                    this.mOffsetToExifData = parseInt2;
                                                    readExifSegment(bArr2, 0);
                                                } else {
                                                    throw new IOException("Can't read exif");
                                                }
                                            }
                                            throw new IOException("Invalid identifier");
                                        }
                                        throw new IOException("Can't read identifier");
                                    }
                                    throw new IOException("Invalid exif length");
                                }
                                if (DEBUG != null) {
                                    byteOrderedDataInputStream = TAG;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Heif meta: ");
                                    stringBuilder.append(str2);
                                    stringBuilder.append("x");
                                    stringBuilder.append(str);
                                    stringBuilder.append(", rotation ");
                                    stringBuilder.append(extractMetadata3);
                                    Log.d(byteOrderedDataInputStream, stringBuilder.toString());
                                }
                                mediaMetadataRetriever.release();
                            } catch (Throwable th) {
                                mediaMetadataRetriever.release();
                            }
                        }

                        private void getStandaloneAttributes(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            byteOrderedDataInputStream.skipBytes(IDENTIFIER_EXIF_APP1.length);
                            byte[] bArr = new byte[byteOrderedDataInputStream.available()];
                            byteOrderedDataInputStream.readFully(bArr);
                            this.mOffsetToExifData = IDENTIFIER_EXIF_APP1.length;
                            readExifSegment(bArr, null);
                        }

                        private void getOrfAttributes(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            getRawAttributes(byteOrderedDataInputStream);
                            ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[1].get(TAG_MAKER_NOTE);
                            if (exifAttribute != null) {
                                ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(exifAttribute.bytes);
                                byteOrderedDataInputStream2.setByteOrder(this.mExifByteOrder);
                                byteOrderedDataInputStream = new byte[ORF_MAKER_NOTE_HEADER_1.length];
                                byteOrderedDataInputStream2.readFully(byteOrderedDataInputStream);
                                byteOrderedDataInputStream2.seek(0);
                                byte[] bArr = new byte[ORF_MAKER_NOTE_HEADER_2.length];
                                byteOrderedDataInputStream2.readFully(bArr);
                                if (Arrays.equals(byteOrderedDataInputStream, ORF_MAKER_NOTE_HEADER_1) != null) {
                                    byteOrderedDataInputStream2.seek(8);
                                } else if (Arrays.equals(bArr, ORF_MAKER_NOTE_HEADER_2) != null) {
                                    byteOrderedDataInputStream2.seek(12);
                                }
                                readImageFileDirectory(byteOrderedDataInputStream2, 6);
                                exifAttribute = (ExifAttribute) this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_START);
                                ExifAttribute exifAttribute2 = (ExifAttribute) this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_LENGTH);
                                if (!(exifAttribute == null || exifAttribute2 == null)) {
                                    this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT, exifAttribute);
                                    this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, exifAttribute2);
                                }
                                exifAttribute = (ExifAttribute) this.mAttributes[8].get(TAG_ORF_ASPECT_FRAME);
                                if (exifAttribute != null) {
                                    int[] iArr = (int[]) exifAttribute.getValue(this.mExifByteOrder);
                                    if (iArr != null) {
                                        if (iArr.length == 4) {
                                            if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                                                int i = (iArr[2] - iArr[0]) + 1;
                                                int i2 = (iArr[3] - iArr[1]) + 1;
                                                if (i < i2) {
                                                    i += i2;
                                                    i2 = i - i2;
                                                    i -= i2;
                                                }
                                                byteOrderedDataInputStream = ExifAttribute.createUShort(i, this.mExifByteOrder);
                                                ExifAttribute createUShort = ExifAttribute.createUShort(i2, this.mExifByteOrder);
                                                this.mAttributes[0].put(TAG_IMAGE_WIDTH, byteOrderedDataInputStream);
                                                this.mAttributes[0].put(TAG_IMAGE_LENGTH, createUShort);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Invalid aspect frame values. frame=");
                                    stringBuilder.append(Arrays.toString(iArr));
                                    Log.w(TAG, stringBuilder.toString());
                                }
                            }
                        }

                        private void getRw2Attributes(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            if (DEBUG) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("getRw2Attributes starting with: ");
                                stringBuilder.append(byteOrderedDataInputStream);
                                Log.d(TAG, stringBuilder.toString());
                            }
                            getRawAttributes(byteOrderedDataInputStream);
                            ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[0].get(TAG_RW2_JPG_FROM_RAW);
                            if (exifAttribute != null) {
                                getJpegAttributes(new ByteOrderedDataInputStream(exifAttribute.bytes), (int) exifAttribute.bytesOffset, 5);
                            }
                            exifAttribute = (ExifAttribute) this.mAttributes[0].get(TAG_RW2_ISO);
                            HashMap hashMap = this.mAttributes[1];
                            String str = TAG_PHOTOGRAPHIC_SENSITIVITY;
                            ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get(str);
                            if (exifAttribute != null && exifAttribute2 == null) {
                                this.mAttributes[1].put(str, exifAttribute);
                            }
                        }

                        private void getPngAttributes(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r8) throws java.io.IOException {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r7 = this;
                            r0 = DEBUG;
                            if (r0 == 0) goto L_0x001a;
                        L_0x0004:
                            r0 = new java.lang.StringBuilder;
                            r0.<init>();
                            r1 = "getPngAttributes starting with: ";
                            r0.append(r1);
                            r0.append(r8);
                            r0 = r0.toString();
                            r1 = "ExifInterface";
                            android.util.Log.d(r1, r0);
                        L_0x001a:
                            r0 = 0;
                            r8.mark(r0);
                            r1 = java.nio.ByteOrder.BIG_ENDIAN;
                            r8.setByteOrder(r1);
                            r1 = PNG_SIGNATURE;
                            r1 = r1.length;
                            r8.skipBytes(r1);
                            r1 = PNG_SIGNATURE;
                            r1 = r1.length;
                            r1 = r1 + r0;
                        L_0x002d:
                            r2 = r8.readInt();	 Catch:{ EOFException -> 0x00e0 }
                            r3 = 4;	 Catch:{ EOFException -> 0x00e0 }
                            r1 = r1 + r3;	 Catch:{ EOFException -> 0x00e0 }
                            r4 = new byte[r3];	 Catch:{ EOFException -> 0x00e0 }
                            r5 = r8.read(r4);	 Catch:{ EOFException -> 0x00e0 }
                            r6 = r4.length;	 Catch:{ EOFException -> 0x00e0 }
                            if (r5 != r6) goto L_0x00d8;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x003c:
                            r1 = r1 + r3;	 Catch:{ EOFException -> 0x00e0 }
                            r3 = 16;	 Catch:{ EOFException -> 0x00e0 }
                            if (r1 != r3) goto L_0x0052;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0041:
                            r3 = PNG_CHUNK_TYPE_IHDR;	 Catch:{ EOFException -> 0x00e0 }
                            r3 = java.util.Arrays.equals(r4, r3);	 Catch:{ EOFException -> 0x00e0 }
                            if (r3 == 0) goto L_0x004a;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0049:
                            goto L_0x0052;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x004a:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00e0 }
                            r0 = "Encountered invalid PNG file--IHDR chunk should appearas the first chunk";	 Catch:{ EOFException -> 0x00e0 }
                            r8.<init>(r0);	 Catch:{ EOFException -> 0x00e0 }
                            throw r8;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0052:
                            r3 = PNG_CHUNK_TYPE_IEND;	 Catch:{ EOFException -> 0x00e0 }
                            r3 = java.util.Arrays.equals(r4, r3);	 Catch:{ EOFException -> 0x00e0 }
                            if (r3 == 0) goto L_0x005b;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x005a:
                            goto L_0x0091;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x005b:
                            r3 = PNG_CHUNK_TYPE_EXIF;	 Catch:{ EOFException -> 0x00e0 }
                            r3 = java.util.Arrays.equals(r4, r3);	 Catch:{ EOFException -> 0x00e0 }
                            if (r3 == 0) goto L_0x00d0;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0063:
                            r3 = new byte[r2];	 Catch:{ EOFException -> 0x00e0 }
                            r5 = r8.read(r3);	 Catch:{ EOFException -> 0x00e0 }
                            if (r5 != r2) goto L_0x00b5;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x006b:
                            r8 = r8.readInt();	 Catch:{ EOFException -> 0x00e0 }
                            r2 = new java.util.zip.CRC32;	 Catch:{ EOFException -> 0x00e0 }
                            r2.<init>();	 Catch:{ EOFException -> 0x00e0 }
                            r2.update(r4);	 Catch:{ EOFException -> 0x00e0 }
                            r2.update(r3);	 Catch:{ EOFException -> 0x00e0 }
                            r4 = r2.getValue();	 Catch:{ EOFException -> 0x00e0 }
                            r5 = (int) r4;	 Catch:{ EOFException -> 0x00e0 }
                            if (r5 != r8) goto L_0x0092;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0081:
                            r7.mOffsetToExifData = r1;	 Catch:{ EOFException -> 0x00e0 }
                            r7.readExifSegment(r3, r0);	 Catch:{ EOFException -> 0x00e0 }
                            r7.validateImages();	 Catch:{ EOFException -> 0x00e0 }
                            r8 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream;	 Catch:{ EOFException -> 0x00e0 }
                            r8.<init>(r3);	 Catch:{ EOFException -> 0x00e0 }
                            r7.setThumbnailData(r8);	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0091:
                            return;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x0092:
                            r0 = new java.io.IOException;	 Catch:{ EOFException -> 0x00e0 }
                            r1 = new java.lang.StringBuilder;	 Catch:{ EOFException -> 0x00e0 }
                            r1.<init>();	 Catch:{ EOFException -> 0x00e0 }
                            r3 = "Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ";	 Catch:{ EOFException -> 0x00e0 }
                            r1.append(r3);	 Catch:{ EOFException -> 0x00e0 }
                            r1.append(r8);	 Catch:{ EOFException -> 0x00e0 }
                            r8 = ", calculated CRC value: ";	 Catch:{ EOFException -> 0x00e0 }
                            r1.append(r8);	 Catch:{ EOFException -> 0x00e0 }
                            r2 = r2.getValue();	 Catch:{ EOFException -> 0x00e0 }
                            r1.append(r2);	 Catch:{ EOFException -> 0x00e0 }
                            r8 = r1.toString();	 Catch:{ EOFException -> 0x00e0 }
                            r0.<init>(r8);	 Catch:{ EOFException -> 0x00e0 }
                            throw r0;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x00b5:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00e0 }
                            r0 = new java.lang.StringBuilder;	 Catch:{ EOFException -> 0x00e0 }
                            r0.<init>();	 Catch:{ EOFException -> 0x00e0 }
                            r1 = "Failed to read given length for given PNG chunk type: ";	 Catch:{ EOFException -> 0x00e0 }
                            r0.append(r1);	 Catch:{ EOFException -> 0x00e0 }
                            r1 = byteArrayToHexString(r4);	 Catch:{ EOFException -> 0x00e0 }
                            r0.append(r1);	 Catch:{ EOFException -> 0x00e0 }
                            r0 = r0.toString();	 Catch:{ EOFException -> 0x00e0 }
                            r8.<init>(r0);	 Catch:{ EOFException -> 0x00e0 }
                            throw r8;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x00d0:
                            r2 = r2 + 4;	 Catch:{ EOFException -> 0x00e0 }
                            r8.skipBytes(r2);	 Catch:{ EOFException -> 0x00e0 }
                            r1 = r1 + r2;	 Catch:{ EOFException -> 0x00e0 }
                            goto L_0x002d;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x00d8:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00e0 }
                            r0 = "Encountered invalid length while parsing PNG chunktype";	 Catch:{ EOFException -> 0x00e0 }
                            r8.<init>(r0);	 Catch:{ EOFException -> 0x00e0 }
                            throw r8;	 Catch:{ EOFException -> 0x00e0 }
                        L_0x00e0:
                            r8 = new java.io.IOException;
                            r0 = "Encountered corrupt PNG file.";
                            r8.<init>(r0);
                            goto L_0x00e9;
                        L_0x00e8:
                            throw r8;
                        L_0x00e9:
                            goto L_0x00e8;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getPngAttributes(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream):void");
                        }

                        private void getWebpAttributes(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r8) throws java.io.IOException {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r7 = this;
                            r0 = DEBUG;
                            if (r0 == 0) goto L_0x001a;
                        L_0x0004:
                            r0 = new java.lang.StringBuilder;
                            r0.<init>();
                            r1 = "getWebpAttributes starting with: ";
                            r0.append(r1);
                            r0.append(r8);
                            r0 = r0.toString();
                            r1 = "ExifInterface";
                            android.util.Log.d(r1, r0);
                        L_0x001a:
                            r0 = 0;
                            r8.mark(r0);
                            r1 = java.nio.ByteOrder.LITTLE_ENDIAN;
                            r8.setByteOrder(r1);
                            r1 = WEBP_SIGNATURE_1;
                            r1 = r1.length;
                            r8.skipBytes(r1);
                            r1 = r8.readInt();
                            r1 = r1 + 8;
                            r2 = WEBP_SIGNATURE_2;
                            r2 = r2.length;
                            r2 = r8.skipBytes(r2);
                            r2 = r2 + 8;
                        L_0x0038:
                            r3 = 4;
                            r4 = new byte[r3];	 Catch:{ EOFException -> 0x00ad }
                            r5 = r8.read(r4);	 Catch:{ EOFException -> 0x00ad }
                            r6 = r4.length;	 Catch:{ EOFException -> 0x00ad }
                            if (r5 != r6) goto L_0x00a5;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0042:
                            r2 = r2 + r3;	 Catch:{ EOFException -> 0x00ad }
                            r5 = r8.readInt();	 Catch:{ EOFException -> 0x00ad }
                            r2 = r2 + r3;	 Catch:{ EOFException -> 0x00ad }
                            r3 = WEBP_CHUNK_TYPE_EXIF;	 Catch:{ EOFException -> 0x00ad }
                            r3 = java.util.Arrays.equals(r3, r4);	 Catch:{ EOFException -> 0x00ad }
                            if (r3 == 0) goto L_0x0081;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0050:
                            r1 = new byte[r5];	 Catch:{ EOFException -> 0x00ad }
                            r8 = r8.read(r1);	 Catch:{ EOFException -> 0x00ad }
                            if (r8 != r5) goto L_0x0066;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0058:
                            r7.mOffsetToExifData = r2;	 Catch:{ EOFException -> 0x00ad }
                            r7.readExifSegment(r1, r0);	 Catch:{ EOFException -> 0x00ad }
                            r8 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream;	 Catch:{ EOFException -> 0x00ad }
                            r8.<init>(r1);	 Catch:{ EOFException -> 0x00ad }
                            r7.setThumbnailData(r8);	 Catch:{ EOFException -> 0x00ad }
                            goto L_0x008c;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0066:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00ad }
                            r0 = new java.lang.StringBuilder;	 Catch:{ EOFException -> 0x00ad }
                            r0.<init>();	 Catch:{ EOFException -> 0x00ad }
                            r1 = "Failed to read given length for given PNG chunk type: ";	 Catch:{ EOFException -> 0x00ad }
                            r0.append(r1);	 Catch:{ EOFException -> 0x00ad }
                            r1 = byteArrayToHexString(r4);	 Catch:{ EOFException -> 0x00ad }
                            r0.append(r1);	 Catch:{ EOFException -> 0x00ad }
                            r0 = r0.toString();	 Catch:{ EOFException -> 0x00ad }
                            r8.<init>(r0);	 Catch:{ EOFException -> 0x00ad }
                            throw r8;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0081:
                            r3 = r5 % 2;	 Catch:{ EOFException -> 0x00ad }
                            r4 = 1;
                            if (r3 != r4) goto L_0x0088;
                        L_0x0086:
                            r5 = r5 + 1;
                        L_0x0088:
                            r3 = r2 + r5;
                            if (r3 != r1) goto L_0x008d;
                        L_0x008c:
                            return;
                        L_0x008d:
                            r4 = "Encountered WebP file with invalid chunk size";
                            if (r3 > r1) goto L_0x009f;
                        L_0x0091:
                            r3 = r8.skipBytes(r5);	 Catch:{ EOFException -> 0x00ad }
                            if (r3 != r5) goto L_0x0099;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0097:
                            r2 = r2 + r3;	 Catch:{ EOFException -> 0x00ad }
                            goto L_0x0038;	 Catch:{ EOFException -> 0x00ad }
                        L_0x0099:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00ad }
                            r8.<init>(r4);	 Catch:{ EOFException -> 0x00ad }
                            throw r8;	 Catch:{ EOFException -> 0x00ad }
                        L_0x009f:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00ad }
                            r8.<init>(r4);	 Catch:{ EOFException -> 0x00ad }
                            throw r8;	 Catch:{ EOFException -> 0x00ad }
                        L_0x00a5:
                            r8 = new java.io.IOException;	 Catch:{ EOFException -> 0x00ad }
                            r0 = "Encountered invalid length while parsing WebP chunktype";	 Catch:{ EOFException -> 0x00ad }
                            r8.<init>(r0);	 Catch:{ EOFException -> 0x00ad }
                            throw r8;	 Catch:{ EOFException -> 0x00ad }
                        L_0x00ad:
                            r8 = new java.io.IOException;
                            r0 = "Encountered corrupt WebP file.";
                            r8.<init>(r0);
                            goto L_0x00b6;
                        L_0x00b5:
                            throw r8;
                        L_0x00b6:
                            goto L_0x00b5;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getWebpAttributes(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream):void");
                        }

                        private void saveJpegAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
                            if (DEBUG) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("saveJpegAttributes starting with (inputStream: ");
                                stringBuilder.append(inputStream);
                                stringBuilder.append(", outputStream: ");
                                stringBuilder.append(outputStream);
                                stringBuilder.append(")");
                                Log.d(TAG, stringBuilder.toString());
                            }
                            InputStream dataInputStream = new DataInputStream(inputStream);
                            inputStream = new ByteOrderedDataOutputStream(outputStream, ByteOrder.BIG_ENDIAN);
                            String str = "Invalid marker";
                            if (dataInputStream.readByte() == -1) {
                                inputStream.writeByte(-1);
                                if (dataInputStream.readByte() == -40) {
                                    inputStream.writeByte(-40);
                                    outputStream = null;
                                    String str2 = TAG_XMP;
                                    if (getAttribute(str2) != null && this.mXmpIsFromSeparateMarker) {
                                        outputStream = (ExifAttribute) this.mAttributes[0].remove(str2);
                                    }
                                    inputStream.writeByte(-1);
                                    inputStream.writeByte(-31);
                                    writeExifSegment(inputStream);
                                    if (outputStream != null) {
                                        this.mAttributes[0].put(str2, outputStream);
                                    }
                                    outputStream = new byte[4096];
                                    while (dataInputStream.readByte() == (byte) -1) {
                                        byte readByte = dataInputStream.readByte();
                                        if (readByte == MARKER_EOI || readByte == MARKER_SOS) {
                                            inputStream.writeByte(-1);
                                            inputStream.writeByte(readByte);
                                            copy(dataInputStream, inputStream);
                                            return;
                                        }
                                        String str3 = "Invalid length";
                                        int readUnsignedShort;
                                        if (readByte != MARKER_APP1) {
                                            inputStream.writeByte(-1);
                                            inputStream.writeByte(readByte);
                                            readUnsignedShort = dataInputStream.readUnsignedShort();
                                            inputStream.writeUnsignedShort(readUnsignedShort);
                                            readUnsignedShort -= 2;
                                            if (readUnsignedShort >= 0) {
                                                while (readUnsignedShort > 0) {
                                                    int read = dataInputStream.read(outputStream, 0, Math.min(readUnsignedShort, outputStream.length));
                                                    if (read < 0) {
                                                        break;
                                                    }
                                                    inputStream.write(outputStream, 0, read);
                                                    readUnsignedShort -= read;
                                                }
                                            } else {
                                                throw new IOException(str3);
                                            }
                                        }
                                        int readUnsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                                        if (readUnsignedShort2 >= 0) {
                                            byte[] bArr = new byte[6];
                                            if (readUnsignedShort2 >= 6) {
                                                if (dataInputStream.read(bArr) != 6) {
                                                    throw new IOException("Invalid exif");
                                                } else if (Arrays.equals(bArr, IDENTIFIER_EXIF_APP1)) {
                                                    readUnsignedShort2 -= 6;
                                                    if (dataInputStream.skipBytes(readUnsignedShort2) != readUnsignedShort2) {
                                                        throw new IOException(str3);
                                                    }
                                                }
                                            }
                                            inputStream.writeByte(-1);
                                            inputStream.writeByte(readByte);
                                            inputStream.writeUnsignedShort(readUnsignedShort2 + 2);
                                            if (readUnsignedShort2 >= 6) {
                                                readUnsignedShort2 -= 6;
                                                inputStream.write(bArr);
                                            }
                                            while (readUnsignedShort2 > 0) {
                                                readUnsignedShort = dataInputStream.read(outputStream, 0, Math.min(readUnsignedShort2, outputStream.length));
                                                if (readUnsignedShort < 0) {
                                                    break;
                                                }
                                                inputStream.write(outputStream, 0, readUnsignedShort);
                                                readUnsignedShort2 -= readUnsignedShort;
                                            }
                                        } else {
                                            throw new IOException(str3);
                                        }
                                    }
                                    throw new IOException(str);
                                }
                                throw new IOException(str);
                            }
                            throw new IOException(str);
                        }

                        private void savePngAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
                            Closeable byteArrayOutputStream;
                            if (DEBUG) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("savePngAttributes starting with (inputStream: ");
                                stringBuilder.append(inputStream);
                                stringBuilder.append(", outputStream: ");
                                stringBuilder.append(outputStream);
                                stringBuilder.append(")");
                                Log.d(TAG, stringBuilder.toString());
                            }
                            InputStream dataInputStream = new DataInputStream(inputStream);
                            inputStream = new ByteOrderedDataOutputStream(outputStream, ByteOrder.BIG_ENDIAN);
                            copy(dataInputStream, inputStream, PNG_SIGNATURE.length);
                            outputStream = this.mOffsetToExifData;
                            if (outputStream == null) {
                                outputStream = dataInputStream.readInt();
                                inputStream.writeInt(outputStream);
                                copy(dataInputStream, inputStream, (outputStream + 4) + 4);
                            } else {
                                copy(dataInputStream, inputStream, ((outputStream - PNG_SIGNATURE.length) - 4) - 4);
                                dataInputStream.skipBytes((dataInputStream.readInt() + 4) + 4);
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    outputStream = new ByteOrderedDataOutputStream(byteArrayOutputStream, ByteOrder.BIG_ENDIAN);
                                    writeExifSegment(outputStream);
                                    outputStream = ((ByteArrayOutputStream) outputStream.mOutputStream).toByteArray();
                                    inputStream.write(outputStream);
                                    CRC32 crc32 = new CRC32();
                                    crc32.update(outputStream, 4, outputStream.length - 4);
                                    inputStream.writeInt((int) crc32.getValue());
                                    closeQuietly(byteArrayOutputStream);
                                    copy(dataInputStream, inputStream);
                                } catch (Throwable th) {
                                    inputStream = th;
                                    closeQuietly(byteArrayOutputStream);
                                    throw inputStream;
                                }
                            } catch (Throwable th2) {
                                inputStream = th2;
                                byteArrayOutputStream = null;
                                closeQuietly(byteArrayOutputStream);
                                throw inputStream;
                            }
                        }

                        private void saveWebpAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
                            Throwable e;
                            ExifInterface exifInterface = this;
                            InputStream inputStream2 = inputStream;
                            OutputStream outputStream2 = outputStream;
                            if (DEBUG) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("saveWebpAttributes starting with (inputStream: ");
                                stringBuilder.append(inputStream2);
                                stringBuilder.append(", outputStream: ");
                                stringBuilder.append(outputStream2);
                                stringBuilder.append(")");
                                Log.d(TAG, stringBuilder.toString());
                            }
                            InputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream2, ByteOrder.LITTLE_ENDIAN);
                            OutputStream byteOrderedDataOutputStream = new ByteOrderedDataOutputStream(outputStream2, ByteOrder.LITTLE_ENDIAN);
                            copy(byteOrderedDataInputStream, byteOrderedDataOutputStream, WEBP_SIGNATURE_1.length);
                            byteOrderedDataInputStream.skipBytes(WEBP_SIGNATURE_2.length + 4);
                            byte[] bArr = null;
                            try {
                                Closeable byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    OutputStream byteOrderedDataOutputStream2 = new ByteOrderedDataOutputStream(byteArrayOutputStream, ByteOrder.LITTLE_ENDIAN);
                                    if (exifInterface.mOffsetToExifData != 0) {
                                        copy(byteOrderedDataInputStream, byteOrderedDataOutputStream2, ((exifInterface.mOffsetToExifData - ((WEBP_SIGNATURE_1.length + 4) + WEBP_SIGNATURE_2.length)) - 4) - 4);
                                        byteOrderedDataInputStream.skipBytes(4);
                                        byteOrderedDataInputStream.skipBytes(byteOrderedDataInputStream.readInt());
                                        writeExifSegment(byteOrderedDataOutputStream2);
                                    } else {
                                        byte[] bArr2 = new byte[4];
                                        if (byteOrderedDataInputStream.read(bArr2) == bArr2.length) {
                                            int i = 1;
                                            byte[] bArr3;
                                            if (Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8X)) {
                                                int readInt = byteOrderedDataInputStream.readInt();
                                                bArr3 = new byte[(readInt % 2 == 1 ? readInt + 1 : readInt)];
                                                byteOrderedDataInputStream.read(bArr3);
                                                bArr3[0] = (byte) (8 | bArr3[0]);
                                                if (((bArr3[0] >> 1) & 1) != 1) {
                                                    i = 0;
                                                }
                                                byteOrderedDataOutputStream2.write(WEBP_CHUNK_TYPE_VP8X);
                                                byteOrderedDataOutputStream2.writeInt(readInt);
                                                byteOrderedDataOutputStream2.write(bArr3);
                                                if (i != 0) {
                                                    copyChunksUpToGivenChunkType(byteOrderedDataInputStream, byteOrderedDataOutputStream2, WEBP_CHUNK_TYPE_ANIM, null);
                                                    while (true) {
                                                        bArr = new byte[4];
                                                        inputStream2.read(bArr);
                                                        if (!Arrays.equals(bArr, WEBP_CHUNK_TYPE_ANMF)) {
                                                            break;
                                                        }
                                                        copyWebPChunk(byteOrderedDataInputStream, byteOrderedDataOutputStream2, bArr);
                                                    }
                                                    writeExifSegment(byteOrderedDataOutputStream2);
                                                } else {
                                                    copyChunksUpToGivenChunkType(byteOrderedDataInputStream, byteOrderedDataOutputStream2, WEBP_CHUNK_TYPE_VP8, WEBP_CHUNK_TYPE_VP8L);
                                                    writeExifSegment(byteOrderedDataOutputStream2);
                                                }
                                            } else if (Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8) || Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8L)) {
                                                int i2;
                                                int i3;
                                                int i4;
                                                int i5;
                                                int readInt2 = byteOrderedDataInputStream.readInt();
                                                int i6 = readInt2 % 2 == 1 ? readInt2 + 1 : readInt2;
                                                byte[] bArr4 = new byte[3];
                                                if (Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8)) {
                                                    byteOrderedDataInputStream.read(bArr4);
                                                    bArr3 = new byte[3];
                                                    if (byteOrderedDataInputStream.read(bArr3) == bArr3.length && Arrays.equals(WEBP_VP8_SIGNATURE, bArr3)) {
                                                        i = byteOrderedDataInputStream.readInt();
                                                        i2 = (i << 2) >> 18;
                                                        i6 -= (bArr4.length + bArr3.length) + 4;
                                                        i3 = i;
                                                        i4 = (i << 18) >> 18;
                                                        i5 = 0;
                                                    } else {
                                                        throw new IOException("Encountered error while checking VP8 signature");
                                                    }
                                                } else if (!Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8L)) {
                                                    i3 = 0;
                                                    i4 = 0;
                                                    i5 = 0;
                                                    i2 = 0;
                                                } else if (byteOrderedDataInputStream.readByte() == WEBP_VP8L_SIGNATURE) {
                                                    i3 = byteOrderedDataInputStream.readInt();
                                                    i4 = ((i3 << 18) >> 18) + 1;
                                                    i5 = i3 & 8;
                                                    i6 -= 5;
                                                    i2 = 1 + ((i3 << 4) >> 18);
                                                } else {
                                                    throw new IOException("Encountered error while checking VP8L signature");
                                                }
                                                byteOrderedDataOutputStream2.write(WEBP_CHUNK_TYPE_VP8X);
                                                byteOrderedDataOutputStream2.writeInt(10);
                                                r11 = new byte[10];
                                                r11[0] = (byte) ((i5 << 4) | r11[0]);
                                                i4--;
                                                int i7 = i2 - 1;
                                                r11[4] = (byte) i4;
                                                r11[5] = (byte) (i4 >> 8);
                                                r11[6] = (byte) (i4 >> 16);
                                                r11[7] = (byte) i7;
                                                r11[8] = (byte) (i7 >> 8);
                                                r11[9] = (byte) (i7 >> 16);
                                                byteOrderedDataOutputStream2.write(r11);
                                                byteOrderedDataOutputStream2.write(bArr2);
                                                byteOrderedDataOutputStream2.writeInt(readInt2);
                                                if (Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8)) {
                                                    byteOrderedDataOutputStream2.write(bArr4);
                                                    byteOrderedDataOutputStream2.write(WEBP_VP8_SIGNATURE);
                                                    byteOrderedDataOutputStream2.writeInt(i3);
                                                } else if (Arrays.equals(bArr2, WEBP_CHUNK_TYPE_VP8L)) {
                                                    byteOrderedDataOutputStream2.write(47);
                                                    byteOrderedDataOutputStream2.writeInt(i3);
                                                }
                                                copy(byteOrderedDataInputStream, byteOrderedDataOutputStream2, i6);
                                                writeExifSegment(byteOrderedDataOutputStream2);
                                            }
                                        } else {
                                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                                        }
                                    }
                                    copy(byteOrderedDataInputStream, byteOrderedDataOutputStream2);
                                    byteOrderedDataOutputStream.writeInt(byteArrayOutputStream.size() + WEBP_SIGNATURE_2.length);
                                    byteOrderedDataOutputStream.write(WEBP_SIGNATURE_2);
                                    byteArrayOutputStream.writeTo(byteOrderedDataOutputStream);
                                    closeQuietly(byteArrayOutputStream);
                                } catch (Exception e2) {
                                    e = e2;
                                    bArr = byteArrayOutputStream;
                                    try {
                                        throw new IOException("Failed to save WebP file", e);
                                    } catch (Throwable th) {
                                        e = th;
                                        byteArrayOutputStream = bArr;
                                        closeQuietly(byteArrayOutputStream);
                                        throw e;
                                    }
                                } catch (Throwable th2) {
                                    e = th2;
                                    closeQuietly(byteArrayOutputStream);
                                    throw e;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                throw new IOException("Failed to save WebP file", e);
                            }
                        }

                        private void copyChunksUpToGivenChunkType(ByteOrderedDataInputStream byteOrderedDataInputStream, ByteOrderedDataOutputStream byteOrderedDataOutputStream, byte[] bArr, byte[] bArr2) throws IOException {
                            while (true) {
                                byte[] bArr3 = new byte[4];
                                if (byteOrderedDataInputStream.read(bArr3) != bArr3.length) {
                                    break;
                                }
                                copyWebPChunk(byteOrderedDataInputStream, byteOrderedDataOutputStream, bArr3);
                                if (!Arrays.equals(bArr3, bArr)) {
                                    if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            byteOrderedDataOutputStream = new StringBuilder();
                            byteOrderedDataOutputStream.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                            byteOrderedDataOutputStream.append(new String(bArr, ASCII));
                            if (bArr2 == null) {
                                bArr = "";
                            } else {
                                bArr = new StringBuilder();
                                bArr.append(" or ");
                                bArr.append(new String(bArr2, ASCII));
                                bArr = bArr.toString();
                            }
                            byteOrderedDataOutputStream.append(bArr);
                            throw new IOException(byteOrderedDataOutputStream.toString());
                        }

                        private void copyWebPChunk(ByteOrderedDataInputStream byteOrderedDataInputStream, ByteOrderedDataOutputStream byteOrderedDataOutputStream, byte[] bArr) throws IOException {
                            int readInt = byteOrderedDataInputStream.readInt();
                            byteOrderedDataOutputStream.write(bArr);
                            byteOrderedDataOutputStream.writeInt(readInt);
                            if (readInt % 2 == 1) {
                                readInt++;
                            }
                            copy(byteOrderedDataInputStream, byteOrderedDataOutputStream, readInt);
                        }

                        private void readExifSegment(byte[] bArr, int i) throws IOException {
                            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
                            parseTiffHeaders(byteOrderedDataInputStream, bArr.length);
                            readImageFileDirectory(byteOrderedDataInputStream, i);
                        }

                        private void addDefaultValuesForCompatibility() {
                            String attribute = getAttribute(TAG_DATETIME_ORIGINAL);
                            if (attribute != null) {
                                String str = TAG_DATETIME;
                                if (getAttribute(str) == null) {
                                    this.mAttributes[0].put(str, ExifAttribute.createString(attribute));
                                }
                            }
                            attribute = TAG_IMAGE_WIDTH;
                            if (getAttribute(attribute) == null) {
                                this.mAttributes[0].put(attribute, ExifAttribute.createULong(0, this.mExifByteOrder));
                            }
                            attribute = TAG_IMAGE_LENGTH;
                            if (getAttribute(attribute) == null) {
                                this.mAttributes[0].put(attribute, ExifAttribute.createULong(0, this.mExifByteOrder));
                            }
                            attribute = TAG_ORIENTATION;
                            if (getAttribute(attribute) == null) {
                                this.mAttributes[0].put(attribute, ExifAttribute.createULong(0, this.mExifByteOrder));
                            }
                            attribute = TAG_LIGHT_SOURCE;
                            if (getAttribute(attribute) == null) {
                                this.mAttributes[1].put(attribute, ExifAttribute.createULong(0, this.mExifByteOrder));
                            }
                        }

                        private ByteOrder readByteOrder(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            byteOrderedDataInputStream = byteOrderedDataInputStream.readShort();
                            String str = TAG;
                            if (byteOrderedDataInputStream == 18761) {
                                if (DEBUG != null) {
                                    Log.d(str, "readExifSegment: Byte Align II");
                                }
                                return ByteOrder.LITTLE_ENDIAN;
                            } else if (byteOrderedDataInputStream == 19789) {
                                if (DEBUG != null) {
                                    Log.d(str, "readExifSegment: Byte Align MM");
                                }
                                return ByteOrder.BIG_ENDIAN;
                            } else {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Invalid byte order: ");
                                stringBuilder.append(Integer.toHexString(byteOrderedDataInputStream));
                                throw new IOException(stringBuilder.toString());
                            }
                        }

                        private void parseTiffHeaders(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
                            this.mExifByteOrder = readByteOrder(byteOrderedDataInputStream);
                            byteOrderedDataInputStream.setByteOrder(this.mExifByteOrder);
                            int readUnsignedShort = byteOrderedDataInputStream.readUnsignedShort();
                            int i2 = this.mMimeType;
                            if (!(i2 == 7 || i2 == 10)) {
                                if (readUnsignedShort != 42) {
                                    i = new StringBuilder();
                                    i.append("Invalid start code: ");
                                    i.append(Integer.toHexString(readUnsignedShort));
                                    throw new IOException(i.toString());
                                }
                            }
                            readUnsignedShort = byteOrderedDataInputStream.readInt();
                            if (readUnsignedShort < 8 || readUnsignedShort >= i) {
                                i = new StringBuilder();
                                i.append("Invalid first Ifd offset: ");
                                i.append(readUnsignedShort);
                                throw new IOException(i.toString());
                            }
                            readUnsignedShort -= 8;
                            if (readUnsignedShort <= 0) {
                                return;
                            }
                            if (byteOrderedDataInputStream.skipBytes(readUnsignedShort) != readUnsignedShort) {
                                i = new StringBuilder();
                                i.append("Couldn't jump to first Ifd: ");
                                i.append(readUnsignedShort);
                                throw new IOException(i.toString());
                            }
                        }

                        /* JADX WARNING: inconsistent code. */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private void readImageFileDirectory(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r28, int r29) throws java.io.IOException {
                            /*
                            r27 = this;
                            r0 = r27;
                            r1 = r28;
                            r2 = r29;
                            r3 = r0.mAttributesOffsets;
                            r4 = r1.mPosition;
                            r4 = java.lang.Integer.valueOf(r4);
                            r3.add(r4);
                            r3 = r1.mPosition;
                            r4 = 2;
                            r3 = r3 + r4;
                            r5 = r1.mLength;
                            if (r3 <= r5) goto L_0x001a;
                        L_0x0019:
                            return;
                        L_0x001a:
                            r3 = r28.readShort();
                            r5 = DEBUG;
                            r6 = "ExifInterface";
                            if (r5 == 0) goto L_0x0038;
                        L_0x0024:
                            r5 = new java.lang.StringBuilder;
                            r5.<init>();
                            r7 = "numberOfDirectoryEntry: ";
                            r5.append(r7);
                            r5.append(r3);
                            r5 = r5.toString();
                            android.util.Log.d(r6, r5);
                        L_0x0038:
                            r5 = r1.mPosition;
                            r7 = r3 * 12;
                            r5 = r5 + r7;
                            r7 = r1.mLength;
                            if (r5 > r7) goto L_0x041e;
                        L_0x0041:
                            if (r3 > 0) goto L_0x0045;
                        L_0x0043:
                            goto L_0x041e;
                        L_0x0045:
                            r5 = 0;
                            r7 = 0;
                        L_0x0047:
                            r8 = 5;
                            if (r7 >= r3) goto L_0x038d;
                        L_0x004a:
                            r13 = r28.readUnsignedShort();
                            r14 = r28.readUnsignedShort();
                            r15 = r28.readInt();
                            r9 = r28.peek();
                            r9 = (long) r9;
                            r18 = 4;
                            r9 = r9 + r18;
                            r20 = sExifTagMapsForReading;
                            r12 = r20[r2];
                            r4 = java.lang.Integer.valueOf(r13);
                            r4 = r12.get(r4);
                            r4 = (androidx.exifinterface.media.ExifInterface.ExifTag) r4;
                            r12 = DEBUG;
                            r11 = 3;
                            if (r12 == 0) goto L_0x00a3;
                        L_0x0072:
                            r8 = new java.lang.Object[r8];
                            r12 = java.lang.Integer.valueOf(r29);
                            r8[r5] = r12;
                            r12 = java.lang.Integer.valueOf(r13);
                            r20 = 1;
                            r8[r20] = r12;
                            if (r4 == 0) goto L_0x0087;
                        L_0x0084:
                            r12 = r4.name;
                            goto L_0x0088;
                        L_0x0087:
                            r12 = 0;
                        L_0x0088:
                            r22 = 2;
                            r8[r22] = r12;
                            r12 = java.lang.Integer.valueOf(r14);
                            r8[r11] = r12;
                            r12 = java.lang.Integer.valueOf(r15);
                            r21 = 4;
                            r8[r21] = r12;
                            r12 = "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d";
                            r8 = java.lang.String.format(r12, r8);
                            android.util.Log.d(r6, r8);
                        L_0x00a3:
                            r8 = 7;
                            if (r4 != 0) goto L_0x00c2;
                        L_0x00a6:
                            r12 = DEBUG;
                            if (r12 == 0) goto L_0x00be;
                        L_0x00aa:
                            r12 = new java.lang.StringBuilder;
                            r12.<init>();
                            r5 = "Skip the tag entry since tag number is not defined: ";
                            r12.append(r5);
                            r12.append(r13);
                            r5 = r12.toString();
                            android.util.Log.d(r6, r5);
                        L_0x00be:
                            r24 = r9;
                            goto L_0x0149;
                        L_0x00c2:
                            if (r14 <= 0) goto L_0x012f;
                        L_0x00c4:
                            r5 = IFD_FORMAT_BYTES_PER_FORMAT;
                            r5 = r5.length;
                            if (r14 < r5) goto L_0x00ca;
                        L_0x00c9:
                            goto L_0x012f;
                        L_0x00ca:
                            r5 = r4.isFormatCompatible(r14);
                            if (r5 != 0) goto L_0x00f7;
                        L_0x00d0:
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x00be;
                        L_0x00d4:
                            r5 = new java.lang.StringBuilder;
                            r5.<init>();
                            r12 = "Skip the tag entry since data format (";
                            r5.append(r12);
                            r12 = IFD_FORMAT_NAMES;
                            r12 = r12[r14];
                            r5.append(r12);
                            r12 = ") is unexpected for tag: ";
                            r5.append(r12);
                            r12 = r4.name;
                            r5.append(r12);
                            r5 = r5.toString();
                            android.util.Log.d(r6, r5);
                            goto L_0x00be;
                        L_0x00f7:
                            if (r14 != r8) goto L_0x00fb;
                        L_0x00f9:
                            r14 = r4.primaryFormat;
                        L_0x00fb:
                            r11 = (long) r15;
                            r23 = IFD_FORMAT_BYTES_PER_FORMAT;
                            r5 = r23[r14];
                            r24 = r9;
                            r8 = (long) r5;
                            r8 = r8 * r11;
                            r11 = 0;
                            r5 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1));
                            if (r5 < 0) goto L_0x0115;
                        L_0x010b:
                            r11 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
                            r5 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1));
                            if (r5 <= 0) goto L_0x0113;
                        L_0x0112:
                            goto L_0x0115;
                        L_0x0113:
                            r5 = 1;
                            goto L_0x014c;
                        L_0x0115:
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x012d;
                        L_0x0119:
                            r5 = new java.lang.StringBuilder;
                            r5.<init>();
                            r11 = "Skip the tag entry since the number of components is invalid: ";
                            r5.append(r11);
                            r5.append(r15);
                            r5 = r5.toString();
                            android.util.Log.d(r6, r5);
                        L_0x012d:
                            r5 = 0;
                            goto L_0x014c;
                        L_0x012f:
                            r24 = r9;
                            r5 = DEBUG;
                            if (r5 == 0) goto L_0x0149;
                        L_0x0135:
                            r5 = new java.lang.StringBuilder;
                            r5.<init>();
                            r8 = "Skip the tag entry since data format is invalid: ";
                            r5.append(r8);
                            r5.append(r14);
                            r5 = r5.toString();
                            android.util.Log.d(r6, r5);
                        L_0x0149:
                            r5 = 0;
                            r8 = 0;
                        L_0x014c:
                            if (r5 != 0) goto L_0x015b;
                        L_0x014e:
                            r11 = r24;
                            r1.seek(r11);
                            r23 = r3;
                            r13 = r6;
                            r24 = r7;
                        L_0x0158:
                            r7 = 2;
                            goto L_0x0380;
                        L_0x015b:
                            r11 = r24;
                            r5 = "Compression";
                            r23 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1));
                            if (r23 <= 0) goto L_0x0215;
                        L_0x0163:
                            r10 = r28.readInt();
                            r19 = DEBUG;
                            r23 = r3;
                            if (r19 == 0) goto L_0x0184;
                        L_0x016d:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r24 = r7;
                            r7 = "seek to data offset: ";
                            r3.append(r7);
                            r3.append(r10);
                            r3 = r3.toString();
                            android.util.Log.d(r6, r3);
                            goto L_0x0186;
                        L_0x0184:
                            r24 = r7;
                        L_0x0186:
                            r3 = r0.mMimeType;
                            r7 = 7;
                            if (r3 != r7) goto L_0x01e1;
                        L_0x018b:
                            r3 = r4.name;
                            r7 = "MakerNote";
                            r3 = r7.equals(r3);
                            if (r3 == 0) goto L_0x0198;
                        L_0x0195:
                            r0.mOrfMakerNoteOffset = r10;
                            goto L_0x01e1;
                        L_0x0198:
                            r3 = 6;
                            if (r2 != r3) goto L_0x01e1;
                        L_0x019b:
                            r7 = r4.name;
                            r3 = "ThumbnailImage";
                            r3 = r3.equals(r7);
                            if (r3 == 0) goto L_0x01e1;
                        L_0x01a5:
                            r0.mOrfThumbnailOffset = r10;
                            r0.mOrfThumbnailLength = r15;
                            r3 = r0.mExifByteOrder;
                            r7 = 6;
                            r3 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createUShort(r7, r3);
                            r7 = r0.mOrfThumbnailOffset;
                            r19 = r14;
                            r18 = r15;
                            r14 = (long) r7;
                            r7 = r0.mExifByteOrder;
                            r7 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createULong(r14, r7);
                            r14 = r0.mOrfThumbnailLength;
                            r14 = (long) r14;
                            r2 = r0.mExifByteOrder;
                            r2 = androidx.exifinterface.media.ExifInterface.ExifAttribute.createULong(r14, r2);
                            r14 = r0.mAttributes;
                            r15 = 4;
                            r14 = r14[r15];
                            r14.put(r5, r3);
                            r3 = r0.mAttributes;
                            r3 = r3[r15];
                            r14 = "JPEGInterchangeFormat";
                            r3.put(r14, r7);
                            r3 = r0.mAttributes;
                            r3 = r3[r15];
                            r7 = "JPEGInterchangeFormatLength";
                            r3.put(r7, r2);
                            goto L_0x01e5;
                        L_0x01e1:
                            r19 = r14;
                            r18 = r15;
                        L_0x01e5:
                            r2 = (long) r10;
                            r14 = r2 + r8;
                            r7 = r1.mLength;
                            r25 = r4;
                            r26 = r5;
                            r4 = (long) r7;
                            r7 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1));
                            if (r7 > 0) goto L_0x01f7;
                        L_0x01f3:
                            r1.seek(r2);
                            goto L_0x0221;
                        L_0x01f7:
                            r2 = DEBUG;
                            if (r2 == 0) goto L_0x020f;
                        L_0x01fb:
                            r2 = new java.lang.StringBuilder;
                            r2.<init>();
                            r3 = "Skip the tag entry since data offset is invalid: ";
                            r2.append(r3);
                            r2.append(r10);
                            r2 = r2.toString();
                            android.util.Log.d(r6, r2);
                        L_0x020f:
                            r1.seek(r11);
                            r13 = r6;
                            goto L_0x0158;
                        L_0x0215:
                            r23 = r3;
                            r25 = r4;
                            r26 = r5;
                            r24 = r7;
                            r19 = r14;
                            r18 = r15;
                        L_0x0221:
                            r2 = sExifPointerTagMap;
                            r3 = java.lang.Integer.valueOf(r13);
                            r2 = r2.get(r3);
                            r2 = (java.lang.Integer) r2;
                            r3 = DEBUG;
                            if (r3 == 0) goto L_0x024d;
                        L_0x0231:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r4 = "nextIfdType: ";
                            r3.append(r4);
                            r3.append(r2);
                            r4 = " byteCount: ";
                            r3.append(r4);
                            r3.append(r8);
                            r3 = r3.toString();
                            android.util.Log.d(r6, r3);
                        L_0x024d:
                            r3 = 8;
                            if (r2 == 0) goto L_0x0301;
                        L_0x0251:
                            r4 = -1;
                            r14 = r19;
                            r7 = 3;
                            if (r14 == r7) goto L_0x0275;
                        L_0x0258:
                            r7 = 4;
                            if (r14 == r7) goto L_0x0270;
                        L_0x025b:
                            if (r14 == r3) goto L_0x026b;
                        L_0x025d:
                            r3 = 9;
                            if (r14 == r3) goto L_0x0266;
                        L_0x0261:
                            r3 = 13;
                            if (r14 == r3) goto L_0x0266;
                        L_0x0265:
                            goto L_0x027a;
                        L_0x0266:
                            r3 = r28.readInt();
                            goto L_0x0279;
                        L_0x026b:
                            r3 = r28.readShort();
                            goto L_0x0279;
                        L_0x0270:
                            r4 = r28.readUnsignedInt();
                            goto L_0x027a;
                        L_0x0275:
                            r3 = r28.readUnsignedShort();
                        L_0x0279:
                            r4 = (long) r3;
                        L_0x027a:
                            r3 = DEBUG;
                            r7 = 2;
                            if (r3 == 0) goto L_0x0298;
                        L_0x027f:
                            r3 = new java.lang.Object[r7];
                            r8 = java.lang.Long.valueOf(r4);
                            r9 = 0;
                            r3[r9] = r8;
                            r10 = r25;
                            r8 = r10.name;
                            r9 = 1;
                            r3[r9] = r8;
                            r8 = "Offset: %d, tagName: %s";
                            r3 = java.lang.String.format(r8, r3);
                            android.util.Log.d(r6, r3);
                        L_0x0298:
                            r8 = 0;
                            r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1));
                            if (r3 <= 0) goto L_0x02e3;
                        L_0x029e:
                            r3 = r1.mLength;
                            r8 = (long) r3;
                            r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1));
                            if (r3 >= 0) goto L_0x02e3;
                        L_0x02a5:
                            r3 = r0.mAttributesOffsets;
                            r8 = (int) r4;
                            r8 = java.lang.Integer.valueOf(r8);
                            r3 = r3.contains(r8);
                            if (r3 != 0) goto L_0x02bd;
                        L_0x02b2:
                            r1.seek(r4);
                            r2 = r2.intValue();
                            r0.readImageFileDirectory(r1, r2);
                            goto L_0x02fb;
                        L_0x02bd:
                            r3 = DEBUG;
                            if (r3 == 0) goto L_0x02fb;
                        L_0x02c1:
                            r3 = new java.lang.StringBuilder;
                            r3.<init>();
                            r8 = "Skip jump into the IFD since it has already been read: IfdType ";
                            r3.append(r8);
                            r3.append(r2);
                            r2 = " (at ";
                            r3.append(r2);
                            r3.append(r4);
                            r2 = ")";
                            r3.append(r2);
                            r2 = r3.toString();
                            android.util.Log.d(r6, r2);
                            goto L_0x02fb;
                        L_0x02e3:
                            r2 = DEBUG;
                            if (r2 == 0) goto L_0x02fb;
                        L_0x02e7:
                            r2 = new java.lang.StringBuilder;
                            r2.<init>();
                            r3 = "Skip jump into the IFD since its offset is invalid: ";
                            r2.append(r3);
                            r2.append(r4);
                            r2 = r2.toString();
                            android.util.Log.d(r6, r2);
                        L_0x02fb:
                            r1.seek(r11);
                            r13 = r6;
                            goto L_0x0380;
                        L_0x0301:
                            r14 = r19;
                            r10 = r25;
                            r2 = r26;
                            r7 = 2;
                            r4 = r28.peek();
                            r13 = r0.mOffsetToExifData;
                            r4 = r4 + r13;
                            r9 = (int) r8;
                            r8 = new byte[r9];
                            r1.readFully(r8);
                            r9 = new androidx.exifinterface.media.ExifInterface$ExifAttribute;
                            r13 = r6;
                            r5 = (long) r4;
                            r4 = r18;
                            r15 = r9;
                            r16 = r14;
                            r17 = r4;
                            r18 = r5;
                            r20 = r8;
                            r15.<init>(r16, r17, r18, r20);
                            r4 = r0.mAttributes;
                            r4 = r4[r29];
                            r5 = r10.name;
                            r4.put(r5, r9);
                            r4 = r10.name;
                            r5 = "DNGVersion";
                            r4 = r5.equals(r4);
                            if (r4 == 0) goto L_0x033d;
                        L_0x033a:
                            r4 = 3;
                            r0.mMimeType = r4;
                        L_0x033d:
                            r4 = r10.name;
                            r5 = "Make";
                            r4 = r5.equals(r4);
                            if (r4 != 0) goto L_0x0351;
                        L_0x0347:
                            r4 = r10.name;
                            r5 = "Model";
                            r4 = r5.equals(r4);
                            if (r4 == 0) goto L_0x035f;
                        L_0x0351:
                            r4 = r0.mExifByteOrder;
                            r4 = r9.getStringValue(r4);
                            r5 = "PENTAX";
                            r4 = r4.contains(r5);
                            if (r4 != 0) goto L_0x0372;
                        L_0x035f:
                            r4 = r10.name;
                            r2 = r2.equals(r4);
                            if (r2 == 0) goto L_0x0374;
                        L_0x0367:
                            r2 = r0.mExifByteOrder;
                            r2 = r9.getIntValue(r2);
                            r4 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
                            if (r2 != r4) goto L_0x0374;
                        L_0x0372:
                            r0.mMimeType = r3;
                        L_0x0374:
                            r2 = r28.peek();
                            r2 = (long) r2;
                            r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1));
                            if (r4 == 0) goto L_0x0380;
                        L_0x037d:
                            r1.seek(r11);
                        L_0x0380:
                            r2 = r24 + 1;
                            r2 = (short) r2;
                            r7 = r2;
                            r6 = r13;
                            r3 = r23;
                            r4 = 2;
                            r5 = 0;
                            r2 = r29;
                            goto L_0x0047;
                        L_0x038d:
                            r13 = r6;
                            r2 = r28.peek();
                            r3 = 4;
                            r2 = r2 + r3;
                            r3 = r1.mLength;
                            if (r2 > r3) goto L_0x041e;
                        L_0x0398:
                            r2 = r28.readInt();
                            r3 = DEBUG;
                            if (r3 == 0) goto L_0x03b5;
                        L_0x03a0:
                            r3 = 1;
                            r3 = new java.lang.Object[r3];
                            r4 = java.lang.Integer.valueOf(r2);
                            r5 = 0;
                            r3[r5] = r4;
                            r4 = "nextIfdOffset: %d";
                            r3 = java.lang.String.format(r4, r3);
                            r4 = r13;
                            android.util.Log.d(r4, r3);
                            goto L_0x03b6;
                        L_0x03b5:
                            r4 = r13;
                        L_0x03b6:
                            r5 = (long) r2;
                            r9 = 0;
                            r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1));
                            if (r3 <= 0) goto L_0x0406;
                        L_0x03bd:
                            r3 = r1.mLength;
                            if (r2 >= r3) goto L_0x0406;
                        L_0x03c1:
                            r3 = r0.mAttributesOffsets;
                            r7 = java.lang.Integer.valueOf(r2);
                            r3 = r3.contains(r7);
                            if (r3 != 0) goto L_0x03ed;
                        L_0x03cd:
                            r1.seek(r5);
                            r2 = r0.mAttributes;
                            r3 = 4;
                            r2 = r2[r3];
                            r2 = r2.isEmpty();
                            if (r2 == 0) goto L_0x03df;
                        L_0x03db:
                            r0.readImageFileDirectory(r1, r3);
                            goto L_0x041e;
                        L_0x03df:
                            r2 = r0.mAttributes;
                            r2 = r2[r8];
                            r2 = r2.isEmpty();
                            if (r2 == 0) goto L_0x041e;
                        L_0x03e9:
                            r0.readImageFileDirectory(r1, r8);
                            goto L_0x041e;
                        L_0x03ed:
                            r1 = DEBUG;
                            if (r1 == 0) goto L_0x041e;
                        L_0x03f1:
                            r1 = new java.lang.StringBuilder;
                            r1.<init>();
                            r3 = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
                            r1.append(r3);
                            r1.append(r2);
                            r1 = r1.toString();
                            android.util.Log.d(r4, r1);
                            goto L_0x041e;
                        L_0x0406:
                            r1 = DEBUG;
                            if (r1 == 0) goto L_0x041e;
                        L_0x040a:
                            r1 = new java.lang.StringBuilder;
                            r1.<init>();
                            r3 = "Stop reading file since a wrong offset may cause an infinite loop: ";
                            r1.append(r3);
                            r1.append(r2);
                            r1 = r1.toString();
                            android.util.Log.d(r4, r1);
                        L_0x041e:
                            return;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.readImageFileDirectory(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int):void");
                        }

                        private void retrieveJpegImageSize(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
                            ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[i].get(TAG_IMAGE_WIDTH);
                            if (((ExifAttribute) this.mAttributes[i].get(TAG_IMAGE_LENGTH)) == null || exifAttribute == null) {
                                ExifAttribute exifAttribute2 = (ExifAttribute) this.mAttributes[i].get(TAG_JPEG_INTERCHANGE_FORMAT);
                                exifAttribute = (ExifAttribute) this.mAttributes[i].get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
                                if (exifAttribute2 != null && exifAttribute != null) {
                                    int intValue = exifAttribute2.getIntValue(this.mExifByteOrder);
                                    int intValue2 = exifAttribute2.getIntValue(this.mExifByteOrder);
                                    byteOrderedDataInputStream.seek((long) intValue);
                                    byte[] bArr = new byte[intValue2];
                                    byteOrderedDataInputStream.read(bArr);
                                    getJpegAttributes(new ByteOrderedDataInputStream(bArr), intValue, i);
                                }
                            }
                        }

                        private void setThumbnailData(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
                            HashMap hashMap = this.mAttributes[4];
                            ExifAttribute exifAttribute = (ExifAttribute) hashMap.get(TAG_COMPRESSION);
                            if (exifAttribute != null) {
                                this.mThumbnailCompression = exifAttribute.getIntValue(this.mExifByteOrder);
                                int i = this.mThumbnailCompression;
                                if (i != 1) {
                                    if (i == 6) {
                                        handleThumbnailFromJfif(byteOrderedDataInputStream, hashMap);
                                        return;
                                    } else if (i != 7) {
                                        return;
                                    }
                                }
                                if (isSupportedDataType(hashMap)) {
                                    handleThumbnailFromStrips(byteOrderedDataInputStream, hashMap);
                                    return;
                                }
                                return;
                            }
                            this.mThumbnailCompression = 6;
                            handleThumbnailFromJfif(byteOrderedDataInputStream, hashMap);
                        }

                        private void handleThumbnailFromJfif(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap hashMap) throws IOException {
                            ExifAttribute exifAttribute = (ExifAttribute) hashMap.get(TAG_JPEG_INTERCHANGE_FORMAT);
                            ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
                            if (exifAttribute != null && exifAttribute2 != null) {
                                int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
                                hashMap = exifAttribute2.getIntValue(this.mExifByteOrder);
                                if (this.mMimeType == 7) {
                                    intValue += this.mOrfMakerNoteOffset;
                                }
                                hashMap = Math.min(hashMap, byteOrderedDataInputStream.getLength() - intValue);
                                if (intValue > 0 && hashMap > null) {
                                    this.mHasThumbnail = true;
                                    if (this.mFilename == null && this.mAssetInputStream == null && this.mSeekableFileDescriptor == null) {
                                        byte[] bArr = new byte[hashMap];
                                        byteOrderedDataInputStream.skip((long) intValue);
                                        byteOrderedDataInputStream.read(bArr);
                                        this.mThumbnailBytes = bArr;
                                    }
                                    this.mThumbnailOffset = intValue;
                                    this.mThumbnailLength = hashMap;
                                }
                                if (DEBUG != null) {
                                    byteOrderedDataInputStream = new StringBuilder();
                                    byteOrderedDataInputStream.append("Setting thumbnail attributes with offset: ");
                                    byteOrderedDataInputStream.append(intValue);
                                    byteOrderedDataInputStream.append(", length: ");
                                    byteOrderedDataInputStream.append(hashMap);
                                    Log.d(TAG, byteOrderedDataInputStream.toString());
                                }
                            }
                        }

                        private void handleThumbnailFromStrips(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap hashMap) throws IOException {
                            ExifInterface exifInterface = this;
                            InputStream inputStream = byteOrderedDataInputStream;
                            HashMap hashMap2 = hashMap;
                            ExifAttribute exifAttribute = (ExifAttribute) hashMap2.get(TAG_STRIP_OFFSETS);
                            ExifAttribute exifAttribute2 = (ExifAttribute) hashMap2.get(TAG_STRIP_BYTE_COUNTS);
                            if (!(exifAttribute == null || exifAttribute2 == null)) {
                                long[] convertToLongArray = convertToLongArray(exifAttribute.getValue(exifInterface.mExifByteOrder));
                                long[] convertToLongArray2 = convertToLongArray(exifAttribute2.getValue(exifInterface.mExifByteOrder));
                                String str = TAG;
                                if (convertToLongArray != null) {
                                    if (convertToLongArray.length != 0) {
                                        if (convertToLongArray2 != null) {
                                            if (convertToLongArray2.length != 0) {
                                                if (convertToLongArray.length != convertToLongArray2.length) {
                                                    Log.w(str, "stripOffsets and stripByteCounts should have same length.");
                                                    return;
                                                }
                                                long j = 0;
                                                for (long j2 : convertToLongArray2) {
                                                    j += j2;
                                                }
                                                Object obj = new byte[((int) j)];
                                                int i = 1;
                                                exifInterface.mAreThumbnailStripsConsecutive = true;
                                                exifInterface.mHasThumbnailStrips = true;
                                                exifInterface.mHasThumbnail = true;
                                                int i2 = 0;
                                                int i3 = 0;
                                                int i4 = 0;
                                                while (i2 < convertToLongArray.length) {
                                                    int i5 = (int) convertToLongArray[i2];
                                                    int i6 = (int) convertToLongArray2[i2];
                                                    if (i2 < convertToLongArray.length - i && ((long) (i5 + i6)) != convertToLongArray[i2 + 1]) {
                                                        exifInterface.mAreThumbnailStripsConsecutive = false;
                                                    }
                                                    i5 -= i3;
                                                    if (i5 < 0) {
                                                        Log.d(str, "Invalid strip offset value");
                                                        return;
                                                    }
                                                    long j3 = (long) i5;
                                                    String str2 = " bytes.";
                                                    StringBuilder stringBuilder;
                                                    if (inputStream.skip(j3) != j3) {
                                                        stringBuilder = new StringBuilder();
                                                        stringBuilder.append("Failed to skip ");
                                                        stringBuilder.append(i5);
                                                        stringBuilder.append(str2);
                                                        Log.d(str, stringBuilder.toString());
                                                        return;
                                                    }
                                                    i3 += i5;
                                                    Object obj2 = new byte[i6];
                                                    if (inputStream.read(obj2) != i6) {
                                                        stringBuilder = new StringBuilder();
                                                        stringBuilder.append("Failed to read ");
                                                        stringBuilder.append(i6);
                                                        stringBuilder.append(str2);
                                                        Log.d(str, stringBuilder.toString());
                                                        return;
                                                    }
                                                    i3 += i6;
                                                    System.arraycopy(obj2, 0, obj, i4, obj2.length);
                                                    i4 += obj2.length;
                                                    i2++;
                                                    i = 1;
                                                }
                                                exifInterface.mThumbnailBytes = obj;
                                                if (exifInterface.mAreThumbnailStripsConsecutive) {
                                                    exifInterface.mThumbnailOffset = (int) convertToLongArray[0];
                                                    exifInterface.mThumbnailLength = obj.length;
                                                }
                                            }
                                        }
                                        Log.w(str, "stripByteCounts should not be null or have zero length.");
                                        return;
                                    }
                                }
                                Log.w(str, "stripOffsets should not be null or have zero length.");
                            }
                        }

                        private boolean isSupportedDataType(HashMap hashMap) throws IOException {
                            ExifAttribute exifAttribute = (ExifAttribute) hashMap.get(TAG_BITS_PER_SAMPLE);
                            if (exifAttribute != null) {
                                int[] iArr = (int[]) exifAttribute.getValue(this.mExifByteOrder);
                                if (Arrays.equals(BITS_PER_SAMPLE_RGB, iArr)) {
                                    return true;
                                }
                                if (this.mMimeType == 3) {
                                    ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get(TAG_PHOTOMETRIC_INTERPRETATION);
                                    if (exifAttribute2 != null) {
                                        hashMap = exifAttribute2.getIntValue(this.mExifByteOrder);
                                        if ((hashMap == 1 && Arrays.equals(iArr, BITS_PER_SAMPLE_GREYSCALE_2)) || (hashMap == 6 && Arrays.equals(iArr, BITS_PER_SAMPLE_RGB) != null)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                            if (DEBUG != null) {
                                Log.d(TAG, "Unsupported data type value");
                            }
                            return null;
                        }

                        private boolean isThumbnail(HashMap hashMap) throws IOException {
                            ExifAttribute exifAttribute = (ExifAttribute) hashMap.get(TAG_IMAGE_LENGTH);
                            ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get(TAG_IMAGE_WIDTH);
                            if (!(exifAttribute == null || exifAttribute2 == null)) {
                                int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
                                hashMap = exifAttribute2.getIntValue(this.mExifByteOrder);
                                if (intValue <= 512 && hashMap <= 512) {
                                    return true;
                                }
                            }
                            return null;
                        }

                        private void validateImages() throws IOException {
                            swapBasedOnImageSize(0, 5);
                            swapBasedOnImageSize(0, 4);
                            swapBasedOnImageSize(5, 4);
                            ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[1].get(TAG_PIXEL_X_DIMENSION);
                            ExifAttribute exifAttribute2 = (ExifAttribute) this.mAttributes[1].get(TAG_PIXEL_Y_DIMENSION);
                            if (!(exifAttribute == null || exifAttribute2 == null)) {
                                this.mAttributes[0].put(TAG_IMAGE_WIDTH, exifAttribute);
                                this.mAttributes[0].put(TAG_IMAGE_LENGTH, exifAttribute2);
                            }
                            if (this.mAttributes[4].isEmpty() && isThumbnail(this.mAttributes[5])) {
                                HashMap[] hashMapArr = this.mAttributes;
                                hashMapArr[4] = hashMapArr[5];
                                hashMapArr[5] = new HashMap();
                            }
                            if (!isThumbnail(this.mAttributes[4])) {
                                Log.d(TAG, "No image meets the size requirements of a thumbnail image.");
                            }
                        }

                        private void updateImageSizeValues(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
                            ExifAttribute exifAttribute = (ExifAttribute) this.mAttributes[i].get(TAG_DEFAULT_CROP_SIZE);
                            ExifAttribute exifAttribute2 = (ExifAttribute) this.mAttributes[i].get(TAG_RW2_SENSOR_TOP_BORDER);
                            ExifAttribute exifAttribute3 = (ExifAttribute) this.mAttributes[i].get(TAG_RW2_SENSOR_LEFT_BORDER);
                            ExifAttribute exifAttribute4 = (ExifAttribute) this.mAttributes[i].get(TAG_RW2_SENSOR_BOTTOM_BORDER);
                            ExifAttribute exifAttribute5 = (ExifAttribute) this.mAttributes[i].get(TAG_RW2_SENSOR_RIGHT_BORDER);
                            String str = TAG_IMAGE_LENGTH;
                            String str2 = TAG_IMAGE_WIDTH;
                            if (exifAttribute != null) {
                                Object createURational;
                                byteOrderedDataInputStream = exifAttribute.format;
                                String str3 = "Invalid crop size values. cropSize=";
                                String str4 = TAG;
                                if (byteOrderedDataInputStream == 5) {
                                    Rational[] rationalArr = (Rational[]) exifAttribute.getValue(this.mExifByteOrder);
                                    if (rationalArr != null) {
                                        if (rationalArr.length == 2) {
                                            createURational = ExifAttribute.createURational(rationalArr[0], this.mExifByteOrder);
                                            byteOrderedDataInputStream = ExifAttribute.createURational(rationalArr[1], this.mExifByteOrder);
                                        }
                                    }
                                    i = new StringBuilder();
                                    i.append(str3);
                                    i.append(Arrays.toString(rationalArr));
                                    Log.w(str4, i.toString());
                                    return;
                                }
                                int[] iArr = (int[]) exifAttribute.getValue(this.mExifByteOrder);
                                if (iArr != null) {
                                    if (iArr.length == 2) {
                                        createURational = ExifAttribute.createUShort(iArr[0], this.mExifByteOrder);
                                        byteOrderedDataInputStream = ExifAttribute.createUShort(iArr[1], this.mExifByteOrder);
                                    }
                                }
                                i = new StringBuilder();
                                i.append(str3);
                                i.append(Arrays.toString(iArr));
                                Log.w(str4, i.toString());
                                return;
                                this.mAttributes[i].put(str2, createURational);
                                this.mAttributes[i].put(str, byteOrderedDataInputStream);
                            } else if (exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null || exifAttribute5 == null) {
                                retrieveJpegImageSize(byteOrderedDataInputStream, i);
                            } else {
                                byteOrderedDataInputStream = exifAttribute2.getIntValue(this.mExifByteOrder);
                                int intValue = exifAttribute4.getIntValue(this.mExifByteOrder);
                                int intValue2 = exifAttribute5.getIntValue(this.mExifByteOrder);
                                int intValue3 = exifAttribute3.getIntValue(this.mExifByteOrder);
                                if (intValue > byteOrderedDataInputStream && intValue2 > intValue3) {
                                    intValue2 -= intValue3;
                                    byteOrderedDataInputStream = ExifAttribute.createUShort(intValue - byteOrderedDataInputStream, this.mExifByteOrder);
                                    exifAttribute = ExifAttribute.createUShort(intValue2, this.mExifByteOrder);
                                    this.mAttributes[i].put(str, byteOrderedDataInputStream);
                                    this.mAttributes[i].put(str2, exifAttribute);
                                }
                            }
                        }

                        private int writeExifSegment(ByteOrderedDataOutputStream byteOrderedDataOutputStream) throws IOException {
                            int size;
                            int i;
                            ExifInterface exifInterface = this;
                            ByteOrderedDataOutputStream byteOrderedDataOutputStream2 = byteOrderedDataOutputStream;
                            ExifTag[][] exifTagArr = EXIF_TAGS;
                            int[] iArr = new int[exifTagArr.length];
                            int[] iArr2 = new int[exifTagArr.length];
                            for (ExifTag exifTag : EXIF_POINTER_TAGS) {
                                removeAttribute(exifTag.name);
                            }
                            removeAttribute(JPEG_INTERCHANGE_FORMAT_TAG.name);
                            removeAttribute(JPEG_INTERCHANGE_FORMAT_LENGTH_TAG.name);
                            for (i = 0; i < EXIF_TAGS.length; i++) {
                                for (Object obj : exifInterface.mAttributes[i].entrySet().toArray()) {
                                    Entry entry = (Entry) obj;
                                    if (entry.getValue() == null) {
                                        exifInterface.mAttributes[i].remove(entry.getKey());
                                    }
                                }
                            }
                            if (!exifInterface.mAttributes[1].isEmpty()) {
                                exifInterface.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifAttribute.createULong(0, exifInterface.mExifByteOrder));
                            }
                            int i2 = 2;
                            if (!exifInterface.mAttributes[2].isEmpty()) {
                                exifInterface.mAttributes[0].put(EXIF_POINTER_TAGS[2].name, ExifAttribute.createULong(0, exifInterface.mExifByteOrder));
                            }
                            if (!exifInterface.mAttributes[3].isEmpty()) {
                                exifInterface.mAttributes[1].put(EXIF_POINTER_TAGS[3].name, ExifAttribute.createULong(0, exifInterface.mExifByteOrder));
                            }
                            if (exifInterface.mHasThumbnail) {
                                exifInterface.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_TAG.name, ExifAttribute.createULong(0, exifInterface.mExifByteOrder));
                                exifInterface.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_LENGTH_TAG.name, ExifAttribute.createULong((long) exifInterface.mThumbnailLength, exifInterface.mExifByteOrder));
                            }
                            for (i = 0; i < EXIF_TAGS.length; i++) {
                                int i3 = 0;
                                for (Entry value : exifInterface.mAttributes[i].entrySet()) {
                                    int size2 = ((ExifAttribute) value.getValue()).size();
                                    if (size2 > 4) {
                                        i3 += size2;
                                    }
                                }
                                iArr2[i] = iArr2[i] + i3;
                            }
                            int i4 = 8;
                            for (i = 0; i < EXIF_TAGS.length; i++) {
                                if (!exifInterface.mAttributes[i].isEmpty()) {
                                    iArr[i] = i4;
                                    i4 += (((exifInterface.mAttributes[i].size() * 12) + 2) + 4) + iArr2[i];
                                }
                            }
                            if (exifInterface.mHasThumbnail) {
                                exifInterface.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_TAG.name, ExifAttribute.createULong((long) i4, exifInterface.mExifByteOrder));
                                exifInterface.mThumbnailOffset = i4;
                                i4 += exifInterface.mThumbnailLength;
                            }
                            if (exifInterface.mMimeType == 4) {
                                i4 += 8;
                            }
                            if (DEBUG) {
                                for (i = 0; i < EXIF_TAGS.length; i++) {
                                    Log.d(TAG, String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", new Object[]{Integer.valueOf(i), Integer.valueOf(iArr[i]), Integer.valueOf(exifInterface.mAttributes[i].size()), Integer.valueOf(iArr2[i]), Integer.valueOf(i4)}));
                                }
                            }
                            if (!exifInterface.mAttributes[1].isEmpty()) {
                                exifInterface.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifAttribute.createULong((long) iArr[1], exifInterface.mExifByteOrder));
                            }
                            if (!exifInterface.mAttributes[2].isEmpty()) {
                                exifInterface.mAttributes[0].put(EXIF_POINTER_TAGS[2].name, ExifAttribute.createULong((long) iArr[2], exifInterface.mExifByteOrder));
                            }
                            if (!exifInterface.mAttributes[3].isEmpty()) {
                                exifInterface.mAttributes[1].put(EXIF_POINTER_TAGS[3].name, ExifAttribute.createULong((long) iArr[3], exifInterface.mExifByteOrder));
                            }
                            int i5 = exifInterface.mMimeType;
                            if (i5 == 4) {
                                byteOrderedDataOutputStream2.writeUnsignedShort(i4);
                                byteOrderedDataOutputStream2.write(IDENTIFIER_EXIF_APP1);
                            } else if (i5 == 13) {
                                byteOrderedDataOutputStream2.writeInt(i4);
                                byteOrderedDataOutputStream2.write(PNG_CHUNK_TYPE_EXIF);
                            } else if (i5 == 14) {
                                byteOrderedDataOutputStream2.write(WEBP_CHUNK_TYPE_EXIF);
                                byteOrderedDataOutputStream2.writeInt(i4);
                            }
                            byteOrderedDataOutputStream2.writeShort(exifInterface.mExifByteOrder == ByteOrder.BIG_ENDIAN ? BYTE_ALIGN_MM : BYTE_ALIGN_II);
                            byteOrderedDataOutputStream2.setByteOrder(exifInterface.mExifByteOrder);
                            byteOrderedDataOutputStream2.writeUnsignedShort(42);
                            byteOrderedDataOutputStream2.writeUnsignedInt(8);
                            i5 = 0;
                            while (i5 < EXIF_TAGS.length) {
                                if (!exifInterface.mAttributes[i5].isEmpty()) {
                                    byteOrderedDataOutputStream2.writeUnsignedShort(exifInterface.mAttributes[i5].size());
                                    size = ((iArr[i5] + i2) + (exifInterface.mAttributes[i5].size() * 12)) + 4;
                                    for (Entry entry2 : exifInterface.mAttributes[i5].entrySet()) {
                                        i3 = ((ExifTag) sExifTagMapsForWriting[i5].get(entry2.getKey())).number;
                                        ExifAttribute exifAttribute = (ExifAttribute) entry2.getValue();
                                        size2 = exifAttribute.size();
                                        byteOrderedDataOutputStream2.writeUnsignedShort(i3);
                                        byteOrderedDataOutputStream2.writeUnsignedShort(exifAttribute.format);
                                        byteOrderedDataOutputStream2.writeInt(exifAttribute.numberOfComponents);
                                        if (size2 > 4) {
                                            byteOrderedDataOutputStream2.writeUnsignedInt((long) size);
                                            size += size2;
                                        } else {
                                            byteOrderedDataOutputStream2.write(exifAttribute.bytes);
                                            if (size2 < 4) {
                                                while (size2 < 4) {
                                                    byteOrderedDataOutputStream2.writeByte(0);
                                                    size2++;
                                                }
                                            }
                                        }
                                    }
                                    if (i5 != 0 || exifInterface.mAttributes[4].isEmpty()) {
                                        byteOrderedDataOutputStream2.writeUnsignedInt(0);
                                    } else {
                                        byteOrderedDataOutputStream2.writeUnsignedInt((long) iArr[4]);
                                    }
                                    for (Entry entry22 : exifInterface.mAttributes[i5].entrySet()) {
                                        byte[] bArr = ((ExifAttribute) entry22.getValue()).bytes;
                                        if (bArr.length > 4) {
                                            byteOrderedDataOutputStream2.write(bArr, 0, bArr.length);
                                        }
                                    }
                                }
                                i5++;
                                i2 = 2;
                            }
                            if (exifInterface.mHasThumbnail) {
                                byteOrderedDataOutputStream2.write(getThumbnailBytes());
                            }
                            if (exifInterface.mMimeType == 14 && i4 % 2 == 1) {
                                byteOrderedDataOutputStream2.writeByte(0);
                            }
                            byteOrderedDataOutputStream2.setByteOrder(ByteOrder.BIG_ENDIAN);
                            return i4;
                        }

                        private static android.util.Pair<java.lang.Integer, java.lang.Integer> guessDataFormat(java.lang.String r12) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r0 = ",";
                            r1 = r12.contains(r0);
                            r2 = 0;
                            r3 = 1;
                            r4 = 2;
                            r5 = java.lang.Integer.valueOf(r4);
                            r6 = -1;
                            r7 = java.lang.Integer.valueOf(r6);
                            if (r1 == 0) goto L_0x00a6;
                        L_0x0014:
                            r12 = r12.split(r0, r6);
                            r0 = r12[r2];
                            r0 = guessDataFormat(r0);
                            r1 = r0.first;
                            r1 = (java.lang.Integer) r1;
                            r1 = r1.intValue();
                            if (r1 != r4) goto L_0x0029;
                        L_0x0028:
                            return r0;
                        L_0x0029:
                            r1 = r12.length;
                            if (r3 >= r1) goto L_0x00a5;
                        L_0x002c:
                            r1 = r12[r3];
                            r1 = guessDataFormat(r1);
                            r2 = r1.first;
                            r2 = (java.lang.Integer) r2;
                            r4 = r0.first;
                            r2 = r2.equals(r4);
                            if (r2 != 0) goto L_0x004d;
                        L_0x003e:
                            r2 = r1.second;
                            r2 = (java.lang.Integer) r2;
                            r4 = r0.first;
                            r2 = r2.equals(r4);
                            if (r2 == 0) goto L_0x004b;
                        L_0x004a:
                            goto L_0x004d;
                        L_0x004b:
                            r2 = -1;
                            goto L_0x0055;
                        L_0x004d:
                            r2 = r0.first;
                            r2 = (java.lang.Integer) r2;
                            r2 = r2.intValue();
                        L_0x0055:
                            r4 = r0.second;
                            r4 = (java.lang.Integer) r4;
                            r4 = r4.intValue();
                            if (r4 == r6) goto L_0x0080;
                        L_0x005f:
                            r4 = r1.first;
                            r4 = (java.lang.Integer) r4;
                            r8 = r0.second;
                            r4 = r4.equals(r8);
                            if (r4 != 0) goto L_0x0077;
                        L_0x006b:
                            r1 = r1.second;
                            r1 = (java.lang.Integer) r1;
                            r4 = r0.second;
                            r1 = r1.equals(r4);
                            if (r1 == 0) goto L_0x0080;
                        L_0x0077:
                            r1 = r0.second;
                            r1 = (java.lang.Integer) r1;
                            r1 = r1.intValue();
                            goto L_0x0081;
                        L_0x0080:
                            r1 = -1;
                        L_0x0081:
                            if (r2 != r6) goto L_0x008b;
                        L_0x0083:
                            if (r1 != r6) goto L_0x008b;
                        L_0x0085:
                            r12 = new android.util.Pair;
                            r12.<init>(r5, r7);
                            return r12;
                        L_0x008b:
                            if (r2 != r6) goto L_0x0097;
                        L_0x008d:
                            r0 = new android.util.Pair;
                            r1 = java.lang.Integer.valueOf(r1);
                            r0.<init>(r1, r7);
                            goto L_0x00a2;
                        L_0x0097:
                            if (r1 != r6) goto L_0x00a2;
                        L_0x0099:
                            r0 = new android.util.Pair;
                            r1 = java.lang.Integer.valueOf(r2);
                            r0.<init>(r1, r7);
                        L_0x00a2:
                            r3 = r3 + 1;
                            goto L_0x0029;
                        L_0x00a5:
                            return r0;
                        L_0x00a6:
                            r0 = "/";
                            r1 = r12.contains(r0);
                            r8 = 0;
                            if (r1 == 0) goto L_0x0105;
                        L_0x00b0:
                            r12 = r12.split(r0, r6);
                            r0 = r12.length;
                            if (r0 != r4) goto L_0x00ff;
                        L_0x00b7:
                            r0 = r12[r2];	 Catch:{ NumberFormatException -> 0x00ff }
                            r0 = java.lang.Double.parseDouble(r0);	 Catch:{ NumberFormatException -> 0x00ff }
                            r0 = (long) r0;	 Catch:{ NumberFormatException -> 0x00ff }
                            r12 = r12[r3];	 Catch:{ NumberFormatException -> 0x00ff }
                            r2 = java.lang.Double.parseDouble(r12);	 Catch:{ NumberFormatException -> 0x00ff }
                            r2 = (long) r2;	 Catch:{ NumberFormatException -> 0x00ff }
                            r12 = 10;	 Catch:{ NumberFormatException -> 0x00ff }
                            r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x00ff }
                            if (r4 < 0) goto L_0x00f5;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00cb:
                            r4 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x00ff }
                            if (r4 >= 0) goto L_0x00d0;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00cf:
                            goto L_0x00f5;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00d0:
                            r4 = 5;	 Catch:{ NumberFormatException -> 0x00ff }
                            r8 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;	 Catch:{ NumberFormatException -> 0x00ff }
                            r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x00ff }
                            if (r6 > 0) goto L_0x00eb;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00d8:
                            r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x00ff }
                            if (r0 <= 0) goto L_0x00dd;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00dc:
                            goto L_0x00eb;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00dd:
                            r0 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x00ff }
                            r12 = java.lang.Integer.valueOf(r12);	 Catch:{ NumberFormatException -> 0x00ff }
                            r1 = java.lang.Integer.valueOf(r4);	 Catch:{ NumberFormatException -> 0x00ff }
                            r0.<init>(r12, r1);	 Catch:{ NumberFormatException -> 0x00ff }
                            return r0;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00eb:
                            r12 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x00ff }
                            r0 = java.lang.Integer.valueOf(r4);	 Catch:{ NumberFormatException -> 0x00ff }
                            r12.<init>(r0, r7);	 Catch:{ NumberFormatException -> 0x00ff }
                            return r12;	 Catch:{ NumberFormatException -> 0x00ff }
                        L_0x00f5:
                            r0 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x00ff }
                            r12 = java.lang.Integer.valueOf(r12);	 Catch:{ NumberFormatException -> 0x00ff }
                            r0.<init>(r12, r7);	 Catch:{ NumberFormatException -> 0x00ff }
                            return r0;
                        L_0x00ff:
                            r12 = new android.util.Pair;
                            r12.<init>(r5, r7);
                            return r12;
                        L_0x0105:
                            r0 = java.lang.Long.parseLong(r12);	 Catch:{ NumberFormatException -> 0x014e }
                            r0 = java.lang.Long.valueOf(r0);	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = r0.longValue();	 Catch:{ NumberFormatException -> 0x014e }
                            r3 = 4;	 Catch:{ NumberFormatException -> 0x014e }
                            r4 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x014e }
                            if (r4 < 0) goto L_0x0130;	 Catch:{ NumberFormatException -> 0x014e }
                        L_0x0116:
                            r1 = r0.longValue();	 Catch:{ NumberFormatException -> 0x014e }
                            r10 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;	 Catch:{ NumberFormatException -> 0x014e }
                            r4 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x014e }
                            if (r4 > 0) goto L_0x0130;	 Catch:{ NumberFormatException -> 0x014e }
                        L_0x0121:
                            r0 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = 3;	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = java.lang.Integer.valueOf(r1);	 Catch:{ NumberFormatException -> 0x014e }
                            r2 = java.lang.Integer.valueOf(r3);	 Catch:{ NumberFormatException -> 0x014e }
                            r0.<init>(r1, r2);	 Catch:{ NumberFormatException -> 0x014e }
                            return r0;	 Catch:{ NumberFormatException -> 0x014e }
                        L_0x0130:
                            r0 = r0.longValue();	 Catch:{ NumberFormatException -> 0x014e }
                            r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x014e }
                            if (r2 >= 0) goto L_0x0144;	 Catch:{ NumberFormatException -> 0x014e }
                        L_0x0138:
                            r0 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = 9;	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = java.lang.Integer.valueOf(r1);	 Catch:{ NumberFormatException -> 0x014e }
                            r0.<init>(r1, r7);	 Catch:{ NumberFormatException -> 0x014e }
                            return r0;	 Catch:{ NumberFormatException -> 0x014e }
                        L_0x0144:
                            r0 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x014e }
                            r1 = java.lang.Integer.valueOf(r3);	 Catch:{ NumberFormatException -> 0x014e }
                            r0.<init>(r1, r7);	 Catch:{ NumberFormatException -> 0x014e }
                            return r0;
                        L_0x014e:
                            java.lang.Double.parseDouble(r12);	 Catch:{ NumberFormatException -> 0x015d }
                            r12 = new android.util.Pair;	 Catch:{ NumberFormatException -> 0x015d }
                            r0 = 12;	 Catch:{ NumberFormatException -> 0x015d }
                            r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x015d }
                            r12.<init>(r0, r7);	 Catch:{ NumberFormatException -> 0x015d }
                            return r12;
                        L_0x015d:
                            r12 = new android.util.Pair;
                            r12.<init>(r5, r7);
                            return r12;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.guessDataFormat(java.lang.String):android.util.Pair<java.lang.Integer, java.lang.Integer>");
                        }

                        private void swapBasedOnImageSize(int i, int i2) throws IOException {
                            boolean isEmpty = this.mAttributes[i].isEmpty();
                            String str = TAG;
                            if (!isEmpty) {
                                if (!this.mAttributes[i2].isEmpty()) {
                                    HashMap hashMap = this.mAttributes[i];
                                    String str2 = TAG_IMAGE_LENGTH;
                                    ExifAttribute exifAttribute = (ExifAttribute) hashMap.get(str2);
                                    HashMap hashMap2 = this.mAttributes[i];
                                    String str3 = TAG_IMAGE_WIDTH;
                                    ExifAttribute exifAttribute2 = (ExifAttribute) hashMap2.get(str3);
                                    ExifAttribute exifAttribute3 = (ExifAttribute) this.mAttributes[i2].get(str2);
                                    ExifAttribute exifAttribute4 = (ExifAttribute) this.mAttributes[i2].get(str3);
                                    if (exifAttribute != null) {
                                        if (exifAttribute2 != null) {
                                            if (exifAttribute3 != null) {
                                                if (exifAttribute4 != null) {
                                                    int intValue = exifAttribute.getIntValue(this.mExifByteOrder);
                                                    int intValue2 = exifAttribute2.getIntValue(this.mExifByteOrder);
                                                    int intValue3 = exifAttribute3.getIntValue(this.mExifByteOrder);
                                                    int intValue4 = exifAttribute4.getIntValue(this.mExifByteOrder);
                                                    if (intValue < intValue3 && intValue2 < intValue4) {
                                                        HashMap[] hashMapArr = this.mAttributes;
                                                        HashMap hashMap3 = hashMapArr[i];
                                                        hashMapArr[i] = hashMapArr[i2];
                                                        hashMapArr[i2] = hashMap3;
                                                    }
                                                    return;
                                                }
                                            }
                                            if (DEBUG != 0) {
                                                Log.d(str, "Second image does not contain valid size information");
                                            }
                                            return;
                                        }
                                    }
                                    if (DEBUG != 0) {
                                        Log.d(str, "First image does not contain valid size information");
                                    }
                                    return;
                                }
                            }
                            if (DEBUG != 0) {
                                Log.d(str, "Cannot perform swap since only one image data exists");
                            }
                        }

                        private static void closeQuietly(java.io.Closeable r0) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            if (r0 == 0) goto L_0x0008;
                        L_0x0002:
                            r0.close();	 Catch:{ RuntimeException -> 0x0006, Exception -> 0x0008 }
                            goto L_0x0008;
                        L_0x0006:
                            r0 = move-exception;
                            throw r0;
                        L_0x0008:
                            return;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.closeQuietly(java.io.Closeable):void");
                        }

                        private static void closeFileDescriptor(java.io.FileDescriptor r3) {
                            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                            /*
                            r0 = android.os.Build.VERSION.SDK_INT;
                            r1 = "ExifInterface";
                            r2 = 21;
                            if (r0 < r2) goto L_0x0012;
                        L_0x0008:
                            android.system.Os.close(r3);	 Catch:{ Exception -> 0x000c }
                            goto L_0x0017;
                        L_0x000c:
                            r3 = "Error closing fd.";
                            android.util.Log.e(r1, r3);
                            goto L_0x0017;
                        L_0x0012:
                            r3 = "closeFileDescriptor is called in API < 21, which must be wrong.";
                            android.util.Log.e(r1, r3);
                        L_0x0017:
                            return;
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.closeFileDescriptor(java.io.FileDescriptor):void");
                        }

                        private static int copy(InputStream inputStream, OutputStream outputStream) throws IOException {
                            byte[] bArr = new byte[8192];
                            int i = 0;
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    return i;
                                }
                                i += read;
                                outputStream.write(bArr, 0, read);
                            }
                        }

                        private static void copy(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
                            byte[] bArr = new byte[8192];
                            while (i > 0) {
                                int min = Math.min(i, 8192);
                                int read = inputStream.read(bArr, 0, min);
                                if (read == min) {
                                    i -= read;
                                    outputStream.write(bArr, 0, read);
                                } else {
                                    throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
                                }
                            }
                        }

                        private static long[] convertToLongArray(Object obj) {
                            if (!(obj instanceof int[])) {
                                return obj instanceof long[] ? (long[]) obj : null;
                            } else {
                                int[] iArr = (int[]) obj;
                                long[] jArr = new long[iArr.length];
                                for (int i = 0; i < iArr.length; i++) {
                                    jArr[i] = (long) iArr[i];
                                }
                                return jArr;
                            }
                        }

                        private static boolean startsWith(byte[] bArr, byte[] bArr2) {
                            if (bArr != null) {
                                if (bArr2 != null) {
                                    if (bArr.length < bArr2.length) {
                                        return false;
                                    }
                                    for (int i = 0; i < bArr2.length; i++) {
                                        if (bArr[i] != bArr2[i]) {
                                            return false;
                                        }
                                    }
                                    return 1;
                                }
                            }
                            return false;
                        }

                        private static String byteArrayToHexString(byte[] bArr) {
                            StringBuilder stringBuilder = new StringBuilder(bArr.length * 2);
                            for (int i = 0; i < bArr.length; i++) {
                                stringBuilder.append(String.format("%02x", new Object[]{Byte.valueOf(bArr[i])}));
                            }
                            return stringBuilder.toString();
                        }

                        private boolean isSupportedFormatForSavingAttributes() {
                            int i = this.mMimeType;
                            if (!(i == 4 || i == 13)) {
                                if (i != 14) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
