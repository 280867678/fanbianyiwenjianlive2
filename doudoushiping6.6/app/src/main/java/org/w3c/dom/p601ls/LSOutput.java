package org.w3c.dom.p601ls;

import java.io.OutputStream;
import java.io.Writer;

/* renamed from: org.w3c.dom.ls.LSOutput */
/* loaded from: classes.dex */
public interface LSOutput {
    OutputStream getByteStream();

    Writer getCharacterStream();

    String getEncoding();

    String getSystemId();

    void setByteStream(OutputStream outputStream);

    void setCharacterStream(Writer writer);

    void setEncoding(String str);

    void setSystemId(String str);
}
