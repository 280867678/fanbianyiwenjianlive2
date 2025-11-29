package org.bouncycastle.mime.smime;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.mime.Headers;
import org.bouncycastle.mime.MimeContext;
import org.bouncycastle.mime.MimeMultipartContext;
import org.bouncycastle.mime.MimeParserContext;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.io.TeeOutputStream;

public class SMimeMultipartContext implements MimeMultipartContext {
    private DigestCalculator[] calculators;
    private final SMimeParserContext parserContext;

    public SMimeMultipartContext(MimeParserContext mimeParserContext, Headers headers) {
        this.parserContext = (SMimeParserContext) mimeParserContext;
        this.calculators = createDigestCalculators(headers);
    }

    private org.bouncycastle.operator.DigestCalculator[] createDigestCalculators(org.bouncycastle.mime.Headers r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r6 = r6.getContentTypeAttributes();	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = "micalg";	 Catch:{ OperatorCreationException -> 0x0052 }
        r6 = r6.get(r0);	 Catch:{ OperatorCreationException -> 0x0052 }
        r6 = (java.lang.String) r6;	 Catch:{ OperatorCreationException -> 0x0052 }
        if (r6 == 0) goto L_0x004a;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x000e:
        r0 = 61;	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = r6.indexOf(r0);	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = r0 + 1;	 Catch:{ OperatorCreationException -> 0x0052 }
        r6 = r6.substring(r0);	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = ",";	 Catch:{ OperatorCreationException -> 0x0052 }
        r6 = r6.split(r0);	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = r6.length;	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = new org.bouncycastle.operator.DigestCalculator[r0];	 Catch:{ OperatorCreationException -> 0x0052 }
        r1 = 0;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x0024:
        r2 = r6.length;	 Catch:{ OperatorCreationException -> 0x0052 }
        if (r1 >= r2) goto L_0x0049;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x0027:
        r2 = r6[r1];	 Catch:{ OperatorCreationException -> 0x0052 }
        r2 = org.bouncycastle.mime.smime.SMimeUtils.lessQuotes(r2);	 Catch:{ OperatorCreationException -> 0x0052 }
        r2 = r2.trim();	 Catch:{ OperatorCreationException -> 0x0052 }
        r3 = r5.parserContext;	 Catch:{ OperatorCreationException -> 0x0052 }
        r3 = r3.getDigestCalculatorProvider();	 Catch:{ OperatorCreationException -> 0x0052 }
        r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ OperatorCreationException -> 0x0052 }
        r2 = org.bouncycastle.mime.smime.SMimeUtils.getDigestOID(r2);	 Catch:{ OperatorCreationException -> 0x0052 }
        r4.<init>(r2);	 Catch:{ OperatorCreationException -> 0x0052 }
        r2 = r3.get(r4);	 Catch:{ OperatorCreationException -> 0x0052 }
        r0[r1] = r2;	 Catch:{ OperatorCreationException -> 0x0052 }
        r1 = r1 + 1;	 Catch:{ OperatorCreationException -> 0x0052 }
        goto L_0x0024;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x0049:
        return r0;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x004a:
        r6 = new java.lang.IllegalStateException;	 Catch:{ OperatorCreationException -> 0x0052 }
        r0 = "No micalg field on content-type header";	 Catch:{ OperatorCreationException -> 0x0052 }
        r6.<init>(r0);	 Catch:{ OperatorCreationException -> 0x0052 }
        throw r6;	 Catch:{ OperatorCreationException -> 0x0052 }
    L_0x0052:
        r6 = 0;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mime.smime.SMimeMultipartContext.createDigestCalculators(org.bouncycastle.mime.Headers):org.bouncycastle.operator.DigestCalculator[]");
    }

    public InputStream applyContext(Headers headers, InputStream inputStream) throws IOException {
        return inputStream;
    }

    public MimeContext createContext(int i) throws IOException {
        return new SMimeMultipartContext$1(this, i);
    }

    DigestCalculator[] getDigestCalculators() {
        return this.calculators;
    }

    OutputStream getDigestOutputStream() {
        DigestCalculator[] digestCalculatorArr = this.calculators;
        int i = 1;
        if (digestCalculatorArr.length == 1) {
            return digestCalculatorArr[0].getOutputStream();
        }
        OutputStream outputStream = digestCalculatorArr[0].getOutputStream();
        while (true) {
            DigestCalculator[] digestCalculatorArr2 = this.calculators;
            if (i >= digestCalculatorArr2.length) {
                return outputStream;
            }
            i++;
            outputStream = new TeeOutputStream(digestCalculatorArr2[i].getOutputStream(), outputStream);
        }
    }
}
