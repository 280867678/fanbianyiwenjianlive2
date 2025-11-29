package com.ali.auth.third.core.model;

import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class ResultCode {
    public int code;
    public String message;
    public static final ResultCode SUCCESS = new ResultCode(100, m82("둭꒷\u08c5ﾼ둻꒱\u08d5").intern());
    public static final ResultCode IGNORE = new ResultCode(-100, m82("둷꒥\u08c8ﾰ둬꒧").intern());
    public static final ResultCode CAPTCHA_RELOGIN = new ResultCode(103, m82("둽꒣\u08d6ﾫ둽꒪\u08c7ﾠ둬꒧\u08caﾰ둹꒫\u08c8").intern());
    public static final ResultCode TRUST_LOGIN = new ResultCode(104, m82("둪꒰\u08d3ﾬ둪꒽\u08caﾰ둹꒫\u08c8").intern());
    public static final ResultCode CONTINUE_LOGIN = new ResultCode(105, m82("둝\ua48dࣨﾋ둗ꒌࣳﾚ둲\ua48d\u08e1ﾖ두").intern());
    public static final ResultCode CHECK = new ResultCode(108, m82("둽꒪\u08c3ﾼ둵").intern());
    public static final ResultCode BUSY_CONTROL = new ResultCode(111, m82("둜꒗ࣵﾆ됞ꒁࣩﾑ둊꒐ࣩﾓ").intern());
    public static final ResultCode USER_CANCEL = new ResultCode(SystemMessageConstants.USER_CANCEL_CODE, m82("둫꒱\u08c3ﾭ둡꒡\u08c7ﾱ둽꒧\u08ca").intern());
    public static final ResultCode SYSTEM_EXCEPTION = new ResultCode(KernelMessageConstants.GENERIC_SYSTEM_ERROR, m82("둭꒻\u08d5ﾫ둻꒯\u08d9ﾺ둦꒡\u08c3ﾯ둪꒫\u08c9ﾱ").intern());

    public ResultCode(int i2) {
        this(i2, null);
    }

    public ResultCode(int i2, String str) {
        this.code = i2;
        this.message = str;
    }

    public static ResultCode create(int i2, Object... objArr) {
        return new ResultCode(i2, MessageUtils.getMessageContent(i2, objArr));
    }

    public static ResultCode create(Message message) {
        return new ResultCode(message.code, message.message);
    }

    /* renamed from: ًًٌٌٍَُُِِْْْْٖٕٕٜٖٜٜٕٖٕٟٟٞٞ٘ٙٞٛٗٙٝٞٚٞٔٗ  reason: not valid java name and contains not printable characters */
    private static String m82(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46142));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42210));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2182));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍَُُِّٟٕٕٕٟٖٜٕٖٟٟٕٔٚٓ٘ٓٓٗٗٞٙٛٗ٘ٝٗٙٗ  reason: not valid java name and contains not printable characters */
    private static int m83(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 521613964;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ResultCode.class == obj.getClass() && this.code == ((ResultCode) obj).code;
    }

    public int hashCode() {
        return 31 + this.code;
    }

    public boolean isSuccess() {
        return this.code == 100;
    }
}
