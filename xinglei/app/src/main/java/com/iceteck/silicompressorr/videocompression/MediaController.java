package com.iceteck.silicompressorr.videocompression;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

@SuppressLint({"NewApi"})
/* loaded from: classes6.dex */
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

    /* loaded from: classes6.dex */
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
    @android.annotation.TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long readAndWriteTrack(android.media.MediaExtractor r19, com.iceteck.silicompressorr.videocompression.MP4Builder r20, android.media.MediaCodec.BufferInfo r21, long r22, long r24, java.io.File r26, boolean r27) throws java.lang.Exception {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r5 = r18
            r6 = r27
            int r7 = r5.selectTrack(r0, r6)
            if (r7 < 0) goto L_0x0097
            r0.selectTrack(r7)
            android.media.MediaFormat r10 = r0.getTrackFormat(r7)
            int r11 = r1.addTrack(r10, r6)
            java.lang.String r12 = "max-input-size"
            int r10 = r10.getInteger(r12)
            r12 = 0
            r14 = 0
            int r15 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r15 <= 0) goto L_0x002e
            r0.seekTo(r3, r14)
            goto L_0x0031
        L_0x002e:
            r0.seekTo(r12, r14)
        L_0x0031:
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocateDirect(r10)
            r15 = 0
            r16 = -1
        L_0x0038:
            if (r15 != 0) goto L_0x0093
            int r8 = r19.getSampleTrackIndex()
            if (r8 != r7) goto L_0x0087
            int r8 = r0.readSampleData(r10, r14)
            r2.size = r8
            int r8 = r2.size
            if (r8 >= 0) goto L_0x004d
            r2.size = r14
            goto L_0x008a
        L_0x004d:
            r26 = r10
            long r9 = r19.getSampleTime()
            r2.presentationTimeUs = r9
            int r8 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r8 <= 0) goto L_0x0062
            r8 = -1
            int r10 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            if (r10 != 0) goto L_0x0062
            long r8 = r2.presentationTimeUs
            goto L_0x0064
        L_0x0062:
            r8 = r16
        L_0x0064:
            int r10 = (r24 > r12 ? 1 : (r24 == r12 ? 0 : -1))
            if (r10 < 0) goto L_0x0074
            long r12 = r2.presentationTimeUs
            int r10 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r10 >= 0) goto L_0x006f
            goto L_0x0074
        L_0x006f:
            r10 = r26
            r16 = r8
            goto L_0x008a
        L_0x0074:
            r2.offset = r14
            int r10 = r19.getSampleFlags()
            r2.flags = r10
            r10 = r26
            r1.writeSampleData(r11, r10, r2, r6)
            r19.advance()
            r16 = r8
            goto L_0x008c
        L_0x0087:
            r9 = -1
            if (r8 != r9) goto L_0x008c
        L_0x008a:
            r9 = 1
            goto L_0x008d
        L_0x008c:
            r9 = 0
        L_0x008d:
            if (r9 == 0) goto L_0x0090
            r15 = 1
        L_0x0090:
            r12 = 0
            goto L_0x0038
        L_0x0093:
            r0.unselectTrack(r7)
            return r16
        L_0x0097:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.videocompression.MediaController.readAndWriteTrack(android.media.MediaExtractor, com.iceteck.silicompressorr.videocompression.MP4Builder, android.media.MediaCodec$BufferInfo, long, long, java.io.File, boolean):long");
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
    @android.annotation.TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean convertVideo(java.lang.String r48, java.io.File r49, int r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 2038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.videocompression.MediaController.convertVideo(java.lang.String, java.io.File, int, int, int):boolean");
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
