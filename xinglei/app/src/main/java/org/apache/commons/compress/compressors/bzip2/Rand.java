package org.apache.commons.compress.compressors.bzip2;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.zxing.pdf417.PDF417Common;
import com.seven.movie.hotfix.pack.signing.ApkSignerV2;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.tencent.smtt.utils.TbsLog;
import com.yalantis1.ucrop1.UCrop;
import io.agora.rtc.Constants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.eclipse.jetty.http.HttpStatus;

/* loaded from: classes3.dex */
final class Rand {
    private static final int[] RNUMS = {619, 720, 127, 481, 931, 816, 813, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 566, 247, 985, 724, 205, 454, 863, 491, 741, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 949, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 733, 859, PlayStateParams.STATE_PAUSED, 708, 621, 574, 73, 654, 730, 472, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 436, 278, 496, 867, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 399, 680, 480, 51, 878, 465, 811, TbsListener.ErrorCode.STARTDOWNLOAD_10, 869, 675, 611, 697, 867, 561, 862, 687, 507, 283, 482, 129, 807, 591, 733, 623, 150, TbsListener.ErrorCode.TPATCH_FAIL, 59, 379, 684, 877, 625, TbsListener.ErrorCode.STARTDOWNLOAD_10, 643, 105, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 607, 520, 932, 727, 476, 693, 425, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 647, 73, 122, PlayStateParams.STATE_PAUSED, 530, 442, 853, 695, 249, 445, 515, 909, 545, 703, 919, 874, 474, 882, 500, 594, 612, 641, 801, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, 162, 819, 984, 589, 513, 495, 799, 161, 604, 958, 533, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 400, 386, 867, 600, 782, 382, 596, 414, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 516, 375, 682, 485, 911, 276, 98, 553, 163, 354, 666, 933, HttpStatus.FAILED_DEPENDENCY_424, 341, 533, 870, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 730, 475, 186, TarConstants.VERSION_OFFSET, 647, 537, 686, 600, 224, 469, 68, ApkSignerV2.SIGNATURE_DSA_WITH_SHA512, 919, 190, 373, 294, 822, 808, 206, 184, 943, 795, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, 383, 461, 404, 758, 839, 887, 715, 67, 618, 276, 204, 918, 873, 777, 604, 560, 951, TbsListener.ErrorCode.STARTDOWNLOAD_1, 578, 722, 79, 804, 96, 409, 713, 940, 652, 934, 970, 447, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 353, 859, 672, 112, 785, 645, 863, 803, 350, 139, 93, 354, 99, 820, ConstantUtils.REQUEST_CAMERA, UCrop.REQUEST_MULTI_CROP, 772, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 274, 580, 184, 79, 626, 630, 742, 653, 282, 762, 623, 680, 81, 927, 626, 789, 125, 411, 521, 938, 300, 821, 78, 343, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 128, 250, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 774, 972, 275, TbsLog.TBSLOG_CODE_SDK_INIT, 639, 495, 78, 352, 126, 857, 956, 358, 619, 580, 124, 737, 594, 701, 612, 669, 112, 134, 694, 363, TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE, 809, 743, TbsListener.ErrorCode.STARTDOWNLOAD_9, 974, 944, 375, 748, 52, 600, 747, 642, 182, 862, 81, 344, 805, 988, 739, 511, 655, 814, PlayStateParams.STATE_PLAYING, 249, 515, 897, 955, 664, 981, 649, 113, 974, 459, 893, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 433, 837, 553, 268, 926, 240, 102, 654, 459, 51, 686, 754, 806, 760, UnixStat.DEFAULT_DIR_PERM, 403, 415, 394, 687, 700, 946, 670, 656, 610, 738, 392, 760, 799, 887, 653, 978, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 576, 617, 626, 502, 894, 679, 243, 440, 680, 879, 194, 572, 640, 724, 926, 56, 204, 700, 707, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 457, 449, 797, 195, 791, 558, 945, 679, 297, 59, 87, 824, 713, 663, 412, 693, 342, 606, 134, 108, 571, 364, 631, 212, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 643, 304, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 343, 97, 430, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 497, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, 983, 374, 822, PDF417Common.MAX_CODEWORDS_IN_BARCODE, TbsListener.ErrorCode.NEEDDOWNLOAD_1, 206, 73, TarConstants.VERSION_OFFSET, 980, 736, 876, 478, 430, 305, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512, 364, 692, 829, 82, 855, 953, 676, 246, 369, 970, 294, 750, 807, 827, 150, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BUFFERING_PERCENTAGE, 288, 923, 804, 378, 215, 828, 592, ConstantUtils.PK_TYPE_PK_ENDING, 565, 555, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 82, 896, 831, 547, 261, 524, 462, 293, 465, 502, 56, 661, 821, 976, 991, 658, 869, 905, 758, 745, 193, 768, 550, 608, 933, 378, 286, 215, 979, 792, 961, 61, 688, 793, 644, 986, 403, 106, 366, 905, 644, 372, 567, 466, 434, 645, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 389, 550, 919, TsExtractor.TS_STREAM_TYPE_E_AC3, 780, 773, 635, 389, 707, 100, 626, 958, 165, 504, 920, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 193, 713, 857, 265, 203, 50, 668, 108, 645, 990, 626, 197, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS, 357, 358, 850, 858, 364, 936, 638};

    Rand() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int rNums(int i) {
        return RNUMS[i];
    }
}
