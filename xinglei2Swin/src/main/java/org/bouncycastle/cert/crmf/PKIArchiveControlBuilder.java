package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.cms.EnvelopedData;
import org.bouncycastle.asn1.crmf.EncryptedKey;
import org.bouncycastle.asn1.crmf.PKIArchiveOptions;
import org.bouncycastle.cms.CMSEnvelopedDataGenerator;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSProcessableByteArray;
import org.bouncycastle.cms.RecipientInfoGenerator;
import org.bouncycastle.operator.OutputEncryptor;

public class PKIArchiveControlBuilder {
    private CMSEnvelopedDataGenerator envGen;
    private CMSProcessableByteArray keyContent;

    public PKIArchiveControlBuilder(org.bouncycastle.asn1.pkcs.PrivateKeyInfo r2, org.bouncycastle.asn1.x509.GeneralName r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.<init>();
        r0 = new org.bouncycastle.asn1.crmf.EncKeyWithID;
        r0.<init>(r2, r3);
        r2 = new org.bouncycastle.cms.CMSProcessableByteArray;	 Catch:{ IOException -> 0x001d }
        r3 = org.bouncycastle.asn1.crmf.CRMFObjectIdentifiers.id_ct_encKeyWithID;	 Catch:{ IOException -> 0x001d }
        r0 = r0.getEncoded();	 Catch:{ IOException -> 0x001d }
        r2.<init>(r3, r0);	 Catch:{ IOException -> 0x001d }
        r1.keyContent = r2;	 Catch:{ IOException -> 0x001d }
        r2 = new org.bouncycastle.cms.CMSEnvelopedDataGenerator;
        r2.<init>();
        r1.envGen = r2;
        return;
    L_0x001d:
        r2 = new java.lang.IllegalStateException;
        r3 = "unable to encode key and general name info";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.PKIArchiveControlBuilder.<init>(org.bouncycastle.asn1.pkcs.PrivateKeyInfo, org.bouncycastle.asn1.x509.GeneralName):void");
    }

    public PKIArchiveControlBuilder addRecipientGenerator(RecipientInfoGenerator recipientInfoGenerator) {
        this.envGen.addRecipientInfoGenerator(recipientInfoGenerator);
        return this;
    }

    public PKIArchiveControl build(OutputEncryptor outputEncryptor) throws CMSException {
        return new PKIArchiveControl(new PKIArchiveOptions(new EncryptedKey(EnvelopedData.getInstance(this.envGen.generate(this.keyContent, outputEncryptor).toASN1Structure().getContent()))));
    }
}
