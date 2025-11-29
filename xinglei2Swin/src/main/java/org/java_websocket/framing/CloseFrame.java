package org.java_websocket.framing;

import com.slzhibo.library.slwebsocket.constants.Const;
import java.nio.ByteBuffer;
import org.java_websocket.enums.Opcode;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.util.ByteBufferUtils;
import org.java_websocket.util.Charsetfunctions;

public class CloseFrame extends ControlFrame {
    public static final int ABNORMAL_CLOSE = 1006;
    public static final int BAD_GATEWAY = 1014;
    public static final int BUGGYCLOSE = -2;
    public static final int EXTENSION = 1010;
    public static final int FLASHPOLICY = -3;
    public static final int GOING_AWAY = 1001;
    public static final int NEVER_CONNECTED = -1;
    public static final int NOCODE = 1005;
    public static final int NORMAL = 1000;
    public static final int NO_UTF8 = 1007;
    public static final int POLICY_VALIDATION = 1008;
    public static final int PROTOCOL_ERROR = 1002;
    public static final int REFUSE = 1003;
    public static final int SERVICE_RESTART = 1012;
    public static final int TLS_ERROR = 1015;
    public static final int TOOBIG = 1009;
    public static final int TRY_AGAIN_LATER = 1013;
    public static final int UNEXPECTED_CONDITION = 1011;
    private int code;
    private String reason;

    public CloseFrame() {
        super(Opcode.CLOSING);
        setReason("");
        setCode(1000);
    }

    public void setCode(int i) {
        this.code = i;
        if (i == 1015) {
            this.code = 1005;
            this.reason = "";
        }
        updatePayload();
    }

    public void setReason(String str) {
        if (str == null) {
            str = "";
        }
        this.reason = str;
        updatePayload();
    }

    public int getCloseCode() {
        return this.code;
    }

    public String getMessage() {
        return this.reason;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append("code: ");
        stringBuilder.append(this.code);
        return stringBuilder.toString();
    }

    public void isValid() throws InvalidDataException {
        super.isValid();
        if (this.code == 1007) {
            if (this.reason.isEmpty()) {
                throw new InvalidDataException(1007, "Received text is no valid utf8 string!");
            }
        }
        if (this.code == 1005) {
            if (this.reason.length() > 0) {
                throw new InvalidDataException(1002, "A close frame must have a closecode if it has a reason");
            }
        }
        int i = this.code;
        if (i > 1015) {
            if (i < 3000) {
                throw new InvalidDataException(1002, "Trying to send an illegal close code!");
            }
        }
        i = this.code;
        if (i == 1006 || i == 1015 || i == 1005 || i > Const.CODE_VALID_MAX || i < 1000 || i == 1004) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("closecode must not be sent over the wire: ");
            stringBuilder.append(this.code);
            throw new InvalidFrameException(stringBuilder.toString());
        }
    }

    public void setPayload(java.nio.ByteBuffer r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = 1005; // 0x3ed float:1.408E-42 double:4.965E-321;
        r2.code = r0;
        r0 = "";
        r2.reason = r0;
        r3.mark();
        r0 = r3.remaining();
        if (r0 != 0) goto L_0x0016;
    L_0x0011:
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r2.code = r3;
        goto L_0x0054;
    L_0x0016:
        r0 = r3.remaining();
        r1 = 1;
        if (r0 != r1) goto L_0x0022;
    L_0x001d:
        r3 = 1002; // 0x3ea float:1.404E-42 double:4.95E-321;
        r2.code = r3;
        goto L_0x0054;
    L_0x0022:
        r0 = r3.remaining();
        r1 = 2;
        if (r0 < r1) goto L_0x0042;
    L_0x0029:
        r0 = 4;
        r0 = java.nio.ByteBuffer.allocate(r0);
        r0.position(r1);
        r1 = r3.getShort();
        r0.putShort(r1);
        r1 = 0;
        r0.position(r1);
        r0 = r0.getInt();
        r2.code = r0;
    L_0x0042:
        r3.reset();
        r0 = r3.position();	 Catch:{ InvalidDataException -> 0x004d }
        r2.validateUtf8(r3, r0);	 Catch:{ InvalidDataException -> 0x004d }
        goto L_0x0054;
    L_0x004d:
        r3 = 1007; // 0x3ef float:1.411E-42 double:4.975E-321;
        r2.code = r3;
        r3 = 0;
        r2.reason = r3;
    L_0x0054:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.framing.CloseFrame.setPayload(java.nio.ByteBuffer):void");
    }

    private void validateUtf8(java.nio.ByteBuffer r3, int r4) throws org.java_websocket.exceptions.InvalidDataException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r3.position();	 Catch:{ IllegalArgumentException -> 0x0015 }
        r0 = r0 + 2;	 Catch:{ IllegalArgumentException -> 0x0015 }
        r3.position(r0);	 Catch:{ IllegalArgumentException -> 0x0015 }
        r0 = org.java_websocket.util.Charsetfunctions.stringUtf8(r3);	 Catch:{ IllegalArgumentException -> 0x0015 }
        r2.reason = r0;	 Catch:{ IllegalArgumentException -> 0x0015 }
        r3.position(r4);
        return;
    L_0x0013:
        r0 = move-exception;
        goto L_0x001d;
    L_0x0015:
        r0 = new org.java_websocket.exceptions.InvalidDataException;	 Catch:{ all -> 0x0013 }
        r1 = 1007; // 0x3ef float:1.411E-42 double:4.975E-321;	 Catch:{ all -> 0x0013 }
        r0.<init>(r1);	 Catch:{ all -> 0x0013 }
        throw r0;	 Catch:{ all -> 0x0013 }
    L_0x001d:
        r3.position(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.framing.CloseFrame.validateUtf8(java.nio.ByteBuffer, int):void");
    }

    private void updatePayload() {
        byte[] utf8Bytes = Charsetfunctions.utf8Bytes(this.reason);
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(this.code);
        allocate.position(2);
        ByteBuffer allocate2 = ByteBuffer.allocate(utf8Bytes.length + 2);
        allocate2.put(allocate);
        allocate2.put(utf8Bytes);
        allocate2.rewind();
        super.setPayload(allocate2);
    }

    public ByteBuffer getPayloadData() {
        if (this.code == 1005) {
            return ByteBufferUtils.getEmptyByteBuffer();
        }
        return super.getPayloadData();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (CloseFrame.class == obj.getClass()) {
                if (!super.equals(obj)) {
                    return false;
                }
                CloseFrame closeFrame = (CloseFrame) obj;
                if (this.code != closeFrame.code) {
                    return false;
                }
                String str = this.reason;
                obj = closeFrame.reason;
                if (str != null) {
                    z = str.equals(obj);
                } else if (obj != null) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((super.hashCode() * 31) + this.code) * 31;
        String str = this.reason;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
