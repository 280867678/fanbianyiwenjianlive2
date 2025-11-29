package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

class ConstructedOctetStream extends InputStream {
    private InputStream _currentStream;
    private boolean _first = true;
    private final ASN1StreamParser _parser;

    ConstructedOctetStream(ASN1StreamParser aSN1StreamParser) {
        this._parser = aSN1StreamParser;
    }

    private ASN1OctetStringParser getNextParser() throws IOException {
        ASN1Encodable readObject = this._parser.readObject();
        if (readObject == null) {
            return null;
        }
        if (readObject instanceof ASN1OctetStringParser) {
            return (ASN1OctetStringParser) readObject;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown object encountered: ");
        stringBuilder.append(readObject.getClass());
        throw new IOException(stringBuilder.toString());
    }

    public int read() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r3._currentStream;
        r1 = -1;
        if (r0 != 0) goto L_0x0015;
    L_0x0005:
        r0 = r3._first;
        if (r0 != 0) goto L_0x000a;
    L_0x0009:
        return r1;
    L_0x000a:
        r0 = r3.getNextParser();
        if (r0 != 0) goto L_0x0011;
    L_0x0010:
        return r1;
    L_0x0011:
        r2 = 0;
        r3._first = r2;
        goto L_0x0028;
    L_0x0015:
        r0 = r3._currentStream;
        r0 = r0.read();
        if (r0 < 0) goto L_0x001e;
    L_0x001d:
        return r0;
    L_0x001e:
        r0 = r3.getNextParser();
        if (r0 != 0) goto L_0x0028;
    L_0x0024:
        r0 = 0;
        r3._currentStream = r0;
        return r1;
    L_0x0028:
        r0 = r0.getOctetStream();
        r3._currentStream = r0;
        goto L_0x0015;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ConstructedOctetStream.read():int");
    }

    public int read(byte[] r6, int r7, int r8) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = r5._currentStream;
        r1 = 0;
        r2 = -1;
        if (r0 != 0) goto L_0x001a;
    L_0x0006:
        r0 = r5._first;
        if (r0 != 0) goto L_0x000b;
    L_0x000a:
        return r2;
    L_0x000b:
        r0 = r5.getNextParser();
        if (r0 != 0) goto L_0x0012;
    L_0x0011:
        return r2;
    L_0x0012:
        r5._first = r1;
    L_0x0014:
        r0 = r0.getOctetStream();
        r5._currentStream = r0;
    L_0x001a:
        r0 = r5._currentStream;
        r3 = r7 + r1;
        r4 = r8 - r1;
        r0 = r0.read(r6, r3, r4);
        if (r0 < 0) goto L_0x002a;
    L_0x0026:
        r1 = r1 + r0;
        if (r1 != r8) goto L_0x001a;
    L_0x0029:
        return r1;
    L_0x002a:
        r0 = r5.getNextParser();
        if (r0 != 0) goto L_0x0014;
    L_0x0030:
        r6 = 0;
        r5._currentStream = r6;
        r6 = 1;
        if (r1 >= r6) goto L_0x0037;
    L_0x0036:
        r1 = -1;
    L_0x0037:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ConstructedOctetStream.read(byte[], int, int):int");
    }
}
