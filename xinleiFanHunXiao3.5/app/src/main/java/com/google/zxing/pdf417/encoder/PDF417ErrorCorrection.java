package com.google.zxing.pdf417.encoder;

import androidx.core.view.InputDeviceCompat;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.google.android.exoplayer2.extractor.p034ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p034ts.TsExtractor;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.luck.picture.lib.config.PictureConfig;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.vector.update_app.utils.AppUpdateUtils;
import com.yalantis1.ucrop1.UCrop;
import io.agora.rtc.Constants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpStatus;

/* loaded from: classes7.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 65}, new int[]{361, 575, 922, 525, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 586, 640, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, TarConstants.VERSION_OFFSET, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 593, 800, 571, 320, 803, 133, TbsListener.ErrorCode.RENAME_FAIL, 390, 685, 330, 63, 410}, new int[]{539, HttpStatus.UNPROCESSABLE_ENTITY_422, 6, 93, 862, 771, 453, 106, 610, 287, 107, 505, 733, 877, 381, 612, 723, 476, 462, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 430, UCrop.REQUEST_MULTI_CROP, 858, 822, 543, 376, 511, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, 605, 158, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, 244, 583, 620, 246, 148, 447, 631, 292, ConstantUtils.REQUEST_CAMERA, 490, TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, 193, TbsListener.ErrorCode.RENAME_EXCEPTION, 129, 186, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 287, 192, 775, 278, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 40, 379, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 463, 646, 776, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 491, 297, 763, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, 732, 95, 270, 447, 90, 507, 48, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, PlayStateParams.STATE_COMPLETED, 89, 614, 87, 432, 670, 616, 157, 374, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, 905, 786, TsExtractor.TS_STREAM_TYPE_DTS, 720, 858, 194, 311, 913, 275, 190, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 814, 919, 89, 68, 569, 11, 204, 796, 605, 540, 913, 801, 700, 799, 137, 439, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 592, 668, 353, 859, 370, 694, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 240, 216, 257, 284, 549, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 884, 315, 70, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 793, 490, 274, 877, 162, 749, 812, 684, 461, PlayStateParams.STATE_PLAYING, 376, 849, 521, 307, 291, 803, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 19, 358, 399, ConstantUtils.REQUEST_CAMERA, 103, 511, 51, 8, 517, 225, ConstantUtils.MSG_TYPE_OTHER, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, ConstantUtils.MSG_TYPE_ADDRESS, 743, AppUpdateUtils.REQ_CODE_INSTALL_APP, 655, 903, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 49, 802, 580, 355, 588, PictureConfig.CHOOSE_REQUEST, 462, 10, 134, 628, 320, 479, 130, 739, 71, TarConstants.VERSION_OFFSET, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 374, 601, 192, 605, TbsListener.ErrorCode.NEEDDOWNLOAD_3, 673, 687, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 722, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 607, 640, 455, 193, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, TbsListener.ErrorCode.RENAME_FAIL, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, TbsListener.ErrorCode.TPATCH_FAIL, 836, 394, 280, 566, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, UCrop.REQUEST_MULTI_CROP, 441, 180, 791, 893, 754, 605, 383, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 749, 760, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, UCrop.REQUEST_MULTI_CROP, 829, PsExtractor.PRIVATE_STREAM_1, 20, TbsListener.ErrorCode.STARTDOWNLOAD_8, 29, 872, 449, 83, 402, 41, 656, 505, 579, 481, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, 409, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, 155, 914, 299, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, ConstantUtils.MSG_TYPE_ADDRESS, 632, 545, 37, 858, 916, 552, 41, 542, ConstantUtils.MSG_TYPE_OTHER, 122, 272, 383, 800, 485, 98, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 472, 761, 107, 784, 860, 658, 741, ConstantUtils.MSG_TYPE_ADDRESS, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, TbsListener.ErrorCode.NEEDDOWNLOAD_3, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, InputDeviceCompat.SOURCE_DPAD, 192, 516, 258, 240, 518, 794, 395, 768, 848, 51, 610, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, TbsListener.ErrorCode.STARTDOWNLOAD_9, 190, 826, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 596, 786, 303, 570, 381, 415, 641, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 429, 531, 207, 676, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 89, TbsListener.ErrorCode.STARTDOWNLOAD_9, 304, 402, 40, 708, 575, 162, 864, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 65, 861, 841, 512, 164, 477, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT, 729, 771, 95, 248, 361, 578, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_03, 856, 797, ConstantUtils.MSG_TYPE_OTHER, 51, 684, 466, 533, 820, 669, 45, 902, 452, TbsListener.ErrorCode.STARTDOWNLOAD_8, 342, 244, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, PlayStateParams.STATE_PREPARING, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PAUSED, 472, 420, 245, 288, 594, 394, 511, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, 589, 777, 699, 688, 43, 408, 842, 383, 721, 521, 560, 644, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_ERROR, 559, 62, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 873, 663, 713, 159, 672, 729, 624, 59, 193, 417, 158, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 563, 564, 343, 693, 109, 608, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, ConstantUtils.MSG_TYPE_OTHER, 536, 35, 777, 618, 586, HttpStatus.FAILED_DEPENDENCY_424, 833, 77, 597, 346, 269, 757, 632, 695, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 331, 247, 184, 45, 787, 680, 18, 66, 407, 369, 54, 492, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, TbsListener.ErrorCode.NEEDDOWNLOAD_2, 537, 381, 662, InputDeviceCompat.SOURCE_DPAD, 56, 252, 341, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, 425, 216, 548, 249, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 881, 699, 535, 673, 782, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 815, 905, 303, 843, 922, ConstantUtils.PK_TYPE_PK_ENDING, 73, 469, 791, 660, 162, 498, 308, 155, HttpStatus.UNPROCESSABLE_ENTITY_422, 907, 817, 187, 62, 16, 425, 535, PlayStateParams.STATE_COMPLETED, 286, 437, 375, 273, 610, 296, 183, 923, 116, 667, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, HttpStatus.FAILED_DEPENDENCY_424, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 749, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, 656, 447, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 616, 464, 190, 531, 297, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 762, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 533, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, TsExtractor.TS_STREAM_TYPE_DTS, 646, 411, 877, 669, TbsListener.ErrorCode.NEEDDOWNLOAD_2, 919, 45, 780, 407, 164, PlayStateParams.STATE_PREPARING, 899, 165, 726, 600, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 498, 655, 357, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 768, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, TarConstants.VERSION_OFFSET}};

    private PDF417ErrorCorrection() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getErrorCorrectionCodewordCount(int i) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String generateErrorCorrection(CharSequence charSequence, int i) {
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
