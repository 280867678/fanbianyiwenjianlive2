package com.tencent.openqq.protocol.imsdk;

import com.tencent.mobileqq.p412pb.MessageMicro;
import com.tencent.mobileqq.p412pb.PBField;
import com.tencent.mobileqq.p412pb.PBRepeatField;
import com.tencent.mobileqq.p412pb.PBRepeatMessageField;
import com.tencent.mobileqq.p412pb.PBUInt64Field;
import com.tencent.openqq.protocol.imsdk.C4251common;
import com.tencent.openqq.protocol.imsdk.im_open_common;

/* loaded from: classes.dex */
public final class tinyid_to_userid {

    /* loaded from: classes.dex */
    public static final class ReqBody extends MessageMicro<ReqBody> {
        public static final int SDKDATA_FIELD_NUMBER = 1;
        public static final int TINYID_FIELD_NUMBER = 2;
        static final MessageMicro.FieldMap __fieldMap__ = MessageMicro.initFieldMap(new int[]{10, 16}, new String[]{"sdkdata", "tinyid"}, new Object[]{null, 0L}, ReqBody.class);
        public im_open_common.SdkData sdkdata = new im_open_common.SdkData();
        public final PBRepeatField<Long> tinyid = PBField.initRepeat(PBUInt64Field.__repeatHelper__);
    }

    /* loaded from: classes.dex */
    public static final class RspBody extends MessageMicro<RspBody> {
        public static final int ENUM_CMD_ERROR_CODE_FIELD_NUMBER = 1;
        public static final int USERID_FIELD_NUMBER = 2;
        static final MessageMicro.FieldMap __fieldMap__ = MessageMicro.initFieldMap(new int[]{10, 18}, new String[]{"enum_cmd_error_code", "userid"}, new Object[]{null, null}, RspBody.class);
        public C4251common.CmdErrorCode enum_cmd_error_code = new C4251common.CmdErrorCode();
        public final PBRepeatMessageField<im_open_common.IMUserId> userid = PBField.initRepeatMessage(im_open_common.IMUserId.class);
    }

    private tinyid_to_userid() {
    }
}
