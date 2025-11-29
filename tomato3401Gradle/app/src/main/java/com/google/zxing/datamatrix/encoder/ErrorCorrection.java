package com.google.zxing.datamatrix.encoder;

import android.support.v7.widget.helper.ItemTouchHelper;
import android.support.v8.renderscript.ScriptIntrinsicBLAS;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class ErrorCorrection {
    private static final int[] FACTOR_SETS = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] FACTORS = {new int[]{TbsListener.ErrorCode.INCR_ERROR_DETAIL, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, TbsListener.ErrorCode.TPATCH_VERSION_FAILED, 92, 254}, new int[]{28, 24, 185, TbsListener.ErrorCode.STARTDOWNLOAD_7, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 248, 116, 255, 110, 61}, new int[]{TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 138, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 12, 194, TbsListener.ErrorCode.STARTDOWNLOAD_9, 39, 245, 60, 97, 120}, new int[]{41, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, 158, 91, 61, 42, 142, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 97, 178, 100, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION}, new int[]{Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 109, Constants.ERR_WATERMARK_READ, 94, 254, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 48, 90, 188}, new int[]{15, 195, 244, 9, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 71, TbsListener.ErrorCode.STARTDOWNLOAD_9, 2, 188, TbsListener.ErrorCode.STARTDOWNLOAD_1, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 253, 79, 108, 82, 27, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 186, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2}, new int[]{52, 190, 88, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 109, 39, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 21, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 197, 251, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 21, 5, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, TbsListener.ErrorCode.RENAME_FAIL, 43, 97, 71, 96, 103, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 37, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 53, 75, 34, 249, 121, 17, 138, 110, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 141, 136, 120, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, TbsListener.ErrorCode.STARTDOWNLOAD_9, 93, 255}, new int[]{245, Constants.ERR_WATERMARKR_INFO, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, TbsListener.ErrorCode.STARTDOWNLOAD_3, 181, 102, 120, 84, 179, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, 251, 80, 182, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 184, 59, 25, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, 247, 105, 122, 2, 245, 133, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 8, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 95, 100, 9, TbsListener.ErrorCode.STARTDOWNLOAD_8, 105, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, TbsListener.ErrorCode.APK_PATH_ERROR, 69, 50, 150, TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 5, 9, 5}, new int[]{245, ScriptIntrinsicBLAS.UNIT, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 96, 32, 117, 22, TbsListener.ErrorCode.TPATCH_FAIL, 133, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.RENAME_FAIL, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 188, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 87, 191, 106, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 118, 23, 37, 90, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.UNZIP_DIR_ERROR, ScriptIntrinsicBLAS.NON_UNIT, 88, 120, 100, 66, 138, 186, TbsListener.ErrorCode.TPATCH_VERSION_FAILED, 82, 44, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 87, 187, TbsListener.ErrorCode.NEEDDOWNLOAD_8, TbsListener.ErrorCode.STARTDOWNLOAD_1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 69, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 92, 253, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 19}, new int[]{TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 9, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.TPATCH_FAIL, 12, 17, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 100, 29, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.RENAME_SUCCESS, 192, TbsListener.ErrorCode.COPY_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 150, 159, 36, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 38, 200, ScriptIntrinsicBLAS.UNIT, 54, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.NEEDDOWNLOAD_7, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 117, TbsListener.ErrorCode.APK_VERSION_ERROR, 29, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 144, TbsListener.ErrorCode.TPATCH_FAIL, 22, 150, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 117, 62, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.STARTDOWNLOAD_5, 13, 137, 245, Constants.ERR_WATERMARKR_INFO, 67, 247, 28, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 43, TbsListener.ErrorCode.APK_VERSION_ERROR, 107, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 53, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 46}, new int[]{TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 93, TbsListener.ErrorCode.STARTDOWNLOAD_10, 50, 144, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 39, 118, TbsListener.ErrorCode.APK_PATH_ERROR, 188, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 189, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 108, 196, 37, 185, 112, 134, TbsListener.ErrorCode.RENAME_SUCCESS, 245, 63, 197, 190, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 106, 185, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 64, 114, 71, TbsListener.ErrorCode.STARTDOWNLOAD_2, 44, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 6, 27, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 51, 63, 87, 10, 40, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 188, 17, TbsListener.ErrorCode.STARTDOWNLOAD_4, 31, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 4, 107, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 7, 94, TbsListener.ErrorCode.STARTDOWNLOAD_7, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 124, 86, 47, 11, TbsListener.ErrorCode.APK_INVALID}, new int[]{TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 89, 251, TbsListener.ErrorCode.NEEDDOWNLOAD_10, 159, 56, 89, 33, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 244, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 36, 73, Constants.ERR_WATERMARKR_INFO, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 136, 248, 180, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 197, 158, TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, 68, 122, 93, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 15, TbsListener.ErrorCode.STARTDOWNLOAD_1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 66, 139, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, 185, TbsListener.ErrorCode.APK_PATH_ERROR, TbsListener.ErrorCode.STARTDOWNLOAD_8, 179, 25, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 96, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.RENAME_FAIL, 136, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 181, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 59, 52, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 25, 49, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 189, 64, 54, 108, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, ScriptIntrinsicBLAS.UNIT, 63, 96, 103, 82, 186}};
    private static final int[] LOG = new int[256];
    private static final int[] ALOG = new int[255];

    /*  JADX ERROR: Failed to decode insn: 0x0092: UNKNOWN(0x20E9), method: com.google.zxing.datamatrix.encoder.ErrorCorrection.createECCBlock(java.lang.CharSequence, int, int, int):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0092: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private static java.lang.String createECCBlock(java.lang.CharSequence r11, int r12, int r13, int r14) {
        /*
            r0 = 0
            r1 = 0
            int[] r2 = com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTOR_SETS
            int r3 = r2.length
            if (r1 >= r3) goto Lf
            r2 = r2[r1]
            if (r2 != r14) goto Lc
            goto L10
            int r1 = r1 + 1
            goto L2
            r1 = -1
            if (r1 < 0) goto L89
            int[][] r2 = com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTORS
            r1 = r2[r1]
            char[] r2 = new char[r14]
            r3 = 0
            if (r3 >= r14) goto L20
            r2[r3] = r0
            int r3 = r3 + 1
            goto L19
            r3 = r12
            int r4 = r12 + r13
            if (r3 >= r4) goto L75
            int r4 = r14 + (-1)
            char r5 = r2[r4]
            r11.charAt(r3)
            r6 = move-result
            r5 = r5 ^ r6
            if (r4 <= 0) goto L57
            if (r5 == 0) goto L4e
            r6 = r1[r4]
            if (r6 == 0) goto L4e
            int r6 = r4 + (-1)
            char r6 = r2[r6]
            int[] r7 = com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG
            int[] r8 = com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG
            r9 = r8[r5]
            r10 = r1[r4]
            r8 = r8[r10]
            int r9 = r9 + r8
            int r9 = r9 % 255
            r7 = r7[r9]
            r6 = r6 ^ r7
            char r6 = (char) r6
            r2[r4] = r6
            goto L54
            int r6 = r4 + (-1)
            char r6 = r2[r6]
            r2[r4] = r6
            int r4 = r4 + (-1)
            goto L2e
            if (r5 == 0) goto L70
            r4 = r1[r0]
            if (r4 == 0) goto L70
            int[] r4 = com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG
            int[] r6 = com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG
            r5 = r6[r5]
            r7 = r1[r0]
            r6 = r6[r7]
            int r5 = r5 + r6
            int r5 = r5 % 255
            r4 = r4[r5]
            char r4 = (char) r4
            r2[r0] = r4
            goto L72
            r2[r0] = r0
            int r3 = r3 + 1
            goto L21
            char[] r11 = new char[r14]
            if (r0 >= r14) goto L84
            int r12 = r14 - r0
            int r12 = r12 + (-1)
            char r12 = r2[r12]
            r11[r0] = r12
            int r0 = r0 + 1
            goto L77
            java.lang.String.valueOf(r11)
            r11 = move-result
            return r11
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String.valueOf(r14)
            r12 = move-result
            java.lang.String r13 = "Illegal number of error correction codewords specified: "
            // decode failed: Unknown instruction: '0x0092: UNKNOWN(0x20E9)'
            r0 = 0
            double r0 = r0 * r0
            r12 = move-result
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.createECCBlock(java.lang.CharSequence, int, int, int):java.lang.String");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        	at java.util.BitSet.and(BitSet.java:916)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:714)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:790)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:406)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:204)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:138)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    static {
        /*
            r0 = 16
            int[] r1 = new int[r0]
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68} // fill-array
            com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTOR_SETS = r1
            int[][] r0 = new int[r0]
            r1 = 5
            int[] r2 = new int[r1]
            r2 = {x00ee: FILL_ARRAY_DATA  , data: [228, 48, 15, 111, 62} // fill-array
            r3 = 0
            r0[r3] = r2
            r2 = 7
            int[] r4 = new int[r2]
            r4 = {x00fc: FILL_ARRAY_DATA  , data: [23, 68, 144, 134, 240, 92, 254} // fill-array
            r5 = 1
            r0[r5] = r4
            r4 = 10
            int[] r6 = new int[r4]
            r6 = {x010e: FILL_ARRAY_DATA  , data: [28, 24, 185, 166, 223, 248, 116, 255, 110, 61} // fill-array
            r7 = 2
            r0[r7] = r6
            r6 = 11
            int[] r7 = new int[r6]
            r7 = {x0126: FILL_ARRAY_DATA  , data: [175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 120} // fill-array
            r8 = 3
            r0[r8] = r7
            r7 = 12
            int[] r8 = new int[r7]
            r8 = {x0140: FILL_ARRAY_DATA  , data: [41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242} // fill-array
            r9 = 4
            r0[r9] = r8
            r8 = 14
            int[] r9 = new int[r8]
            r9 = {x015c: FILL_ARRAY_DATA  , data: [156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185} // fill-array
            r0[r1] = r9
            r1 = 18
            int[] r1 = new int[r1]
            r1 = {x017c: FILL_ARRAY_DATA  , data: [83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188} // fill-array
            r9 = 6
            r0[r9] = r1
            r1 = 20
            int[] r1 = new int[r1]
            r1 = {x01a4: FILL_ARRAY_DATA  , data: [15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, 172} // fill-array
            r0[r2] = r1
            r1 = 24
            int[] r1 = new int[r1]
            r1 = {x01d0: FILL_ARRAY_DATA  , data: [52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193} // fill-array
            r2 = 8
            r0[r2] = r1
            r1 = 28
            int[] r1 = new int[r1]
            r1 = {x0204: FILL_ARRAY_DATA  , data: [211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, 136, 120, 151, 233, 168, 93, 255} // fill-array
            r2 = 9
            r0[r2] = r1
            r1 = 36
            int[] r1 = new int[r1]
            r1 = {x0240: FILL_ARRAY_DATA  , data: [245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112} // fill-array
            r0[r4] = r1
            r1 = 42
            int[] r1 = new int[r1]
            r1 = {x028c: FILL_ARRAY_DATA  , data: [77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5} // fill-array
            r0[r6] = r1
            r1 = 48
            int[] r1 = new int[r1]
            r1 = {x02e4: FILL_ARRAY_DATA  , data: [245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 238, 231, 205, 188, 237, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19} // fill-array
            r0[r7] = r1
            r1 = 56
            int[] r1 = new int[r1]
            r1 = {x0348: FILL_ARRAY_DATA  , data: [175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, 203, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, 107, 233, 53, 143, 46} // fill-array
            r2 = 13
            r0[r2] = r1
            r1 = 62
            int[] r1 = new int[r1]
            r1 = {x03bc: FILL_ARRAY_DATA  , data: [242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 245, 63, 197, 190, 250, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204} // fill-array
            r0[r8] = r1
            r1 = 68
            int[] r1 = new int[r1]
            r1 = {x043c: FILL_ARRAY_DATA  , data: [220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, 220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186} // fill-array
            r2 = 15
            r0[r2] = r1
            com.google.zxing.datamatrix.encoder.ErrorCorrection.FACTORS = r0
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG = r1
            r1 = 255(0xff, float:3.57E-43)
            int[] r2 = new int[r1]
            com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG = r2
            r2 = 1
        Lb6:
            if (r3 >= r1) goto Lc8
            int[] r4 = com.google.zxing.datamatrix.encoder.ErrorCorrection.ALOG
            r4[r3] = r2
            int[] r4 = com.google.zxing.datamatrix.encoder.ErrorCorrection.LOG
            r4[r2] = r3
            int r2 = r2 << r5
            if (r2 < r0) goto Lc5
            r2 = r2 ^ 301(0x12d, float:4.22E-43)
        Lc5:
            int r3 = r3 + 1
            goto Lb6
        Lc8:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.ErrorCorrection.<clinit>():void");
    }

    private static String createECCBlock(CharSequence charSequence, int i) {
        return createECCBlock(charSequence, 0, charSequence.length(), i);
    }
}
