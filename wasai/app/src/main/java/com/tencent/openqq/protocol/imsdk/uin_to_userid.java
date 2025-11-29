package com.tencent.openqq.protocol.imsdk;

import com.tencent.mobileqq.p412pb.ByteStringMicro;
import com.tencent.mobileqq.p412pb.MessageMicro;
import com.tencent.mobileqq.p412pb.PBBytesField;
import com.tencent.mobileqq.p412pb.PBField;
import com.tencent.mobileqq.p412pb.PBRepeatField;
import com.tencent.mobileqq.p412pb.PBRepeatMessageField;
import com.tencent.mobileqq.p412pb.PBUInt32Field;
import com.tencent.mobileqq.p412pb.PBUInt64Field;
import com.tencent.openqq.protocol.imsdk.C4251common;
import com.tencent.openqq.protocol.imsdk.im_open_common;

/* loaded from: classes.dex */
public final class uin_to_userid {

    /* loaded from: classes.dex */
    public static final class ReqBody extends MessageMicro<ReqBody> {
        public static final int OPENAPPID_FIELD_NUMBER = 2;
        public static final int UIDTYPE_FIELD_NUMBER = 1;
        public static final int UIN_FIELD_NUMBER = 3;
        static final MessageMicro.FieldMap __fieldMap__ = MessageMicro.initFieldMap(new int[]{10, 16, 24}, new String[]{"uidtype", "openappid", "uin"}, new Object[]{ByteStringMicro.EMPTY, 0, 0L}, ReqBody.class);
        public final PBBytesField uidtype = PBField.initBytes(ByteStringMicro.EMPTY);
        public final PBUInt32Field openappid = PBField.initUInt32(0);
        public final PBRepeatField<Long> uin = PBField.initRepeat(PBUInt64Field.__repeatHelper__);
    }

    /* loaded from: classes.dex */
    public static final class RspBody extends MessageMicro<RspBody> {
        public static final int ENUM_CMD_ERROR_CODE_FIELD_NUMBER = 1;
        public static final int USERID_FIELD_NUMBER = 2;
        static final MessageMicro.FieldMap __fieldMap__ = MessageMicro.initFieldMap(new int[]{10, 18}, new String[]{"enum_cmd_error_code", "userid"}, new Object[]{null, null}, RspBody.class);
        public C4251common.CmdErrorCode enum_cmd_error_code = new C4251common.CmdErrorCode();
        public final PBRepeatMessageField<im_open_common.UserId> userid = PBField.initRepeatMessage(im_open_common.UserId.class);
    }

    private uin_to_userid() {
    }
}
