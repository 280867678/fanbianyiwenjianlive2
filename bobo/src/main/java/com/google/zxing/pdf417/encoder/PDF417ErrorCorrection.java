package com.google.zxing.pdf417.encoder;

import android.support.v4.view.InputDeviceCompat;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaMeta;
import io.agora.rtc.Constants;
import net.minidev.json.parser.JSONParser;
import org.objectweb.asm.Opcodes;

/* access modifiers changed from: package-private */
public final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 536, 742, 677, 742, 687, 284, Opcodes.INSTANCEOF, 517, 273, 494, 263, 147, 593, 800, 571, 320, 803, Opcodes.I2L, TbsListener.ErrorCode.RENAME_FAIL, 390, 685, 330, 63, 410}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, 610, 287, 107, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 733, 877, 381, 612, 723, 476, 462, 172, 430, 609, 858, 822, 543, 376, 511, 400, 672, 762, 283, Opcodes.INVOKESTATIC, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, 605, Opcodes.IFLE, 651, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 488, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, 822, 93, 217, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 583, 620, 246, 148, 447, 631, 292, ConstantUtils.REQUEST_CAMERA, 490, TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, Opcodes.INSTANCEOF, TbsListener.ErrorCode.RENAME_EXCEPTION, 129, Opcodes.INVOKEDYNAMIC, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 287, 192, 775, 278, 173, 40, 379, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT, 48, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, PlayStateParams.STATE_COMPLETED, 89, 614, 87, 432, 670, 616, Opcodes.IFGT, 374, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, TbsListener.ErrorCode.APK_INVALID, 82, 586, 708, 250, 905, 786, 138, 720, 858, Opcodes.MONITORENTER, 311, 913, 275, Opcodes.ARRAYLENGTH, 375, 850, 438, 733, Opcodes.MONITORENTER, 280, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 280, 828, 757, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 814, 919, 89, 68, 569, 11, TbsListener.ErrorCode.APK_INVALID, 796, 605, 540, 913, 801, 700, 799, Opcodes.L2F, 439, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 592, 668, 353, 859, 370, 694, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 240, 216, 257, 284, 549, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 884, 315, 70, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 793, 490, 274, 877, 162, 749, 812, 684, 461, PlayStateParams.STATE_PLAYING, 376, 849, 521, 307, 291, 803, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 19, 358, 399, ConstantUtils.REQUEST_CAMERA, 103, 511, 51, 8, 517, 225, ConstantUtils.MSG_TYPE_OTHER, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, Opcodes.L2I, 538, 906, 90, 2, ConstantUtils.MSG_TYPE_ADDRESS, 743, Opcodes.IFNONNULL, 655, 903, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 49, 802, 580, 355, 588, 188, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 374, 601, 192, 605, 142, 673, 687, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 722, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, 177, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 607, 640, 455, Opcodes.INSTANCEOF, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, TbsListener.ErrorCode.RENAME_FAIL, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, TbsListener.ErrorCode.TPATCH_FAIL, 836, 394, 280, 566, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, 609, 441, 180, 791, 893, 754, 605, 383, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 749, 760, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 54, 297, 134, 54, 834, 299, 922, Opcodes.ATHROW, 910, 532, 609, 829, 189, 20, 167, 29, 872, 449, 83, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 41, JSONParser.MODE_RFC4627, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, Opcodes.IF_ICMPEQ, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, 35, 599, 428, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, 574, 118, 498, 285, 380, 350, 492, Opcodes.MULTIANEWARRAY, 265, 920, 155, 914, 299, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 643, 294, 871, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 88, 87, Opcodes.INSTANCEOF, 352, 781, 846, 75, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 520, 435, 543, TbsListener.ErrorCode.APK_VERSION_ERROR, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 390, 644, 102, 476, 499, ConstantUtils.MSG_TYPE_ADDRESS, 632, 545, 37, 858, 916, 552, 41, 542, ConstantUtils.MSG_TYPE_OTHER, 122, 272, 383, 800, 485, 98, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 472, 761, 107, 784, 860, 658, 741, ConstantUtils.MSG_TYPE_ADDRESS, TbsListener.ErrorCode.APK_INVALID, 681, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, InputDeviceCompat.SOURCE_DPAD, 192, 516, 258, 240, 518, 794, 395, 768, 848, 51, 610, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, 168, Opcodes.ARRAYLENGTH, 826, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 596, 786, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, 570, 381, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, 641, 156, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 151, 429, 531, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, 676, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 89, 168, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 40, 708, 575, 162, 864, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 65, 861, 841, 512, 164, 477, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_03, 856, 797, ConstantUtils.MSG_TYPE_OTHER, 51, 684, 466, 533, 820, 669, 45, 902, 452, 167, 342, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 173, 35, 463, 651, 51, 699, 591, 452, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 37, 124, 298, PlayStateParams.STATE_PREPARING, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 911, 283, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PAUSED, 472, 420, 245, 288, 594, 394, 511, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 589, 777, 699, 688, 43, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 842, 383, 721, 521, 560, 644, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_ERROR, 559, 62, 145, 873, 663, 713, Opcodes.IF_ICMPEQ, 672, 729, 624, 59, Opcodes.INSTANCEOF, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, Opcodes.IFLE, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 563, 564, 343, 693, 109, 608, 563, 365, Opcodes.PUTFIELD, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, ConstantUtils.MSG_TYPE_OTHER, 536, 35, 777, 618, 586, 424, 833, 77, 597, 346, 269, 757, 632, 695, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 331, 247, Opcodes.INVOKESTATIC, 45, 787, 680, 18, 66, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, 369, 54, 492, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, 300, 892, 827, 141, 537, 381, 662, InputDeviceCompat.SOURCE_DPAD, 56, 252, 341, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, 425, 216, 548, 249, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 881, 699, 535, 673, 782, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 815, 905, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, 843, 922, ConstantUtils.PK_TYPE_PK_ENDING, 73, 469, 791, 660, 162, 498, 308, 155, 422, 907, 817, Opcodes.NEW, 62, 16, 425, 535, PlayStateParams.STATE_COMPLETED, 286, 437, 375, 273, 610, 296, Opcodes.INVOKESPECIAL, 923, 116, 667, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, 424, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 749, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, JSONParser.MODE_RFC4627, 447, 171, 616, 464, Opcodes.ARRAYLENGTH, 531, 297, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 762, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON, 877, 669, 141, 919, 45, 780, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, 164, PlayStateParams.STATE_PREPARING, 899, 165, 726, 600, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 498, 655, 357, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 768, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 849, 647, 63, 310, 863, 251, 366, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, 282, 738, 675, 410, 389, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 31, 121, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, 263}};

    private PDF417ErrorCorrection() {
    }

    static int getErrorCorrectionCodewordCount(int i) {
        if (i >= 0 && i <= 8) {
            return 1 << (i + 1);
        }
        throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
    }

    static int getRecommendedMinimumErrorCorrectionLevel(int i) throws WriterException {
        if (i <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        } else if (i <= 40) {
            return 2;
        } else {
            if (i <= 160) {
                return 3;
            }
            if (i <= 320) {
                return 4;
            }
            if (i <= 863) {
                return 5;
            }
            throw new WriterException("No recommendation possible");
        }
    }

    static String generateErrorCorrection(CharSequence charSequence, int i) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = errorCorrectionCodewordCount - 1;
            int charAt = (charSequence.charAt(i2) + cArr[i3]) % PDF417Common.NUMBER_OF_CODEWORDS;
            while (i3 > 0) {
                cArr[i3] = (char) ((cArr[i3 - 1] + (929 - ((EC_COEFFICIENTS[i][i3] * charAt) % PDF417Common.NUMBER_OF_CODEWORDS))) % PDF417Common.NUMBER_OF_CODEWORDS);
                i3--;
            }
            cArr[0] = (char) ((929 - ((charAt * EC_COEFFICIENTS[i][0]) % PDF417Common.NUMBER_OF_CODEWORDS)) % PDF417Common.NUMBER_OF_CODEWORDS);
        }
        StringBuilder sb = new StringBuilder(errorCorrectionCodewordCount);
        for (int i4 = errorCorrectionCodewordCount - 1; i4 >= 0; i4--) {
            if (cArr[i4] != 0) {
                cArr[i4] = (char) (929 - cArr[i4]);
            }
            sb.append(cArr[i4]);
        }
        return sb.toString();
    }
}
