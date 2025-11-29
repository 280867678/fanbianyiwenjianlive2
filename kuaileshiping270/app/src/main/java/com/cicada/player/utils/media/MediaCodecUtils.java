package com.cicada.player.utils.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.util.Range;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MediaCodecUtils {
    public static final String TAG = "MediaCodecUtils";
    public static List<MediaCodecInfo> allDecoders;

    public static synchronized List<MediaCodecInfo> getCodecInfos(String str, boolean z, MediaFormat mediaFormat) {
        ArrayList arrayList;
        synchronized (MediaCodecUtils.class) {
            if (allDecoders == null) {
                allDecoders = getDeviceDecodecs();
            }
            arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : allDecoders) {
                String codecMimeType = getCodecMimeType(mediaCodecInfo, str);
                if (codecMimeType != null) {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(codecMimeType);
                    if (isSecureSupport(z, capabilitiesForType, codecMimeType) && isFormatSupport(mediaFormat, capabilitiesForType, codecMimeType)) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    public static String getCodecMimeType(MediaCodecInfo mediaCodecInfo, String str) {
        String[] supportedTypes;
        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
            if (str2.equalsIgnoreCase(str)) {
                return str2;
            }
        }
        return null;
    }

    public static List<MediaCodecInfo> getDeviceDecodecs() {
        int i;
        MediaCodecInfo[] mediaCodecInfoArr;
        MediaCodecInfo mediaCodecInfo;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            mediaCodecInfoArr = new MediaCodecList(1).getCodecInfos();
            i = mediaCodecInfoArr.length;
        } else {
            i = MediaCodecList.getCodecCount();
            mediaCodecInfoArr = null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (Build.VERSION.SDK_INT >= 21) {
                mediaCodecInfo = mediaCodecInfoArr[i2];
            } else {
                mediaCodecInfo = MediaCodecList.getCodecInfoAt(i2);
            }
            if (!mediaCodecInfo.isEncoder()) {
                arrayList.add(mediaCodecInfo);
            }
        }
        return arrayList;
    }

    public static int getFormatInteger(MediaFormat mediaFormat, String str, int i) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i;
    }

    public static boolean isFormatSupport(MediaFormat mediaFormat, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean startsWith = str.startsWith("video");
        boolean startsWith2 = str.startsWith("audio");
        if (startsWith) {
            int formatInteger = getFormatInteger(mediaFormat, "width", -1);
            int formatInteger2 = getFormatInteger(mediaFormat, "height", -1);
            if (formatInteger <= 0 || formatInteger2 <= 0 || Build.VERSION.SDK_INT < 21) {
                return true;
            }
            int max = Math.max(formatInteger, formatInteger2);
            int min = Math.min(formatInteger, formatInteger2);
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities != null) {
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                boolean contains = supportedWidths.contains((Range<Integer>) Integer.valueOf(max));
                boolean contains2 = supportedHeights.contains((Range<Integer>) Integer.valueOf(min));
                if (contains && contains2) {
                    return true;
                }
            }
            return false;
        } else if (!startsWith2) {
            return false;
        } else {
            if (Build.VERSION.SDK_INT < 21) {
                return true;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities != null) {
                int formatInteger3 = getFormatInteger(mediaFormat, "sample-rate", -1);
                int formatInteger4 = getFormatInteger(mediaFormat, "channel-count", -1);
                boolean z = formatInteger3 == -1 || audioCapabilities.isSampleRateSupported(formatInteger3);
                boolean z2 = formatInteger4 == -1 || audioCapabilities.getMaxInputChannelCount() >= formatInteger4;
                if (z && z2) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean isSecureSupport(boolean z, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 19) {
            z2 = codecCapabilities.isFeatureSupported("secure-playback");
        } else {
            z2 = MimeTypes.VIDEO_H264.equals(str);
        }
        boolean z3 = false;
        boolean isFeatureRequired = Build.VERSION.SDK_INT >= 21 ? codecCapabilities.isFeatureRequired("secure-playback") : false;
        if ((!z && isFeatureRequired) || (z && !z2)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            z3 = true;
        }
        if ((!z3 || z != z2) && !z3 && !z) {
        }
        return true;
    }
}
