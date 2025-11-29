package com.tencent.openqq.protocol.imsdk;

import com.tencent.mobileqq.p412pb.ByteStringMicro;
import com.tencent.mobileqq.p412pb.MessageMicro;
import com.tencent.mobileqq.p412pb.PBBytesField;
import com.tencent.mobileqq.p412pb.PBField;
import com.tencent.mobileqq.p412pb.PBUInt32Field;

/* renamed from: com.tencent.openqq.protocol.imsdk.common */
/* loaded from: classes.dex */
public final class C4251common {

    /* renamed from: com.tencent.openqq.protocol.imsdk.common$CmdErrorCode */
    /* loaded from: classes.dex */
    public static final class CmdErrorCode extends MessageMicro<CmdErrorCode> {
        public static final int BYTES_ERR_MSG_FIELD_NUMBER = 2;
        public static final int UINT32_CODE_FIELD_NUMBER = 1;
        static final MessageMicro.FieldMap __fieldMap__ = MessageMicro.initFieldMap(new int[]{8, 18}, new String[]{"uint32_code", "bytes_err_msg"}, new Object[]{0, ByteStringMicro.EMPTY}, CmdErrorCode.class);
        public final PBUInt32Field uint32_code = PBField.initUInt32(0);
        public final PBBytesField bytes_err_msg = PBField.initBytes(ByteStringMicro.EMPTY);
    }

    private C4251common() {
    }
}
