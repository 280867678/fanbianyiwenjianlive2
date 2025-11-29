package com.google.zxing.pdf417.encoder;

import android.support.constraint.solver.widgets.Optimizer;
import android.support.v4.view.InputDeviceCompat;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.support.v8.renderscript.ScriptIntrinsicBLAS;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.tomatolive.library.utils.ConstantUtils;
import io.agora.rtc.Constants;
import jp.wasabeef.glide.transformations.BuildConfig;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 755, 599, 524, 801, ScriptIntrinsicBLAS.UNIT, 295, 116, 442, 428, 295, 42, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 65}, new int[]{361, 575, 922, 525, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 586, 640, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, Optimizer.OPTIMIZATION_STANDARD, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 593, 800, 571, 320, 803, 133, TbsListener.ErrorCode.RENAME_FAIL, 390, 685, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 63, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, 610, 287, 107, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 733, 877, 381, 612, 723, 476, 462, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 430, 609, 858, 822, 543, 376, 511, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 535, 517, 352, 605, 158, 651, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 488, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, 648, 733, 717, 83, TbsListener.ErrorCode.INFO_DISABLE_X5, 97, ConstantUtils.PK_TYPE_PK_PROCESSING, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, 822, 93, TbsListener.ErrorCode.INCR_UPDATE_FAIL, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 928, 244, 583, 620, 246, TbsListener.ErrorCode.NEEDDOWNLOAD_9, 447, 631, 292, ConstantUtils.REQUEST_CAMERA, 490, TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, 193, TbsListener.ErrorCode.RENAME_EXCEPTION, Constants.ERR_WATERMARK_READ, 186, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 287, 192, 775, ConstantUtils.PK_TYPE_INVITE, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 40, 379, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 463, 646, 776, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 491, 297, 763, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, 732, 95, 270, 447, 90, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT, 48, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 726, 600, 269, 375, 898, 845, 454, 354, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 814, 587, 804, 34, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, TbsListener.ErrorCode.APK_INVALID, 82, 586, 708, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 905, 786, 138, 720, 858, 194, 311, 913, 275, 190, 375, 850, 438, 733, 194, ConstantUtils.PK_TYPE_PK_PROCESSING, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, ConstantUtils.PK_TYPE_PK_PROCESSING, 828, 757, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 814, 919, 89, 68, 569, 11, TbsListener.ErrorCode.APK_INVALID, 796, 605, 540, 913, 801, 700, 799, 137, 439, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 592, 668, 353, 859, 370, 694, TbsListener.ErrorCode.THROWABLE_INITX5CORE, TbsListener.ErrorCode.TPATCH_VERSION_FAILED, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 257, 284, 549, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 884, 315, 70, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 793, 490, 274, 877, TbsListener.ErrorCode.STARTDOWNLOAD_3, 749, 812, 684, 461, 334, 376, 849, 521, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, 291, 803, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 19, 358, 399, ConstantUtils.REQUEST_CAMERA, 103, 511, 51, 8, 517, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, ConstantUtils.MSG_TYPE_OTHER, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, ConstantUtils.MSG_TYPE_ADDRESS, 743, BuildConfig.VERSION_CODE, 655, 903, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 49, 802, 580, 355, 588, 188, 462, 10, 134, 628, 320, 479, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 739, 71, Optimizer.OPTIMIZATION_STANDARD, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 374, 601, 192, 605, 142, 673, 687, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 722, 384, TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 607, 640, 455, 193, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, TbsListener.ErrorCode.RENAME_FAIL, 773, 434, 421, 726, 528, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS, 118, 49, 795, 32, 144, 500, TbsListener.ErrorCode.TPATCH_FAIL, 836, 394, ConstantUtils.PK_TYPE_PK_PROCESSING, 566, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, 609, 441, 180, 791, 893, 754, 605, 383, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 749, 760, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, 609, 829, 189, 20, TbsListener.ErrorCode.STARTDOWNLOAD_8, 29, 872, 449, 83, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 41, 656, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 579, 481, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, TbsListener.ErrorCode.INFO_DISABLE_X5, 251, 688, 95, 497, 555, 642, 543, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, 35, 599, 428, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 914, 299, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 643, 294, 871, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 88, 87, 193, 352, 781, 846, 75, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 520, 435, 543, TbsListener.ErrorCode.APK_VERSION_ERROR, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 390, 644, 102, 476, 499, ConstantUtils.MSG_TYPE_ADDRESS, 632, 545, 37, 858, 916, 552, 41, 542, ConstantUtils.MSG_TYPE_OTHER, 122, 272, 383, 800, 485, 98, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 472, 761, 107, 784, 860, 658, 741, ConstantUtils.MSG_TYPE_ADDRESS, TbsListener.ErrorCode.APK_INVALID, 681, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, InputDeviceCompat.SOURCE_DPAD, 192, 516, 258, TbsListener.ErrorCode.TPATCH_VERSION_FAILED, 518, 794, 395, 768, 848, 51, 610, 384, TbsListener.ErrorCode.STARTDOWNLOAD_9, 190, 826, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 596, 786, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, 570, 381, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, 641, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 429, 531, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, 676, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 89, TbsListener.ErrorCode.STARTDOWNLOAD_9, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 40, 708, 575, TbsListener.ErrorCode.STARTDOWNLOAD_3, 864, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 65, 861, 841, 512, TbsListener.ErrorCode.STARTDOWNLOAD_5, 477, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT, 729, 771, 95, 248, 361, 578, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_03, 856, 797, ConstantUtils.MSG_TYPE_OTHER, 51, 684, 466, 533, 820, 669, 45, 902, 452, TbsListener.ErrorCode.STARTDOWNLOAD_8, 342, 244, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PAUSED, 472, 420, 245, 288, 594, 394, 511, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 589, 777, 699, 688, 43, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 842, 383, 721, 521, 560, 644, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_ERROR, 559, 62, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 873, 663, 713, 159, 672, 729, 624, 59, 193, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, 158, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 563, 564, 343, 693, 109, 608, 563, 365, 181, 772, 677, 310, 248, 353, 708, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 579, 870, 617, 841, 632, 860, ConstantUtils.MSG_TYPE_OTHER, 536, 35, 777, 618, 586, 424, 833, 77, 597, 346, 269, 757, 632, 695, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 331, 247, 184, 45, 787, 680, 18, 66, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, 369, 54, 492, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, 300, 892, 827, 141, 537, 381, 662, InputDeviceCompat.SOURCE_DPAD, 56, 252, 341, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 797, 838, 837, 720, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, 425, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 548, 249, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 881, 699, 535, 673, 782, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 815, 905, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, 843, 922, ConstantUtils.PK_TYPE_PK_ENDING, 73, 469, 791, 660, TbsListener.ErrorCode.STARTDOWNLOAD_3, 498, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 422, 907, 817, 187, 62, 16, 425, 535, 336, 286, 437, 375, 273, 610, 296, 183, 923, 116, 667, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 5, 39, 923, 311, 424, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 749, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, 656, 447, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 616, 464, 190, 531, 297, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 762, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 533, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON, 877, 669, 141, 919, 45, 780, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, TbsListener.ErrorCode.STARTDOWNLOAD_5, 332, 899, TbsListener.ErrorCode.STARTDOWNLOAD_6, 726, 600, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 498, 655, 357, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 768, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 849, 647, 63, 310, 863, 251, 366, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, 282, 738, 675, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 389, 244, 31, 121, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, Optimizer.OPTIMIZATION_STANDARD}};

    /*  JADX ERROR: Failed to decode insn: 0x005E: UNKNOWN(0x20E9), method: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.generateErrorCorrection(java.lang.CharSequence, int):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x005E: UNKNOWN(0x20E9)'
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
    /*  JADX ERROR: Failed to decode insn: 0x0064: UNKNOWN(0x10E9), method: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.generateErrorCorrection(java.lang.CharSequence, int):java.lang.String
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0064: UNKNOWN(0x10E9)'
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
    static java.lang.String generateErrorCorrection(java.lang.CharSequence r9, int r10) {
        /*
            getErrorCorrectionCodewordCount(r10)
            r0 = move-result
            char[] r1 = new char[r0]
            r9.length()
            r2 = move-result
            r3 = 0
            r4 = 0
            if (r4 >= r2) goto L48
            r9.charAt(r4)
            r5 = move-result
            int r6 = r0 + (-1)
            char r7 = r1[r6]
            int r5 = r5 + r7
            int r5 = r5 % 929
            if (r6 <= 0) goto L34
            int[][] r7 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.EC_COEFFICIENTS
            r7 = r7[r10]
            r7 = r7[r6]
            int r7 = r7 * r5
            int r7 = r7 % 929
            int r7 = 929 - r7
            int r8 = r6 + (-1)
            char r8 = r1[r8]
            int r8 = r8 + r7
            int r8 = r8 % 929
            char r7 = (char) r8
            r1[r6] = r7
            int r6 = r6 + (-1)
            goto L19
            int[][] r6 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.EC_COEFFICIENTS
            r6 = r6[r10]
            r6 = r6[r3]
            int r5 = r5 * r6
            int r5 = r5 % 929
            int r5 = 929 - r5
            int r5 = r5 % 929
            char r5 = (char) r5
            r1[r3] = r5
            int r4 = r4 + 1
            goto Lc
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r0)
            int r0 = r0 + (-1)
            if (r0 < 0) goto L64
            char r10 = r1[r0]
            if (r10 == 0) goto L5c
            char r10 = r1[r0]
            int r10 = 929 - r10
            char r10 = (char) r10
            r1[r0] = r10
            char r10 = r1[r0]
            // decode failed: Unknown instruction: '0x005E: UNKNOWN(0x20E9)'
            r0 = r169[r0]
            int r0 = r0 + 0
            goto L4f
            // decode failed: Unknown instruction: '0x0064: UNKNOWN(0x10E9)'
            r0 = r0
            r2316 = r2321
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.generateErrorCorrection(java.lang.CharSequence, int):java.lang.String");
    }

    static int getErrorCorrectionCodewordCount(int i) {
        if (i >= 0 && i <= 8) {
            return 1 << (i + 1);
        }
        throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
    }
}
