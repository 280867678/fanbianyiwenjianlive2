package org.java_websocket.drafts;

import com.amazonaws.util.DateUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import kotlin.jvm.internal.ByteCompanionObject;
import okhttp3.internal.ws.WebSocketProtocol;
import org.bouncycastle.math.ec.Tnaf;
import org.eclipse.jetty.http.HttpTokens;
import org.java_websocket.WebSocket;
import org.java_websocket.WebSocketImpl;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.Opcode;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.NotSendableException;
import org.java_websocket.extensions.DefaultExtension;
import org.java_websocket.extensions.IExtension;
import org.java_websocket.framing.BinaryFrame;
import org.java_websocket.framing.CloseFrame;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.FramedataImpl1;
import org.java_websocket.framing.TextFrame;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.ClientHandshakeBuilder;
import org.java_websocket.handshake.HandshakeBuilder;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.handshake.ServerHandshakeBuilder;
import org.java_websocket.protocols.IProtocol;
import org.java_websocket.protocols.Protocol;
import org.java_websocket.util.Base64;
import org.java_websocket.util.Charsetfunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Draft_6455 extends Draft {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String CONNECTION = "Connection";
    private static final String SEC_WEB_SOCKET_ACCEPT = "Sec-WebSocket-Accept";
    private static final String SEC_WEB_SOCKET_EXTENSIONS = "Sec-WebSocket-Extensions";
    private static final String SEC_WEB_SOCKET_KEY = "Sec-WebSocket-Key";
    private static final String SEC_WEB_SOCKET_PROTOCOL = "Sec-WebSocket-Protocol";
    private static final String UPGRADE = "Upgrade";
    private final List<ByteBuffer> byteBufferList;
    private Framedata currentContinuousFrame;
    private IExtension extension;
    private ByteBuffer incompleteframe;
    private List<IExtension> knownExtensions;
    private List<IProtocol> knownProtocols;
    private final Logger log;
    private int maxFrameSize;
    private IProtocol protocol;
    private final Random reuseableRandom;

    private class TranslatedPayloadMetaData {
        private int payloadLength;
        private int realPackageSize;

        private int getPayloadLength() {
            return this.payloadLength;
        }

        private int getRealPackageSize() {
            return this.realPackageSize;
        }

        TranslatedPayloadMetaData(int i, int i2) {
            this.payloadLength = i;
            this.realPackageSize = i2;
        }
    }

    private byte getMaskByte(boolean z) {
        return z ? ByteCompanionObject.MIN_VALUE : (byte) 0;
    }

    private byte getRSVByte(int i) {
        return i == 1 ? (byte) 64 : i == 2 ? HttpTokens.SPACE : i == 3 ? Tnaf.POW_2_WIDTH : (byte) 0;
    }

    public Draft_6455() {
        this(Collections.emptyList());
    }

    public Draft_6455(IExtension iExtension) {
        this(Collections.singletonList(iExtension));
    }

    public Draft_6455(List<IExtension> list) {
        this((List) list, Collections.singletonList(new Protocol("")));
    }

    public Draft_6455(List<IExtension> list, List<IProtocol> list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public Draft_6455(List<IExtension> list, int i) {
        this(list, Collections.singletonList(new Protocol("")), i);
    }

    public Draft_6455(List<IExtension> list, List<IProtocol> list2, int i) {
        this.log = LoggerFactory.getLogger(Draft_6455.class);
        this.extension = new DefaultExtension();
        this.reuseableRandom = new Random();
        if (list == null || list2 == null || i < 1) {
            throw new IllegalArgumentException();
        }
        this.knownExtensions = new ArrayList(list.size());
        this.knownProtocols = new ArrayList(list2.size());
        Object obj = null;
        this.byteBufferList = new ArrayList();
        for (IExtension iExtension : list) {
            if (iExtension.getClass().equals(DefaultExtension.class)) {
                obj = 1;
            }
        }
        this.knownExtensions.addAll(list);
        if (obj == null) {
            list = this.knownExtensions;
            list.add(list.size(), this.extension);
        }
        this.knownProtocols.addAll(list2);
        this.maxFrameSize = i;
    }

    public HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake) throws InvalidHandshakeException {
        if (readVersion(clientHandshake) != 13) {
            this.log.trace("acceptHandshakeAsServer - Wrong websocket version.");
            return HandshakeState.NOT_MATCHED;
        }
        HandshakeState handshakeState = HandshakeState.NOT_MATCHED;
        String fieldValue = clientHandshake.getFieldValue(SEC_WEB_SOCKET_EXTENSIONS);
        for (IExtension iExtension : this.knownExtensions) {
            if (iExtension.acceptProvidedExtensionAsServer(fieldValue)) {
                this.extension = iExtension;
                handshakeState = HandshakeState.MATCHED;
                this.log.trace("acceptHandshakeAsServer - Matching extension found: {}", this.extension);
                break;
            }
        }
        clientHandshake = containsRequestedProtocol(clientHandshake.getFieldValue(SEC_WEB_SOCKET_PROTOCOL));
        HandshakeState handshakeState2 = HandshakeState.MATCHED;
        if (clientHandshake == handshakeState2 && r0 == handshakeState2) {
            return handshakeState2;
        }
        this.log.trace("acceptHandshakeAsServer - No matching extension or protocol found.");
        return HandshakeState.NOT_MATCHED;
    }

    private HandshakeState containsRequestedProtocol(String str) {
        for (IProtocol iProtocol : this.knownProtocols) {
            if (iProtocol.acceptProvidedProtocol(str)) {
                this.protocol = iProtocol;
                this.log.trace("acceptHandshake - Matching protocol found: {}", this.protocol);
                return HandshakeState.MATCHED;
            }
        }
        return HandshakeState.NOT_MATCHED;
    }

    public HandshakeState acceptHandshakeAsClient(ClientHandshake clientHandshake, ServerHandshake serverHandshake) throws InvalidHandshakeException {
        if (basicAccept(serverHandshake)) {
            String str = SEC_WEB_SOCKET_KEY;
            if (clientHandshake.hasFieldValue(str)) {
                String str2 = SEC_WEB_SOCKET_ACCEPT;
                if (serverHandshake.hasFieldValue(str2)) {
                    if (generateFinalKey(clientHandshake.getFieldValue(str)).equals(serverHandshake.getFieldValue(str2)) == null) {
                        this.log.trace("acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
                        return HandshakeState.NOT_MATCHED;
                    }
                    clientHandshake = HandshakeState.NOT_MATCHED;
                    str = serverHandshake.getFieldValue(SEC_WEB_SOCKET_EXTENSIONS);
                    for (IExtension iExtension : this.knownExtensions) {
                        if (iExtension.acceptProvidedExtensionAsClient(str)) {
                            this.extension = iExtension;
                            clientHandshake = HandshakeState.MATCHED;
                            this.log.trace("acceptHandshakeAsClient - Matching extension found: {}", this.extension);
                            break;
                        }
                    }
                    serverHandshake = containsRequestedProtocol(serverHandshake.getFieldValue(SEC_WEB_SOCKET_PROTOCOL));
                    ClientHandshake clientHandshake2 = HandshakeState.MATCHED;
                    if (serverHandshake == clientHandshake2 && r5 == clientHandshake2) {
                        return clientHandshake2;
                    }
                    this.log.trace("acceptHandshakeAsClient - No matching extension or protocol found.");
                    return HandshakeState.NOT_MATCHED;
                }
            }
            this.log.trace("acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return HandshakeState.NOT_MATCHED;
        }
        this.log.trace("acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
        return HandshakeState.NOT_MATCHED;
    }

    public IExtension getExtension() {
        return this.extension;
    }

    public List<IExtension> getKnownExtensions() {
        return this.knownExtensions;
    }

    public IProtocol getProtocol() {
        return this.protocol;
    }

    public int getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public List<IProtocol> getKnownProtocols() {
        return this.knownProtocols;
    }

    public ClientHandshakeBuilder postProcessHandshakeRequestAsClient(ClientHandshakeBuilder clientHandshakeBuilder) {
        String str = "Upgrade";
        clientHandshakeBuilder.put(str, "websocket");
        clientHandshakeBuilder.put("Connection", str);
        byte[] bArr = new byte[16];
        this.reuseableRandom.nextBytes(bArr);
        clientHandshakeBuilder.put(SEC_WEB_SOCKET_KEY, Base64.encodeBytes(bArr));
        clientHandshakeBuilder.put("Sec-WebSocket-Version", SessionUser.AUTH_LOU_FENG);
        StringBuilder stringBuilder = new StringBuilder();
        Iterator it = this.knownExtensions.iterator();
        while (true) {
            String str2 = ", ";
            if (!it.hasNext()) {
                break;
            }
            IExtension iExtension = (IExtension) it.next();
            if (!(iExtension.getProvidedExtensionAsClient() == null || iExtension.getProvidedExtensionAsClient().length() == 0)) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(str2);
                }
                stringBuilder.append(iExtension.getProvidedExtensionAsClient());
            }
        }
        if (stringBuilder.length() != 0) {
            clientHandshakeBuilder.put(SEC_WEB_SOCKET_EXTENSIONS, stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        for (IProtocol iProtocol : this.knownProtocols) {
            if (iProtocol.getProvidedProtocol().length() != 0) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(str2);
                }
                stringBuilder.append(iProtocol.getProvidedProtocol());
            }
        }
        if (stringBuilder.length() != 0) {
            clientHandshakeBuilder.put(SEC_WEB_SOCKET_PROTOCOL, stringBuilder.toString());
        }
        return clientHandshakeBuilder;
    }

    public HandshakeBuilder postProcessHandshakeResponseAsServer(ClientHandshake clientHandshake, ServerHandshakeBuilder serverHandshakeBuilder) throws InvalidHandshakeException {
        serverHandshakeBuilder.put("Upgrade", "websocket");
        String str = "Connection";
        serverHandshakeBuilder.put(str, clientHandshake.getFieldValue(str));
        clientHandshake = clientHandshake.getFieldValue(SEC_WEB_SOCKET_KEY);
        if (clientHandshake != null) {
            serverHandshakeBuilder.put(SEC_WEB_SOCKET_ACCEPT, generateFinalKey(clientHandshake));
            if (getExtension().getProvidedExtensionAsServer().length() != null) {
                serverHandshakeBuilder.put(SEC_WEB_SOCKET_EXTENSIONS, getExtension().getProvidedExtensionAsServer());
            }
            if (!(getProtocol() == null || getProtocol().getProvidedProtocol().length() == null)) {
                serverHandshakeBuilder.put(SEC_WEB_SOCKET_PROTOCOL, getProtocol().getProvidedProtocol());
            }
            serverHandshakeBuilder.setHttpStatusMessage("Web Socket Protocol Handshake");
            serverHandshakeBuilder.put("Server", "TooTallNate Java-WebSocket");
            serverHandshakeBuilder.put("Date", getServerTime());
            return serverHandshakeBuilder;
        }
        throw new InvalidHandshakeException("missing Sec-WebSocket-Key");
    }

    public Draft copyInstance() {
        List arrayList = new ArrayList();
        for (IExtension copyInstance : getKnownExtensions()) {
            arrayList.add(copyInstance.copyInstance());
        }
        List arrayList2 = new ArrayList();
        for (IProtocol copyInstance2 : getKnownProtocols()) {
            arrayList2.add(copyInstance2.copyInstance());
        }
        return new Draft_6455(arrayList, arrayList2, this.maxFrameSize);
    }

    public ByteBuffer createBinaryFrame(Framedata framedata) {
        getExtension().encodeFrame(framedata);
        if (this.log.isTraceEnabled()) {
            this.log.trace("afterEnconding({}): {}", Integer.valueOf(framedata.getPayloadData().remaining()), framedata.getPayloadData().remaining() > 1000 ? "too big to display" : new String(framedata.getPayloadData().array()));
        }
        return createByteBufferFromFramedata(framedata);
    }

    private ByteBuffer createByteBufferFromFramedata(Framedata framedata) {
        ByteBuffer payloadData = framedata.getPayloadData();
        int i = 0;
        boolean z = this.role == Role.CLIENT;
        int sizeBytes = getSizeBytes(payloadData);
        ByteBuffer allocate = ByteBuffer.allocate((((sizeBytes > 1 ? sizeBytes + 1 : sizeBytes) + 1) + (z ? 4 : 0)) + payloadData.remaining());
        byte fromOpcode = (byte) (fromOpcode(framedata.getOpcode()) | ((byte) (framedata.isFin() ? -128 : 0)));
        if (framedata.isRSV1()) {
            fromOpcode = (byte) (fromOpcode | getRSVByte(1));
        }
        if (framedata.isRSV2()) {
            fromOpcode = (byte) (fromOpcode | getRSVByte(2));
        }
        if (framedata.isRSV3() != null) {
            fromOpcode = (byte) (getRSVByte(3) | fromOpcode);
        }
        allocate.put(fromOpcode);
        framedata = toByteArray((long) payloadData.remaining(), sizeBytes);
        if (sizeBytes == 1) {
            allocate.put((byte) (framedata[0] | getMaskByte(z)));
        } else if (sizeBytes == 2) {
            allocate.put((byte) (getMaskByte(z) | 126));
            allocate.put(framedata);
        } else if (sizeBytes == 8) {
            allocate.put((byte) (getMaskByte(z) | 127));
            allocate.put(framedata);
        } else {
            throw new IllegalStateException("Size representation not supported/specified");
        }
        if (z) {
            framedata = ByteBuffer.allocate(4);
            framedata.putInt(this.reuseableRandom.nextInt());
            allocate.put(framedata.array());
            while (payloadData.hasRemaining()) {
                allocate.put((byte) (payloadData.get() ^ framedata.get(i % 4)));
                i++;
            }
        } else {
            allocate.put(payloadData);
            payloadData.flip();
        }
        allocate.flip();
        return allocate;
    }

    private Framedata translateSingleFrame(ByteBuffer byteBuffer) throws IncompleteException, InvalidDataException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = 2;
            translateSingleFrameCheckPacketSize(remaining, 2);
            byte b = byteBuffer.get();
            boolean z = (b >> 8) != 0;
            boolean z2 = (b & 64) != 0;
            boolean z3 = (b & 32) != 0;
            boolean z4 = (b & 16) != 0;
            byte b2 = byteBuffer.get();
            Object obj = (b2 & -128) != 0 ? 1 : null;
            int i2 = (byte) (b2 & 127);
            Opcode toOpcode = toOpcode((byte) (b & 15));
            if (i2 < 0 || i2 > 125) {
                TranslatedPayloadMetaData translateSingleFramePayloadLength = translateSingleFramePayloadLength(byteBuffer, toOpcode, i2, remaining, 2);
                i2 = translateSingleFramePayloadLength.getPayloadLength();
                i = translateSingleFramePayloadLength.getRealPackageSize();
            }
            translateSingleFrameCheckLengthLimit((long) i2);
            translateSingleFrameCheckPacketSize(remaining, (i + (obj != null ? 4 : 0)) + i2);
            ByteBuffer allocate = ByteBuffer.allocate(checkAlloc(i2));
            if (obj != null) {
                byte[] bArr = new byte[4];
                byteBuffer.get(bArr);
                for (int i3 = 0; i3 < i2; i3++) {
                    allocate.put((byte) (byteBuffer.get() ^ bArr[i3 % 4]));
                }
            } else {
                allocate.put(byteBuffer.array(), byteBuffer.position(), allocate.limit());
                byteBuffer.position(byteBuffer.position() + allocate.limit());
            }
            byteBuffer = FramedataImpl1.get(toOpcode);
            byteBuffer.setFin(z);
            byteBuffer.setRSV1(z2);
            byteBuffer.setRSV2(z3);
            byteBuffer.setRSV3(z4);
            allocate.flip();
            byteBuffer.setPayload(allocate);
            getExtension().isFrameValid(byteBuffer);
            getExtension().decodeFrame(byteBuffer);
            if (this.log.isTraceEnabled()) {
                this.log.trace("afterDecoding({}): {}", Integer.valueOf(byteBuffer.getPayloadData().remaining()), byteBuffer.getPayloadData().remaining() > 1000 ? "too big to display" : new String(byteBuffer.getPayloadData().array()));
            }
            byteBuffer.isValid();
            return byteBuffer;
        }
        throw new IllegalArgumentException();
    }

    private TranslatedPayloadMetaData translateSingleFramePayloadLength(ByteBuffer byteBuffer, Opcode opcode, int i, int i2, int i3) throws InvalidFrameException, IncompleteException, LimitExceededException {
        if (opcode == Opcode.PING || opcode == Opcode.PONG || opcode == Opcode.CLOSING) {
            this.log.trace("Invalid frame: more than 125 octets");
            throw new InvalidFrameException("more than 125 octets");
        }
        if (i == 126) {
            i3 += 2;
            translateSingleFrameCheckPacketSize(i2, i3);
            i = new byte[3];
            i[1] = byteBuffer.get();
            i[2] = byteBuffer.get();
            byteBuffer = new BigInteger(i).intValue();
        } else {
            i3 += 8;
            translateSingleFrameCheckPacketSize(i2, i3);
            i = new byte[8];
            for (i2 = 0; i2 < 8; i2++) {
                i[i2] = byteBuffer.get();
            }
            byteBuffer = new BigInteger(i).longValue();
            translateSingleFrameCheckLengthLimit(byteBuffer);
            byteBuffer = (int) byteBuffer;
        }
        return new TranslatedPayloadMetaData(byteBuffer, i3);
    }

    private void translateSingleFrameCheckLengthLimit(long j) throws LimitExceededException {
        if (j <= 2147483647L) {
            int i = this.maxFrameSize;
            if (j > ((long) i)) {
                this.log.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i), Long.valueOf(j));
                throw new LimitExceededException("Payload limit reached.", this.maxFrameSize);
            } else if (j < 0) {
                this.log.trace("Limit underflow: Payloadsize is to little...");
                throw new LimitExceededException("Payloadsize is to little...");
            } else {
                return;
            }
        }
        this.log.trace("Limit exedeed: Payloadsize is to big...");
        throw new LimitExceededException("Payloadsize is to big...");
    }

    private void translateSingleFrameCheckPacketSize(int i, int i2) throws IncompleteException {
        if (i < i2) {
            this.log.trace("Incomplete frame: maxpacketsize < realpacketsize");
            throw new IncompleteException(i2);
        }
    }

    private int getSizeBytes(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    public List<Framedata> translateFrame(ByteBuffer byteBuffer) throws InvalidDataException {
        while (true) {
            List<Framedata> linkedList = new LinkedList();
            if (this.incompleteframe == null) {
                break;
            }
            try {
                break;
            } catch (IncompleteException e) {
                ByteBuffer allocate = ByteBuffer.allocate(checkAlloc(e.getPreferredSize()));
                this.incompleteframe.rewind();
                allocate.put(this.incompleteframe);
                this.incompleteframe = allocate;
            }
        }
        byteBuffer.mark();
        int remaining = byteBuffer.remaining();
        int remaining2 = this.incompleteframe.remaining();
        if (remaining2 > remaining) {
            this.incompleteframe.put(byteBuffer.array(), byteBuffer.position(), remaining);
            byteBuffer.position(byteBuffer.position() + remaining);
            return Collections.emptyList();
        }
        this.incompleteframe.put(byteBuffer.array(), byteBuffer.position(), remaining2);
        byteBuffer.position(byteBuffer.position() + remaining2);
        linkedList.add(translateSingleFrame((ByteBuffer) this.incompleteframe.duplicate().position(0)));
        this.incompleteframe = null;
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(translateSingleFrame(byteBuffer));
            } catch (IncompleteException e2) {
                byteBuffer.reset();
                this.incompleteframe = ByteBuffer.allocate(checkAlloc(e2.getPreferredSize()));
                this.incompleteframe.put(byteBuffer);
            }
        }
        return linkedList;
    }

    public List<Framedata> createFrames(ByteBuffer byteBuffer, boolean z) {
        FramedataImpl1 binaryFrame = new BinaryFrame();
        binaryFrame.setPayload(byteBuffer);
        binaryFrame.setTransferemasked(z);
        try {
            binaryFrame.isValid();
            return Collections.singletonList(binaryFrame);
        } catch (Throwable e) {
            throw new NotSendableException(e);
        }
    }

    public List<Framedata> createFrames(String str, boolean z) {
        FramedataImpl1 textFrame = new TextFrame();
        textFrame.setPayload(ByteBuffer.wrap(Charsetfunctions.utf8Bytes(str)));
        textFrame.setTransferemasked(z);
        try {
            textFrame.isValid();
            return Collections.singletonList(textFrame);
        } catch (Throwable e) {
            throw new NotSendableException(e);
        }
    }

    public void reset() {
        this.incompleteframe = null;
        IExtension iExtension = this.extension;
        if (iExtension != null) {
            iExtension.reset();
        }
        this.extension = new DefaultExtension();
        this.protocol = null;
    }

    private String getServerTime() {
        Calendar instance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.RFC822_DATE_PATTERN, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(instance.getTime());
    }

    private String generateFinalKey(String str) {
        str = str.trim();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(WebSocketProtocol.ACCEPT_MAGIC);
        str = stringBuilder.toString();
        try {
            return Base64.encodeBytes(MessageDigest.getInstance("SHA1").digest(str.getBytes()));
        } catch (String str2) {
            throw new IllegalStateException(str2);
        }
    }

    private byte[] toByteArray(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ((int) (j >>> (i2 - (i3 * 8))));
        }
        return bArr;
    }

    private byte fromOpcode(Opcode opcode) {
        if (opcode == Opcode.CONTINUOUS) {
            return null;
        }
        if (opcode == Opcode.TEXT) {
            return (byte) 1;
        }
        if (opcode == Opcode.BINARY) {
            return (byte) 2;
        }
        if (opcode == Opcode.CLOSING) {
            return (byte) 8;
        }
        if (opcode == Opcode.PING) {
            return (byte) 9;
        }
        if (opcode == Opcode.PONG) {
            return (byte) 10;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Don't know how to handle ");
        stringBuilder.append(opcode.toString());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private Opcode toOpcode(byte b) throws InvalidFrameException {
        if (b == (byte) 0) {
            return Opcode.CONTINUOUS;
        }
        if (b == (byte) 1) {
            return Opcode.TEXT;
        }
        if (b == (byte) 2) {
            return Opcode.BINARY;
        }
        switch (b) {
            case (byte) 8:
                return Opcode.CLOSING;
            case (byte) 9:
                return Opcode.PING;
            case (byte) 10:
                return Opcode.PONG;
            default:
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown opcode ");
                stringBuilder.append((short) b);
                throw new InvalidFrameException(stringBuilder.toString());
        }
    }

    public void processFrame(WebSocketImpl webSocketImpl, Framedata framedata) throws InvalidDataException {
        Opcode opcode = framedata.getOpcode();
        if (opcode == Opcode.CLOSING) {
            processFrameClosing(webSocketImpl, framedata);
        } else if (opcode == Opcode.PING) {
            webSocketImpl.getWebSocketListener().onWebsocketPing(webSocketImpl, framedata);
        } else if (opcode == Opcode.PONG) {
            webSocketImpl.updateLastPong();
            webSocketImpl.getWebSocketListener().onWebsocketPong(webSocketImpl, framedata);
        } else {
            if (framedata.isFin()) {
                if (opcode != Opcode.CONTINUOUS) {
                    if (this.currentContinuousFrame != null) {
                        this.log.error("Protocol error: Continuous frame sequence not completed.");
                        throw new InvalidDataException(1002, "Continuous frame sequence not completed.");
                    } else if (opcode == Opcode.TEXT) {
                        processFrameText(webSocketImpl, framedata);
                        return;
                    } else if (opcode == Opcode.BINARY) {
                        processFrameBinary(webSocketImpl, framedata);
                        return;
                    } else {
                        String str = "non control or continious frame expected";
                        this.log.error(str);
                        throw new InvalidDataException(1002, str);
                    }
                }
            }
            processFrameContinuousAndNonFin(webSocketImpl, framedata, opcode);
        }
    }

    private void processFrameContinuousAndNonFin(WebSocketImpl webSocketImpl, Framedata framedata, Opcode opcode) throws InvalidDataException {
        if (opcode != Opcode.CONTINUOUS) {
            processFrameIsNotFin(framedata);
        } else if (framedata.isFin()) {
            processFrameIsFin(webSocketImpl, framedata);
        } else if (this.currentContinuousFrame == null) {
            this.log.error("Protocol error: Continuous frame sequence was not started.");
            throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
        }
        if (opcode == Opcode.TEXT) {
            if (Charsetfunctions.isValidUTF8(framedata.getPayloadData()) == null) {
                this.log.error("Protocol error: Payload is not UTF8");
                throw new InvalidDataException(1007);
            }
        }
        if (opcode == Opcode.CONTINUOUS && this.currentContinuousFrame != null) {
            addToBufferList(framedata.getPayloadData());
        }
    }

    private void processFrameBinary(WebSocketImpl webSocketImpl, Framedata framedata) {
        try {
            webSocketImpl.getWebSocketListener().onWebsocketMessage((WebSocket) webSocketImpl, framedata.getPayloadData());
        } catch (Framedata framedata2) {
            logRuntimeException(webSocketImpl, framedata2);
        }
    }

    private void logRuntimeException(WebSocketImpl webSocketImpl, RuntimeException runtimeException) {
        this.log.error("Runtime exception during onWebsocketMessage", runtimeException);
        webSocketImpl.getWebSocketListener().onWebsocketError(webSocketImpl, runtimeException);
    }

    private void processFrameText(WebSocketImpl webSocketImpl, Framedata framedata) throws InvalidDataException {
        try {
            webSocketImpl.getWebSocketListener().onWebsocketMessage((WebSocket) webSocketImpl, Charsetfunctions.stringUtf8(framedata.getPayloadData()));
        } catch (Framedata framedata2) {
            logRuntimeException(webSocketImpl, framedata2);
        }
    }

    private void processFrameIsFin(WebSocketImpl webSocketImpl, Framedata framedata) throws InvalidDataException {
        if (this.currentContinuousFrame != null) {
            addToBufferList(framedata.getPayloadData());
            checkBufferLimit();
            if (this.currentContinuousFrame.getOpcode() == Opcode.TEXT) {
                ((FramedataImpl1) this.currentContinuousFrame).setPayload(getPayloadFromByteBufferList());
                ((FramedataImpl1) this.currentContinuousFrame).isValid();
                try {
                    webSocketImpl.getWebSocketListener().onWebsocketMessage((WebSocket) webSocketImpl, Charsetfunctions.stringUtf8(this.currentContinuousFrame.getPayloadData()));
                } catch (Framedata framedata2) {
                    logRuntimeException(webSocketImpl, framedata2);
                }
            } else if (this.currentContinuousFrame.getOpcode() == Opcode.BINARY) {
                ((FramedataImpl1) this.currentContinuousFrame).setPayload(getPayloadFromByteBufferList());
                ((FramedataImpl1) this.currentContinuousFrame).isValid();
                try {
                    webSocketImpl.getWebSocketListener().onWebsocketMessage((WebSocket) webSocketImpl, this.currentContinuousFrame.getPayloadData());
                } catch (Framedata framedata22) {
                    logRuntimeException(webSocketImpl, framedata22);
                }
            }
            this.currentContinuousFrame = null;
            clearBufferList();
            return;
        }
        this.log.trace("Protocol error: Previous continuous frame sequence not completed.");
        throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
    }

    private void processFrameIsNotFin(Framedata framedata) throws InvalidDataException {
        if (this.currentContinuousFrame == null) {
            this.currentContinuousFrame = framedata;
            addToBufferList(framedata.getPayloadData());
            checkBufferLimit();
            return;
        }
        this.log.trace("Protocol error: Previous continuous frame sequence not completed.");
        throw new InvalidDataException(1002, "Previous continuous frame sequence not completed.");
    }

    private void processFrameClosing(WebSocketImpl webSocketImpl, Framedata framedata) {
        int closeCode;
        if (framedata instanceof CloseFrame) {
            CloseFrame closeFrame = (CloseFrame) framedata;
            closeCode = closeFrame.getCloseCode();
            framedata = closeFrame.getMessage();
        } else {
            closeCode = 1005;
            framedata = "";
        }
        if (webSocketImpl.getReadyState() == ReadyState.CLOSING) {
            webSocketImpl.closeConnection(closeCode, framedata, true);
        } else if (getCloseHandshakeType() == CloseHandshakeType.TWOWAY) {
            webSocketImpl.close(closeCode, framedata, true);
        } else {
            webSocketImpl.flushAndClose(closeCode, framedata, false);
        }
    }

    private void clearBufferList() {
        synchronized (this.byteBufferList) {
            this.byteBufferList.clear();
        }
    }

    private void addToBufferList(ByteBuffer byteBuffer) {
        synchronized (this.byteBufferList) {
            this.byteBufferList.add(byteBuffer);
        }
    }

    private void checkBufferLimit() throws LimitExceededException {
        long byteBufferListSize = getByteBufferListSize();
        if (byteBufferListSize > ((long) this.maxFrameSize)) {
            clearBufferList();
            this.log.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.maxFrameSize), Long.valueOf(byteBufferListSize));
            throw new LimitExceededException(this.maxFrameSize);
        }
    }

    public CloseHandshakeType getCloseHandshakeType() {
        return CloseHandshakeType.TWOWAY;
    }

    public String toString() {
        StringBuilder stringBuilder;
        String draft = super.toString();
        if (getExtension() != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(draft);
            stringBuilder.append(" extension: ");
            stringBuilder.append(getExtension().toString());
            draft = stringBuilder.toString();
        }
        if (getProtocol() != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(draft);
            stringBuilder.append(" protocol: ");
            stringBuilder.append(getProtocol().toString());
            draft = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(draft);
        stringBuilder.append(" max frame size: ");
        stringBuilder.append(this.maxFrameSize);
        return stringBuilder.toString();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x0043;
    L_0x0007:
        r2 = org.java_websocket.drafts.Draft_6455.class;
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0010;
    L_0x000f:
        goto L_0x0043;
    L_0x0010:
        r5 = (org.java_websocket.drafts.Draft_6455) r5;
        r2 = r4.maxFrameSize;
        r3 = r5.getMaxFrameSize();
        if (r2 == r3) goto L_0x001b;
    L_0x001a:
        return r1;
    L_0x001b:
        r2 = r4.extension;
        if (r2 == 0) goto L_0x002a;
    L_0x001f:
        r3 = r5.getExtension();
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0031;
    L_0x0029:
        goto L_0x0030;
    L_0x002a:
        r2 = r5.getExtension();
        if (r2 == 0) goto L_0x0031;
    L_0x0030:
        return r1;
    L_0x0031:
        r2 = r4.protocol;
        r5 = r5.getProtocol();
        if (r2 == 0) goto L_0x003e;
    L_0x0039:
        r0 = r2.equals(r5);
        goto L_0x0042;
    L_0x003e:
        if (r5 != 0) goto L_0x0041;
    L_0x0040:
        goto L_0x0042;
    L_0x0041:
        r0 = 0;
    L_0x0042:
        return r0;
    L_0x0043:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.drafts.Draft_6455.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        IExtension iExtension = this.extension;
        int i = 0;
        int hashCode = (iExtension != null ? iExtension.hashCode() : 0) * 31;
        IProtocol iProtocol = this.protocol;
        if (iProtocol != null) {
            i = iProtocol.hashCode();
        }
        hashCode = (hashCode + i) * 31;
        i = this.maxFrameSize;
        return hashCode + (i ^ (i >>> 32));
    }

    private ByteBuffer getPayloadFromByteBufferList() throws LimitExceededException {
        ByteBuffer allocate;
        synchronized (this.byteBufferList) {
            long j = 0;
            for (ByteBuffer limit : this.byteBufferList) {
                j += (long) limit.limit();
            }
            checkBufferLimit();
            allocate = ByteBuffer.allocate((int) j);
            for (ByteBuffer put : this.byteBufferList) {
                allocate.put(put);
            }
        }
        allocate.flip();
        return allocate;
    }

    private long getByteBufferListSize() {
        long j;
        synchronized (this.byteBufferList) {
            j = 0;
            for (ByteBuffer limit : this.byteBufferList) {
                j += (long) limit.limit();
            }
        }
        return j;
    }
}
