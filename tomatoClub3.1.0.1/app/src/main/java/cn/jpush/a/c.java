package cn.jpush.a;

import cn.jiguang.api.JRequest;
import cn.jiguang.api.utils.ProtocolUtil;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class c extends JRequest {
    String a;
    String b;

    public c(int i, int i2, long j, String str, String str2) {
        super(i, i2, j);
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b;
    }

    @Override // cn.jiguang.api.JProtocol
    public final String getName() {
        return "TagaliasRequest";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.api.JProtocol
    public final boolean isNeedParseeErrorMsg() {
        return true;
    }

    @Override // cn.jiguang.api.JProtocol
    public final void parseBody() {
        ByteBuffer byteBuffer = this.body;
        this.a = ProtocolUtil.getTlv2(byteBuffer);
        this.b = ProtocolUtil.getTlv2(byteBuffer);
    }

    @Override // cn.jiguang.api.JProtocol
    public final String toString() {
        return "[TagaliasRequest] - appKey:" + this.a + ", action:" + this.b + " - " + super.toString();
    }

    @Override // cn.jiguang.api.JProtocol
    public final void writeBody() {
        writeTlv2(this.a);
        writeTlv2(this.b);
    }
}
