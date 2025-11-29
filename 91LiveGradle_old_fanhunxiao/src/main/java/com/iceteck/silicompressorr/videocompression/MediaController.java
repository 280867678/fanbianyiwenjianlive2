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
                    return i;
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

    public static class VideoConvertRunnable implements Runnable {
        private File destDirectory;
        private String videoPath;

        private VideoConvertRunnable(String str, File file) {
            this.videoPath = str;
            this.destDirectory = file;
        }

        public static void runConversion(final String str, final File file) {
            new Thread(new Runnable() {
                /* class com.iceteck.silicompressorr.videocompression.MediaController.VideoConvertRunnable.RunnableC20541 */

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

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r10 == -1) goto L_0x008b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0091 A[SYNTHETIC] */
    @TargetApi(16)
    private long readAndWriteTrack(MediaExtractor mediaExtractor, MP4Builder mP4Builder, MediaCodec.BufferInfo bufferInfo, long j, long j2, File file, boolean z) throws Exception {
        long j3;
        boolean z2;
        int selectTrack = selectTrack(mediaExtractor, z);
        long j4 = -1;
        if (selectTrack < 0) {
            return -1;
        }
        mediaExtractor.selectTrack(selectTrack);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(selectTrack);
        int addTrack = mP4Builder.addTrack(trackFormat, z);
        int integer = trackFormat.getInteger("max-input-size");
        long j5 = 0;
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i > 0) {
            mediaExtractor.seekTo(j, 0);
        } else {
            mediaExtractor.seekTo(0, 0);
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
                        if (!z2) {
                            z3 = true;
                        }
                        j5 = j3;
                        j4 = -1;
                    } else {
                        j6 = j7;
                    }
                }
            } else {
                j3 = j5;
            }
            z2 = true;
            if (!z2) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0202, code lost:
        r10 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0203, code lost:
        r26 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02e8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02e9, code lost:
        r45 = r48;
        r4 = r26;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02f0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02f1, code lost:
        r45 = r48;
        r4 = r26;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0315, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0316, code lost:
        r45 = r48;
        r4 = r26;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x03dd, code lost:
        r0 = r5;
        r16 = r15;
        r15 = r18;
        r5 = r40;
        r4 = r41;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0573, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0574, code lost:
        android.util.Log.e("tmessages", r0.getMessage());
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0676, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0678, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0679, code lost:
        r45 = r48;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0687, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x0688, code lost:
        r45 = r48;
        r4 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x068e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x068f, code lost:
        r45 = r48;
        r4 = r26;
        r26 = r3;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0697, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x0698, code lost:
        r45 = r48;
        r4 = r26;
        r26 = r3;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:321:0x06a0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x06a1, code lost:
        r45 = r48;
        r4 = r26;
        r26 = r3;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x06f4, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x0726, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:372:0x075a, code lost:
        r8.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:?, code lost:
        r13.finishMovie(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x0764, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x0765, code lost:
        android.util.Log.e("tmessages", r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:385:0x07eb, code lost:
        r14.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:389:?, code lost:
        r13.finishMovie(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:390:0x07f5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x07f6, code lost:
        android.util.Log.e("tmessages", r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0138, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0139, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01fa, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01fb, code lost:
        r45 = r48;
        r4 = r26;
        r1 = null;
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0201, code lost:
        r9 = null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:135:0x02db] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:137:0x02e4] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:150:0x030f] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:155:0x0322] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:196:0x03f4] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:59:0x0146] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:49:0x0125, B:66:0x015f] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x02a2  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02db A[SYNTHETIC, Splitter:B:135:0x02db] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x030f A[SYNTHETIC, Splitter:B:150:0x030f] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x031d  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0336 A[SYNTHETIC, Splitter:B:159:0x0336] */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0358 A[Catch:{ Exception -> 0x0687, all -> 0x0138 }] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0362 A[Catch:{ Exception -> 0x0687, all -> 0x0138 }] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x03ba A[Catch:{ Exception -> 0x0687, all -> 0x0138 }] */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03d2  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04f1  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x04f3  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x05de A[Catch:{ Exception -> 0x0676, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0678 A[ExcHandler: Exception (e java.lang.Exception), Splitter:B:196:0x03f4] */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x06c4 A[Catch:{ Exception -> 0x06f4, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x06c9 A[Catch:{ Exception -> 0x06f4, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x06ce A[Catch:{ Exception -> 0x06f4, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:337:0x06d6 A[Catch:{ Exception -> 0x06f4, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x06e7 A[Catch:{ Exception -> 0x06f4, all -> 0x0726 }] */
    /* JADX WARNING: Removed duplicated region for block: B:345:0x06fb  */
    /* JADX WARNING: Removed duplicated region for block: B:351:0x0726 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:59:0x0146] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x075a  */
    /* JADX WARNING: Removed duplicated region for block: B:374:0x075f  */
    /* JADX WARNING: Removed duplicated region for block: B:385:0x07eb  */
    /* JADX WARNING: Removed duplicated region for block: B:387:0x07f0  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0138 A[ExcHandler: all (r0v126 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r11 r13 
      PHI: (r11v20 com.iceteck.silicompressorr.videocompression.MediaController) = (r11v6 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController), (r11v0 com.iceteck.silicompressorr.videocompression.MediaController) binds: [B:203:0x040e, B:159:0x0336, B:150:0x030f, B:151:?, B:135:0x02db, B:136:?, B:137:0x02e4, B:138:?, B:66:0x015f, B:49:0x0125, B:50:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r13v16 com.iceteck.silicompressorr.videocompression.MP4Builder) = (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v14 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v17 com.iceteck.silicompressorr.videocompression.MP4Builder), (r13v17 com.iceteck.silicompressorr.videocompression.MP4Builder) binds: [B:203:0x040e, B:159:0x0336, B:150:0x030f, B:151:?, B:135:0x02db, B:136:?, B:137:0x02e4, B:138:?, B:66:0x015f, B:49:0x0125, B:50:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:49:0x0125] */
    @TargetApi(16)
    public boolean convertVideo(String str, File file, int i, int i2, int i3) {
        int i4;
        File file2;
        MediaExtractor mediaExtractor;
        MP4Builder mP4Builder;
        Throwable th;
        File file3;
        File file4;
        boolean z;
        MediaExtractor mediaExtractor2;
        Exception e;
        Throwable th2;
        File file5;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        MediaCodec.BufferInfo bufferInfo2;
        boolean z2;
        int selectTrack;
        boolean z3;
        MediaCodec mediaCodec;
        InputSurface inputSurface;
        MediaCodec mediaCodec2;
        int i5;
        OutputSurface outputSurface;
        int i6;
        OutputSurface outputSurface2;
        int i7;
        int i8;
        char c;
        int i9;
        int i10;
        int i11;
        ByteBuffer[] byteBufferArr;
        int i12;
        ByteBuffer[] byteBufferArr2;
        ByteBuffer[] byteBufferArr3;
        boolean z4;
        boolean z5;
        ByteBuffer[] byteBufferArr4;
        ByteBuffer[] byteBufferArr5;
        boolean z6;
        int i13;
        int i14;
        boolean z7;
        int i15;
        int i16;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        boolean z8;
        boolean z9;
        ByteBuffer byteBuffer4;
        int i17;
        int i18;
        char c2;
        MediaController mediaController = this;
        mediaController.path = str;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(mediaController.path);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(19);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        int i19 = i > 0 ? i : DEFAULT_VIDEO_WIDTH;
        int i20 = i2 > 0 ? i2 : 360;
        int intValue = Integer.valueOf(extractMetadata3).intValue();
        int intValue2 = Integer.valueOf(extractMetadata).intValue();
        int intValue3 = Integer.valueOf(extractMetadata2).intValue();
        int i21 = i3 > 0 ? i3 : DEFAULT_VIDEO_BITRATE;
        File file6 = new File(file, "VIDEO_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".mp4");
        if (Build.VERSION.SDK_INT >= 18 || i20 <= i19 || i19 == intValue2 || i20 == intValue3) {
            if (Build.VERSION.SDK_INT > 20) {
                if (intValue == 90) {
                    intValue = 0;
                } else if (intValue == 180) {
                    intValue = 0;
                    i4 = SubsamplingScaleImageView.ORIENTATION_180;
                    i20 = i19;
                    i19 = i20;
                    file2 = new File(mediaController.path);
                    if (file2.canRead()) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    mediaController.videoConvertFirstWrite = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i20 == 0 || i19 == 0) {
                        mediaController.didWriteData(true, true);
                        return false;
                    }
                    try {
                        MediaCodec.BufferInfo bufferInfo3 = new MediaCodec.BufferInfo();
                        Mp4Movie mp4Movie = new Mp4Movie();
                        mp4Movie.setCacheFile(file6);
                        mp4Movie.setRotation(intValue);
                        mp4Movie.setSize(i20, i19);
                        MP4Builder createMovie = new MP4Builder().createMovie(mp4Movie);
                        try {
                            mediaExtractor = new MediaExtractor();
                            try {
                                mediaExtractor.setDataSource(file2.toString());
                                if (i20 != intValue2) {
                                    bufferInfo2 = bufferInfo3;
                                    file3 = file6;
                                    file5 = file2;
                                    mP4Builder = createMovie;
                                    z2 = false;
                                } else if (i19 != intValue3) {
                                    bufferInfo2 = bufferInfo3;
                                    file3 = file6;
                                    file5 = file2;
                                    z2 = false;
                                    mP4Builder = createMovie;
                                } else {
                                    file3 = file6;
                                    file5 = file2;
                                    mP4Builder = createMovie;
                                    try {
                                        long readAndWriteTrack = readAndWriteTrack(mediaExtractor, createMovie, bufferInfo3, -1, -1, file6, false);
                                        file4 = file5;
                                        j = readAndWriteTrack != -1 ? readAndWriteTrack : -1;
                                        bufferInfo = bufferInfo3;
                                        z = false;
                                        if (!z) {
                                            readAndWriteTrack(mediaExtractor, mP4Builder, bufferInfo, j, -1, file3, true);
                                        }
                                        mediaExtractor.release();
                                        if (mP4Builder != null) {
                                            try {
                                                mP4Builder.finishMovie(false);
                                            } catch (Exception e2) {
                                                Log.e("tmessages", e2.getMessage());
                                            }
                                        }
                                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                    } catch (Exception e3) {
                                        e = e3;
                                        file4 = file5;
                                        mediaExtractor2 = mediaExtractor;
                                        try {
                                            Log.e("tmessages", e.getMessage());
                                            if (mediaExtractor2 != null) {
                                            }
                                            if (mP4Builder != null) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            z = true;
                                            didWriteData(true, z);
                                            cachedFile = file3;
                                            Log.e("ViratPath", this.path + "");
                                            Log.e("ViratPath", file3.getPath() + "");
                                            Log.e("ViratPath", file4.getPath() + "");
                                            return true;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            mediaExtractor = mediaExtractor2;
                                            if (mediaExtractor != null) {
                                            }
                                            if (mP4Builder != null) {
                                            }
                                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                    }
                                    didWriteData(true, z);
                                    cachedFile = file3;
                                    Log.e("ViratPath", this.path + "");
                                    Log.e("ViratPath", file3.getPath() + "");
                                    Log.e("ViratPath", file4.getPath() + "");
                                    return true;
                                }
                                try {
                                    selectTrack = mediaController.selectTrack(mediaExtractor, z2);
                                    if (selectTrack >= 0) {
                                        String lowerCase = Build.MANUFACTURER.toLowerCase();
                                        if (Build.VERSION.SDK_INT < 18) {
                                            MediaCodecInfo selectCodec = selectCodec(MIME_TYPE);
                                            int selectColorFormat = selectColorFormat(selectCodec, MIME_TYPE);
                                            if (selectColorFormat != 0) {
                                                String name = selectCodec.getName();
                                                if (!name.contains("OMX.qcom.")) {
                                                    if (name.contains("OMX.Intel.")) {
                                                        c2 = 2;
                                                    } else if (name.equals("OMX.MTK.VIDEO.ENCODER.AVC")) {
                                                        c2 = 3;
                                                    } else if (name.equals("OMX.SEC.AVC.Encoder")) {
                                                        c2 = 4;
                                                    } else {
                                                        c2 = name.equals("OMX.TI.DUCATI1.VIDEO.H264E") ? (char) 5 : 0;
                                                    }
                                                    i7 = 0;
                                                    Log.e("tmessages", "codec = " + selectCodec.getName() + " manufacturer = " + lowerCase + "device = " + Build.MODEL);
                                                    c = c2;
                                                    i8 = selectColorFormat;
                                                } else if (Build.VERSION.SDK_INT != 16 || (!lowerCase.equals("lge") && !lowerCase.equals("nokia"))) {
                                                    c2 = 1;
                                                    i7 = 0;
                                                    Log.e("tmessages", "codec = " + selectCodec.getName() + " manufacturer = " + lowerCase + "device = " + Build.MODEL);
                                                    c = c2;
                                                    i8 = selectColorFormat;
                                                } else {
                                                    c2 = 1;
                                                }
                                                i7 = 1;
                                                Log.e("tmessages", "codec = " + selectCodec.getName() + " manufacturer = " + lowerCase + "device = " + Build.MODEL);
                                                c = c2;
                                                i8 = selectColorFormat;
                                            } else {
                                                throw new RuntimeException("no supported color format");
                                            }
                                        } else {
                                            c = 0;
                                            i8 = 2130708361;
                                            i7 = 0;
                                        }
                                        Log.e("tmessages", "colorFormat = " + i8);
                                        int i22 = i20 * i19;
                                        int i23 = (i22 * 3) / 2;
                                        if (c != 0) {
                                            i9 = i7;
                                            if (c == 1) {
                                                if (!lowerCase.toLowerCase().equals("lge")) {
                                                    i17 = ((i22 + 2047) & -2048) - i22;
                                                    i18 = i23 + i17;
                                                }
                                                i10 = i23;
                                                i11 = 0;
                                                mediaExtractor.selectTrack(selectTrack);
                                                mediaExtractor.seekTo(0, 0);
                                                MediaFormat trackFormat = mediaExtractor.getTrackFormat(selectTrack);
                                                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MIME_TYPE, i20, i19);
                                                createVideoFormat.setInteger("color-format", i8);
                                                if (i21 == 0) {
                                                }
                                                createVideoFormat.setInteger("bitrate", i21);
                                                createVideoFormat.setInteger("frame-rate", 25);
                                                createVideoFormat.setInteger("i-frame-interval", 10);
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec2 = MediaCodec.createEncoderByType(MIME_TYPE);
                                                mediaCodec2.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec2.start();
                                                mediaCodec = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec.configure(trackFormat, outputSurface2.getSurface(), (MediaCrypto) null, 0);
                                                mediaCodec.start();
                                                if (Build.VERSION.SDK_INT >= 21) {
                                                }
                                                while (!z5) {
                                                }
                                                file4 = file5;
                                                bufferInfo = bufferInfo2;
                                                outputSurface = outputSurface2;
                                                i5 = selectTrack;
                                                z3 = false;
                                                mediaExtractor.unselectTrack(i5);
                                                if (outputSurface != null) {
                                                }
                                                if (inputSurface != null) {
                                                }
                                                if (mediaCodec != null) {
                                                }
                                                if (mediaCodec2 != null) {
                                                }
                                            } else {
                                                if (c != 5 && c == 3 && lowerCase.equals("baidu")) {
                                                    i17 = (((16 - (i19 % 16)) + i19) - i19) * i20;
                                                    i18 = i23 + ((i17 * 5) / 4);
                                                }
                                                i10 = i23;
                                                i11 = 0;
                                                mediaExtractor.selectTrack(selectTrack);
                                                mediaExtractor.seekTo(0, 0);
                                                MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(selectTrack);
                                                MediaFormat createVideoFormat2 = MediaFormat.createVideoFormat(MIME_TYPE, i20, i19);
                                                createVideoFormat2.setInteger("color-format", i8);
                                                if (i21 == 0) {
                                                }
                                                createVideoFormat2.setInteger("bitrate", i21);
                                                createVideoFormat2.setInteger("frame-rate", 25);
                                                createVideoFormat2.setInteger("i-frame-interval", 10);
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec2 = MediaCodec.createEncoderByType(MIME_TYPE);
                                                mediaCodec2.configure(createVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec2.start();
                                                mediaCodec = MediaCodec.createDecoderByType(trackFormat2.getString("mime"));
                                                if (Build.VERSION.SDK_INT < 18) {
                                                }
                                                mediaCodec.configure(trackFormat2, outputSurface2.getSurface(), (MediaCrypto) null, 0);
                                                mediaCodec.start();
                                                if (Build.VERSION.SDK_INT >= 21) {
                                                }
                                                while (!z5) {
                                                }
                                                file4 = file5;
                                                bufferInfo = bufferInfo2;
                                                outputSurface = outputSurface2;
                                                i5 = selectTrack;
                                                z3 = false;
                                                mediaExtractor.unselectTrack(i5);
                                                if (outputSurface != null) {
                                                }
                                                if (inputSurface != null) {
                                                }
                                                if (mediaCodec != null) {
                                                }
                                                if (mediaCodec2 != null) {
                                                }
                                            }
                                            i11 = i17;
                                        } else if (i19 % 16 != 0) {
                                            int i24 = (((16 - (i19 % 16)) + i19) - i19) * i20;
                                            i18 = i23 + ((i24 * 5) / 4);
                                            i11 = i24;
                                            i9 = i7;
                                        } else {
                                            i9 = i7;
                                            i10 = i23;
                                            i11 = 0;
                                            mediaExtractor.selectTrack(selectTrack);
                                            mediaExtractor.seekTo(0, 0);
                                            MediaFormat trackFormat22 = mediaExtractor.getTrackFormat(selectTrack);
                                            MediaFormat createVideoFormat22 = MediaFormat.createVideoFormat(MIME_TYPE, i20, i19);
                                            createVideoFormat22.setInteger("color-format", i8);
                                            if (i21 == 0) {
                                                i21 = 921600;
                                            }
                                            createVideoFormat22.setInteger("bitrate", i21);
                                            createVideoFormat22.setInteger("frame-rate", 25);
                                            createVideoFormat22.setInteger("i-frame-interval", 10);
                                            if (Build.VERSION.SDK_INT < 18) {
                                                createVideoFormat22.setInteger("stride", i20 + 32);
                                                createVideoFormat22.setInteger("slice-height", i19);
                                            }
                                            mediaCodec2 = MediaCodec.createEncoderByType(MIME_TYPE);
                                            mediaCodec2.configure(createVideoFormat22, (Surface) null, (MediaCrypto) null, 1);
                                            if (Build.VERSION.SDK_INT < 18) {
                                                inputSurface = new InputSurface(mediaCodec2.createInputSurface());
                                                inputSurface.makeCurrent();
                                            } else {
                                                inputSurface = null;
                                            }
                                            mediaCodec2.start();
                                            mediaCodec = MediaCodec.createDecoderByType(trackFormat22.getString("mime"));
                                            if (Build.VERSION.SDK_INT < 18) {
                                                outputSurface2 = new OutputSurface();
                                            } else {
                                                outputSurface2 = new OutputSurface(i20, i19, i4);
                                            }
                                            mediaCodec.configure(trackFormat22, outputSurface2.getSurface(), (MediaCrypto) null, 0);
                                            mediaCodec.start();
                                            if (Build.VERSION.SDK_INT >= 21) {
                                                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                                                ByteBuffer[] outputBuffers = mediaCodec2.getOutputBuffers();
                                                if (Build.VERSION.SDK_INT < 18) {
                                                    byteBufferArr = mediaCodec2.getInputBuffers();
                                                    byteBufferArr2 = outputBuffers;
                                                    z4 = false;
                                                    i12 = -5;
                                                } else {
                                                    byteBufferArr2 = outputBuffers;
                                                    z4 = false;
                                                    i12 = -5;
                                                    byteBufferArr = null;
                                                }
                                                byteBufferArr3 = inputBuffers;
                                                z5 = false;
                                            } else {
                                                z5 = false;
                                                z4 = false;
                                                byteBufferArr3 = null;
                                                byteBufferArr2 = null;
                                                i12 = -5;
                                                byteBufferArr = null;
                                            }
                                            while (!z5) {
                                                ByteBuffer[] byteBufferArr6 = byteBufferArr2;
                                                int i25 = i19;
                                                int i26 = i20;
                                                if (!z4) {
                                                    int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
                                                    if (sampleTrackIndex == selectTrack) {
                                                        int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(2500);
                                                        if (dequeueInputBuffer >= 0) {
                                                            if (Build.VERSION.SDK_INT < 21) {
                                                                byteBuffer4 = byteBufferArr3[dequeueInputBuffer];
                                                            } else {
                                                                byteBuffer4 = mediaCodec.getInputBuffer(dequeueInputBuffer);
                                                            }
                                                            int readSampleData = mediaExtractor.readSampleData(byteBuffer4, 0);
                                                            if (readSampleData < 0) {
                                                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0, 4);
                                                                z4 = true;
                                                            } else {
                                                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                                                                mediaExtractor.advance();
                                                            }
                                                        }
                                                    } else if (sampleTrackIndex == -1) {
                                                        z8 = z4;
                                                        z9 = true;
                                                        if (!z9) {
                                                            z4 = z8;
                                                            int dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(2500);
                                                            if (dequeueInputBuffer2 >= 0) {
                                                                mediaCodec.queueInputBuffer(dequeueInputBuffer2, 0, 0, 0, 4);
                                                                z4 = true;
                                                            }
                                                        } else {
                                                            z4 = z8;
                                                        }
                                                    }
                                                    z8 = z4;
                                                    z9 = false;
                                                    if (!z9) {
                                                    }
                                                }
                                                boolean z10 = z5;
                                                int i27 = i12;
                                                boolean z11 = true;
                                                boolean z12 = true;
                                                while (true) {
                                                    if (!z12 && !z11) {
                                                        break;
                                                    }
                                                    boolean z13 = z12;
                                                    bufferInfo = bufferInfo2;
                                                    i6 = selectTrack;
                                                    int dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 2500);
                                                    if (dequeueOutputBuffer == -1) {
                                                        byteBufferArr4 = byteBufferArr3;
                                                        i14 = i27;
                                                        i16 = i25;
                                                        i13 = -1;
                                                        z7 = z10;
                                                        byteBufferArr5 = byteBufferArr6;
                                                        i15 = i26;
                                                        z6 = false;
                                                    } else {
                                                        if (dequeueOutputBuffer == -3) {
                                                            if (Build.VERSION.SDK_INT < 21) {
                                                                byteBufferArr6 = mediaCodec2.getOutputBuffers();
                                                            }
                                                        } else if (dequeueOutputBuffer == -2) {
                                                            MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                                                            if (i27 == -5) {
                                                                i27 = mP4Builder.addTrack(outputFormat, false);
                                                            }
                                                        } else if (dequeueOutputBuffer >= 0) {
                                                            if (Build.VERSION.SDK_INT < 21) {
                                                                byteBuffer = byteBufferArr6[dequeueOutputBuffer];
                                                            } else {
                                                                byteBuffer = mediaCodec2.getOutputBuffer(dequeueOutputBuffer);
                                                            }
                                                            if (byteBuffer != null) {
                                                                if (bufferInfo.size > 1) {
                                                                    if ((bufferInfo.flags & 2) == 0) {
                                                                        if (mP4Builder.writeSampleData(i27, byteBuffer, bufferInfo, false)) {
                                                                            mediaController.didWriteData(false, false);
                                                                        }
                                                                    } else if (i27 == -5) {
                                                                        byte[] bArr = new byte[bufferInfo.size];
                                                                        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                                        byteBuffer.position(bufferInfo.offset);
                                                                        byteBuffer.get(bArr);
                                                                        byte b = 1;
                                                                        int i28 = bufferInfo.size - 1;
                                                                        while (true) {
                                                                            if (i28 < 0 || i28 <= 3) {
                                                                                byteBufferArr4 = byteBufferArr3;
                                                                                byteBuffer3 = null;
                                                                                byteBuffer2 = null;
                                                                            } else {
                                                                                if (bArr[i28] == b && bArr[i28 - 1] == 0 && bArr[i28 - 2] == 0) {
                                                                                    int i29 = i28 - 3;
                                                                                    if (bArr[i29] == 0) {
                                                                                        byteBuffer3 = ByteBuffer.allocate(i29);
                                                                                        byteBuffer2 = ByteBuffer.allocate(bufferInfo.size - i29);
                                                                                        byteBufferArr4 = byteBufferArr3;
                                                                                        byteBuffer3.put(bArr, 0, i29).position(0);
                                                                                        byteBuffer2.put(bArr, i29, bufferInfo.size - i29).position(0);
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                i28--;
                                                                                b = 1;
                                                                                byteBufferArr3 = byteBufferArr3;
                                                                            }
                                                                        }
                                                                        byteBufferArr4 = byteBufferArr3;
                                                                        byteBuffer3 = null;
                                                                        byteBuffer2 = null;
                                                                        i15 = i26;
                                                                        i16 = i25;
                                                                        MediaFormat createVideoFormat3 = MediaFormat.createVideoFormat(MIME_TYPE, i15, i16);
                                                                        if (!(byteBuffer3 == null || byteBuffer2 == null)) {
                                                                            createVideoFormat3.setByteBuffer("csd-0", byteBuffer3);
                                                                            createVideoFormat3.setByteBuffer("csd-1", byteBuffer2);
                                                                        }
                                                                        i27 = mP4Builder.addTrack(createVideoFormat3, false);
                                                                        z7 = (bufferInfo.flags & 4) == 0;
                                                                        mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                        i14 = i27;
                                                                        z6 = z11;
                                                                        byteBufferArr5 = byteBufferArr6;
                                                                        i13 = -1;
                                                                    }
                                                                }
                                                                byteBufferArr4 = byteBufferArr3;
                                                                i15 = i26;
                                                                i16 = i25;
                                                                if ((bufferInfo.flags & 4) == 0) {
                                                                }
                                                                mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                i14 = i27;
                                                                z6 = z11;
                                                                byteBufferArr5 = byteBufferArr6;
                                                                i13 = -1;
                                                            } else {
                                                                throw new RuntimeException("encoderOutputBuffer " + dequeueOutputBuffer + " was null");
                                                            }
                                                        } else {
                                                            throw new RuntimeException("unexpected result from encoder.dequeueOutputBuffer: " + dequeueOutputBuffer);
                                                        }
                                                        byteBufferArr4 = byteBufferArr3;
                                                        i14 = i27;
                                                        i16 = i25;
                                                        i13 = -1;
                                                        z7 = z10;
                                                        byteBufferArr5 = byteBufferArr6;
                                                        i15 = i26;
                                                        z6 = z11;
                                                    }
                                                    if (dequeueOutputBuffer != i13) {
                                                        i27 = i14;
                                                        z11 = z6;
                                                        byteBufferArr6 = byteBufferArr5;
                                                        z4 = z4;
                                                        mediaController = this;
                                                        i25 = i16;
                                                        i26 = i15;
                                                        z10 = z7;
                                                        selectTrack = i6;
                                                        byteBufferArr3 = byteBufferArr4;
                                                        bufferInfo2 = bufferInfo;
                                                        z12 = z13;
                                                    } else {
                                                        int dequeueOutputBuffer2 = mediaCodec.dequeueOutputBuffer(bufferInfo, 2500);
                                                        if (dequeueOutputBuffer2 == i13) {
                                                            file4 = file5;
                                                        } else {
                                                            if (dequeueOutputBuffer2 != -3) {
                                                                if (dequeueOutputBuffer2 == -2) {
                                                                    Log.e("tmessages", "newFormat = " + mediaCodec.getOutputFormat());
                                                                } else if (dequeueOutputBuffer2 >= 0) {
                                                                    boolean z14 = Build.VERSION.SDK_INT < 18 ? !(bufferInfo.size == 0 && bufferInfo.presentationTimeUs == 0) : bufferInfo.size != 0;
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, z14);
                                                                    if (z14) {
                                                                        outputSurface2.awaitNewImage();
                                                                        boolean z15 = false;
                                                                        if (!z15) {
                                                                            if (Build.VERSION.SDK_INT >= 18) {
                                                                                outputSurface2.drawImage(false);
                                                                                inputSurface.setPresentationTime(bufferInfo.presentationTimeUs * 1000);
                                                                                inputSurface.swapBuffers();
                                                                            } else {
                                                                                int dequeueInputBuffer3 = mediaCodec2.dequeueInputBuffer(2500);
                                                                                if (dequeueInputBuffer3 >= 0) {
                                                                                    outputSurface2.drawImage(true);
                                                                                    ByteBuffer frame = outputSurface2.getFrame();
                                                                                    ByteBuffer byteBuffer5 = byteBufferArr[dequeueInputBuffer3];
                                                                                    byteBuffer5.clear();
                                                                                    file4 = file5;
                                                                                    convertVideoFrame(frame, byteBuffer5, i8, i15, i16, i11, i9);
                                                                                    mediaCodec2.queueInputBuffer(dequeueInputBuffer3, 0, i10, bufferInfo.presentationTimeUs, 0);
                                                                                } else {
                                                                                    file4 = file5;
                                                                                    Log.e("tmessages", "input buffer not available");
                                                                                }
                                                                                if ((bufferInfo.flags & 4) != 0) {
                                                                                    Log.e("tmessages", "decoder stream end");
                                                                                    if (Build.VERSION.SDK_INT >= 18) {
                                                                                        mediaCodec2.signalEndOfInputStream();
                                                                                    } else {
                                                                                        int dequeueInputBuffer4 = mediaCodec2.dequeueInputBuffer(2500);
                                                                                        if (dequeueInputBuffer4 >= 0) {
                                                                                            mediaCodec2.queueInputBuffer(dequeueInputBuffer4, 0, 1, bufferInfo.presentationTimeUs, 4);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i27 = i14;
                                                                                selectTrack = i6;
                                                                                z11 = z6;
                                                                                byteBufferArr6 = byteBufferArr5;
                                                                                z4 = z4;
                                                                                file5 = file4;
                                                                                mediaController = this;
                                                                                i25 = i16;
                                                                                bufferInfo2 = bufferInfo;
                                                                                i26 = i15;
                                                                                z10 = z7;
                                                                                z12 = z13;
                                                                                byteBufferArr3 = byteBufferArr4;
                                                                            }
                                                                        }
                                                                    }
                                                                    file4 = file5;
                                                                    if ((bufferInfo.flags & 4) != 0) {
                                                                    }
                                                                    i27 = i14;
                                                                    selectTrack = i6;
                                                                    z11 = z6;
                                                                    byteBufferArr6 = byteBufferArr5;
                                                                    z4 = z4;
                                                                    file5 = file4;
                                                                    mediaController = this;
                                                                    i25 = i16;
                                                                    bufferInfo2 = bufferInfo;
                                                                    i26 = i15;
                                                                    z10 = z7;
                                                                    z12 = z13;
                                                                    byteBufferArr3 = byteBufferArr4;
                                                                } else {
                                                                    throw new RuntimeException("unexpected result from decoder.dequeueOutputBuffer: " + dequeueOutputBuffer2);
                                                                }
                                                            }
                                                            file4 = file5;
                                                            i27 = i14;
                                                            selectTrack = i6;
                                                            z11 = z6;
                                                            byteBufferArr6 = byteBufferArr5;
                                                            z4 = z4;
                                                            file5 = file4;
                                                            mediaController = this;
                                                            i25 = i16;
                                                            bufferInfo2 = bufferInfo;
                                                            i26 = i15;
                                                            z10 = z7;
                                                            z12 = z13;
                                                            byteBufferArr3 = byteBufferArr4;
                                                        }
                                                        z13 = false;
                                                        i27 = i14;
                                                        selectTrack = i6;
                                                        z11 = z6;
                                                        byteBufferArr6 = byteBufferArr5;
                                                        z4 = z4;
                                                        file5 = file4;
                                                        mediaController = this;
                                                        i25 = i16;
                                                        bufferInfo2 = bufferInfo;
                                                        i26 = i15;
                                                        z10 = z7;
                                                        z12 = z13;
                                                        byteBufferArr3 = byteBufferArr4;
                                                    }
                                                }
                                            }
                                            file4 = file5;
                                            bufferInfo = bufferInfo2;
                                            outputSurface = outputSurface2;
                                            i5 = selectTrack;
                                            z3 = false;
                                            mediaExtractor.unselectTrack(i5);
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
                                        }
                                        i10 = i18;
                                        mediaExtractor.selectTrack(selectTrack);
                                        mediaExtractor.seekTo(0, 0);
                                        MediaFormat trackFormat222 = mediaExtractor.getTrackFormat(selectTrack);
                                        MediaFormat createVideoFormat222 = MediaFormat.createVideoFormat(MIME_TYPE, i20, i19);
                                        createVideoFormat222.setInteger("color-format", i8);
                                        if (i21 == 0) {
                                        }
                                        createVideoFormat222.setInteger("bitrate", i21);
                                        createVideoFormat222.setInteger("frame-rate", 25);
                                        createVideoFormat222.setInteger("i-frame-interval", 10);
                                        if (Build.VERSION.SDK_INT < 18) {
                                        }
                                        mediaCodec2 = MediaCodec.createEncoderByType(MIME_TYPE);
                                        mediaCodec2.configure(createVideoFormat222, (Surface) null, (MediaCrypto) null, 1);
                                        if (Build.VERSION.SDK_INT < 18) {
                                        }
                                        mediaCodec2.start();
                                        mediaCodec = MediaCodec.createDecoderByType(trackFormat222.getString("mime"));
                                        if (Build.VERSION.SDK_INT < 18) {
                                        }
                                        mediaCodec.configure(trackFormat222, outputSurface2.getSurface(), (MediaCrypto) null, 0);
                                        mediaCodec.start();
                                        if (Build.VERSION.SDK_INT >= 21) {
                                        }
                                        while (!z5) {
                                        }
                                        file4 = file5;
                                        bufferInfo = bufferInfo2;
                                        outputSurface = outputSurface2;
                                        i5 = selectTrack;
                                        z3 = false;
                                        mediaExtractor.unselectTrack(i5);
                                        if (outputSurface != null) {
                                        }
                                        if (inputSurface != null) {
                                        }
                                        if (mediaCodec != null) {
                                        }
                                        if (mediaCodec2 != null) {
                                        }
                                    } else {
                                        file4 = file5;
                                        bufferInfo = bufferInfo2;
                                        z3 = false;
                                    }
                                } catch (Exception e4) {
                                    Exception e5 = e4;
                                    file4 = file5;
                                    bufferInfo = bufferInfo2;
                                    i6 = selectTrack;
                                    outputSurface2 = null;
                                    mediaCodec2 = null;
                                    inputSurface = null;
                                    mediaCodec = null;
                                    Log.e("tmessages", e5.getMessage());
                                    outputSurface = outputSurface2;
                                    i5 = i6;
                                    z3 = true;
                                    mediaExtractor.unselectTrack(i5);
                                    if (outputSurface != null) {
                                    }
                                    if (inputSurface != null) {
                                    }
                                    if (mediaCodec != null) {
                                    }
                                    if (mediaCodec2 != null) {
                                    }
                                    z = z3;
                                    j = -1;
                                    if (!z) {
                                    }
                                    mediaExtractor.release();
                                    if (mP4Builder != null) {
                                    }
                                    Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                    didWriteData(true, z);
                                    cachedFile = file3;
                                    Log.e("ViratPath", this.path + "");
                                    Log.e("ViratPath", file3.getPath() + "");
                                    Log.e("ViratPath", file4.getPath() + "");
                                    return true;
                                } catch (Throwable th5) {
                                }
                                z = z3;
                                j = -1;
                                if (!z) {
                                }
                                mediaExtractor.release();
                                if (mP4Builder != null) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            } catch (Exception e6) {
                                e = e6;
                                file3 = file6;
                                file4 = file2;
                                mP4Builder = createMovie;
                                mediaExtractor2 = mediaExtractor;
                                Log.e("tmessages", e.getMessage());
                                if (mediaExtractor2 != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                z = true;
                                didWriteData(true, z);
                                cachedFile = file3;
                                Log.e("ViratPath", this.path + "");
                                Log.e("ViratPath", file3.getPath() + "");
                                Log.e("ViratPath", file4.getPath() + "");
                                return true;
                            } catch (Throwable th6) {
                                th2 = th6;
                                mP4Builder = createMovie;
                                th = th2;
                                if (mediaExtractor != null) {
                                }
                                if (mP4Builder != null) {
                                }
                                Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                                throw th;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            file3 = file6;
                            file4 = file2;
                            mP4Builder = createMovie;
                            mediaExtractor2 = null;
                            Log.e("tmessages", e.getMessage());
                            if (mediaExtractor2 != null) {
                            }
                            if (mP4Builder != null) {
                            }
                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            z = true;
                            didWriteData(true, z);
                            cachedFile = file3;
                            Log.e("ViratPath", this.path + "");
                            Log.e("ViratPath", file3.getPath() + "");
                            Log.e("ViratPath", file4.getPath() + "");
                            return true;
                        } catch (Throwable th7) {
                            th2 = th7;
                            mP4Builder = createMovie;
                            mediaExtractor = null;
                            th = th2;
                            if (mediaExtractor != null) {
                            }
                            if (mP4Builder != null) {
                            }
                            Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                            throw th;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        file3 = file6;
                        file4 = file2;
                        mediaExtractor2 = null;
                        mP4Builder = null;
                        Log.e("tmessages", e.getMessage());
                        if (mediaExtractor2 != null) {
                        }
                        if (mP4Builder != null) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        z = true;
                        didWriteData(true, z);
                        cachedFile = file3;
                        Log.e("ViratPath", this.path + "");
                        Log.e("ViratPath", file3.getPath() + "");
                        Log.e("ViratPath", file4.getPath() + "");
                        return true;
                    } catch (Throwable th8) {
                        th2 = th8;
                        mP4Builder = null;
                        mediaExtractor = null;
                        th = th2;
                        if (mediaExtractor != null) {
                        }
                        if (mP4Builder != null) {
                        }
                        Log.i("tmessages", "time = " + (System.currentTimeMillis() - currentTimeMillis));
                        throw th;
                    }
                    didWriteData(true, z);
                    cachedFile = file3;
                    Log.e("ViratPath", this.path + "");
                    Log.e("ViratPath", file3.getPath() + "");
                    Log.e("ViratPath", file4.getPath() + "");
                    return true;
                } else if (intValue == 270) {
                    intValue = 0;
                    i4 = 90;
                    file2 = new File(mediaController.path);
                    if (file2.canRead()) {
                    }
                }
            }
            i4 = 0;
            i20 = i19;
            i19 = i20;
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
            channel.transferTo(1, channel.size(), channel2);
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
