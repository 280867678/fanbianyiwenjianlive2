package cn.jiguang.api;

import cn.jiguang.api.utils.ProtocolUtil;
import cn.jiguang.p109bo.C1136c;
import cn.jiguang.p109bo.C1137d;
import cn.jiguang.p109bo.C1139f;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class JProtocol {
    public static final int DEFAULT_RESP_CODE = 0;
    public static final int DEFAULT_RID = 0;
    public static final int DEFAULT_SID = 0;
    public static final int NO_JUID = -1;
    public static final int NO_RESP_CODE = -1;
    public static final int NO_SID = -1;
    private static final int PACKET_SIZE = 7168;
    private static final String TAG = "JProtocol";
    protected ByteBuffer body;
    protected C1136c head;
    private boolean isRequest;

    public JProtocol(boolean z, int i, int i2, long j) {
        this.isRequest = z;
        this.head = new C1136c(z, i, i2, j);
        this.body = ByteBuffer.allocate(PACKET_SIZE);
    }

    public JProtocol(boolean z, int i, int i2, long j, int i3, long j2) {
        this.isRequest = z;
        this.head = new C1136c(z, 0, i, i2, j, i3, j2);
        this.body = ByteBuffer.allocate(PACKET_SIZE);
    }

    public JProtocol(boolean z, Object obj, ByteBuffer byteBuffer) {
        this.isRequest = z;
        this.head = (C1136c) obj;
        if (byteBuffer != null) {
            this.body = byteBuffer;
            parseBody();
            return;
        }
        C1137d.m19783c(TAG, "No body to parse.");
    }

    public JProtocol(boolean z, ByteBuffer byteBuffer, byte[] bArr) {
        this.isRequest = z;
        try {
            this.head = new C1136c(z, bArr);
        } catch (Exception e) {
            C1137d.m19783c(TAG, "create JHead failed:" + e.getMessage());
        }
        if (byteBuffer != null) {
            this.body = byteBuffer;
            parseBody();
            return;
        }
        C1137d.m19783c(TAG, "No body to parse.");
    }

    public static byte[] parseHead(Object obj) {
        String str;
        String str2;
        if (obj == null) {
            str = TAG;
            str2 = "object was null";
        } else if (obj instanceof C1136c) {
            return ((C1136c) obj).m19787f();
        } else {
            str = TAG;
            str2 = "unknow Object";
        }
        C1137d.m19783c(str, str2);
        return null;
    }

    private final byte[] toBytes() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes = ProtocolUtil.getBytes(this.body);
        if (bytes == null) {
            C1137d.m19783c(TAG, "toBytes bodyBytes  is  null");
            return null;
        }
        this.head.m19794a((this.isRequest ? 24 : 20) + bytes.length);
        try {
            byteArrayOutputStream.write(this.head.m19787f());
            byteArrayOutputStream.write(bytes);
        } catch (Exception unused) {
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C1137d.m19784b(TAG, "Final - len:" + byteArray.length + ", bytes: " + C1139f.m19773a(byteArray));
        return byteArray;
    }

    public ByteBuffer getBody() {
        return this.body;
    }

    public int getCommand() {
        return this.head.m19795a();
    }

    public C1136c getHead() {
        return this.head;
    }

    public long getJuid() {
        return this.head.m19790c();
    }

    public abstract String getName();

    public Long getRid() {
        return this.head.m19792b();
    }

    public int getSid() {
        return this.head.m19789d();
    }

    public int getVersion() {
        return this.head.m19788e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean isNeedParseeErrorMsg();

    protected abstract void parseBody();

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.isRequest ? "[Request]" : "[Response]");
        sb.append(" - ");
        sb.append(this.head.toString());
        return sb.toString();
    }

    protected abstract void writeBody();

    public final byte[] writeBodyAndToBytes() {
        this.body.clear();
        writeBody();
        this.body.flip();
        return toBytes();
    }

    protected void writeBytes(byte[] bArr) {
        this.body.put(bArr);
    }

    protected void writeInt1(int i) {
        this.body.put((byte) i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void writeInt2(int i) {
        this.body.putShort((short) i);
    }

    protected void writeInt4(int i) {
        this.body.putInt(i);
    }

    protected void writeLong8(long j) {
        this.body.putLong(j);
    }

    protected void writeTlv2(String str) {
        this.body.put(ProtocolUtil.tlv2ToByteArray(str));
    }
}
