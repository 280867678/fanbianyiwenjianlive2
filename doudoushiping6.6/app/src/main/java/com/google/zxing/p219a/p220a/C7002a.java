package com.google.zxing.p219a.p220a;

import android.support.p019v4.view.InputDeviceCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.zxing.common.C7061b;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.bean.C16298a;
import io.agora.rtc.Constants;
import javax.xml.datatype.DatatypeConstants;
import org.eclipse.jetty.http.HttpStatus;
import p477jc.cameralibrary.JCameraView;

/* renamed from: com.google.zxing.a.a.a */
/* loaded from: classes4.dex */
final class C7002a {

    /* renamed from: a */
    private static final int[][] f23012a = {new int[]{121, 120, 127, 126, Opcodes.LONG_TO_FLOAT, Opcodes.LONG_TO_INT, Opcodes.DOUBLE_TO_LONG, 138, 145, 144, 151, 150, Opcodes.MUL_LONG, 156, 163, 162, 169, 168, 175, 174, Opcodes.AND_INT_2ADDR, 180, Opcodes.ADD_LONG_2ADDR, Opcodes.USHR_INT_2ADDR, Opcodes.OR_LONG_2ADDR, 192, 199, Opcodes.ADD_FLOAT_2ADDR, -2, -2}, new int[]{123, 122, 129, 128, 135, 134, 141, 140, 147, 146, 153, 152, Opcodes.REM_LONG, Opcodes.DIV_LONG, 165, 164, 171, 170, 177, 176, Opcodes.XOR_INT_2ADDR, Opcodes.OR_INT_2ADDR, 189, Opcodes.SUB_LONG_2ADDR, Opcodes.SHL_LONG_2ADDR, Opcodes.XOR_LONG_2ADDR, 201, 200, 816, -3}, new int[]{125, 124, Opcodes.INT_TO_DOUBLE, 130, Opcodes.FLOAT_TO_DOUBLE, Opcodes.FLOAT_TO_LONG, 143, 142, 149, 148, 155, 154, 161, 160, 167, 166, 173, 172, Opcodes.DIV_INT_2ADDR, Opcodes.MUL_INT_2ADDR, Opcodes.SHR_INT_2ADDR, Opcodes.SHL_INT_2ADDR, Opcodes.REM_LONG_2ADDR, Opcodes.DIV_LONG_2ADDR, Opcodes.USHR_LONG_2ADDR, Opcodes.SHR_LONG_2ADDR, 203, 202, 818, 817}, new int[]{283, 282, ConstantUtils.PK_TYPE_FAIL, 276, 271, 270, 265, 264, JCameraView.BUTTON_STATE_BOTH, JCameraView.BUTTON_STATE_ONLY_RECORDER, 253, 252, 247, 246, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 240, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 228, 223, 222, 217, 216, 211, 210, 205, 204, BaseQuickAdapter.FOOTER_VIEW, -3}, new int[]{285, 284, ConstantUtils.PK_TYPE_PK_PREPARE, ConstantUtils.PK_TYPE_INVITE, 273, 272, 267, 266, 261, 260, 255, 254, 249, 248, 243, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.RENAME_FAIL, TbsListener.ErrorCode.RENAME_SUCCESS, 225, 224, 219, 218, 213, 212, 207, 206, 821, 820}, new int[]{287, 286, ConstantUtils.PK_TYPE_PK_ENDING, ConstantUtils.PK_TYPE_PK_PROCESSING, 275, 274, 269, 268, 263, 262, 257, 256, 251, 250, 245, 244, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 227, 226, 221, 220, 215, 214, 209, 208, 822, -3}, new int[]{ConstantUtils.MSG_TYPE_OTHER, 288, 295, 294, 301, 300, 307, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 324, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 337, 336, 343, 342, 349, 348, 355, 354, 361, 360, 367, 366, 824, 823}, new int[]{291, ConstantUtils.MSG_TYPE_ADDRESS, 297, 296, 303, 302, 309, 308, 315, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_01, 320, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 333, 332, 339, 338, 345, 344, 351, 350, 357, 356, 363, 362, 369, 368, 825, -3}, new int[]{293, 292, 299, 298, 305, 304, 311, 310, 317, 316, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_03, 322, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 335, 334, 341, 340, 347, 346, 353, 352, 359, 358, 365, 364, 371, 370, 827, 826}, new int[]{409, 408, 403, 402, 397, 396, 391, 390, 79, 78, -2, -2, 13, 12, 37, 36, 2, -1, 44, 43, 109, 108, 385, 384, 379, 378, 373, 372, 828, -3}, new int[]{411, 410, 405, 404, 399, 398, 393, 392, 81, 80, 40, -2, 15, 14, 39, 38, 3, -1, -1, 45, 111, 110, 387, 386, 381, 380, 375, 374, 830, 829}, new int[]{413, 412, 407, 406, 401, 400, 395, 394, 83, 82, 41, -3, -3, -3, -3, -3, 5, 4, 47, 46, 113, 112, 389, 388, 383, 382, 377, 376, 831, -3}, new int[]{415, 414, 421, 420, 427, 426, 103, 102, 55, 54, 16, -3, -3, -3, -3, -3, -3, -3, 20, 19, 85, 84, 433, 432, 439, 438, 445, 444, 833, 832}, new int[]{417, 416, HttpStatus.f63245M, HttpStatus.f63244L, 429, 428, 105, 104, 57, 56, -3, -3, -3, -3, -3, -3, -3, -3, 22, 21, 87, 86, 435, 434, 441, 440, 447, 446, 834, -3}, new int[]{TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 425, HttpStatus.f63246N, 431, 430, 107, 106, 59, 58, -3, -3, -3, -3, -3, -3, -3, -3, -3, 23, 89, 88, 437, 436, 443, 442, 449, 448, 836, 835}, new int[]{481, 480, 475, 474, 469, 468, 48, -2, 30, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 0, 53, 52, 463, 462, 457, 456, 451, 450, 837, -3}, new int[]{483, 482, 477, 476, 471, 470, 49, -1, -2, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -2, -1, 465, 464, 459, 458, 453, 452, 839, 838}, new int[]{485, 484, 479, 478, 473, 472, 51, 50, 31, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 1, -2, 42, 467, 466, 461, 460, 455, 454, DatatypeConstants.MIN_TIMEZONE_OFFSET, -3}, new int[]{487, 486, 493, 492, 499, 498, 97, 96, 61, 60, -3, -3, -3, -3, -3, -3, -3, -3, -3, 26, 91, 90, 505, 504, 511, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS, 517, 516, 842, 841}, new int[]{489, 488, 495, 494, 501, 500, 99, 98, 63, 62, -3, -3, -3, -3, -3, -3, -3, -3, 28, 27, 93, 92, 507, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE, InputDeviceCompat.SOURCE_DPAD, 512, 519, 518, 843, -3}, new int[]{491, 490, 497, 496, 503, 502, 101, 100, 65, 64, 17, -3, -3, -3, -3, -3, -3, -3, 18, 29, 95, 94, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB, 515, 514, 521, 520, 845, 844}, new int[]{559, 558, 553, 552, 547, 546, 541, 540, 73, 72, 32, -3, -3, -3, -3, -3, -3, 10, 67, 66, 115, 114, 535, 534, 529, 528, 523, 522, 846, -3}, new int[]{561, 560, 555, 554, 549, 548, 543, 542, 75, 74, -2, -1, 7, 6, 35, 34, 11, -2, 69, 68, 117, 116, 537, 536, 531, 530, 525, 524, 848, 847}, new int[]{563, 562, 557, 556, 551, 550, 545, 544, 77, 76, -2, 33, 9, 8, 25, 24, -1, -2, 71, 70, 119, 118, 539, 538, 533, 532, 527, 526, 849, -3}, new int[]{565, 564, 571, 570, 577, 576, 583, 582, 589, 588, 595, 594, 601, 600, 607, 606, 613, 612, 619, 618, 625, 624, 631, 630, 637, 636, 643, 642, 851, 850}, new int[]{567, 566, 573, 572, 579, 578, 585, 584, 591, 590, 597, 596, 603, 602, 609, 608, 615, 614, 621, 620, 627, 626, 633, 632, 639, 638, 645, 644, 852, -3}, new int[]{569, 568, 575, 574, 581, 580, 587, 586, 593, 592, 599, 598, 605, 604, 611, 610, 617, 616, 623, 622, 629, 628, 635, 634, 641, 640, 647, 646, 854, 853}, new int[]{727, 726, 721, 720, 715, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_ERROR, 709, 708, 703, 702, 697, 696, 691, 690, 685, 684, 679, 678, 673, 672, 667, 666, 661, 660, 655, 654, 649, 648, 855, -3}, new int[]{729, 728, 723, 722, 717, 716, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PAUSED, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 705, TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER, 699, 698, 693, 692, 687, 686, 681, 680, 675, 674, 669, 668, 663, 662, 657, 656, 651, 650, 857, 856}, new int[]{731, 730, 725, 724, 719, 718, 713, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_RESTART, 707, 706, 701, 700, 695, 694, 689, 688, 683, 682, 677, 676, 671, 670, 665, 664, 659, 658, 653, 652, 858, -3}, new int[]{733, 732, 739, 738, 745, 744, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 750, 757, 756, 763, 762, 769, Opcodes.FILL_ARRAY_DATA_PAYLOAD, 775, 774, 781, 780, 787, 786, 793, 792, 799, 798, 805, 804, 811, 810, 860, 859}, new int[]{735, 734, 741, 740, 747, 746, 753, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_HAVE_VIDEO_DATA, 759, 758, C16298a.f50815q, 764, 771, 770, 777, 776, 783, 782, 789, 788, 795, 794, 801, 800, 807, 806, 813, 812, 861, -3}, new int[]{737, 736, 743, 742, 749, 748, 755, 754, 761, 760, 767, 766, 773, 772, 779, 778, 785, 784, 791, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BUFFERING_PERCENTAGE, 797, 796, 803, 802, 809, 808, 815, 814, 863, 862}};

    /* renamed from: b */
    private final C7061b f23013b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7002a(C7061b bVar) {
        this.f23013b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m47096a() {
        byte[] bArr = new byte[144];
        int g = this.f23013b.m46775g();
        int f = this.f23013b.m46776f();
        for (int i = 0; i < g; i++) {
            int[] iArr = f23012a[i];
            for (int i2 = 0; i2 < f; i2++) {
                int i3 = iArr[i2];
                if (i3 >= 0 && this.f23013b.m46793a(i2, i)) {
                    int i4 = i3 / 6;
                    bArr[i4] = (byte) (((byte) (1 << (5 - (i3 % 6)))) | bArr[i4]);
                }
            }
        }
        return bArr;
    }
}
