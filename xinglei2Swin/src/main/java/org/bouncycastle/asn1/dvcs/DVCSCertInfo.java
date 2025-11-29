package org.bouncycastle.asn1.dvcs;

import com.seven.movie.common.utils.IOUtils;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class DVCSCertInfo extends ASN1Object {
    private static final int DEFAULT_VERSION = 1;
    private static final int TAG_CERTS = 3;
    private static final int TAG_DV_STATUS = 0;
    private static final int TAG_POLICY = 1;
    private static final int TAG_REQ_SIGNATURE = 2;
    private ASN1Sequence certs;
    private DVCSRequestInformation dvReqInfo;
    private PKIStatusInfo dvStatus;
    private Extensions extensions;
    private DigestInfo messageImprint;
    private PolicyInformation policy;
    private ASN1Set reqSignature;
    private DVCSTime responseTime;
    private ASN1Integer serialNumber;
    private int version = 1;

    private DVCSCertInfo(org.bouncycastle.asn1.ASN1Sequence r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r7.<init>();
        r0 = 1;
        r7.version = r0;
        r1 = 0;
        r2 = r8.getObjectAt(r1);
        r3 = 2;
        r4 = org.bouncycastle.asn1.ASN1Integer.getInstance(r2);	 Catch:{ IllegalArgumentException -> 0x001c }
        r4 = r4.intValueExact();	 Catch:{ IllegalArgumentException -> 0x001c }
        r7.version = r4;	 Catch:{ IllegalArgumentException -> 0x001c }
        r2 = r8.getObjectAt(r0);	 Catch:{ IllegalArgumentException -> 0x001a }
    L_0x001a:
        r4 = 2;
        goto L_0x001d;
    L_0x001c:
        r4 = 1;
    L_0x001d:
        r2 = org.bouncycastle.asn1.dvcs.DVCSRequestInformation.getInstance(r2);
        r7.dvReqInfo = r2;
        r2 = r4 + 1;
        r4 = r8.getObjectAt(r4);
        r4 = org.bouncycastle.asn1.x509.DigestInfo.getInstance(r4);
        r7.messageImprint = r4;
        r4 = r2 + 1;
        r2 = r8.getObjectAt(r2);
        r2 = org.bouncycastle.asn1.ASN1Integer.getInstance(r2);
        r7.serialNumber = r2;
        r2 = r4 + 1;
        r4 = r8.getObjectAt(r4);
        r4 = org.bouncycastle.asn1.dvcs.DVCSTime.getInstance(r4);
        r7.responseTime = r4;
    L_0x0047:
        r4 = r8.size();
        if (r2 >= r4) goto L_0x00a7;
    L_0x004d:
        r4 = r2 + 1;
        r2 = r8.getObjectAt(r2);
        r5 = r2 instanceof org.bouncycastle.asn1.ASN1TaggedObject;
        if (r5 == 0) goto L_0x009f;
    L_0x0057:
        r2 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r2);
        r5 = r2.getTagNo();
        if (r5 == 0) goto L_0x0098;
    L_0x0061:
        if (r5 == r0) goto L_0x008d;
    L_0x0063:
        if (r5 == r3) goto L_0x0086;
    L_0x0065:
        r6 = 3;
        if (r5 != r6) goto L_0x006f;
    L_0x0068:
        r2 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r2, r1);
        r7.certs = r2;
        goto L_0x00a5;
    L_0x006f:
        r8 = new java.lang.IllegalArgumentException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unknown tag encountered: ";
        r0.append(r1);
        r0.append(r5);
        r0 = r0.toString();
        r8.<init>(r0);
        throw r8;
    L_0x0086:
        r2 = org.bouncycastle.asn1.ASN1Set.getInstance(r2, r1);
        r7.reqSignature = r2;
        goto L_0x00a5;
    L_0x008d:
        r2 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r2, r1);
        r2 = org.bouncycastle.asn1.x509.PolicyInformation.getInstance(r2);
        r7.policy = r2;
        goto L_0x00a5;
    L_0x0098:
        r2 = org.bouncycastle.asn1.cmp.PKIStatusInfo.getInstance(r2, r1);
        r7.dvStatus = r2;
        goto L_0x00a5;
    L_0x009f:
        r2 = org.bouncycastle.asn1.x509.Extensions.getInstance(r2);	 Catch:{ IllegalArgumentException -> 0x00a5 }
        r7.extensions = r2;	 Catch:{ IllegalArgumentException -> 0x00a5 }
    L_0x00a5:
        r2 = r4;
        goto L_0x0047;
    L_0x00a7:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.dvcs.DVCSCertInfo.<init>(org.bouncycastle.asn1.ASN1Sequence):void");
    }

    public DVCSCertInfo(DVCSRequestInformation dVCSRequestInformation, DigestInfo digestInfo, ASN1Integer aSN1Integer, DVCSTime dVCSTime) {
        this.dvReqInfo = dVCSRequestInformation;
        this.messageImprint = digestInfo;
        this.serialNumber = aSN1Integer;
        this.responseTime = dVCSTime;
    }

    public static DVCSCertInfo getInstance(Object obj) {
        return obj instanceof DVCSCertInfo ? (DVCSCertInfo) obj : obj != null ? new DVCSCertInfo(ASN1Sequence.getInstance(obj)) : null;
    }

    public static DVCSCertInfo getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    private void setDvReqInfo(DVCSRequestInformation dVCSRequestInformation) {
        this.dvReqInfo = dVCSRequestInformation;
    }

    private void setMessageImprint(DigestInfo digestInfo) {
        this.messageImprint = digestInfo;
    }

    private void setVersion(int i) {
        this.version = i;
    }

    public TargetEtcChain[] getCerts() {
        ASN1Sequence aSN1Sequence = this.certs;
        return aSN1Sequence != null ? TargetEtcChain.arrayFromSequence(aSN1Sequence) : null;
    }

    public DVCSRequestInformation getDvReqInfo() {
        return this.dvReqInfo;
    }

    public PKIStatusInfo getDvStatus() {
        return this.dvStatus;
    }

    public Extensions getExtensions() {
        return this.extensions;
    }

    public DigestInfo getMessageImprint() {
        return this.messageImprint;
    }

    public PolicyInformation getPolicy() {
        return this.policy;
    }

    public ASN1Set getReqSignature() {
        return this.reqSignature;
    }

    public DVCSTime getResponseTime() {
        return this.responseTime;
    }

    public ASN1Integer getSerialNumber() {
        return this.serialNumber;
    }

    public int getVersion() {
        return this.version;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(10);
        int i = this.version;
        if (i != 1) {
            aSN1EncodableVector.add(new ASN1Integer((long) i));
        }
        aSN1EncodableVector.add(this.dvReqInfo);
        aSN1EncodableVector.add(this.messageImprint);
        aSN1EncodableVector.add(this.serialNumber);
        aSN1EncodableVector.add(this.responseTime);
        ASN1Encodable aSN1Encodable = this.dvStatus;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 0, aSN1Encodable));
        }
        aSN1Encodable = this.policy;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 1, aSN1Encodable));
        }
        aSN1Encodable = this.reqSignature;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 2, aSN1Encodable));
        }
        aSN1Encodable = this.certs;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 3, aSN1Encodable));
        }
        aSN1Encodable = this.extensions;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        return new DERSequence(aSN1EncodableVector);
    }

    public String toString() {
        StringBuilder stringBuilder;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DVCSCertInfo {\n");
        int i = this.version;
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        if (i != 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("version: ");
            stringBuilder.append(this.version);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("dvReqInfo: ");
        stringBuilder.append(this.dvReqInfo);
        stringBuilder.append(str);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("messageImprint: ");
        stringBuilder.append(this.messageImprint);
        stringBuilder.append(str);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("serialNumber: ");
        stringBuilder.append(this.serialNumber);
        stringBuilder.append(str);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("responseTime: ");
        stringBuilder.append(this.responseTime);
        stringBuilder.append(str);
        stringBuffer.append(stringBuilder.toString());
        if (this.dvStatus != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("dvStatus: ");
            stringBuilder.append(this.dvStatus);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        if (this.policy != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("policy: ");
            stringBuilder.append(this.policy);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        if (this.reqSignature != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("reqSignature: ");
            stringBuilder.append(this.reqSignature);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        if (this.certs != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("certs: ");
            stringBuilder.append(this.certs);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        if (this.extensions != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("extensions: ");
            stringBuilder.append(this.extensions);
            stringBuilder.append(str);
            stringBuffer.append(stringBuilder.toString());
        }
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }
}
