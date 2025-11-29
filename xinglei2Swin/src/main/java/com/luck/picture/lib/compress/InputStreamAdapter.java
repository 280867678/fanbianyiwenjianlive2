package com.luck.picture.lib.compress;

import java.io.IOException;
import java.io.InputStream;

public abstract class InputStreamAdapter implements InputStreamProvider {
    private InputStream inputStream;

    public abstract InputStream openInternal() throws IOException;

    public InputStream open() throws IOException {
        close();
        this.inputStream = openInternal();
        return this.inputStream;
    }

    public void close() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.inputStream;
        if (r0 == 0) goto L_0x000f;
    L_0x0004:
        r1 = 0;
        r0.close();	 Catch:{ IOException -> 0x000d, all -> 0x0009 }
        goto L_0x000d;
    L_0x0009:
        r0 = move-exception;
        r2.inputStream = r1;
        throw r0;
    L_0x000d:
        r2.inputStream = r1;
    L_0x000f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.compress.InputStreamAdapter.close():void");
    }
}
