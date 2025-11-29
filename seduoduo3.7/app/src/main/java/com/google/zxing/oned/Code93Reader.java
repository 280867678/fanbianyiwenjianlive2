package com.google.zxing.oned;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public final class Code93Reader extends OneDReader {

    /* renamed from: a */
    public static final char[] f28313a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: b */
    public static final int[] f28314b = {276, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 324, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 296, 292, 290, 336, 274, 266, 424, 420, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, TbsListener.ErrorCode.INFO_DISABLE_X5, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 394, 360, 356, 354, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, 282, 344, 332, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 300, 278, 436, 434, 428, 422, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 364, 358, 310, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, 468, 466, 458, 366, 374, 430, 294, 474, 470, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 350};

    /* renamed from: c */
    public static final int f28315c = f28314b[47];

    /* renamed from: d */
    public final StringBuilder f28316d = new StringBuilder(20);

    /* renamed from: e */
    public final int[] f28317e = new int[6];
}
