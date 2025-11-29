package com.seven.movie.hotfix.pack.axmleditor.decode;

import java.io.IOException;

/* loaded from: classes12.dex */
public interface IAXMLSerialize {
    int getSize();

    int getType();

    void read(IntReader intReader) throws IOException;

    void setSize(int i);

    void setType(int i);

    void write(IntWriter intWriter) throws IOException;
}
