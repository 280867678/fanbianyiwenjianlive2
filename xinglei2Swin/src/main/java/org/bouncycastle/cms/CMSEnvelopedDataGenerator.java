package org.bouncycastle.cms;

import org.bouncycastle.operator.OutputEncryptor;

public class CMSEnvelopedDataGenerator extends CMSEnvelopedGenerator {
    private org.bouncycastle.cms.CMSEnvelopedData doGenerate(org.bouncycastle.cms.CMSTypedData r7, org.bouncycastle.operator.OutputEncryptor r8) throws org.bouncycastle.cms.CMSException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r0.<init>();
        r1 = new java.io.ByteArrayOutputStream;
        r1.<init>();
        r2 = r8.getOutputStream(r1);	 Catch:{ IOException -> 0x0079 }
        r7.write(r2);	 Catch:{ IOException -> 0x0079 }
        r2.close();	 Catch:{ IOException -> 0x0079 }
        r1 = r1.toByteArray();
        r2 = r8.getAlgorithmIdentifier();
        r3 = new org.bouncycastle.asn1.BEROctetString;
        r3.<init>(r1);
        r8 = r8.getKey();
        r1 = r6.recipientInfoGenerators;
        r1 = r1.iterator();
    L_0x002b:
        r4 = r1.hasNext();
        if (r4 == 0) goto L_0x003f;
    L_0x0031:
        r4 = r1.next();
        r4 = (org.bouncycastle.cms.RecipientInfoGenerator) r4;
        r4 = r4.generate(r8);
        r0.add(r4);
        goto L_0x002b;
    L_0x003f:
        r8 = new org.bouncycastle.asn1.cms.EncryptedContentInfo;
        r7 = r7.getContentType();
        r8.<init>(r7, r2, r3);
        r7 = 0;
        r1 = r6.unprotectedAttributeGenerator;
        if (r1 == 0) goto L_0x0060;
    L_0x004d:
        r7 = new java.util.HashMap;
        r7.<init>();
        r7 = r1.getAttributes(r7);
        r1 = new org.bouncycastle.asn1.BERSet;
        r7 = r7.toASN1EncodableVector();
        r1.<init>(r7);
        r7 = r1;
    L_0x0060:
        r1 = new org.bouncycastle.asn1.cms.ContentInfo;
        r2 = org.bouncycastle.asn1.cms.CMSObjectIdentifiers.envelopedData;
        r3 = new org.bouncycastle.asn1.cms.EnvelopedData;
        r4 = r6.originatorInfo;
        r5 = new org.bouncycastle.asn1.DERSet;
        r5.<init>(r0);
        r3.<init>(r4, r5, r8, r7);
        r1.<init>(r2, r3);
        r7 = new org.bouncycastle.cms.CMSEnvelopedData;
        r7.<init>(r1);
        return r7;
    L_0x0079:
        r7 = new org.bouncycastle.cms.CMSException;
        r8 = "";
        r7.<init>(r8);
        goto L_0x0082;
    L_0x0081:
        throw r7;
    L_0x0082:
        goto L_0x0081;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.CMSEnvelopedDataGenerator.doGenerate(org.bouncycastle.cms.CMSTypedData, org.bouncycastle.operator.OutputEncryptor):org.bouncycastle.cms.CMSEnvelopedData");
    }

    public CMSEnvelopedData generate(CMSTypedData cMSTypedData, OutputEncryptor outputEncryptor) throws CMSException {
        return doGenerate(cMSTypedData, outputEncryptor);
    }
}
