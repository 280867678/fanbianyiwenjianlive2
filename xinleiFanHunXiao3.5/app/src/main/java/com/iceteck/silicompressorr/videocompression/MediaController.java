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
/* loaded from: classes7.dex */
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

    /* loaded from: classes7.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
        if (r8 == (-1)) goto L_0x008a;
     */
    @TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long readAndWriteTrack(MediaExtractor mediaExtractor, MP4Builder mP4Builder, MediaCodec.BufferInfo bufferInfo, long j, long j2, File file, boolean z) throws Exception {
        boolean z2;
        int selectTrack = selectTrack(mediaExtractor, z);
        if (selectTrack < 0) {
            return -1L;
        }
        mediaExtractor.selectTrack(selectTrack);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(selectTrack);
        int addTrack = mP4Builder.addTrack(trackFormat, z);
        int integer = trackFormat.getInteger("max-input-size");
        long j3 = 0;
        if (j > 0) {
            mediaExtractor.seekTo(j, 0);
        } else {
            mediaExtractor.seekTo(0L, 0);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(integer);
        boolean z3 = false;
        long j4 = -1;
        while (!z3) {
            int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
            if (sampleTrackIndex == selectTrack) {
                bufferInfo.size = mediaExtractor.readSampleData(allocateDirect, 0);
                if (bufferInfo.size < 0) {
                    bufferInfo.size = 0;
                } else {
                    bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                    long j5 = (j <= j3 || j4 != -1) ? j4 : bufferInfo.presentationTimeUs;
                    if (j2 < j3 || bufferInfo.presentationTimeUs < j2) {
                        bufferInfo.offset = 0;
                        bufferInfo.flags = mediaExtractor.getSampleFlags();
                        allocateDirect = allocateDirect;
                        mP4Builder.writeSampleData(addTrack, allocateDirect, bufferInfo, z);
                        mediaExtractor.advance();
                        j4 = j5;
                        z2 = false;
                    } else {
                        allocateDirect = allocateDirect;
                        j4 = j5;
                    }
                }
                z2 = true;
            }
            if (z2) {
                z3 = true;
            }
            j3 = 0;
        }
        mediaExtractor.unselectTrack(selectTrack);
        return j4;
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

    /* JADX WARN: Code restructure failed: missing block: B:186:0x03c4, code lost:
        r0 = r5;
        r16 = r15;
        r15 = r18;
        r5 = r40;
        r4 = r41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a1 A[Catch: all -> 0x0135, Exception -> 0x0665, TryCatch #4 {all -> 0x0135, blocks: (B:48:0x0122, B:62:0x015b, B:64:0x0165, B:66:0x0171, B:68:0x0175, B:70:0x017d, B:76:0x018b, B:79:0x0195, B:82:0x019f, B:85:0x01a9, B:89:0x01b5, B:90:0x01e3, B:91:0x01ea, B:100:0x021c, B:102:0x0220, B:107:0x023c, B:109:0x0248, B:116:0x0257, B:118:0x025f, B:128:0x02a8, B:134:0x02c3, B:135:0x02cc, B:145:0x02f6, B:152:0x031d, B:154:0x032b, B:161:0x0353, B:163:0x0359, B:165:0x035f, B:167:0x0365, B:168:0x0368, B:169:0x036c, B:171:0x0373, B:172:0x0384, B:178:0x03a1, B:180:0x03aa, B:194:0x03f5, B:196:0x03fb, B:200:0x0412, B:202:0x0419, B:207:0x0427, B:216:0x043c, B:218:0x0442), top: B:393:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05c1 A[Catch: Exception -> 0x0654, all -> 0x0703, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06a2 A[Catch: Exception -> 0x06d2, all -> 0x0703, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06a7 A[Catch: Exception -> 0x06d2, all -> 0x0703, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06ac A[Catch: Exception -> 0x06d2, all -> 0x0703, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06b4 A[Catch: Exception -> 0x06d2, all -> 0x0703, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06c5 A[Catch: Exception -> 0x06d2, all -> 0x0703, TRY_LEAVE, TryCatch #9 {all -> 0x0703, blocks: (B:57:0x0143, B:59:0x0149, B:98:0x0200, B:121:0x0271, B:125:0x0291, B:129:0x02b4, B:131:0x02ba, B:141:0x02e1, B:142:0x02ee, B:148:0x0304, B:149:0x0309, B:188:0x03db, B:204:0x0421, B:208:0x042a, B:210:0x0430, B:212:0x0435, B:221:0x044a, B:225:0x0467, B:227:0x046b, B:229:0x0471, B:231:0x0477, B:233:0x047d, B:234:0x049d, B:236:0x04ab, B:239:0x04b7, B:240:0x04c1, B:243:0x04d0, B:247:0x04d9, B:250:0x04fd, B:259:0x0514, B:262:0x0532, B:264:0x0538, B:268:0x0540, B:270:0x0544, B:273:0x054d, B:275:0x0552, B:279:0x0559, B:281:0x0563, B:283:0x0569, B:284:0x057a, B:286:0x0582, B:288:0x059e, B:289:0x05b1, B:291:0x05bb, B:293:0x05c1, B:295:0x05cc, B:296:0x05d1, B:298:0x05d9, B:300:0x0604, B:301:0x061c, B:302:0x061d, B:303:0x063a, B:304:0x063b, B:305:0x0653, B:322:0x0692, B:323:0x069d, B:325:0x06a2, B:327:0x06a7, B:329:0x06ac, B:331:0x06b4, B:335:0x06c5), top: B:400:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0552 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.iceteck.silicompressorr.videocompression.MP4Builder] */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.iceteck.silicompressorr.videocompression.Mp4Movie] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.iceteck.silicompressorr.videocompression.MP4Builder] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r45v6 */
    /* JADX WARN: Type inference failed for: r48v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r48v12 */
    /* JADX WARN: Type inference failed for: r48v18 */
    /* JADX WARN: Type inference failed for: r48v19 */
    /* JADX WARN: Type inference failed for: r50v0, types: [int] */
    /* JADX WARN: Type inference failed for: r50v10, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r50v11 */
    /* JADX WARN: Type inference failed for: r50v12 */
    /* JADX WARN: Type inference failed for: r50v13 */
    /* JADX WARN: Type inference failed for: r50v14 */
    /* JADX WARN: Type inference failed for: r50v7 */
    /* JADX WARN: Type inference failed for: r50v8 */
    /* JADX WARN: Type inference failed for: r50v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    @TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean convertVideo(String str, File file, int i, int i2, int i3) {
        int i4;
        File file2;
        File file3;
        MP4Builder mP4Builder;
        MediaExtractor mediaExtractor;
        Exception e;
        MediaExtractor mediaExtractor2;
        boolean z;
        MP4Builder mP4Builder2;
        File file4;
        MediaCodec.BufferInfo bufferInfo;
        MP4Builder createMovie;
        MediaCodec.BufferInfo bufferInfo2;
        boolean z2;
        MediaCodec mediaCodec;
        InputSurface inputSurface;
        MediaCodec mediaCodec2;
        Exception e2;
        OutputSurface outputSurface;
        int i5;
        char c;
        int i6;
        int i7;
        int i8;
        int i9;
        ByteBuffer[] byteBufferArr;
        int i10;
        ByteBuffer[] byteBufferArr2;
        ByteBuffer[] byteBufferArr3;
        boolean z3;
        boolean z4;
        ByteBuffer[] byteBufferArr4;
        boolean z5;
        int i11;
        boolean z6;
        int i12;
        int i13;
        boolean z7;
        boolean z8;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        boolean z9;
        ByteBuffer byteBuffer4;
        long j;
        MediaController mediaController = this;
        mediaController.path = str;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(mediaController.path);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(19);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        int i14 = i > 0 ? i : DEFAULT_VIDEO_WIDTH;
        int i15 = i2 > 0 ? i2 : DEFAULT_VIDEO_HEIGHT;
        int intValue = Integer.valueOf(extractMetadata3).intValue();
        int intValue2 = Integer.valueOf(extractMetadata).intValue();
        int intValue3 = Integer.valueOf(extractMetadata2).intValue();
        int i16 = i3 > 0 ? i3 : DEFAULT_VIDEO_BITRATE;
        MP4Builder file5 = new File(file, "VIDEO_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".mp4");
        if (Build.VERSION.SDK_INT >= 18 || i15 <= i14 || i14 == intValue2 || i15 == intValue3) {
            if (Build.VERSION.SDK_INT > 20) {
                if (intValue == 90) {
                    intValue = 0;
                } else if (intValue == 180) {
                    intValue = 0;
                    i4 = 180;
                    i15 = i14;
                    i14 = i15;
                    file2 = new File(mediaController.path);
                    if (file2.canRead()) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    mediaController.videoConvertFirstWrite = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i15 == 0 || i14 == 0) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    try {
                        bufferInfo = new MediaCodec.BufferInfo();
                        ?? mp4Movie = new Mp4Movie();
                        mp4Movie.setCacheFile(file5);
                        mp4Movie.setRotation(intValue);
                        mp4Movie.setSize(i15, i14);
                        createMovie = new MP4Builder().createMovie(mp4Movie);
                    } catch (Exception e3) {
                        e = e3;
                        file3 = file5;
                        str = file2;
                        mediaExtractor = null;
                        mP4Builder = null;
                    } catch (Throwable th) {
                        th = th;
                        file5 = null;
                    }
                    try {
                        mediaExtractor2 = new MediaExtractor();
                        try {
                            mediaExtractor2.setDataSource(file2.toString());
                            try {
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                    mP4Builder2 = file5;
                                    if (mediaExtractor2 != null) {
                                        mediaExtractor2.release();
                                    }
                                    if (mP4Builder2 != null) {
                                        try {
                                            mP4Builder2.finishMovie(false);
                                        } catch (Exception e4) {
                                            Log.e("tmessages", e4.getMessage());
                                        }
                                    }
                                    Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                    throw th;
                                }
                            } catch (Exception e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            i = file5;
                            str = file2;
                            file5 = createMovie;
                        } catch (Throwable th3) {
                            th = th3;
                            file5 = createMovie;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        file3 = file5;
                        str = file2;
                        mP4Builder = createMovie;
                        mediaExtractor = null;
                    } catch (Throwable th4) {
                        th = th4;
                        file5 = createMovie;
                        mediaExtractor2 = null;
                        mP4Builder2 = file5;
                        if (mediaExtractor2 != null) {
                        }
                        if (mP4Builder2 != null) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        throw th;
                    }
                    try {
                        if (i15 != intValue2) {
                            bufferInfo2 = bufferInfo;
                            i = file5;
                            str = file2;
                            file5 = createMovie;
                            z2 = false;
                        } else if (i14 != intValue3) {
                            bufferInfo2 = bufferInfo;
                            i = file5;
                            str = file2;
                            z2 = false;
                            file5 = createMovie;
                        } else {
                            i = file5;
                            File file6 = file2;
                            file5 = createMovie;
                            long readAndWriteTrack = readAndWriteTrack(mediaExtractor2, createMovie, bufferInfo, -1L, -1L, file5, false);
                            str = file6;
                            j = readAndWriteTrack != -1 ? readAndWriteTrack : -1L;
                            bufferInfo2 = bufferInfo;
                            z = false;
                            str = file6;
                            if (!z) {
                                readAndWriteTrack(mediaExtractor2, file5, bufferInfo2, j, -1L, i, true);
                            }
                            mediaExtractor2.release();
                            if (file5 != 0) {
                                try {
                                    file5.finishMovie(false);
                                } catch (Exception e8) {
                                    Log.e("tmessages", e8.getMessage());
                                }
                            }
                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            file4 = i;
                            didWriteData(true, z);
                            cachedFile = file4;
                            Log.e("ViratPath", this.path + "");
                            Log.e("ViratPath", file4.getPath() + "");
                            Log.e("ViratPath", str.getPath() + "");
                            return true;
                        }
                        int selectTrack = mediaController.selectTrack(mediaExtractor2, z2);
                        if (selectTrack >= 0) {
                            try {
                                String lowerCase = Build.MANUFACTURER.toLowerCase();
                                if (Build.VERSION.SDK_INT < 18) {
                                    try {
                                        MediaCodecInfo selectCodec = selectCodec("video/avc");
                                        int selectColorFormat = selectColorFormat(selectCodec, "video/avc");
                                        if (selectColorFormat != 0) {
                                            String name = selectCodec.getName();
                                            if (!name.contains("OMX.qcom.")) {
                                                if (name.contains("OMX.Intel.")) {
                                                    c = 2;
                                                } else if (name.equals("OMX.MTK.VIDEO.ENCODER.AVC")) {
                                                    c = 3;
                                                } else if (name.equals("OMX.SEC.AVC.Encoder")) {
                                                    c = 4;
                                                    i5 = 1;
                                                } else {
                                                    c = name.equals("OMX.TI.DUCATI1.VIDEO.H264E") ? (char) 5 : (char) 0;
                                                }
                                                i5 = 0;
                                            } else if (Build.VERSION.SDK_INT != 16 || (!lowerCase.equals("lge") && !lowerCase.equals("nokia"))) {
                                                c = 1;
                                                i5 = 0;
                                            } else {
                                                c = 1;
                                                i5 = 1;
                                            }
                                            Log.e("tmessages", "codec = " + selectCodec.getName() + " manufacturer = " + lowerCase + "device = " + Build.MODEL);
                                            i6 = selectColorFormat;
                                        } else {
                                            throw new RuntimeException("no supported color format");
                                        }
                                    } catch (Exception e9) {
                                        e2 = e9;
                                        str = str;
                                        bufferInfo2 = bufferInfo2;
                                        outputSurface = null;
                                        mediaCodec2 = null;
                                        inputSurface = null;
                                        mediaCodec = null;
                                        try {
                                            Log.e("tmessages", e2.getMessage());
                                            z = true;
                                            str = str;
                                            mediaExtractor2.unselectTrack(selectTrack);
                                            if (outputSurface != null) {
                                            }
                                            if (inputSurface != null) {
                                            }
                                            if (mediaCodec != null) {
                                            }
                                            if (mediaCodec2 != null) {
                                            }
                                            j = -1;
                                            file5 = file5;
                                            str = str;
                                            i = i;
                                            if (!z) {
                                            }
                                            mediaExtractor2.release();
                                            if (file5 != 0) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            file4 = i;
                                        } catch (Exception e10) {
                                            e = e10;
                                            mediaExtractor = mediaExtractor2;
                                            mP4Builder = file5;
                                            file3 = i;
                                            try {
                                                Log.e("tmessages", e.getMessage());
                                                if (mediaExtractor != null) {
                                                    mediaExtractor.release();
                                                }
                                                if (mP4Builder != null) {
                                                    try {
                                                        mP4Builder.finishMovie(false);
                                                    } catch (Exception e11) {
                                                        Log.e("tmessages", e11.getMessage());
                                                    }
                                                }
                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                z = true;
                                                file4 = file3;
                                                didWriteData(true, z);
                                                cachedFile = file4;
                                                Log.e("ViratPath", this.path + "");
                                                Log.e("ViratPath", file4.getPath() + "");
                                                Log.e("ViratPath", str.getPath() + "");
                                                return true;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                mediaExtractor2 = mediaExtractor;
                                                mP4Builder2 = mP4Builder;
                                                if (mediaExtractor2 != null) {
                                                }
                                                if (mP4Builder2 != null) {
                                                }
                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                throw th;
                                            }
                                        }
                                        didWriteData(true, z);
                                        cachedFile = file4;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        Log.e("ViratPath", str.getPath() + "");
                                        return true;
                                    }
                                } else {
                                    c = 0;
                                    i6 = 2130708361;
                                    i5 = 0;
                                }
                                Log.e("tmessages", "colorFormat = " + i6);
                                int i17 = i15 * i14;
                                int i18 = (i17 * 3) / 2;
                                if (c != 0) {
                                    i7 = i5;
                                    if (c == 1) {
                                        if (!lowerCase.toLowerCase().equals("lge")) {
                                            i9 = ((i17 + 2047) & (-2048)) - i17;
                                            i8 = i18 + i9;
                                        }
                                        i8 = i18;
                                        i9 = 0;
                                    } else {
                                        if (c != 5 && c == 3 && lowerCase.equals("baidu")) {
                                            i9 = (((16 - (i14 % 16)) + i14) - i14) * i15;
                                            i8 = i18 + ((i9 * 5) / 4);
                                        }
                                        i8 = i18;
                                        i9 = 0;
                                    }
                                } else if (i14 % 16 != 0) {
                                    int i19 = (((16 - (i14 % 16)) + i14) - i14) * i15;
                                    i8 = i18 + ((i19 * 5) / 4);
                                    i9 = i19;
                                    i7 = i5;
                                } else {
                                    i7 = i5;
                                    i8 = i18;
                                    i9 = 0;
                                }
                                mediaExtractor2.selectTrack(selectTrack);
                                mediaExtractor2.seekTo(0L, 0);
                                MediaFormat trackFormat = mediaExtractor2.getTrackFormat(selectTrack);
                                MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i15, i14);
                                createVideoFormat.setInteger("color-format", i6);
                                if (i16 == 0) {
                                    i16 = 921600;
                                }
                                createVideoFormat.setInteger("bitrate", i16);
                                createVideoFormat.setInteger("frame-rate", 25);
                                createVideoFormat.setInteger("i-frame-interval", 10);
                                if (Build.VERSION.SDK_INT < 18) {
                                    createVideoFormat.setInteger("stride", i15 + 32);
                                    createVideoFormat.setInteger("slice-height", i14);
                                }
                                mediaCodec2 = MediaCodec.createEncoderByType("video/avc");
                                try {
                                    mediaCodec2.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                    if (Build.VERSION.SDK_INT >= 18) {
                                        try {
                                            inputSurface = new InputSurface(mediaCodec2.createInputSurface());
                                            try {
                                                inputSurface.makeCurrent();
                                            } catch (Exception e12) {
                                                e2 = e12;
                                                str = str;
                                                bufferInfo2 = bufferInfo2;
                                                outputSurface = null;
                                                mediaCodec = null;
                                                Log.e("tmessages", e2.getMessage());
                                                z = true;
                                                str = str;
                                                mediaExtractor2.unselectTrack(selectTrack);
                                                if (outputSurface != null) {
                                                }
                                                if (inputSurface != null) {
                                                }
                                                if (mediaCodec != null) {
                                                }
                                                if (mediaCodec2 != null) {
                                                }
                                                j = -1;
                                                file5 = file5;
                                                str = str;
                                                i = i;
                                                if (!z) {
                                                }
                                                mediaExtractor2.release();
                                                if (file5 != 0) {
                                                }
                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                file4 = i;
                                                didWriteData(true, z);
                                                cachedFile = file4;
                                                Log.e("ViratPath", this.path + "");
                                                Log.e("ViratPath", file4.getPath() + "");
                                                Log.e("ViratPath", str.getPath() + "");
                                                return true;
                                            }
                                        } catch (Exception e13) {
                                            e2 = e13;
                                            str = str;
                                            bufferInfo2 = bufferInfo2;
                                            outputSurface = null;
                                            inputSurface = null;
                                            mediaCodec = null;
                                            Log.e("tmessages", e2.getMessage());
                                            z = true;
                                            str = str;
                                            mediaExtractor2.unselectTrack(selectTrack);
                                            if (outputSurface != null) {
                                            }
                                            if (inputSurface != null) {
                                            }
                                            if (mediaCodec != null) {
                                            }
                                            if (mediaCodec2 != null) {
                                            }
                                            j = -1;
                                            file5 = file5;
                                            str = str;
                                            i = i;
                                            if (!z) {
                                            }
                                            mediaExtractor2.release();
                                            if (file5 != 0) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            file4 = i;
                                            didWriteData(true, z);
                                            cachedFile = file4;
                                            Log.e("ViratPath", this.path + "");
                                            Log.e("ViratPath", file4.getPath() + "");
                                            Log.e("ViratPath", str.getPath() + "");
                                            return true;
                                        }
                                    } else {
                                        inputSurface = null;
                                    }
                                    try {
                                        mediaCodec2.start();
                                        mediaCodec = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                                        try {
                                            if (Build.VERSION.SDK_INT >= 18) {
                                                try {
                                                    outputSurface = new OutputSurface();
                                                } catch (Exception e14) {
                                                    e2 = e14;
                                                    str = str;
                                                    bufferInfo2 = bufferInfo2;
                                                    outputSurface = null;
                                                    Log.e("tmessages", e2.getMessage());
                                                    z = true;
                                                    str = str;
                                                    mediaExtractor2.unselectTrack(selectTrack);
                                                    if (outputSurface != null) {
                                                    }
                                                    if (inputSurface != null) {
                                                    }
                                                    if (mediaCodec != null) {
                                                    }
                                                    if (mediaCodec2 != null) {
                                                    }
                                                    j = -1;
                                                    file5 = file5;
                                                    str = str;
                                                    i = i;
                                                    if (!z) {
                                                    }
                                                    mediaExtractor2.release();
                                                    if (file5 != 0) {
                                                    }
                                                    Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                    file4 = i;
                                                    didWriteData(true, z);
                                                    cachedFile = file4;
                                                    Log.e("ViratPath", this.path + "");
                                                    Log.e("ViratPath", file4.getPath() + "");
                                                    Log.e("ViratPath", str.getPath() + "");
                                                    return true;
                                                }
                                            } else {
                                                outputSurface = new OutputSurface(i15, i14, i4);
                                            }
                                        } catch (Exception e15) {
                                            e2 = e15;
                                            str = str;
                                            bufferInfo2 = bufferInfo2;
                                            selectTrack = selectTrack;
                                            outputSurface = null;
                                        }
                                    } catch (Exception e16) {
                                        e2 = e16;
                                        str = str;
                                        bufferInfo2 = bufferInfo2;
                                        selectTrack = selectTrack;
                                        outputSurface = null;
                                        mediaCodec = null;
                                        Log.e("tmessages", e2.getMessage());
                                        z = true;
                                        str = str;
                                        mediaExtractor2.unselectTrack(selectTrack);
                                        if (outputSurface != null) {
                                        }
                                        if (inputSurface != null) {
                                        }
                                        if (mediaCodec != null) {
                                        }
                                        if (mediaCodec2 != null) {
                                        }
                                        j = -1;
                                        file5 = file5;
                                        str = str;
                                        i = i;
                                        if (!z) {
                                        }
                                        mediaExtractor2.release();
                                        if (file5 != 0) {
                                        }
                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                        file4 = i;
                                        didWriteData(true, z);
                                        cachedFile = file4;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        Log.e("ViratPath", str.getPath() + "");
                                        return true;
                                    }
                                    try {
                                        mediaCodec.configure(trackFormat, outputSurface.getSurface(), (MediaCrypto) null, 0);
                                        mediaCodec.start();
                                        if (Build.VERSION.SDK_INT < 21) {
                                            ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                                            ByteBuffer[] outputBuffers = mediaCodec2.getOutputBuffers();
                                            if (Build.VERSION.SDK_INT < 18) {
                                                byteBufferArr = mediaCodec2.getInputBuffers();
                                                byteBufferArr2 = outputBuffers;
                                                z3 = false;
                                                i10 = -5;
                                            } else {
                                                byteBufferArr2 = outputBuffers;
                                                z3 = false;
                                                i10 = -5;
                                                byteBufferArr = null;
                                            }
                                            byteBufferArr3 = inputBuffers;
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                            z3 = false;
                                            byteBufferArr3 = null;
                                            byteBufferArr2 = null;
                                            i10 = -5;
                                            byteBufferArr = null;
                                        }
                                        while (!z4) {
                                            if (!z3) {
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
                                                            z3 = true;
                                                        } else {
                                                            mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor2.getSampleTime(), 0);
                                                            mediaExtractor2.advance();
                                                        }
                                                    }
                                                } else if (sampleTrackIndex == -1) {
                                                    z3 = z3;
                                                    z9 = true;
                                                    if (!z9) {
                                                        z3 = z3;
                                                        int dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(2500L);
                                                        if (dequeueInputBuffer2 >= 0) {
                                                            mediaCodec.queueInputBuffer(dequeueInputBuffer2, 0, 0, 0L, 4);
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        z3 = z3;
                                                    }
                                                }
                                                z9 = false;
                                                if (!z9) {
                                                }
                                            }
                                            boolean z10 = z4;
                                            boolean z11 = true;
                                            boolean z12 = true;
                                            while (true) {
                                                if (z12 || z11) {
                                                    z12 = z12;
                                                    bufferInfo2 = bufferInfo2;
                                                    selectTrack = selectTrack;
                                                    try {
                                                        int dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo2, 2500L);
                                                        if (dequeueOutputBuffer == -1) {
                                                            byteBufferArr4 = byteBufferArr3;
                                                            i10 = i10;
                                                            i13 = i14;
                                                            i11 = -1;
                                                            z6 = z10;
                                                            byteBufferArr2 = byteBufferArr2;
                                                            i12 = i15;
                                                            z5 = false;
                                                        } else {
                                                            if (dequeueOutputBuffer == -3) {
                                                                if (Build.VERSION.SDK_INT < 21) {
                                                                    byteBufferArr2 = mediaCodec2.getOutputBuffers();
                                                                }
                                                            } else if (dequeueOutputBuffer == -2) {
                                                                MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                                                                if (i10 == -5) {
                                                                    i10 = file5.addTrack(outputFormat, false);
                                                                }
                                                            } else if (dequeueOutputBuffer >= 0) {
                                                                if (Build.VERSION.SDK_INT < 21) {
                                                                    byteBuffer = byteBufferArr2[dequeueOutputBuffer];
                                                                } else {
                                                                    byteBuffer = mediaCodec2.getOutputBuffer(dequeueOutputBuffer);
                                                                }
                                                                if (byteBuffer != null) {
                                                                    if (bufferInfo2.size > 1) {
                                                                        if ((bufferInfo2.flags & 2) == 0) {
                                                                            if (file5.writeSampleData(i10, byteBuffer, bufferInfo2, false)) {
                                                                                mediaController.didWriteData(false, false);
                                                                            }
                                                                        } else if (i10 == -5) {
                                                                            byte[] bArr = new byte[bufferInfo2.size];
                                                                            byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                                                                            byteBuffer.position(bufferInfo2.offset);
                                                                            byteBuffer.get(bArr);
                                                                            byte b = 1;
                                                                            int i20 = bufferInfo2.size - 1;
                                                                            while (i20 >= 0 && i20 > 3) {
                                                                                if (bArr[i20] == b && bArr[i20 - 1] == 0 && bArr[i20 - 2] == 0) {
                                                                                    int i21 = i20 - 3;
                                                                                    if (bArr[i21] == 0) {
                                                                                        byteBuffer3 = ByteBuffer.allocate(i21);
                                                                                        byteBuffer2 = ByteBuffer.allocate(bufferInfo2.size - i21);
                                                                                        byteBufferArr4 = byteBufferArr3;
                                                                                        byteBuffer3.put(bArr, 0, i21).position(0);
                                                                                        byteBuffer2.put(bArr, i21, bufferInfo2.size - i21).position(0);
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                i20--;
                                                                                b = 1;
                                                                                byteBufferArr3 = byteBufferArr3;
                                                                            }
                                                                            byteBufferArr4 = byteBufferArr3;
                                                                            byteBuffer3 = null;
                                                                            byteBuffer2 = null;
                                                                            i12 = i15;
                                                                            i13 = i14;
                                                                            MediaFormat createVideoFormat2 = MediaFormat.createVideoFormat("video/avc", i12, i13);
                                                                            if (!(byteBuffer3 == null || byteBuffer2 == null)) {
                                                                                createVideoFormat2.setByteBuffer("csd-0", byteBuffer3);
                                                                                createVideoFormat2.setByteBuffer("csd-1", byteBuffer2);
                                                                            }
                                                                            i10 = file5.addTrack(createVideoFormat2, false);
                                                                            z6 = (bufferInfo2.flags & 4) == 0;
                                                                            mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                            z5 = z11;
                                                                            byteBufferArr2 = byteBufferArr2;
                                                                            i11 = -1;
                                                                        }
                                                                    }
                                                                    byteBufferArr4 = byteBufferArr3;
                                                                    i12 = i15;
                                                                    i13 = i14;
                                                                    if ((bufferInfo2.flags & 4) == 0) {
                                                                    }
                                                                    mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                    z5 = z11;
                                                                    byteBufferArr2 = byteBufferArr2;
                                                                    i11 = -1;
                                                                } else {
                                                                    throw new RuntimeException("encoderOutputBuffer " + dequeueOutputBuffer + " was null");
                                                                }
                                                            } else {
                                                                throw new RuntimeException("unexpected result from encoder.dequeueOutputBuffer: " + dequeueOutputBuffer);
                                                            }
                                                            byteBufferArr4 = byteBufferArr3;
                                                            i13 = i14;
                                                            i11 = -1;
                                                            z6 = z10;
                                                            i12 = i15;
                                                            z5 = z11;
                                                        }
                                                        if (dequeueOutputBuffer != i11) {
                                                            i10 = i10;
                                                            z11 = z5;
                                                            byteBufferArr2 = byteBufferArr2;
                                                            z3 = z3;
                                                            mediaController = this;
                                                            i14 = i13;
                                                            i15 = i12;
                                                            z10 = z6;
                                                            selectTrack = selectTrack;
                                                            byteBufferArr3 = byteBufferArr4;
                                                            bufferInfo2 = bufferInfo2;
                                                            z12 = z12;
                                                        } else {
                                                            int dequeueOutputBuffer2 = mediaCodec.dequeueOutputBuffer(bufferInfo2, 2500L);
                                                            if (dequeueOutputBuffer2 == i11) {
                                                                str = str;
                                                            } else {
                                                                if (dequeueOutputBuffer2 != -3) {
                                                                    if (dequeueOutputBuffer2 == -2) {
                                                                        Log.e("tmessages", "newFormat = " + mediaCodec.getOutputFormat());
                                                                    } else if (dequeueOutputBuffer2 >= 0) {
                                                                        if (Build.VERSION.SDK_INT < 18 ? bufferInfo2.size == 0 && bufferInfo2.presentationTimeUs == 0 : bufferInfo2.size == 0) {
                                                                            z7 = false;
                                                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, z7);
                                                                            if (z7) {
                                                                                try {
                                                                                    outputSurface.awaitNewImage();
                                                                                    z8 = false;
                                                                                } catch (Exception e17) {
                                                                                    Log.e("tmessages", e17.getMessage());
                                                                                    z8 = true;
                                                                                }
                                                                                if (!z8) {
                                                                                    if (Build.VERSION.SDK_INT >= 18) {
                                                                                        outputSurface.drawImage(false);
                                                                                        inputSurface.setPresentationTime(bufferInfo2.presentationTimeUs * 1000);
                                                                                        inputSurface.swapBuffers();
                                                                                    } else {
                                                                                        int dequeueInputBuffer3 = mediaCodec2.dequeueInputBuffer(2500L);
                                                                                        if (dequeueInputBuffer3 >= 0) {
                                                                                            outputSurface.drawImage(true);
                                                                                            ByteBuffer frame = outputSurface.getFrame();
                                                                                            ByteBuffer byteBuffer5 = byteBufferArr[dequeueInputBuffer3];
                                                                                            byteBuffer5.clear();
                                                                                            str = str;
                                                                                            try {
                                                                                                convertVideoFrame(frame, byteBuffer5, i6, i12, i13, i9, i7);
                                                                                                mediaCodec2.queueInputBuffer(dequeueInputBuffer3, 0, i8, bufferInfo2.presentationTimeUs, 0);
                                                                                            } catch (Exception e18) {
                                                                                                e2 = e18;
                                                                                                Log.e("tmessages", e2.getMessage());
                                                                                                z = true;
                                                                                                str = str;
                                                                                                mediaExtractor2.unselectTrack(selectTrack);
                                                                                                if (outputSurface != null) {
                                                                                                }
                                                                                                if (inputSurface != null) {
                                                                                                }
                                                                                                if (mediaCodec != null) {
                                                                                                }
                                                                                                if (mediaCodec2 != null) {
                                                                                                }
                                                                                                j = -1;
                                                                                                file5 = file5;
                                                                                                str = str;
                                                                                                i = i;
                                                                                                if (!z) {
                                                                                                }
                                                                                                mediaExtractor2.release();
                                                                                                if (file5 != 0) {
                                                                                                }
                                                                                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                                                                                file4 = i;
                                                                                                didWriteData(true, z);
                                                                                                cachedFile = file4;
                                                                                                Log.e("ViratPath", this.path + "");
                                                                                                Log.e("ViratPath", file4.getPath() + "");
                                                                                                Log.e("ViratPath", str.getPath() + "");
                                                                                                return true;
                                                                                            }
                                                                                        } else {
                                                                                            str = str;
                                                                                            Log.e("tmessages", "input buffer not available");
                                                                                        }
                                                                                        if ((bufferInfo2.flags & 4) != 0) {
                                                                                            Log.e("tmessages", "decoder stream end");
                                                                                            if (Build.VERSION.SDK_INT >= 18) {
                                                                                                mediaCodec2.signalEndOfInputStream();
                                                                                            } else {
                                                                                                int dequeueInputBuffer4 = mediaCodec2.dequeueInputBuffer(2500L);
                                                                                                if (dequeueInputBuffer4 >= 0) {
                                                                                                    mediaCodec2.queueInputBuffer(dequeueInputBuffer4, 0, 1, bufferInfo2.presentationTimeUs, 4);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        i10 = i10;
                                                                                        selectTrack = selectTrack;
                                                                                        z11 = z5;
                                                                                        byteBufferArr2 = byteBufferArr2;
                                                                                        z3 = z3;
                                                                                        mediaController = this;
                                                                                        i14 = i13;
                                                                                        bufferInfo2 = bufferInfo2;
                                                                                        i15 = i12;
                                                                                        z10 = z6;
                                                                                        byteBufferArr3 = byteBufferArr4;
                                                                                    }
                                                                                }
                                                                            }
                                                                            str = str;
                                                                            if ((bufferInfo2.flags & 4) != 0) {
                                                                            }
                                                                            i10 = i10;
                                                                            selectTrack = selectTrack;
                                                                            z11 = z5;
                                                                            byteBufferArr2 = byteBufferArr2;
                                                                            z3 = z3;
                                                                            mediaController = this;
                                                                            i14 = i13;
                                                                            bufferInfo2 = bufferInfo2;
                                                                            i15 = i12;
                                                                            z10 = z6;
                                                                            byteBufferArr3 = byteBufferArr4;
                                                                        }
                                                                        z7 = true;
                                                                        mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, z7);
                                                                        if (z7) {
                                                                        }
                                                                        str = str;
                                                                        if ((bufferInfo2.flags & 4) != 0) {
                                                                        }
                                                                        i10 = i10;
                                                                        selectTrack = selectTrack;
                                                                        z11 = z5;
                                                                        byteBufferArr2 = byteBufferArr2;
                                                                        z3 = z3;
                                                                        mediaController = this;
                                                                        i14 = i13;
                                                                        bufferInfo2 = bufferInfo2;
                                                                        i15 = i12;
                                                                        z10 = z6;
                                                                        byteBufferArr3 = byteBufferArr4;
                                                                    } else {
                                                                        throw new RuntimeException("unexpected result from decoder.dequeueOutputBuffer: " + dequeueOutputBuffer2);
                                                                    }
                                                                }
                                                                str = str;
                                                                i10 = i10;
                                                                selectTrack = selectTrack;
                                                                z11 = z5;
                                                                byteBufferArr2 = byteBufferArr2;
                                                                z3 = z3;
                                                                mediaController = this;
                                                                i14 = i13;
                                                                bufferInfo2 = bufferInfo2;
                                                                i15 = i12;
                                                                z10 = z6;
                                                                byteBufferArr3 = byteBufferArr4;
                                                            }
                                                            z12 = false;
                                                            i10 = i10;
                                                            selectTrack = selectTrack;
                                                            z11 = z5;
                                                            byteBufferArr2 = byteBufferArr2;
                                                            z3 = z3;
                                                            mediaController = this;
                                                            i14 = i13;
                                                            bufferInfo2 = bufferInfo2;
                                                            i15 = i12;
                                                            z10 = z6;
                                                            byteBufferArr3 = byteBufferArr4;
                                                        }
                                                    } catch (Exception e19) {
                                                        e2 = e19;
                                                        str = str;
                                                    }
                                                }
                                            }
                                        }
                                        str = str;
                                        bufferInfo2 = bufferInfo2;
                                        outputSurface = outputSurface;
                                        selectTrack = selectTrack;
                                        z = false;
                                        str = str;
                                    } catch (Exception e20) {
                                        e2 = e20;
                                        str = str;
                                        Log.e("tmessages", e2.getMessage());
                                        z = true;
                                        str = str;
                                        mediaExtractor2.unselectTrack(selectTrack);
                                        if (outputSurface != null) {
                                        }
                                        if (inputSurface != null) {
                                        }
                                        if (mediaCodec != null) {
                                        }
                                        if (mediaCodec2 != null) {
                                        }
                                        j = -1;
                                        file5 = file5;
                                        str = str;
                                        i = i;
                                        if (!z) {
                                        }
                                        mediaExtractor2.release();
                                        if (file5 != 0) {
                                        }
                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                        file4 = i;
                                        didWriteData(true, z);
                                        cachedFile = file4;
                                        Log.e("ViratPath", this.path + "");
                                        Log.e("ViratPath", file4.getPath() + "");
                                        Log.e("ViratPath", str.getPath() + "");
                                        return true;
                                    }
                                } catch (Exception e21) {
                                    e2 = e21;
                                    str = str;
                                    bufferInfo2 = bufferInfo2;
                                    selectTrack = selectTrack;
                                    outputSurface = null;
                                    inputSurface = null;
                                    mediaCodec = null;
                                    Log.e("tmessages", e2.getMessage());
                                    z = true;
                                    str = str;
                                    mediaExtractor2.unselectTrack(selectTrack);
                                    if (outputSurface != null) {
                                    }
                                    if (inputSurface != null) {
                                    }
                                    if (mediaCodec != null) {
                                    }
                                    if (mediaCodec2 != null) {
                                    }
                                    j = -1;
                                    file5 = file5;
                                    str = str;
                                    i = i;
                                    if (!z) {
                                    }
                                    mediaExtractor2.release();
                                    if (file5 != 0) {
                                    }
                                    Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                    file4 = i;
                                    didWriteData(true, z);
                                    cachedFile = file4;
                                    Log.e("ViratPath", this.path + "");
                                    Log.e("ViratPath", file4.getPath() + "");
                                    Log.e("ViratPath", str.getPath() + "");
                                    return true;
                                }
                            } catch (Exception e22) {
                                e2 = e22;
                                str = str;
                                bufferInfo2 = bufferInfo2;
                                selectTrack = selectTrack;
                                outputSurface = null;
                                mediaCodec2 = null;
                            }
                            mediaExtractor2.unselectTrack(selectTrack);
                            if (outputSurface != null) {
                                outputSurface.release();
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
                            str = str;
                            bufferInfo2 = bufferInfo2;
                            z = false;
                        }
                        j = -1;
                        file5 = file5;
                        str = str;
                        i = i;
                        if (!z) {
                        }
                        mediaExtractor2.release();
                        if (file5 != 0) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        file4 = i;
                        didWriteData(true, z);
                        cachedFile = file4;
                        Log.e("ViratPath", this.path + "");
                        Log.e("ViratPath", file4.getPath() + "");
                        Log.e("ViratPath", str.getPath() + "");
                        return true;
                    } catch (Throwable th6) {
                        th = th6;
                        mP4Builder2 = file5;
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
            i15 = i14;
            i14 = i15;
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
