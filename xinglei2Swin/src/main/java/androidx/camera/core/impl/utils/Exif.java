package androidx.camera.core.impl.utils;

import android.location.Location;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.slzhibo.library.utils.DateUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class Exif {
    private static final ThreadLocal<SimpleDateFormat> DATETIME_FORMAT = new ThreadLocal<SimpleDateFormat>() {
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    };
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = new ThreadLocal<SimpleDateFormat>() {
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    };
    public static final long INVALID_TIMESTAMP = -1;
    private static final String KILOMETERS_PER_HOUR = "K";
    private static final String KNOTS = "N";
    private static final String MILES_PER_HOUR = "M";
    private static final String TAG = "Exif";
    private static final ThreadLocal<SimpleDateFormat> TIME_FORMAT = new ThreadLocal<SimpleDateFormat>() {
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_12, Locale.US);
        }
    };
    private final ExifInterface mExifInterface;
    private boolean mRemoveTimestamp = false;

    private static final class Speed {

        static final class Converter {
            final double mMph;

            Converter(double d) {
                this.mMph = d;
            }

            double toKilometersPerHour() {
                return this.mMph / 0.621371d;
            }

            double toMilesPerHour() {
                return this.mMph;
            }

            double toKnots() {
                return this.mMph / 1.15078d;
            }

            double toMetersPerSecond() {
                return this.mMph / 2.23694d;
            }
        }

        private Speed() {
        }

        static Converter fromKilometersPerHour(double d) {
            return new Converter(d * 0.621371d);
        }

        static Converter fromMetersPerSecond(double d) {
            return new Converter(d * 2.23694d);
        }

        static Converter fromMilesPerHour(double d) {
            return new Converter(d);
        }

        static Converter fromKnots(double d) {
            return new Converter(d * 1.15078d);
        }
    }

    private Exif(ExifInterface exifInterface) {
        this.mExifInterface = exifInterface;
    }

    @NonNull
    public static Exif createFromFile(@NonNull File file) throws IOException {
        return createFromFileString(file.toString());
    }

    @NonNull
    public static Exif createFromFileString(@NonNull String str) throws IOException {
        return new Exif(new ExifInterface(str));
    }

    @NonNull
    public static Exif createFromInputStream(@NonNull InputStream inputStream) throws IOException {
        return new Exif(new ExifInterface(inputStream));
    }

    private static String convertToExifDateTime(long j) {
        return ((SimpleDateFormat) DATETIME_FORMAT.get()).format(new Date(j));
    }

    private static Date convertFromExifDateTime(String str) throws ParseException {
        return ((SimpleDateFormat) DATETIME_FORMAT.get()).parse(str);
    }

    private static Date convertFromExifDate(String str) throws ParseException {
        return ((SimpleDateFormat) DATE_FORMAT.get()).parse(str);
    }

    private static Date convertFromExifTime(String str) throws ParseException {
        return ((SimpleDateFormat) TIME_FORMAT.get()).parse(str);
    }

    public void save() throws IOException {
        if (!this.mRemoveTimestamp) {
            attachLastModifiedTimestamp();
        }
        this.mExifInterface.saveAttributes();
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", new Object[]{Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Integer.valueOf(getRotation()), Boolean.valueOf(isFlippedVertically()), Boolean.valueOf(isFlippedHorizontally()), getLocation(), Long.valueOf(getTimestamp()), getDescription()});
    }

    public int getOrientation() {
        return this.mExifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
    }

    public void setOrientation(int i) {
        this.mExifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i));
    }

    public int getWidth() {
        return this.mExifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_WIDTH, 0);
    }

    public int getHeight() {
        return this.mExifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_LENGTH, 0);
    }

    @Nullable
    public String getDescription() {
        return this.mExifInterface.getAttribute(ExifInterface.TAG_IMAGE_DESCRIPTION);
    }

    public void setDescription(@Nullable String str) {
        this.mExifInterface.setAttribute(ExifInterface.TAG_IMAGE_DESCRIPTION, str);
    }

    public int getRotation() {
        switch (getOrientation()) {
            case 2:
                return 0;
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public boolean isFlippedVertically() {
        switch (getOrientation()) {
            case 2:
            case 3:
                return false;
            case 4:
            case 5:
                return true;
            case 6:
                return false;
            case 7:
                return true;
            default:
                return false;
        }
    }

    public boolean isFlippedHorizontally() {
        switch (getOrientation()) {
            case 2:
                return true;
            default:
                return false;
        }
    }

    private void attachLastModifiedTimestamp() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = java.lang.System.currentTimeMillis();
        r2 = convertToExifDateTime(r0);
        r3 = r5.mExifInterface;
        r4 = "DateTime";
        r3.setAttribute(r4, r2);
        r2 = convertFromExifDateTime(r2);	 Catch:{ ParseException -> 0x0023 }
        r2 = r2.getTime();	 Catch:{ ParseException -> 0x0023 }
        r0 = r0 - r2;	 Catch:{ ParseException -> 0x0023 }
        r0 = java.lang.Long.toString(r0);	 Catch:{ ParseException -> 0x0023 }
        r1 = r5.mExifInterface;	 Catch:{ ParseException -> 0x0023 }
        r2 = "SubSecTime";	 Catch:{ ParseException -> 0x0023 }
        r1.setAttribute(r2, r0);	 Catch:{ ParseException -> 0x0023 }
    L_0x0023:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.attachLastModifiedTimestamp():void");
    }

    public long getLastModifiedTimestamp() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.mExifInterface;
        r1 = "DateTime";
        r0 = r0.getAttribute(r1);
        r0 = r7.parseTimestamp(r0);
        r2 = -1;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x0013;
    L_0x0012:
        return r2;
    L_0x0013:
        r2 = r7.mExifInterface;
        r3 = "SubSecTime";
        r2 = r2.getAttribute(r3);
        if (r2 == 0) goto L_0x002c;
    L_0x001d:
        r2 = java.lang.Long.parseLong(r2);	 Catch:{ NumberFormatException -> 0x002c }
    L_0x0021:
        r4 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ NumberFormatException -> 0x002c }
        r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x002c }
        if (r6 <= 0) goto L_0x002b;	 Catch:{ NumberFormatException -> 0x002c }
    L_0x0027:
        r4 = 10;	 Catch:{ NumberFormatException -> 0x002c }
        r2 = r2 / r4;	 Catch:{ NumberFormatException -> 0x002c }
        goto L_0x0021;
    L_0x002b:
        r0 = r0 + r2;
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.getLastModifiedTimestamp():long");
    }

    public long getTimestamp() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.mExifInterface;
        r1 = "DateTimeOriginal";
        r0 = r0.getAttribute(r1);
        r0 = r7.parseTimestamp(r0);
        r2 = -1;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x0013;
    L_0x0012:
        return r2;
    L_0x0013:
        r2 = r7.mExifInterface;
        r3 = "SubSecTimeOriginal";
        r2 = r2.getAttribute(r3);
        if (r2 == 0) goto L_0x002c;
    L_0x001d:
        r2 = java.lang.Long.parseLong(r2);	 Catch:{ NumberFormatException -> 0x002c }
    L_0x0021:
        r4 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ NumberFormatException -> 0x002c }
        r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x002c }
        if (r6 <= 0) goto L_0x002b;	 Catch:{ NumberFormatException -> 0x002c }
    L_0x0027:
        r4 = 10;	 Catch:{ NumberFormatException -> 0x002c }
        r2 = r2 / r4;	 Catch:{ NumberFormatException -> 0x002c }
        goto L_0x0021;
    L_0x002b:
        r0 = r0 + r2;
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.getTimestamp():long");
    }

    @Nullable
    public Location getLocation() {
        String attribute = this.mExifInterface.getAttribute(ExifInterface.TAG_GPS_PROCESSING_METHOD);
        double[] latLong = this.mExifInterface.getLatLong();
        double altitude = this.mExifInterface.getAltitude(0.0d);
        double attributeDouble = this.mExifInterface.getAttributeDouble(ExifInterface.TAG_GPS_SPEED, 0.0d);
        String attribute2 = this.mExifInterface.getAttribute(ExifInterface.TAG_GPS_SPEED_REF);
        String str = "K";
        if (attribute2 == null) {
            attribute2 = str;
        }
        long parseTimestamp = parseTimestamp(r0.mExifInterface.getAttribute(ExifInterface.TAG_GPS_DATESTAMP), r0.mExifInterface.getAttribute(ExifInterface.TAG_GPS_TIMESTAMP));
        if (latLong == null) {
            return null;
        }
        if (attribute == null) {
            attribute = TAG;
        }
        Location location = new Location(attribute);
        location.setLatitude(latLong[0]);
        location.setLongitude(latLong[1]);
        if (altitude != 0.0d) {
            location.setAltitude(altitude);
        }
        if (attributeDouble != 0.0d) {
            Object obj = -1;
            int hashCode = attribute2.hashCode();
            if (hashCode != 75) {
                if (hashCode != 77) {
                    if (hashCode == 78) {
                        if (attribute2.equals("N")) {
                            obj = 1;
                        }
                    }
                } else if (attribute2.equals("M")) {
                    obj = null;
                }
            } else if (attribute2.equals(str)) {
                obj = 2;
            }
            double toMetersPerSecond = obj != null ? obj != 1 ? Speed.fromKilometersPerHour(attributeDouble).toMetersPerSecond() : Speed.fromKnots(attributeDouble).toMetersPerSecond() : Speed.fromMilesPerHour(attributeDouble).toMetersPerSecond();
            location.setSpeed((float) toMetersPerSecond);
        }
        if (parseTimestamp != -1) {
            location.setTime(parseTimestamp);
        }
        return location;
    }

    public void rotate(int i) {
        int i2 = i % 90;
        String str = ExifInterface.TAG_ORIENTATION;
        if (i2 != 0) {
            Log.w(TAG, String.format("Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", new Object[]{Integer.valueOf(i)}));
            this.mExifInterface.setAttribute(str, String.valueOf(0));
            return;
        }
        i %= 360;
        i2 = getOrientation();
        while (i < 0) {
            i += 90;
            switch (i2) {
                case 2:
                    i2 = 5;
                    break;
                case 3:
                case 8:
                    i2 = 6;
                    break;
                case 4:
                    i2 = 7;
                    break;
                case 5:
                    i2 = 4;
                    break;
                case 6:
                    i2 = 1;
                    break;
                case 7:
                    i2 = 2;
                    break;
                default:
                    i2 = 8;
                    break;
            }
        }
        while (i > 0) {
            i -= 90;
            switch (i2) {
                case 2:
                    i2 = 7;
                    break;
                case 3:
                    i2 = 8;
                    break;
                case 4:
                    i2 = 5;
                    break;
                case 5:
                    i2 = 2;
                    break;
                case 6:
                    i2 = 3;
                    break;
                case 7:
                    i2 = 4;
                    break;
                case 8:
                    i2 = 1;
                    break;
                default:
                    i2 = 6;
                    break;
            }
        }
        this.mExifInterface.setAttribute(str, String.valueOf(i2));
    }

    public void flipVertically() {
        int i;
        switch (getOrientation()) {
            case 2:
                i = 3;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                i = 1;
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
                i = 4;
                break;
        }
        this.mExifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i));
    }

    public void flipHorizontally() {
        int i;
        switch (getOrientation()) {
            case 2:
                i = 1;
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
                i = 2;
                break;
        }
        this.mExifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i));
    }

    public void attachTimestamp() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = java.lang.System.currentTimeMillis();
        r2 = convertToExifDateTime(r0);
        r3 = r5.mExifInterface;
        r4 = "DateTimeOriginal";
        r3.setAttribute(r4, r2);
        r3 = r5.mExifInterface;
        r4 = "DateTimeDigitized";
        r3.setAttribute(r4, r2);
        r2 = convertFromExifDateTime(r2);	 Catch:{ ParseException -> 0x0031 }
        r2 = r2.getTime();	 Catch:{ ParseException -> 0x0031 }
        r0 = r0 - r2;	 Catch:{ ParseException -> 0x0031 }
        r0 = java.lang.Long.toString(r0);	 Catch:{ ParseException -> 0x0031 }
        r1 = r5.mExifInterface;	 Catch:{ ParseException -> 0x0031 }
        r2 = "SubSecTimeOriginal";	 Catch:{ ParseException -> 0x0031 }
        r1.setAttribute(r2, r0);	 Catch:{ ParseException -> 0x0031 }
        r1 = r5.mExifInterface;	 Catch:{ ParseException -> 0x0031 }
        r2 = "SubSecTimeDigitized";	 Catch:{ ParseException -> 0x0031 }
        r1.setAttribute(r2, r0);	 Catch:{ ParseException -> 0x0031 }
    L_0x0031:
        r0 = 0;
        r5.mRemoveTimestamp = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.attachTimestamp():void");
    }

    public void removeTimestamp() {
        this.mExifInterface.setAttribute(ExifInterface.TAG_DATETIME, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, null);
        this.mRemoveTimestamp = true;
    }

    public void attachLocation(@NonNull Location location) {
        this.mExifInterface.setGpsInfo(location);
    }

    public void removeLocation() {
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_PROCESSING_METHOD, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_ALTITUDE, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_ALTITUDE_REF, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_SPEED, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_SPEED_REF, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_DATESTAMP, null);
        this.mExifInterface.setAttribute(ExifInterface.TAG_GPS_TIMESTAMP, null);
    }

    private long parseTimestamp(@androidx.annotation.Nullable java.lang.String r3, @androidx.annotation.Nullable java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = -1;
        if (r3 != 0) goto L_0x0007;
    L_0x0004:
        if (r4 != 0) goto L_0x0007;
    L_0x0006:
        return r0;
    L_0x0007:
        if (r4 != 0) goto L_0x0013;
    L_0x0009:
        r3 = convertFromExifDate(r3);	 Catch:{ ParseException -> 0x0012 }
        r3 = r3.getTime();	 Catch:{ ParseException -> 0x0012 }
        return r3;
    L_0x0012:
        return r0;
    L_0x0013:
        if (r3 != 0) goto L_0x001f;
    L_0x0015:
        r3 = convertFromExifTime(r4);	 Catch:{ ParseException -> 0x001e }
        r3 = r3.getTime();	 Catch:{ ParseException -> 0x001e }
        return r3;
    L_0x001e:
        return r0;
    L_0x001f:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r3);
        r3 = " ";
        r0.append(r3);
        r0.append(r4);
        r3 = r0.toString();
        r3 = r2.parseTimestamp(r3);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.parseTimestamp(java.lang.String, java.lang.String):long");
    }

    private long parseTimestamp(@androidx.annotation.Nullable java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = -1;
        if (r3 != 0) goto L_0x0005;
    L_0x0004:
        return r0;
    L_0x0005:
        r3 = convertFromExifDateTime(r3);	 Catch:{ ParseException -> 0x000d }
        r0 = r3.getTime();	 Catch:{ ParseException -> 0x000d }
    L_0x000d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.parseTimestamp(java.lang.String):long");
    }
}
