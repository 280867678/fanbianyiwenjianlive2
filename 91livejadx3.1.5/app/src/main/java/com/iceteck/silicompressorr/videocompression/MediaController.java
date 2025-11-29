package com.iceteck.silicompressorr.videocompression;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@SuppressLint({"NewApi"})
/* loaded from: classes3.dex */
public class MediaController {
    private static final int DEFAULT_VIDEO_BITRATE = 450000;
    private static final int DEFAULT_VIDEO_HEIGHT = 360;
    private static final int DEFAULT_VIDEO_WIDTH = 640;
    private static volatile MediaController Instance = null;
    public static final String MIME_TYPE = "video/avc";
    private static final int PROCESSOR_TYPE_INTEL = 2;
    private static final int PROCESSOR_TYPE_MTK = 3;
    private static final int PROCESSOR_TYPE_OTHER = 0;
    private static final int PROCESSOR_TYPE_QCOM = 1;
    private static final int PROCESSOR_TYPE_SEC = 4;
    private static final int PROCESSOR_TYPE_TI = 5;
    public static File cachedFile;
    public String path;
    private boolean videoConvertFirstWrite = true;

    public static native int convertVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3, int i4, int i5);

    private static boolean isRecognizedFormat(int i) {
        if (i == 39 || i == 2130706688) {
            return true;
        }
        switch (i) {
            case 19:
            case 20:
            case 21:
                return true;
            default:
                return false;
        }
    }

    public static MediaController getInstance() {
        MediaController mediaController = Instance;
        if (mediaController == null) {
            synchronized (MediaController.class) {
                mediaController = Instance;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    Instance = mediaController;
                }
            }
        }
        return mediaController;
    }

    @SuppressLint({"NewApi"})
    public static int selectColorFormat(MediaCodecInfo mediaCodecInfo, String str) {
        int i;
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = capabilitiesForType.colorFormats;
            if (i2 >= iArr.length) {
                return i3;
            }
            i = iArr[i2];
            if (isRecognizedFormat(i)) {
                if (!mediaCodecInfo.getName().equals("OMX.SEC.AVC.Encoder") || i != 19) {
                    break;
                }
                i3 = i;
            }
            i2++;
        }
        return i;
    }

    private void didWriteData(boolean z, boolean z2) {
        if (this.videoConvertFirstWrite) {
            this.videoConvertFirstWrite = false;
        }
    }

    /* loaded from: classes3.dex */
    public static class VideoConvertRunnable implements Runnable {
        private File destDirectory;
        private String videoPath;

        private VideoConvertRunnable(String str, File file) {
            this.videoPath = str;
            this.destDirectory = file;
        }

        public static void runConversion(final String str, final File file) {
            new Thread(new Runnable() { // from class: com.iceteck.silicompressorr.videocompression.MediaController.VideoConvertRunnable.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread thread = new Thread(new VideoConvertRunnable(str, file), "VideoConvertRunnable");
                        thread.start();
                        thread.join();
                    } catch (Exception e) {
                        Log.e("tmessages", e.getMessage());
                    }
                }
            }).start();
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaController.getInstance().convertVideo(this.videoPath, this.destDirectory);
        }
    }

    public static MediaCodecInfo selectCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        MediaCodecInfo mediaCodecInfo = null;
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        if (!codecInfoAt.getName().equals("OMX.SEC.avc.enc") || codecInfoAt.getName().equals("OMX.SEC.AVC.Encoder")) {
                            return codecInfoAt;
                        }
                        mediaCodecInfo2 = codecInfoAt;
                    }
                }
                mediaCodecInfo = mediaCodecInfo2;
            }
        }
        return mediaCodecInfo;
    }

    public void scheduleVideoConvert(String str, File file) {
        startVideoConvertFromQueue(str, file);
    }

    private void startVideoConvertFromQueue(String str, File file) {
        VideoConvertRunnable.runConversion(str, file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
        if (r10 == (-1)) goto L29;
     */
    @TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long readAndWriteTrack(MediaExtractor mediaExtractor, MP4Builder mP4Builder, MediaCodec.BufferInfo bufferInfo, long j, long j2, File file, boolean z) throws Exception {
        long j3;
        boolean z2;
        int selectTrack = selectTrack(mediaExtractor, z);
        long j4 = -1;
        if (selectTrack < 0) {
            return -1L;
        }
        mediaExtractor.selectTrack(selectTrack);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(selectTrack);
        int addTrack = mP4Builder.addTrack(trackFormat, z);
        int integer = trackFormat.getInteger("max-input-size");
        long j5 = 0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            mediaExtractor.seekTo(j, 0);
        } else {
            mediaExtractor.seekTo(0L, 0);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(integer);
        long j6 = -1;
        boolean z3 = false;
        while (!z3) {
            int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
            if (sampleTrackIndex == selectTrack) {
                bufferInfo.size = mediaExtractor.readSampleData(allocateDirect, 0);
                if (bufferInfo.size < 0) {
                    bufferInfo.size = 0;
                    j3 = j5;
                } else {
                    bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                    long j7 = (i <= 0 || j6 != j4) ? j6 : bufferInfo.presentationTimeUs;
                    j3 = 0;
                    if (j2 < 0 || bufferInfo.presentationTimeUs < j2) {
                        bufferInfo.offset = 0;
                        bufferInfo.flags = mediaExtractor.getSampleFlags();
                        mP4Builder.writeSampleData(addTrack, allocateDirect, bufferInfo, z);
                        mediaExtractor.advance();
                        j6 = j7;
                        z2 = false;
                    } else {
                        j6 = j7;
                    }
                }
                z2 = true;
            } else {
                j3 = j5;
            }
            if (z2) {
                z3 = true;
            }
            j5 = j3;
            j4 = -1;
        }
        mediaExtractor.unselectTrack(selectTrack);
        return j6;
    }

    @TargetApi(16)
    private int selectTrack(MediaExtractor mediaExtractor, boolean z) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (z) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else if (string.startsWith("video/")) {
                return i;
            }
        }
        return -5;
    }

    public boolean convertVideo(String str, File file) {
        return convertVideo(str, file, 0, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x03dd, code lost:
        r0 = r5;
        r16 = r15;
        r15 = r18;
        r5 = r40;
        r4 = r41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ba A[Catch: all -> 0x0138, Exception -> 0x0687, TryCatch #15 {all -> 0x0138, blocks: (B:48:0x0125, B:62:0x015f, B:64:0x0169, B:66:0x0176, B:68:0x017a, B:70:0x0183, B:76:0x0192, B:79:0x019d, B:82:0x01a8, B:85:0x01b3, B:89:0x01c0, B:90:0x01f1, B:91:0x01f9, B:100:0x022c, B:102:0x0230, B:107:0x024c, B:109:0x0259, B:116:0x0268, B:118:0x0271, B:128:0x02be, B:134:0x02db, B:135:0x02e4, B:145:0x030f, B:152:0x0336, B:154:0x0344, B:161:0x036c, B:163:0x0372, B:165:0x0378, B:167:0x037e, B:168:0x0381, B:169:0x0385, B:171:0x038c, B:172:0x039d, B:178:0x03ba, B:180:0x03c3, B:194:0x040e, B:196:0x0414, B:200:0x042b, B:202:0x0432, B:207:0x0440, B:216:0x0455, B:218:0x045b), top: B:406:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05de A[Catch: Exception -> 0x0676, all -> 0x0726, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06c4 A[Catch: Exception -> 0x06f4, all -> 0x0726, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06c9 A[Catch: Exception -> 0x06f4, all -> 0x0726, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06ce A[Catch: Exception -> 0x06f4, all -> 0x0726, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06d6 A[Catch: Exception -> 0x06f4, all -> 0x0726, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06e7 A[Catch: Exception -> 0x06f4, all -> 0x0726, TRY_LEAVE, TryCatch #3 {all -> 0x0726, blocks: (B:57:0x0146, B:59:0x014c, B:98:0x020f, B:121:0x0283, B:125:0x02a5, B:129:0x02cc, B:131:0x02d2, B:141:0x02f9, B:142:0x0307, B:148:0x031d, B:149:0x0322, B:188:0x03f4, B:204:0x043a, B:208:0x0443, B:210:0x0449, B:212:0x044e, B:221:0x0463, B:225:0x0480, B:227:0x0484, B:229:0x048a, B:231:0x0490, B:233:0x0496, B:234:0x04b6, B:236:0x04c4, B:239:0x04d0, B:240:0x04dc, B:243:0x04eb, B:247:0x04f4, B:250:0x0518, B:259:0x052f, B:262:0x054e, B:264:0x0554, B:268:0x055c, B:270:0x0560, B:273:0x0569, B:275:0x056e, B:279:0x0575, B:281:0x057f, B:283:0x0585, B:284:0x0596, B:286:0x059e, B:288:0x05ba, B:289:0x05cd, B:291:0x05d8, B:293:0x05de, B:295:0x05ea, B:296:0x05ef, B:298:0x05f7, B:300:0x0622, B:301:0x063b, B:302:0x063c, B:303:0x065b, B:304:0x065c, B:305:0x0675, B:322:0x06b4, B:323:0x06bf, B:325:0x06c4, B:327:0x06c9, B:329:0x06ce, B:331:0x06d6, B:335:0x06e7), top: B:390:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x056e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.iceteck.silicompressorr.videocompression.MP4Builder] */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.iceteck.silicompressorr.videocompression.Mp4Movie] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.iceteck.silicompressorr.videocompression.MP4Builder] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r45v33 */
    /* JADX WARN: Type inference failed for: r45v40 */
    /* JADX WARN: Type inference failed for: r45v6 */
    /* JADX WARN: Type inference failed for: r45v9 */
    /* JADX WARN: Type inference failed for: r50v0, types: [int] */
    /* JADX WARN: Type inference failed for: r50v10 */
    /* JADX WARN: Type inference failed for: r50v11 */
    /* JADX WARN: Type inference failed for: r50v12 */
    /* JADX WARN: Type inference failed for: r50v13 */
    /* JADX WARN: Type inference failed for: r50v14 */
    /* JADX WARN: Type inference failed for: r50v7 */
    /* JADX WARN: Type inference failed for: r50v8 */
    /* JADX WARN: Type inference failed for: r50v9 */
    @TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean convertVideo(String str, File file, int i, int i2, int i3) {
        int i4;
        File file2;
        File file3;
        File file4;
        MP4Builder mP4Builder;
        MediaExtractor mediaExtractor;
        Exception e;
        MediaExtractor mediaExtractor2;
        boolean z;
        MP4Builder mP4Builder2;
        File file5;
        Throwable th;
        MediaCodec.BufferInfo bufferInfo;
        MP4Builder createMovie;
        MediaCodec.BufferInfo bufferInfo2;
        boolean z2;
        int i5;
        MediaCodec mediaCodec;
        InputSurface inputSurface;
        MediaCodec mediaCodec2;
        MediaCodec.BufferInfo bufferInfo3;
        OutputSurface outputSurface;
        Exception e2;
        OutputSurface outputSurface2;
        int i6;
        boolean z3;
        File file6;
        String str2;
        String str3;
        int i7;
        char c;
        char c2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        MediaFormat trackFormat;
        MediaFormat createVideoFormat;
        int i13;
        ByteBuffer[] byteBufferArr;
        int i14;
        ByteBuffer[] byteBufferArr2;
        ByteBuffer[] byteBufferArr3;
        boolean z4;
        boolean z5;
        ByteBuffer[] byteBufferArr4;
        ByteBuffer[] byteBufferArr5;
        boolean z6;
        int i15;
        int i16;
        boolean z7;
        int i17;
        int i18;
        boolean z8;
        boolean z9;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        boolean z10;
        boolean z11;
        ByteBuffer byteBuffer4;
        String str4;
        int i19;
        int i20;
        long j;
        MediaController mediaController = this;
        mediaController.path = str;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(mediaController.path);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(19);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        int i21 = i > 0 ? i : DEFAULT_VIDEO_WIDTH;
        int i22 = i2 > 0 ? i2 : 360;
        int intValue = Integer.valueOf(extractMetadata3).intValue();
        int intValue2 = Integer.valueOf(extractMetadata).intValue();
        int intValue3 = Integer.valueOf(extractMetadata2).intValue();
        int i23 = i3 > 0 ? i3 : DEFAULT_VIDEO_BITRATE;
        MP4Builder file7 = new File(file, "VIDEO_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".mp4");
        if (Build.VERSION.SDK_INT >= 18 || i22 <= i21 || i21 == intValue2 || i22 == intValue3) {
            if (Build.VERSION.SDK_INT > 20) {
                if (intValue == 90) {
                    intValue = 0;
                } else if (intValue == 180) {
                    intValue = 0;
                    i4 = SubsamplingScaleImageView.ORIENTATION_180;
                    i21 = i22;
                    i22 = i21;
                    file2 = new File(mediaController.path);
                    if (file2.canRead()) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    mediaController.videoConvertFirstWrite = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i22 == 0 || i21 == 0) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    try {
                        bufferInfo = new MediaCodec.BufferInfo();
                        ?? mp4Movie = new Mp4Movie();
                        mp4Movie.setCacheFile(file7);
                        mp4Movie.setRotation(intValue);
                        mp4Movie.setSize(i22, i21);
                        createMovie = new MP4Builder().createMovie(mp4Movie);
                        try {
                            mediaExtractor2 = new MediaExtractor();
                            try {
                                mediaExtractor2.setDataSource(file2.toString());
                                try {
                                    try {
                                    } catch (Exception e3) {
                                        e = e3;
                                        file4 = str;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    mP4Builder2 = file7;
                                    if (mediaExtractor2 != null) {
                                    }
                                    if (mP4Builder2 != null) {
                                    }
                                    Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                    throw th;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                i = file7;
                                file4 = file2;
                                file7 = createMovie;
                            } catch (Throwable th3) {
                                th = th3;
                                file7 = createMovie;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            file3 = file7;
                            file4 = file2;
                            mP4Builder = createMovie;
                            mediaExtractor = null;
                        } catch (Throwable th4) {
                            th = th4;
                            file7 = createMovie;
                            mediaExtractor2 = null;
                            th = th;
                            mP4Builder2 = file7;
                            if (mediaExtractor2 != null) {
                            }
                            if (mP4Builder2 != null) {
                            }
                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            throw th;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        file3 = file7;
                        file4 = file2;
                        mediaExtractor = null;
                        mP4Builder = null;
                    } catch (Throwable th5) {
                        th = th5;
                        file7 = null;
                    }
                    try {
                        if (i22 != intValue2) {
                            bufferInfo2 = bufferInfo;
                            i = file7;
                            str = file2;
                            file7 = createMovie;
                            z2 = false;
                        } else if (i21 != intValue3) {
                            bufferInfo2 = bufferInfo;
                            i = file7;
                            str = file2;
                            z2 = false;
                            file7 = createMovie;
                        } else {
                            i = file7;
                            str = file2;
                            file7 = createMovie;
                            long readAndWriteTrack = readAndWriteTrack(mediaExtractor2, createMovie, bufferInfo, -1L, -1L, file7, false);
                            file4 = str;
                            j = readAndWriteTrack != -1 ? readAndWriteTrack : -1L;
                            bufferInfo3 = bufferInfo;
                            z = false;
                            if (!z) {
                                readAndWriteTrack(mediaExtractor2, file7, bufferInfo3, j, -1L, i, true);
                            }
                            mediaExtractor2.release();
                            if (file7 != 0) {
                                try {
                                    file7.finishMovie(false);
                                } catch (Exception e7) {
                                    Log.e("tmessages", e7.getMessage());
                                }
                            }
                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            file5 = i;
                            didWriteData(true, z);
                            cachedFile = file5;
                            Log.e("ViratPath", this.path + "");
                            Log.e("ViratPath", file5.getPath() + "");
                            Log.e("ViratPath", file4.getPath() + "");
                            return true;
                        }
                        int selectTrack = mediaController.selectTrack(mediaExtractor2, z2);
                        if (selectTrack >= 0) {
                            try {
                                String lowerCase = Build.MANUFACTURER.toLowerCase();
                                if (Build.VERSION.SDK_INT < 18) {
                                    try {
                                        MediaCodecInfo selectCodec = selectCodec(MIME_TYPE);
                                        int selectColorFormat = selectColorFormat(selectCodec, MIME_TYPE);
                                        if (selectColorFormat != 0) {
                                            String name = selectCodec.getName();
                                            if (!name.contains("OMX.qcom.")) {
                                                if (name.contains("OMX.Intel.")) {
                                                    c = 2;
                                                } else if (name.equals("OMX.MTK.VIDEO.ENCODER.AVC")) {
                                                    c = 3;
                                                } else if (name.equals("OMX.SEC.AVC.Encoder")) {
                                                    c = 4;
                                                    i7 = 1;
                                                } else {
                                                    c = name.equals("OMX.TI.DUCATI1.VIDEO.H264E") ? (char) 5 : (char) 0;
                                                }
                                                i7 = 0;
                                            } else if (Build.VERSION.SDK_INT != 16 || (!lowerCase.equals("lge") && !lowerCase.equals("nokia"))) {
                                                c = 1;
                                                i7 = 0;
                                            } else {
                                                c = 1;
                                                i7 = 1;
                                            }
                                            Log.e("tmessages", "codec = " + selectCodec.getName() + " manufacturer = " + lowerCase + "device = " + Build.MODEL);
                                            c2 = c;
                                            i8 = selectColorFormat;
                                        } else {
                                            throw new RuntimeException("no supported color format");
                                        }
                                    } catch (Exception e8) {
                                        e2 = e8;
                                        str3 = str;
                                        bufferInfo3 = bufferInfo2;
                                        outputSurface = null;
                                        mediaCodec2 = null;
                                        inputSurface = null;
                                        str4 = str3;
                                        mediaCodec = null;
                                        file4 = str4;
                                        i5 = selectTrack;
                                        try {
                                            Log.e("tmessages", e2.getMessage());
                                            outputSurface2 = outputSurface;
                                            i6 = i5;
                                            z3 = true;
                                            file6 = file4;
                                            mediaExtractor2.unselectTrack(i6);
                                            if (outputSurface2 != null) {
                                            }
                                            if (inputSurface != null) {
                                            }
                                            if (mediaCodec != null) {
                                            }
                                            if (mediaCodec2 != null) {
                                            }
                                            z = z3;
                                            j = -1;
                                            file7 = file7;
                                            file4 = file6;
                                            i = i;
                                            if (!z) {
                                            }
                                            mediaExtractor2.release();
                                            if (file7 != 0) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            file5 = i;
                                        } catch (Exception e9) {
                                            e = e9;
                                            mediaExtractor = mediaExtractor2;
                                            mP4Builder = file7;
                                            file3 = i;
                                            try {
                                                Log.e("tmessages", e.getMessage());
                                                if (mediaExtractor != null) {
                                                    mediaExtractor.release();
                                                }
                                                if (mP4Builder != null) {
                                                    try {
                                                        mP4Builder.finishMovie(false);
                                                    } catch (Exception e10) {
                                                        Log.e("tmessages", e10.getMessage());
                                                    }
                                                }
                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                z = true;
                                                file5 = file3;
                                                didWriteData(true, z);
                                                cachedFile = file5;
                                                Log.e("ViratPath", this.path + "");
                                                Log.e("ViratPath", file5.getPath() + "");
                                                Log.e("ViratPath", file4.getPath() + "");
                                                return true;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                mediaExtractor2 = mediaExtractor;
                                                mP4Builder2 = mP4Builder;
                                                if (mediaExtractor2 != null) {
                                                    mediaExtractor2.release();
                                                }
                                                if (mP4Builder2 != null) {
                                                    try {
                                                        mP4Builder2.finishMovie(false);
                                                    } catch (Exception e11) {
                                                        Log.e("tmessages", e11.getMessage());
                                                    }
                                                }
                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                throw th;
                                            }
                                        }
                                        didWriteData(true, z);
                                        cachedFile = file5;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file5.getPath() + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        return true;
                                    }
                                } else {
                                    c2 = 0;
                                    i8 = 2130708361;
                                    i7 = 0;
                                }
                                Log.e("tmessages", "colorFormat = " + i8);
                                int i24 = i22 * i21;
                                int i25 = (i24 * 3) / 2;
                                if (c2 != 0) {
                                    i9 = i7;
                                    if (c2 == 1) {
                                        if (!lowerCase.toLowerCase().equals("lge")) {
                                            i19 = ((i24 + 2047) & (-2048)) - i24;
                                            i20 = i25 + i19;
                                            i11 = i19;
                                            i10 = i20;
                                        }
                                        i10 = i25;
                                        i11 = 0;
                                    } else {
                                        if (c2 != 5 && c2 == 3 && lowerCase.equals("baidu")) {
                                            i19 = (((16 - (i21 % 16)) + i21) - i21) * i22;
                                            i20 = i25 + ((i19 * 5) / 4);
                                            i11 = i19;
                                            i10 = i20;
                                        }
                                        i10 = i25;
                                        i11 = 0;
                                    }
                                } else if (i21 % 16 != 0) {
                                    int i26 = (((16 - (i21 % 16)) + i21) - i21) * i22;
                                    i20 = i25 + ((i26 * 5) / 4);
                                    i11 = i26;
                                    i9 = i7;
                                    i10 = i20;
                                } else {
                                    i9 = i7;
                                    i10 = i25;
                                    i11 = 0;
                                }
                                mediaExtractor2.selectTrack(selectTrack);
                                i12 = i10;
                                mediaExtractor2.seekTo(0L, 0);
                                trackFormat = mediaExtractor2.getTrackFormat(selectTrack);
                                createVideoFormat = MediaFormat.createVideoFormat(MIME_TYPE, i22, i21);
                                createVideoFormat.setInteger("color-format", i8);
                                if (i23 == 0) {
                                    i23 = 921600;
                                }
                                createVideoFormat.setInteger("bitrate", i23);
                                createVideoFormat.setInteger("frame-rate", 25);
                                createVideoFormat.setInteger("i-frame-interval", 10);
                                if (Build.VERSION.SDK_INT < 18) {
                                    createVideoFormat.setInteger("stride", i22 + 32);
                                    createVideoFormat.setInteger("slice-height", i21);
                                }
                                mediaCodec2 = MediaCodec.createEncoderByType(MIME_TYPE);
                            } catch (Exception e12) {
                                e2 = e12;
                                str2 = str;
                                bufferInfo3 = bufferInfo2;
                                i5 = selectTrack;
                                outputSurface = null;
                                mediaCodec2 = null;
                            }
                            try {
                                mediaCodec2.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                if (Build.VERSION.SDK_INT >= 18) {
                                    try {
                                        inputSurface = new InputSurface(mediaCodec2.createInputSurface());
                                    } catch (Exception e13) {
                                        e2 = e13;
                                        str3 = str;
                                        bufferInfo3 = bufferInfo2;
                                        outputSurface = null;
                                        inputSurface = null;
                                        str4 = str3;
                                        mediaCodec = null;
                                        file4 = str4;
                                        i5 = selectTrack;
                                        Log.e("tmessages", e2.getMessage());
                                        outputSurface2 = outputSurface;
                                        i6 = i5;
                                        z3 = true;
                                        file6 = file4;
                                        mediaExtractor2.unselectTrack(i6);
                                        if (outputSurface2 != null) {
                                        }
                                        if (inputSurface != null) {
                                        }
                                        if (mediaCodec != null) {
                                        }
                                        if (mediaCodec2 != null) {
                                        }
                                        z = z3;
                                        j = -1;
                                        file7 = file7;
                                        file4 = file6;
                                        i = i;
                                        if (!z) {
                                        }
                                        mediaExtractor2.release();
                                        if (file7 != 0) {
                                        }
                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                        file5 = i;
                                        didWriteData(true, z);
                                        cachedFile = file5;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file5.getPath() + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        return true;
                                    }
                                    try {
                                        inputSurface.makeCurrent();
                                    } catch (Exception e14) {
                                        e2 = e14;
                                        str4 = str;
                                        bufferInfo3 = bufferInfo2;
                                        outputSurface = null;
                                        mediaCodec = null;
                                        file4 = str4;
                                        i5 = selectTrack;
                                        Log.e("tmessages", e2.getMessage());
                                        outputSurface2 = outputSurface;
                                        i6 = i5;
                                        z3 = true;
                                        file6 = file4;
                                        mediaExtractor2.unselectTrack(i6);
                                        if (outputSurface2 != null) {
                                        }
                                        if (inputSurface != null) {
                                        }
                                        if (mediaCodec != null) {
                                        }
                                        if (mediaCodec2 != null) {
                                        }
                                        z = z3;
                                        j = -1;
                                        file7 = file7;
                                        file4 = file6;
                                        i = i;
                                        if (!z) {
                                        }
                                        mediaExtractor2.release();
                                        if (file7 != 0) {
                                        }
                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                        file5 = i;
                                        didWriteData(true, z);
                                        cachedFile = file5;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file5.getPath() + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        return true;
                                    }
                                } else {
                                    inputSurface = null;
                                }
                            } catch (Exception e15) {
                                e2 = e15;
                                str2 = str;
                                bufferInfo3 = bufferInfo2;
                                i5 = selectTrack;
                                outputSurface = null;
                                inputSurface = null;
                                file4 = str2;
                                mediaCodec = null;
                                Log.e("tmessages", e2.getMessage());
                                outputSurface2 = outputSurface;
                                i6 = i5;
                                z3 = true;
                                file6 = file4;
                                mediaExtractor2.unselectTrack(i6);
                                if (outputSurface2 != null) {
                                }
                                if (inputSurface != null) {
                                }
                                if (mediaCodec != null) {
                                }
                                if (mediaCodec2 != null) {
                                }
                                z = z3;
                                j = -1;
                                file7 = file7;
                                file4 = file6;
                                i = i;
                                if (!z) {
                                }
                                mediaExtractor2.release();
                                if (file7 != 0) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                file5 = i;
                                didWriteData(true, z);
                                cachedFile = file5;
                                Log.e("ViratPath", this.path + "");
                                Log.e("ViratPath", file5.getPath() + "");
                                Log.e("ViratPath", file4.getPath() + "");
                                return true;
                            }
                            try {
                                mediaCodec2.start();
                                mediaCodec = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                                try {
                                    i13 = i11;
                                    if (Build.VERSION.SDK_INT >= 18) {
                                        try {
                                            outputSurface = new OutputSurface();
                                        } catch (Exception e16) {
                                            e2 = e16;
                                            file4 = str;
                                            bufferInfo3 = bufferInfo2;
                                            outputSurface = null;
                                            i5 = selectTrack;
                                            Log.e("tmessages", e2.getMessage());
                                            outputSurface2 = outputSurface;
                                            i6 = i5;
                                            z3 = true;
                                            file6 = file4;
                                            mediaExtractor2.unselectTrack(i6);
                                            if (outputSurface2 != null) {
                                            }
                                            if (inputSurface != null) {
                                            }
                                            if (mediaCodec != null) {
                                            }
                                            if (mediaCodec2 != null) {
                                            }
                                            z = z3;
                                            j = -1;
                                            file7 = file7;
                                            file4 = file6;
                                            i = i;
                                            if (!z) {
                                            }
                                            mediaExtractor2.release();
                                            if (file7 != 0) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            file5 = i;
                                            didWriteData(true, z);
                                            cachedFile = file5;
                                            Log.e("ViratPath", this.path + "");
                                            Log.e("ViratPath", file5.getPath() + "");
                                            Log.e("ViratPath", file4.getPath() + "");
                                            return true;
                                        }
                                    } else {
                                        outputSurface = new OutputSurface(i22, i21, i4);
                                    }
                                } catch (Exception e17) {
                                    e2 = e17;
                                    file4 = str;
                                    bufferInfo3 = bufferInfo2;
                                    i5 = selectTrack;
                                    outputSurface = null;
                                }
                            } catch (Exception e18) {
                                e2 = e18;
                                file4 = str;
                                bufferInfo3 = bufferInfo2;
                                i5 = selectTrack;
                                outputSurface = null;
                                mediaCodec = null;
                                Log.e("tmessages", e2.getMessage());
                                outputSurface2 = outputSurface;
                                i6 = i5;
                                z3 = true;
                                file6 = file4;
                                mediaExtractor2.unselectTrack(i6);
                                if (outputSurface2 != null) {
                                }
                                if (inputSurface != null) {
                                }
                                if (mediaCodec != null) {
                                }
                                if (mediaCodec2 != null) {
                                }
                                z = z3;
                                j = -1;
                                file7 = file7;
                                file4 = file6;
                                i = i;
                                if (!z) {
                                }
                                mediaExtractor2.release();
                                if (file7 != 0) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                file5 = i;
                                didWriteData(true, z);
                                cachedFile = file5;
                                Log.e("ViratPath", this.path + "");
                                Log.e("ViratPath", file5.getPath() + "");
                                Log.e("ViratPath", file4.getPath() + "");
                                return true;
                            }
                            try {
                                int i27 = i8;
                                mediaCodec.configure(trackFormat, outputSurface.getSurface(), (MediaCrypto) null, 0);
                                mediaCodec.start();
                                if (Build.VERSION.SDK_INT < 21) {
                                    ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                                    ByteBuffer[] outputBuffers = mediaCodec2.getOutputBuffers();
                                    if (Build.VERSION.SDK_INT < 18) {
                                        byteBufferArr = mediaCodec2.getInputBuffers();
                                        byteBufferArr2 = outputBuffers;
                                        z4 = false;
                                        i14 = -5;
                                    } else {
                                        byteBufferArr2 = outputBuffers;
                                        z4 = false;
                                        i14 = -5;
                                        byteBufferArr = null;
                                    }
                                    byteBufferArr3 = inputBuffers;
                                    z5 = false;
                                } else {
                                    z5 = false;
                                    z4 = false;
                                    byteBufferArr3 = null;
                                    byteBufferArr2 = null;
                                    i14 = -5;
                                    byteBufferArr = null;
                                }
                                while (!z5) {
                                    ByteBuffer[] byteBufferArr6 = byteBufferArr2;
                                    int i28 = i21;
                                    int i29 = i22;
                                    if (!z4) {
                                        int sampleTrackIndex = mediaExtractor2.getSampleTrackIndex();
                                        if (sampleTrackIndex == selectTrack) {
                                            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(2500L);
                                            if (dequeueInputBuffer >= 0) {
                                                if (Build.VERSION.SDK_INT < 21) {
                                                    byteBuffer4 = byteBufferArr3[dequeueInputBuffer];
                                                } else {
                                                    byteBuffer4 = mediaCodec.getInputBuffer(dequeueInputBuffer);
                                                }
                                                int readSampleData = mediaExtractor2.readSampleData(byteBuffer4, 0);
                                                if (readSampleData < 0) {
                                                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                                    z4 = true;
                                                } else {
                                                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor2.getSampleTime(), 0);
                                                    mediaExtractor2.advance();
                                                }
                                            }
                                        } else if (sampleTrackIndex == -1) {
                                            z10 = z4;
                                            z11 = true;
                                            if (!z11) {
                                                z4 = z10;
                                                int dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(2500L);
                                                if (dequeueInputBuffer2 >= 0) {
                                                    mediaCodec.queueInputBuffer(dequeueInputBuffer2, 0, 0, 0L, 4);
                                                    z4 = true;
                                                }
                                            } else {
                                                z4 = z10;
                                            }
                                        }
                                        z10 = z4;
                                        z11 = false;
                                        if (!z11) {
                                        }
                                    }
                                    boolean z12 = z5;
                                    int i30 = i14;
                                    boolean z13 = true;
                                    boolean z14 = true;
                                    while (true) {
                                        if (z14 || z13) {
                                            boolean z15 = z13;
                                            boolean z16 = z4;
                                            boolean z17 = z14;
                                            bufferInfo3 = bufferInfo2;
                                            i5 = selectTrack;
                                            try {
                                                int dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo3, 2500L);
                                                if (dequeueOutputBuffer == -1) {
                                                    byteBufferArr4 = byteBufferArr3;
                                                    i16 = i30;
                                                    i18 = i28;
                                                    i15 = -1;
                                                    z7 = z12;
                                                    byteBufferArr5 = byteBufferArr6;
                                                    i17 = i29;
                                                    z6 = false;
                                                } else {
                                                    if (dequeueOutputBuffer == -3) {
                                                        if (Build.VERSION.SDK_INT < 21) {
                                                            byteBufferArr6 = mediaCodec2.getOutputBuffers();
                                                        }
                                                    } else if (dequeueOutputBuffer == -2) {
                                                        MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                                                        if (i30 == -5) {
                                                            i30 = file7.addTrack(outputFormat, false);
                                                        }
                                                    } else if (dequeueOutputBuffer >= 0) {
                                                        if (Build.VERSION.SDK_INT < 21) {
                                                            byteBuffer = byteBufferArr6[dequeueOutputBuffer];
                                                        } else {
                                                            byteBuffer = mediaCodec2.getOutputBuffer(dequeueOutputBuffer);
                                                        }
                                                        if (byteBuffer != null) {
                                                            if (bufferInfo3.size > 1) {
                                                                if ((bufferInfo3.flags & 2) == 0) {
                                                                    if (file7.writeSampleData(i30, byteBuffer, bufferInfo3, false)) {
                                                                        mediaController.didWriteData(false, false);
                                                                    }
                                                                } else if (i30 == -5) {
                                                                    byte[] bArr = new byte[bufferInfo3.size];
                                                                    byteBuffer.limit(bufferInfo3.offset + bufferInfo3.size);
                                                                    byteBuffer.position(bufferInfo3.offset);
                                                                    byteBuffer.get(bArr);
                                                                    byte b2 = 1;
                                                                    int i31 = bufferInfo3.size - 1;
                                                                    while (i31 >= 0 && i31 > 3) {
                                                                        if (bArr[i31] == b2 && bArr[i31 - 1] == 0 && bArr[i31 - 2] == 0) {
                                                                            int i32 = i31 - 3;
                                                                            if (bArr[i32] == 0) {
                                                                                byteBuffer3 = ByteBuffer.allocate(i32);
                                                                                byteBuffer2 = ByteBuffer.allocate(bufferInfo3.size - i32);
                                                                                byteBufferArr4 = byteBufferArr3;
                                                                                byteBuffer3.put(bArr, 0, i32).position(0);
                                                                                byteBuffer2.put(bArr, i32, bufferInfo3.size - i32).position(0);
                                                                                break;
                                                                            }
                                                                        }
                                                                        byteBufferArr3 = byteBufferArr3;
                                                                        i31--;
                                                                        b2 = 1;
                                                                    }
                                                                    byteBufferArr4 = byteBufferArr3;
                                                                    byteBuffer3 = null;
                                                                    byteBuffer2 = null;
                                                                    i17 = i29;
                                                                    i18 = i28;
                                                                    MediaFormat createVideoFormat2 = MediaFormat.createVideoFormat(MIME_TYPE, i17, i18);
                                                                    if (!(byteBuffer3 == null || byteBuffer2 == null)) {
                                                                        createVideoFormat2.setByteBuffer("csd-0", byteBuffer3);
                                                                        createVideoFormat2.setByteBuffer("csd-1", byteBuffer2);
                                                                    }
                                                                    i30 = file7.addTrack(createVideoFormat2, false);
                                                                    z7 = (bufferInfo3.flags & 4) == 0;
                                                                    mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                    i16 = i30;
                                                                    z6 = z15;
                                                                    byteBufferArr5 = byteBufferArr6;
                                                                    i15 = -1;
                                                                }
                                                            }
                                                            byteBufferArr4 = byteBufferArr3;
                                                            i17 = i29;
                                                            i18 = i28;
                                                            if ((bufferInfo3.flags & 4) == 0) {
                                                            }
                                                            mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                            i16 = i30;
                                                            z6 = z15;
                                                            byteBufferArr5 = byteBufferArr6;
                                                            i15 = -1;
                                                        } else {
                                                            throw new RuntimeException("encoderOutputBuffer " + dequeueOutputBuffer + " was null");
                                                        }
                                                    } else {
                                                        throw new RuntimeException("unexpected result from encoder.dequeueOutputBuffer: " + dequeueOutputBuffer);
                                                    }
                                                    byteBufferArr4 = byteBufferArr3;
                                                    i16 = i30;
                                                    i18 = i28;
                                                    i15 = -1;
                                                    z7 = z12;
                                                    byteBufferArr5 = byteBufferArr6;
                                                    i17 = i29;
                                                    z6 = z15;
                                                }
                                                if (dequeueOutputBuffer != i15) {
                                                    i30 = i16;
                                                    z13 = z6;
                                                    byteBufferArr6 = byteBufferArr5;
                                                    z4 = z16;
                                                    mediaController = this;
                                                    i28 = i18;
                                                    i29 = i17;
                                                    z12 = z7;
                                                    selectTrack = i5;
                                                    byteBufferArr3 = byteBufferArr4;
                                                    bufferInfo2 = bufferInfo3;
                                                    z14 = z17;
                                                } else {
                                                    int i33 = i18;
                                                    int dequeueOutputBuffer2 = mediaCodec.dequeueOutputBuffer(bufferInfo3, 2500L);
                                                    if (dequeueOutputBuffer2 == i15) {
                                                        file4 = str;
                                                    } else {
                                                        if (dequeueOutputBuffer2 != -3) {
                                                            if (dequeueOutputBuffer2 == -2) {
                                                                Log.e("tmessages", "newFormat = " + mediaCodec.getOutputFormat());
                                                            } else if (dequeueOutputBuffer2 >= 0) {
                                                                if (Build.VERSION.SDK_INT < 18 ? bufferInfo3.size == 0 && bufferInfo3.presentationTimeUs == 0 : bufferInfo3.size == 0) {
                                                                    z8 = false;
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, z8);
                                                                    if (z8) {
                                                                        try {
                                                                            outputSurface.awaitNewImage();
                                                                            z9 = false;
                                                                        } catch (Exception e19) {
                                                                            Log.e("tmessages", e19.getMessage());
                                                                            z9 = true;
                                                                        }
                                                                        if (!z9) {
                                                                            if (Build.VERSION.SDK_INT >= 18) {
                                                                                outputSurface.drawImage(false);
                                                                                inputSurface.setPresentationTime(bufferInfo3.presentationTimeUs * 1000);
                                                                                inputSurface.swapBuffers();
                                                                            } else {
                                                                                int dequeueInputBuffer3 = mediaCodec2.dequeueInputBuffer(2500L);
                                                                                if (dequeueInputBuffer3 >= 0) {
                                                                                    outputSurface.drawImage(true);
                                                                                    ByteBuffer frame = outputSurface.getFrame();
                                                                                    ByteBuffer byteBuffer5 = byteBufferArr[dequeueInputBuffer3];
                                                                                    byteBuffer5.clear();
                                                                                    file4 = str;
                                                                                    try {
                                                                                        convertVideoFrame(frame, byteBuffer5, i27, i17, i33, i13, i9);
                                                                                        mediaCodec2.queueInputBuffer(dequeueInputBuffer3, 0, i12, bufferInfo3.presentationTimeUs, 0);
                                                                                    } catch (Exception e20) {
                                                                                        e2 = e20;
                                                                                        Log.e("tmessages", e2.getMessage());
                                                                                        outputSurface2 = outputSurface;
                                                                                        i6 = i5;
                                                                                        z3 = true;
                                                                                        file6 = file4;
                                                                                        mediaExtractor2.unselectTrack(i6);
                                                                                        if (outputSurface2 != null) {
                                                                                        }
                                                                                        if (inputSurface != null) {
                                                                                        }
                                                                                        if (mediaCodec != null) {
                                                                                        }
                                                                                        if (mediaCodec2 != null) {
                                                                                        }
                                                                                        z = z3;
                                                                                        j = -1;
                                                                                        file7 = file7;
                                                                                        file4 = file6;
                                                                                        i = i;
                                                                                        if (!z) {
                                                                                        }
                                                                                        mediaExtractor2.release();
                                                                                        if (file7 != 0) {
                                                                                        }
                                                                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                                                        file5 = i;
                                                                                        didWriteData(true, z);
                                                                                        cachedFile = file5;
                                                                                        Log.e("ViratPath", this.path + "");
                                                                                        Log.e("ViratPath", file5.getPath() + "");
                                                                                        Log.e("ViratPath", file4.getPath() + "");
                                                                                        return true;
                                                                                    }
                                                                                } else {
                                                                                    file4 = str;
                                                                                    Log.e("tmessages", "input buffer not available");
                                                                                }
                                                                                if ((bufferInfo3.flags & 4) != 0) {
                                                                                    Log.e("tmessages", "decoder stream end");
                                                                                    if (Build.VERSION.SDK_INT >= 18) {
                                                                                        mediaCodec2.signalEndOfInputStream();
                                                                                    } else {
                                                                                        int dequeueInputBuffer4 = mediaCodec2.dequeueInputBuffer(2500L);
                                                                                        if (dequeueInputBuffer4 >= 0) {
                                                                                            mediaCodec2.queueInputBuffer(dequeueInputBuffer4, 0, 1, bufferInfo3.presentationTimeUs, 4);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i30 = i16;
                                                                                selectTrack = i5;
                                                                                z13 = z6;
                                                                                byteBufferArr6 = byteBufferArr5;
                                                                                z4 = z16;
                                                                                str = file4;
                                                                                mediaController = this;
                                                                                i28 = i33;
                                                                                bufferInfo2 = bufferInfo3;
                                                                                i29 = i17;
                                                                                z12 = z7;
                                                                                z14 = z17;
                                                                                byteBufferArr3 = byteBufferArr4;
                                                                            }
                                                                        }
                                                                    }
                                                                    file4 = str;
                                                                    if ((bufferInfo3.flags & 4) != 0) {
                                                                    }
                                                                    i30 = i16;
                                                                    selectTrack = i5;
                                                                    z13 = z6;
                                                                    byteBufferArr6 = byteBufferArr5;
                                                                    z4 = z16;
                                                                    str = file4;
                                                                    mediaController = this;
                                                                    i28 = i33;
                                                                    bufferInfo2 = bufferInfo3;
                                                                    i29 = i17;
                                                                    z12 = z7;
                                                                    z14 = z17;
                                                                    byteBufferArr3 = byteBufferArr4;
                                                                }
                                                                z8 = true;
                                                                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, z8);
                                                                if (z8) {
                                                                }
                                                                file4 = str;
                                                                if ((bufferInfo3.flags & 4) != 0) {
                                                                }
                                                                i30 = i16;
                                                                selectTrack = i5;
                                                                z13 = z6;
                                                                byteBufferArr6 = byteBufferArr5;
                                                                z4 = z16;
                                                                str = file4;
                                                                mediaController = this;
                                                                i28 = i33;
                                                                bufferInfo2 = bufferInfo3;
                                                                i29 = i17;
                                                                z12 = z7;
                                                                z14 = z17;
                                                                byteBufferArr3 = byteBufferArr4;
                                                            } else {
                                                                throw new RuntimeException("unexpected result from decoder.dequeueOutputBuffer: " + dequeueOutputBuffer2);
                                                            }
                                                        }
                                                        file4 = str;
                                                        i30 = i16;
                                                        selectTrack = i5;
                                                        z13 = z6;
                                                        byteBufferArr6 = byteBufferArr5;
                                                        z4 = z16;
                                                        str = file4;
                                                        mediaController = this;
                                                        i28 = i33;
                                                        bufferInfo2 = bufferInfo3;
                                                        i29 = i17;
                                                        z12 = z7;
                                                        z14 = z17;
                                                        byteBufferArr3 = byteBufferArr4;
                                                    }
                                                    z17 = false;
                                                    i30 = i16;
                                                    selectTrack = i5;
                                                    z13 = z6;
                                                    byteBufferArr6 = byteBufferArr5;
                                                    z4 = z16;
                                                    str = file4;
                                                    mediaController = this;
                                                    i28 = i33;
                                                    bufferInfo2 = bufferInfo3;
                                                    i29 = i17;
                                                    z12 = z7;
                                                    z14 = z17;
                                                    byteBufferArr3 = byteBufferArr4;
                                                }
                                            } catch (Exception e21) {
                                                e2 = e21;
                                                file4 = str;
                                            }
                                        }
                                    }
                                }
                                file6 = str;
                                bufferInfo3 = bufferInfo2;
                                i6 = selectTrack;
                                outputSurface2 = outputSurface;
                                z3 = false;
                            } catch (Exception e22) {
                                e2 = e22;
                                file4 = str;
                                bufferInfo3 = bufferInfo2;
                                i5 = selectTrack;
                                Log.e("tmessages", e2.getMessage());
                                outputSurface2 = outputSurface;
                                i6 = i5;
                                z3 = true;
                                file6 = file4;
                                mediaExtractor2.unselectTrack(i6);
                                if (outputSurface2 != null) {
                                }
                                if (inputSurface != null) {
                                }
                                if (mediaCodec != null) {
                                }
                                if (mediaCodec2 != null) {
                                }
                                z = z3;
                                j = -1;
                                file7 = file7;
                                file4 = file6;
                                i = i;
                                if (!z) {
                                }
                                mediaExtractor2.release();
                                if (file7 != 0) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                file5 = i;
                                didWriteData(true, z);
                                cachedFile = file5;
                                Log.e("ViratPath", this.path + "");
                                Log.e("ViratPath", file5.getPath() + "");
                                Log.e("ViratPath", file4.getPath() + "");
                                return true;
                            }
                            mediaExtractor2.unselectTrack(i6);
                            if (outputSurface2 != null) {
                                outputSurface2.release();
                            }
                            if (inputSurface != null) {
                                inputSurface.release();
                            }
                            if (mediaCodec != null) {
                                mediaCodec.stop();
                                mediaCodec.release();
                            }
                            if (mediaCodec2 != null) {
                                mediaCodec2.stop();
                                mediaCodec2.release();
                            }
                        } else {
                            file6 = str;
                            bufferInfo3 = bufferInfo2;
                            z3 = false;
                        }
                        z = z3;
                        j = -1;
                        file7 = file7;
                        file4 = file6;
                        i = i;
                        if (!z) {
                        }
                        mediaExtractor2.release();
                        if (file7 != 0) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        file5 = i;
                        didWriteData(true, z);
                        cachedFile = file5;
                        Log.e("ViratPath", this.path + "");
                        Log.e("ViratPath", file5.getPath() + "");
                        Log.e("ViratPath", file4.getPath() + "");
                        return true;
                    } catch (Throwable th7) {
                        th = th7;
                        th = th;
                        mP4Builder2 = file7;
                        if (mediaExtractor2 != null) {
                        }
                        if (mP4Builder2 != null) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        throw th;
                    }
                } else if (intValue == 270) {
                    intValue = 0;
                    i4 = 90;
                    file2 = new File(mediaController.path);
                    if (file2.canRead()) {
                    }
                }
            }
            i4 = 0;
            i21 = i22;
            i22 = i21;
            file2 = new File(mediaController.path);
            if (file2.canRead()) {
            }
        } else {
            intValue = 90;
        }
        i4 = 270;
        file2 = new File(mediaController.path);
        if (file2.canRead()) {
        }
    }

    public static void copyFile(File file, File file2) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        FileChannel channel2 = new FileOutputStream(file2).getChannel();
        try {
            channel.transferTo(1L, channel.size(), channel2);
        } finally {
            if (channel != null) {
                channel.close();
            }
            if (channel2 != null) {
                channel2.close();
            }
        }
    }
}
