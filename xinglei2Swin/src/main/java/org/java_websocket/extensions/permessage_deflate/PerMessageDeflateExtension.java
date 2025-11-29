package org.java_websocket.extensions.permessage_deflate;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import org.java_websocket.enums.Opcode;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.extensions.CompressionExtension;
import org.java_websocket.extensions.ExtensionRequestData;
import org.java_websocket.extensions.IExtension;
import org.java_websocket.framing.BinaryFrame;
import org.java_websocket.framing.ContinuousFrame;
import org.java_websocket.framing.DataFrame;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.FramedataImpl1;
import org.java_websocket.framing.TextFrame;

public class PerMessageDeflateExtension extends CompressionExtension {
    private static final int BUFFER_SIZE = 1024;
    private static final String CLIENT_MAX_WINDOW_BITS = "client_max_window_bits";
    private static final String CLIENT_NO_CONTEXT_TAKEOVER = "client_no_context_takeover";
    private static final String EXTENSION_REGISTERED_NAME = "permessage-deflate";
    private static final String SERVER_MAX_WINDOW_BITS = "server_max_window_bits";
    private static final String SERVER_NO_CONTEXT_TAKEOVER = "server_no_context_takeover";
    private static final byte[] TAIL_BYTES = new byte[]{(byte) 0, (byte) 0, (byte) -1, (byte) -1};
    private static final int clientMaxWindowBits = 32768;
    private static final int serverMaxWindowBits = 32768;
    private boolean clientNoContextTakeover = false;
    private Deflater deflater = new Deflater(-1, true);
    private Inflater inflater = new Inflater(true);
    private Map<String, String> requestedParameters = new LinkedHashMap();
    private boolean serverNoContextTakeover = true;

    public String toString() {
        return "PerMessageDeflateExtension";
    }

    public void decodeFrame(Framedata framedata) throws InvalidDataException {
        if (framedata instanceof DataFrame) {
            if (framedata.getOpcode() == Opcode.CONTINUOUS) {
                if (framedata.isRSV1()) {
                    throw new InvalidDataException(1008, "RSV1 bit can only be set for the first frame.");
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                decompress(framedata.getPayloadData().array(), byteArrayOutputStream);
                if (this.inflater.getRemaining() > 0) {
                    this.inflater = new Inflater(true);
                    decompress(framedata.getPayloadData().array(), byteArrayOutputStream);
                }
                if (framedata.isFin()) {
                    decompress(TAIL_BYTES, byteArrayOutputStream);
                    if (this.clientNoContextTakeover) {
                        this.inflater = new Inflater(true);
                    }
                }
                if (framedata.isRSV1()) {
                    ((DataFrame) framedata).setRSV1(false);
                }
                ((FramedataImpl1) framedata).setPayload(ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size()));
            } catch (Framedata framedata2) {
                throw new InvalidDataException(1008, framedata2.getMessage());
            }
        }
    }

    private void decompress(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) throws DataFormatException {
        this.inflater.setInput(bArr);
        bArr = new byte[1024];
        while (true) {
            int inflate = this.inflater.inflate(bArr);
            if (inflate > 0) {
                byteArrayOutputStream.write(bArr, 0, inflate);
            } else {
                return;
            }
        }
    }

    public void encodeFrame(Framedata framedata) {
        if (framedata instanceof DataFrame) {
            if (!(framedata instanceof ContinuousFrame)) {
                ((DataFrame) framedata).setRSV1(true);
            }
            this.deflater.setInput(framedata.getPayloadData().array());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int deflate = this.deflater.deflate(bArr, 0, bArr.length, 2);
                if (deflate <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, deflate);
            }
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            int length = toByteArray.length;
            if (framedata.isFin()) {
                if (endsWithTail(toByteArray)) {
                    length -= TAIL_BYTES.length;
                }
                if (this.serverNoContextTakeover) {
                    this.deflater.end();
                    this.deflater = new Deflater(-1, true);
                }
            }
            ((FramedataImpl1) framedata).setPayload(ByteBuffer.wrap(toByteArray, 0, length));
        }
    }

    private boolean endsWithTail(byte[] bArr) {
        if (bArr.length < 4) {
            return false;
        }
        int length = bArr.length;
        int i = 0;
        while (true) {
            byte[] bArr2 = TAIL_BYTES;
            if (i >= bArr2.length) {
                return 1;
            }
            if (bArr2[i] != bArr[(length - bArr2.length) + i]) {
                return false;
            }
            i++;
        }
    }

    public boolean acceptProvidedExtensionAsServer(String str) {
        for (String parseExtensionRequest : str.split(",")) {
            ExtensionRequestData parseExtensionRequest2 = ExtensionRequestData.parseExtensionRequest(parseExtensionRequest);
            if ("permessage-deflate".equalsIgnoreCase(parseExtensionRequest2.getExtensionName())) {
                this.requestedParameters.putAll(parseExtensionRequest2.getExtensionParameters());
                if (this.requestedParameters.containsKey(CLIENT_NO_CONTEXT_TAKEOVER) != null) {
                    this.clientNoContextTakeover = true;
                }
                return true;
            }
        }
        return false;
    }

    public boolean acceptProvidedExtensionAsClient(String str) {
        for (String parseExtensionRequest : str.split(",")) {
            ExtensionRequestData parseExtensionRequest2 = ExtensionRequestData.parseExtensionRequest(parseExtensionRequest);
            if ("permessage-deflate".equalsIgnoreCase(parseExtensionRequest2.getExtensionName())) {
                parseExtensionRequest2.getExtensionParameters();
                return true;
            }
        }
        return false;
    }

    public String getProvidedExtensionAsClient() {
        this.requestedParameters.put(CLIENT_NO_CONTEXT_TAKEOVER, ExtensionRequestData.EMPTY_VALUE);
        this.requestedParameters.put(SERVER_NO_CONTEXT_TAKEOVER, ExtensionRequestData.EMPTY_VALUE);
        return "permessage-deflate; server_no_context_takeover; client_no_context_takeover";
    }

    public String getProvidedExtensionAsServer() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("permessage-deflate; server_no_context_takeover");
        stringBuilder.append(this.clientNoContextTakeover ? "; client_no_context_takeover" : "");
        return stringBuilder.toString();
    }

    public IExtension copyInstance() {
        return new PerMessageDeflateExtension();
    }

    public void isFrameValid(Framedata framedata) throws InvalidDataException {
        if (((framedata instanceof TextFrame) || (framedata instanceof BinaryFrame)) && !framedata.isRSV1()) {
            throw new InvalidFrameException("RSV1 bit must be set for DataFrames.");
        }
        if (framedata instanceof ContinuousFrame) {
            if (framedata.isRSV1() || framedata.isRSV2() || framedata.isRSV3()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("bad rsv RSV1: ");
                stringBuilder.append(framedata.isRSV1());
                stringBuilder.append(" RSV2: ");
                stringBuilder.append(framedata.isRSV2());
                stringBuilder.append(" RSV3: ");
                stringBuilder.append(framedata.isRSV3());
                throw new InvalidFrameException(stringBuilder.toString());
            }
        }
        super.isFrameValid(framedata);
    }
}
