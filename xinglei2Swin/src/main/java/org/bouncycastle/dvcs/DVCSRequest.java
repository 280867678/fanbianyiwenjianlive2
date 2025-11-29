package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.SignedData;
import org.bouncycastle.asn1.dvcs.DVCSObjectIdentifiers;
import org.bouncycastle.asn1.dvcs.ServiceType;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cms.CMSSignedData;

public class DVCSRequest extends DVCSMessage {
    private org.bouncycastle.asn1.dvcs.DVCSRequest asn1;
    private DVCSRequestData data;
    private DVCSRequestInfo reqInfo;

    public DVCSRequest(ContentInfo contentInfo) throws DVCSConstructionException {
        super(contentInfo);
        if (DVCSObjectIdentifiers.id_ct_DVCSRequestData.equals(contentInfo.getContentType())) {
            StringBuilder stringBuilder;
            try {
                DVCSRequestData cPDRequestData;
                this.asn1 = contentInfo.getContent().toASN1Primitive() instanceof ASN1Sequence ? org.bouncycastle.asn1.dvcs.DVCSRequest.getInstance(contentInfo.getContent()) : org.bouncycastle.asn1.dvcs.DVCSRequest.getInstance(ASN1OctetString.getInstance(contentInfo.getContent()).getOctets());
                this.reqInfo = new DVCSRequestInfo(this.asn1.getRequestInformation());
                int serviceType = this.reqInfo.getServiceType();
                if (serviceType == ServiceType.CPD.getValue().intValue()) {
                    cPDRequestData = new CPDRequestData(this.asn1.getData());
                } else if (serviceType == ServiceType.VSD.getValue().intValue()) {
                    cPDRequestData = new VSDRequestData(this.asn1.getData());
                } else if (serviceType == ServiceType.VPKC.getValue().intValue()) {
                    cPDRequestData = new VPKCRequestData(this.asn1.getData());
                } else if (serviceType == ServiceType.CCPD.getValue().intValue()) {
                    cPDRequestData = new CCPDRequestData(this.asn1.getData());
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown service type: ");
                    stringBuilder.append(serviceType);
                    throw new DVCSConstructionException(stringBuilder.toString());
                }
                this.data = cPDRequestData;
                return;
            } catch (Throwable e) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to parse content: ");
                stringBuilder.append(e.getMessage());
                throw new DVCSConstructionException(stringBuilder.toString(), e);
            }
        }
        throw new DVCSConstructionException("ContentInfo not a DVCS Request");
    }

    public DVCSRequest(CMSSignedData cMSSignedData) throws DVCSConstructionException {
        this(SignedData.getInstance(cMSSignedData.toASN1Structure().getContent()).getEncapContentInfo());
    }

    public ASN1Encodable getContent() {
        return this.asn1;
    }

    public DVCSRequestData getData() {
        return this.data;
    }

    public DVCSRequestInfo getRequestInfo() {
        return this.reqInfo;
    }

    public GeneralName getTransactionIdentifier() {
        return this.asn1.getTransactionIdentifier();
    }
}
