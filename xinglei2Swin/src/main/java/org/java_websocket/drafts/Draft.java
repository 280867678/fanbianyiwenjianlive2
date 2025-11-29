package org.java_websocket.drafts;

import com.slzhibo.library.utils.ConstantUtils;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.http.HttpVersions;
import org.java_websocket.WebSocketImpl;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.Opcode;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.framing.BinaryFrame;
import org.java_websocket.framing.ContinuousFrame;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.FramedataImpl1;
import org.java_websocket.framing.TextFrame;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.ClientHandshakeBuilder;
import org.java_websocket.handshake.HandshakeBuilder;
import org.java_websocket.handshake.HandshakeImpl1Client;
import org.java_websocket.handshake.HandshakeImpl1Server;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.handshake.ServerHandshakeBuilder;
import org.java_websocket.util.Charsetfunctions;

public abstract class Draft {
    protected Opcode continuousFrameType = null;
    protected Role role = null;

    public abstract HandshakeState acceptHandshakeAsClient(ClientHandshake clientHandshake, ServerHandshake serverHandshake) throws InvalidHandshakeException;

    public abstract HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake) throws InvalidHandshakeException;

    public abstract Draft copyInstance();

    public abstract ByteBuffer createBinaryFrame(Framedata framedata);

    public abstract List<Framedata> createFrames(String str, boolean z);

    public abstract List<Framedata> createFrames(ByteBuffer byteBuffer, boolean z);

    public abstract CloseHandshakeType getCloseHandshakeType();

    public abstract ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder) throws InvalidHandshakeException;

    public abstract HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake clientHandshake, ServerHandshakeBuilder serverHandshakeBuilder) throws InvalidHandshakeException;

    public abstract void processFrame(WebSocketImpl webSocketImpl, Framedata framedata) throws InvalidDataException;

    public abstract void reset();

    public abstract List<Framedata> translateFrame(ByteBuffer byteBuffer) throws InvalidDataException;

    public static ByteBuffer readLine(ByteBuffer byteBuffer) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b = TarConstants.LF_NORMAL;
        while (byteBuffer.hasRemaining()) {
            byte b2 = byteBuffer.get();
            allocate.put(b2);
            if (b == (byte) 13 && b2 == (byte) 10) {
                allocate.limit(allocate.position() - 2);
                allocate.position(null);
                return allocate;
            }
            b = b2;
        }
        byteBuffer.position(byteBuffer.position() - allocate.position());
        return null;
    }

    public static String readStringLine(ByteBuffer byteBuffer) {
        byteBuffer = readLine(byteBuffer);
        if (byteBuffer == null) {
            return null;
        }
        return Charsetfunctions.stringAscii(byteBuffer.array(), 0, byteBuffer.limit());
    }

    public static HandshakeBuilder translateHandshakeHttp(ByteBuffer byteBuffer, Role role) throws InvalidHandshakeException {
        String readStringLine = readStringLine(byteBuffer);
        if (readStringLine != null) {
            String[] split = readStringLine.split(ConstantUtils.PLACEHOLDER_STR_ONE, 3);
            if (split.length == 3) {
                if (role == Role.CLIENT) {
                    role = translateHandshakeHttpClient(split, readStringLine);
                } else {
                    role = translateHandshakeHttpServer(split, readStringLine);
                }
                readStringLine = readStringLine(byteBuffer);
                while (readStringLine != null && readStringLine.length() > 0) {
                    String[] split2 = readStringLine.split(":", 2);
                    if (split2.length == 2) {
                        String str = "";
                        String str2 = "^ +";
                        if (role.hasFieldValue(split2[0])) {
                            String str3 = split2[0];
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(role.getFieldValue(split2[0]));
                            stringBuilder.append("; ");
                            stringBuilder.append(split2[1].replaceFirst(str2, str));
                            role.put(str3, stringBuilder.toString());
                        } else {
                            role.put(split2[0], split2[1].replaceFirst(str2, str));
                        }
                        readStringLine = readStringLine(byteBuffer);
                    } else {
                        throw new InvalidHandshakeException("not an http header");
                    }
                }
                if (readStringLine != null) {
                    return role;
                }
                throw new IncompleteHandshakeException();
            }
            throw new InvalidHandshakeException();
        }
        throw new IncompleteHandshakeException(byteBuffer.capacity() + 128);
    }

    private static HandshakeBuilder translateHandshakeHttpServer(String[] strArr, String str) throws InvalidHandshakeException {
        if (HttpMethods.GET.equalsIgnoreCase(strArr[0])) {
            if (HttpVersions.HTTP_1_1.equalsIgnoreCase(strArr[2])) {
                str = new HandshakeImpl1Client();
                str.setResourceDescriptor(strArr[1]);
                return str;
            }
            throw new InvalidHandshakeException(String.format("Invalid status line received: %s Status line: %s", new Object[]{strArr[2], str}));
        }
        throw new InvalidHandshakeException(String.format("Invalid request method received: %s Status line: %s", new Object[]{strArr[0], str}));
    }

    private static HandshakeBuilder translateHandshakeHttpClient(String[] strArr, String str) throws InvalidHandshakeException {
        if (ConstantUtils.QM_TASK_STATUS_101.equals(strArr[1])) {
            if (HttpVersions.HTTP_1_1.equalsIgnoreCase(strArr[0])) {
                str = new HandshakeImpl1Server();
                str.setHttpStatus(Short.parseShort(strArr[1]));
                str.setHttpStatusMessage(strArr[2]);
                return str;
            }
            throw new InvalidHandshakeException(String.format("Invalid status line received: %s Status line: %s", new Object[]{strArr[0], str}));
        }
        throw new InvalidHandshakeException(String.format("Invalid status code received: %s Status line: %s", new Object[]{strArr[1], str}));
    }

    protected boolean basicAccept(Handshakedata handshakedata) {
        return (!handshakedata.getFieldValue("Upgrade").equalsIgnoreCase("websocket") || handshakedata.getFieldValue("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade") == null) ? null : true;
    }

    public List<Framedata> continuousFrame(Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        FramedataImpl1 continuousFrame;
        if (opcode != Opcode.BINARY) {
            if (opcode != Opcode.TEXT) {
                throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
            }
        }
        if (this.continuousFrameType != null) {
            continuousFrame = new ContinuousFrame();
        } else {
            this.continuousFrameType = opcode;
            continuousFrame = opcode == Opcode.BINARY ? new BinaryFrame() : opcode == Opcode.TEXT ? new TextFrame() : null;
        }
        continuousFrame.setPayload(byteBuffer);
        continuousFrame.setFin(z);
        try {
            continuousFrame.isValid();
            if (z) {
                this.continuousFrameType = null;
            } else {
                this.continuousFrameType = opcode;
            }
            return Collections.singletonList(continuousFrame);
        } catch (Opcode opcode2) {
            throw new IllegalArgumentException(opcode2);
        }
    }

    @Deprecated
    public List<ByteBuffer> createHandshake(Handshakedata handshakedata, Role role) {
        return createHandshake(handshakedata);
    }

    public List<ByteBuffer> createHandshake(Handshakedata handshakedata) {
        return createHandshake(handshakedata, true);
    }

    @Deprecated
    public List<ByteBuffer> createHandshake(Handshakedata handshakedata, Role role, boolean z) {
        return createHandshake(handshakedata, z);
    }

    public List<ByteBuffer> createHandshake(Handshakedata handshakedata, boolean z) {
        StringBuilder stringBuilder = new StringBuilder(100);
        if (handshakedata instanceof ClientHandshake) {
            stringBuilder.append("GET ");
            stringBuilder.append(((ClientHandshake) handshakedata).getResourceDescriptor());
            stringBuilder.append(" HTTP/1.1");
        } else if (handshakedata instanceof ServerHandshake) {
            stringBuilder.append("HTTP/1.1 101 ");
            stringBuilder.append(((ServerHandshake) handshakedata).getHttpStatusMessage());
        } else {
            throw new IllegalArgumentException("unknown role");
        }
        String str = "\r\n";
        stringBuilder.append(str);
        Iterator iterateHttpFields = handshakedata.iterateHttpFields();
        while (iterateHttpFields.hasNext()) {
            String str2 = (String) iterateHttpFields.next();
            String fieldValue = handshakedata.getFieldValue(str2);
            stringBuilder.append(str2);
            stringBuilder.append(": ");
            stringBuilder.append(fieldValue);
            stringBuilder.append(str);
        }
        stringBuilder.append(str);
        byte[] asciiBytes = Charsetfunctions.asciiBytes(stringBuilder.toString());
        handshakedata = z ? handshakedata.getContent() : null;
        if (handshakedata == null) {
            z = false;
        } else {
            z = handshakedata.length;
        }
        z = ByteBuffer.allocate(z + asciiBytes.length);
        z.put(asciiBytes);
        if (handshakedata != null) {
            z.put(handshakedata);
        }
        z.flip();
        return Collections.singletonList(z);
    }

    public Handshakedata translateHandshake(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        return translateHandshakeHttp(byteBuffer, this.role);
    }

    public int checkAlloc(int i) throws InvalidDataException {
        if (i >= 0) {
            return i;
        }
        throw new InvalidDataException(1002, "Negative count");
    }

    int readVersion(org.java_websocket.handshake.Handshakedata r3) {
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
        r0 = "Sec-WebSocket-Version";
        r3 = r3.getFieldValue(r0);
        r0 = r3.length();
        r1 = -1;
        if (r0 <= 0) goto L_0x001b;
    L_0x000d:
        r0 = new java.lang.Integer;	 Catch:{ NumberFormatException -> 0x001b }
        r3 = r3.trim();	 Catch:{ NumberFormatException -> 0x001b }
        r0.<init>(r3);	 Catch:{ NumberFormatException -> 0x001b }
        r3 = r0.intValue();	 Catch:{ NumberFormatException -> 0x001b }
        return r3;
    L_0x001b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.drafts.Draft.readVersion(org.java_websocket.handshake.Handshakedata):int");
    }

    public void setParseMode(Role role) {
        this.role = role;
    }

    public Role getRole() {
        return this.role;
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
