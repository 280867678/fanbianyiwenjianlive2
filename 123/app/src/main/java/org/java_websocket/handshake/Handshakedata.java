package org.java_websocket.handshake;

import java.util.Iterator;

/* loaded from: classes11.dex */
public interface Handshakedata {
    byte[] getContent();

    String getFieldValue(String str);

    boolean hasFieldValue(String str);

    Iterator<String> iterateHttpFields();
}
