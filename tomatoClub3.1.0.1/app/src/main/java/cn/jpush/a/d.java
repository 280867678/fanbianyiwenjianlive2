package cn.jpush.a;

import cn.jiguang.api.JResponse;
import cn.jiguang.api.utils.ProtocolUtil;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class d extends JResponse {
    String a;
    long b = -1;

    public d(Object obj, ByteBuffer byteBuffer) {
        super(obj, byteBuffer);
    }

    public final String a() {
        return this.a;
    }

    @Override // cn.jiguang.api.JProtocol
    public final String getName() {
        return "TagaliasResponse";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.api.JProtocol
    public final boolean isNeedParseeErrorMsg() {
        return getCommand() == 10;
    }

    @Override // cn.jiguang.api.JResponse, cn.jiguang.api.JProtocol
    public final void parseBody() {
        super.parseBody();
        if (this.code <= 0) {
            this.a = ProtocolUtil.getTlv2(this.body, this);
        }
    }

    @Override // cn.jiguang.api.JResponse, cn.jiguang.api.JProtocol
    public final String toString() {
        return "[TagaliasResponse] - action:" + this.a + " - " + super.toString();
    }

    @Override // cn.jiguang.api.JResponse, cn.jiguang.api.JProtocol
    public final void writeBody() {
        super.writeBody();
    }
}
