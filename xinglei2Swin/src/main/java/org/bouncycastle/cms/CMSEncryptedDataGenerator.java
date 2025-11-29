package org.bouncycastle.cms;

import org.bouncycastle.operator.OutputEncryptor;

public class CMSEncryptedDataGenerator extends CMSEncryptedGenerator {
    private org.bouncycastle.cms.CMSEncryptedData doGenerate(org.bouncycastle.cms.CMSTypedData r4, org.bouncycastle.operator.OutputEncryptor r5) throws org.bouncycastle.cms.CMSException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new java.io.ByteArrayOutputStream;
        r0.<init>();
        r1 = r5.getOutputStream(r0);	 Catch:{ IOException -> 0x004f }
        r4.write(r1);	 Catch:{ IOException -> 0x004f }
        r1.close();	 Catch:{ IOException -> 0x004f }
        r0 = r0.toByteArray();
        r5 = r5.getAlgorithmIdentifier();
        r1 = new org.bouncycastle.asn1.BEROctetString;
        r1.<init>(r0);
        r0 = new org.bouncycastle.asn1.cms.EncryptedContentInfo;
        r4 = r4.getContentType();
        r0.<init>(r4, r5, r1);
        r4 = 0;
        r5 = r3.unprotectedAttributeGenerator;
        if (r5 == 0) goto L_0x003d;
    L_0x002a:
        r4 = new java.util.HashMap;
        r4.<init>();
        r4 = r5.getAttributes(r4);
        r5 = new org.bouncycastle.asn1.BERSet;
        r4 = r4.toASN1EncodableVector();
        r5.<init>(r4);
        r4 = r5;
    L_0x003d:
        r5 = new org.bouncycastle.asn1.cms.ContentInfo;
        r1 = org.bouncycastle.asn1.cms.CMSObjectIdentifiers.encryptedData;
        r2 = new org.bouncycastle.asn1.cms.EncryptedData;
        r2.<init>(r0, r4);
        r5.<init>(r1, r2);
        r4 = new org.bouncycastle.cms.CMSEncryptedData;
        r4.<init>(r5);
        return r4;
    L_0x004f:
        r4 = new org.bouncycastle.cms.CMSException;
        r5 = "";
        r4.<init>(r5);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.CMSEncryptedDataGenerator.doGenerate(org.bouncycastle.cms.CMSTypedData, org.bouncycastle.operator.OutputEncryptor):org.bouncycastle.cms.CMSEncryptedData");
    }

    public CMSEncryptedData generate(CMSTypedData cMSTypedData, OutputEncryptor outputEncryptor) throws CMSException {
        return doGenerate(cMSTypedData, outputEncryptor);
    }
}
