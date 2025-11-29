package com.facebook.stetho.server;

import android.content.Context;
import android.net.LocalSocket;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class ProtocolDetectingSocketHandler extends SecureSocketHandler {
    private static final int SENSING_BUFFER_SIZE = 256;
    private final ArrayList<ProtocolDetectingSocketHandler$HandlerInfo> mHandlers = new ArrayList(2);

    public ProtocolDetectingSocketHandler(Context context) {
        super(context);
    }

    public void addHandler(ProtocolDetectingSocketHandler$MagicMatcher protocolDetectingSocketHandler$MagicMatcher, SocketLikeHandler socketLikeHandler) {
        this.mHandlers.add(new ProtocolDetectingSocketHandler$HandlerInfo(protocolDetectingSocketHandler$MagicMatcher, socketLikeHandler, null));
    }

    protected void onSecured(LocalSocket localSocket) throws IOException {
        InputStream leakyBufferedInputStream = new LeakyBufferedInputStream(localSocket.getInputStream(), 256);
        if (this.mHandlers.isEmpty()) {
            throw new IllegalStateException("No handlers added");
        }
        int size = this.mHandlers.size();
        for (int i = 0; i < size; i++) {
            ProtocolDetectingSocketHandler$HandlerInfo protocolDetectingSocketHandler$HandlerInfo = (ProtocolDetectingSocketHandler$HandlerInfo) this.mHandlers.get(i);
            leakyBufferedInputStream.mark(256);
            boolean matches = protocolDetectingSocketHandler$HandlerInfo.magicMatcher.matches(leakyBufferedInputStream);
            leakyBufferedInputStream.reset();
            if (matches) {
                protocolDetectingSocketHandler$HandlerInfo.handler.onAccepted(new SocketLike(localSocket, leakyBufferedInputStream));
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No matching handler, firstByte=");
        stringBuilder.append(leakyBufferedInputStream.read());
        throw new IOException(stringBuilder.toString());
    }
}
