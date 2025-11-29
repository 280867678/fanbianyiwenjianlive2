package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.amazonaws.services.p092s3.internal.Constants;
import com.p117c.p118a.C3926e;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

@AbstractC7400g(m45378a = {19, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, Opcodes.INT_TO_DOUBLE, Opcodes.LONG_TO_INT, Opcodes.LONG_TO_FLOAT, 134, 135, Opcodes.FLOAT_TO_LONG, Opcodes.FLOAT_TO_DOUBLE, 138, Opcodes.DOUBLE_TO_LONG, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149, 150, 151, 152, 153, 154, 155, 156, Opcodes.MUL_LONG, Opcodes.DIV_LONG, Opcodes.REM_LONG, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, Opcodes.MUL_INT_2ADDR, Opcodes.DIV_INT_2ADDR, 180, Opcodes.AND_INT_2ADDR, Opcodes.OR_INT_2ADDR, Opcodes.XOR_INT_2ADDR, Opcodes.SHL_INT_2ADDR, Opcodes.SHR_INT_2ADDR, Opcodes.USHR_INT_2ADDR, Opcodes.ADD_LONG_2ADDR, Opcodes.SUB_LONG_2ADDR, 189, Opcodes.DIV_LONG_2ADDR, Opcodes.REM_LONG_2ADDR, 192, Opcodes.OR_LONG_2ADDR, Opcodes.XOR_LONG_2ADDR, Opcodes.SHL_LONG_2ADDR, Opcodes.SHR_LONG_2ADDR, Opcodes.USHR_LONG_2ADDR, Opcodes.ADD_FLOAT_2ADDR, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, TbsListener.ErrorCode.RENAME_SUCCESS, TbsListener.ErrorCode.RENAME_FAIL, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 240, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 243, 244, 245, 246, 247, 248, 249, 250, 251, 252, 253})
/* renamed from: com.googlecode.mp4parser.b.g.a.i */
/* loaded from: classes4.dex */
public class C7402i extends AbstractC7395b {

    /* renamed from: b */
    private static Logger f24687b = Logger.getLogger(C7402i.class.getName());

    /* renamed from: a */
    byte[] f24688a;

    /* renamed from: a */
    static int[] m45349a() {
        int[] iArr = new int[148];
        for (int i = 106; i < 254; i++) {
            int i2 = i - 106;
            f24687b.finest("pos:" + i2);
            iArr[i2] = i;
        }
        return iArr;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        if (m45407i() > 0) {
            this.f24688a = new byte[this.f24652V];
            byteBuffer.get(this.f24688a);
        }
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ExtensionDescriptor");
        sb.append("{bytes=");
        byte[] bArr = this.f24688a;
        sb.append(bArr == null ? Constants.f8361n : C3926e.m57290a(bArr));
        sb.append('}');
        return sb.toString();
    }
}
