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
/* loaded from: classes4.dex */
public class MediaController {

    /* renamed from: a */
    public static File f25513a = null;

    /* renamed from: c */
    public static final String f25514c = "video/avc";

    /* renamed from: d */
    private static final int f25515d = 0;

    /* renamed from: e */
    private static final int f25516e = 1;

    /* renamed from: f */
    private static final int f25517f = 2;

    /* renamed from: g */
    private static final int f25518g = 3;

    /* renamed from: h */
    private static final int f25519h = 4;

    /* renamed from: i */
    private static final int f25520i = 5;

    /* renamed from: j */
    private static volatile MediaController f25521j = null;

    /* renamed from: l */
    private static final int f25522l = 640;

    /* renamed from: m */
    private static final int f25523m = 360;

    /* renamed from: n */
    private static final int f25524n = 450000;

    /* renamed from: b */
    public String f25525b;

    /* renamed from: k */
    private boolean f25526k = true;

    /* renamed from: a */
    private static boolean m44181a(int i) {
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

    public static native int convertVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3, int i4, int i5);

    /* renamed from: a */
    public static MediaController m44182a() {
        MediaController mediaController = f25521j;
        if (mediaController == null) {
            synchronized (MediaController.class) {
                mediaController = f25521j;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    f25521j = mediaController;
                }
            }
        }
        return mediaController;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static int m44180a(MediaCodecInfo mediaCodecInfo, String str) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        int i = 0;
        for (int i2 = 0; i2 < capabilitiesForType.colorFormats.length; i2++) {
            int i3 = capabilitiesForType.colorFormats[i2];
            if (m44181a(i3)) {
                if (!mediaCodecInfo.getName().equals("OMX.SEC.AVC.Encoder") || i3 != 19) {
                    return i3;
                }
                i = i3;
            }
        }
        return i;
    }

    /* renamed from: a */
    private void m44173a(boolean z, boolean z2) {
        if (this.f25526k) {
            this.f25526k = false;
        }
    }

    /* renamed from: com.iceteck.silicompressorr.videocompression.MediaController$a */
    /* loaded from: classes4.dex */
    public static class RunnableC7672a implements Runnable {

        /* renamed from: a */
        private String f25527a;

        /* renamed from: b */
        private File f25528b;

        private RunnableC7672a(String str, File file) {
            this.f25527a = str;
            this.f25528b = file;
        }

        /* renamed from: a */
        public static void m44170a(final String str, final File file) {
            new Thread(new Runnable() { // from class: com.iceteck.silicompressorr.videocompression.MediaController.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread thread = new Thread(new RunnableC7672a(str, file), "VideoConvertRunnable");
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
            MediaController.m44182a().m44172b(this.f25527a, this.f25528b);
        }
    }

    /* renamed from: a */
    public static MediaCodecInfo m44176a(String str) {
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

    /* renamed from: a */
    public void m44175a(String str, File file) {
        m44171c(str, file);
    }

    /* renamed from: c */
    private void m44171c(String str, File file) {
        RunnableC7672a.m44170a(str, file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
        if (r8 == (-1)) goto L29;
     */
    @android.annotation.TargetApi(16)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long m44179a(android.media.MediaExtractor r19, com.iceteck.silicompressorr.videocompression.C7676c r20, android.media.MediaCodec.BufferInfo r21, long r22, long r24, java.io.File r26, boolean r27) throws java.lang.Exception {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r5 = r18
            r6 = r27
            int r7 = r5.m44178a(r0, r6)
            if (r7 < 0) goto L97
            r0.selectTrack(r7)
            android.media.MediaFormat r10 = r0.getTrackFormat(r7)
            int r11 = r1.m44159a(r10, r6)
            java.lang.String r12 = "max-input-size"
            int r10 = r10.getInteger(r12)
            r12 = 0
            r14 = 0
            int r15 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r15 <= 0) goto L2e
            r0.seekTo(r3, r14)
            goto L31
        L2e:
            r0.seekTo(r12, r14)
        L31:
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocateDirect(r10)
            r15 = 0
            r16 = -1
        L38:
            if (r15 != 0) goto L93
            int r8 = r19.getSampleTrackIndex()
            if (r8 != r7) goto L87
            int r8 = r0.readSampleData(r10, r14)
            r2.size = r8
            int r8 = r2.size
            if (r8 >= 0) goto L4d
            r2.size = r14
            goto L8a
        L4d:
            r26 = r10
            long r9 = r19.getSampleTime()
            r2.presentationTimeUs = r9
            int r8 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r8 <= 0) goto L62
            r8 = -1
            int r10 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            if (r10 != 0) goto L62
            long r8 = r2.presentationTimeUs
            goto L64
        L62:
            r8 = r16
        L64:
            int r10 = (r24 > r12 ? 1 : (r24 == r12 ? 0 : -1))
            if (r10 < 0) goto L74
            long r12 = r2.presentationTimeUs
            int r10 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r10 >= 0) goto L6f
            goto L74
        L6f:
            r10 = r26
            r16 = r8
            goto L8a
        L74:
            r2.offset = r14
            int r10 = r19.getSampleFlags()
            r2.flags = r10
            r10 = r26
            r1.m44161a(r11, r10, r2, r6)
            r19.advance()
            r16 = r8
            goto L8c
        L87:
            r9 = -1
            if (r8 != r9) goto L8c
        L8a:
            r9 = 1
            goto L8d
        L8c:
            r9 = 0
        L8d:
            if (r9 == 0) goto L90
            r15 = 1
        L90:
            r12 = 0
            goto L38
        L93:
            r0.unselectTrack(r7)
            return r16
        L97:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.videocompression.MediaController.m44179a(android.media.MediaExtractor, com.iceteck.silicompressorr.videocompression.c, android.media.MediaCodec$BufferInfo, long, long, java.io.File, boolean):long");
    }

    @TargetApi(16)
    /* renamed from: a */
    private int m44178a(MediaExtractor mediaExtractor, boolean z) {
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

    /* renamed from: b */
    public boolean m44172b(String str, File file) {
        return m44174a(str, file, 0, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x03c5, code lost:
        r0 = r5;
        r16 = r15;
        r15 = r18;
        r5 = r40;
        r4 = r41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a2 A[Catch: all -> 0x0136, Exception -> 0x0666, TryCatch #5 {all -> 0x0136, blocks: (B:48:0x0121, B:62:0x015c, B:64:0x0166, B:66:0x0172, B:68:0x0176, B:70:0x017e, B:76:0x018c, B:79:0x0196, B:82:0x01a0, B:85:0x01aa, B:89:0x01b6, B:90:0x01e4, B:91:0x01eb, B:100:0x021d, B:102:0x0221, B:107:0x023d, B:109:0x0249, B:116:0x0258, B:118:0x0260, B:128:0x02a9, B:134:0x02c4, B:135:0x02cd, B:145:0x02f7, B:152:0x031e, B:154:0x032c, B:161:0x0354, B:163:0x035a, B:165:0x0360, B:167:0x0366, B:168:0x0369, B:169:0x036d, B:171:0x0374, B:172:0x0385, B:178:0x03a2, B:180:0x03ab, B:194:0x03f6, B:196:0x03fc, B:200:0x0413, B:202:0x041a, B:207:0x0428, B:216:0x043d, B:218:0x0443), top: B:393:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05c2 A[Catch: Exception -> 0x0655, all -> 0x0704, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06a3 A[Catch: Exception -> 0x06d3, all -> 0x0704, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06a8 A[Catch: Exception -> 0x06d3, all -> 0x0704, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06ad A[Catch: Exception -> 0x06d3, all -> 0x0704, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06b5 A[Catch: Exception -> 0x06d3, all -> 0x0704, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06c6 A[Catch: Exception -> 0x06d3, all -> 0x0704, TRY_LEAVE, TryCatch #12 {all -> 0x0704, blocks: (B:57:0x0144, B:59:0x014a, B:98:0x0201, B:121:0x0272, B:125:0x0292, B:129:0x02b5, B:131:0x02bb, B:141:0x02e2, B:142:0x02ef, B:148:0x0305, B:149:0x030a, B:188:0x03dc, B:204:0x0422, B:208:0x042b, B:210:0x0431, B:212:0x0436, B:221:0x044b, B:225:0x0468, B:227:0x046c, B:229:0x0472, B:231:0x0478, B:233:0x047e, B:234:0x049e, B:236:0x04ac, B:239:0x04b8, B:240:0x04c2, B:243:0x04d1, B:247:0x04da, B:250:0x04fe, B:259:0x0515, B:262:0x0533, B:264:0x0539, B:268:0x0541, B:270:0x0545, B:273:0x054e, B:275:0x0553, B:279:0x055a, B:281:0x0564, B:283:0x056a, B:284:0x057b, B:286:0x0583, B:288:0x059f, B:289:0x05b2, B:291:0x05bc, B:293:0x05c2, B:295:0x05cd, B:296:0x05d2, B:298:0x05da, B:300:0x0605, B:301:0x061d, B:302:0x061e, B:303:0x063b, B:304:0x063c, B:305:0x0654, B:322:0x0693, B:323:0x069e, B:325:0x06a3, B:327:0x06a8, B:329:0x06ad, B:331:0x06b5, B:335:0x06c6), top: B:402:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0553 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.iceteck.silicompressorr.videocompression.c] */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.iceteck.silicompressorr.videocompression.d] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.iceteck.silicompressorr.videocompression.c] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r45v33 */
    /* JADX WARN: Type inference failed for: r45v48 */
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
    @android.annotation.TargetApi(16)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m44174a(java.lang.String r48, java.io.File r49, int r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 2039
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.videocompression.MediaController.m44174a(java.lang.String, java.io.File, int, int, int):boolean");
    }

    /* renamed from: a */
    public static void m44177a(File file, File file2) throws IOException {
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
