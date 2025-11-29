package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EvidenceRecord extends ASN1Object {
    private static final ASN1ObjectIdentifier OID = new ASN1ObjectIdentifier("1.3.6.1.5.5.11.0.2.1");
    private ArchiveTimeStampSequence archiveTimeStampSequence;
    private CryptoInfos cryptoInfos;
    private ASN1Sequence digestAlgorithms;
    private EncryptionInfo encryptionInfo;
    private ASN1Integer version = new ASN1Integer(1);

    private EvidenceRecord(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() < 3) {
            if (aSN1Sequence.size() > 5) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("wrong sequence size in constructor: ");
                stringBuilder.append(aSN1Sequence.size());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        ASN1Integer instance = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0));
        if (instance.intValueExact() == 1) {
            this.version = instance;
            this.digestAlgorithms = ASN1Sequence.getInstance(aSN1Sequence.getObjectAt(1));
            int i = 2;
            while (i != aSN1Sequence.size() - 1) {
                ASN1Encodable objectAt = aSN1Sequence.getObjectAt(i);
                StringBuilder stringBuilder2;
                if (objectAt instanceof ASN1TaggedObject) {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objectAt;
                    int tagNo = aSN1TaggedObject.getTagNo();
                    if (tagNo == 0) {
                        this.cryptoInfos = CryptoInfos.getInstance(aSN1TaggedObject, false);
                    } else if (tagNo == 1) {
                        this.encryptionInfo = EncryptionInfo.getInstance(aSN1TaggedObject, false);
                    } else {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("unknown tag in getInstance: ");
                        stringBuilder2.append(aSN1TaggedObject.getTagNo());
                        throw new IllegalArgumentException(stringBuilder2.toString());
                    }
                    i++;
                } else {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unknown object in getInstance: ");
                    stringBuilder2.append(objectAt.getClass().getName());
                    throw new IllegalArgumentException(stringBuilder2.toString());
                }
            }
            this.archiveTimeStampSequence = ArchiveTimeStampSequence.getInstance(aSN1Sequence.getObjectAt(aSN1Sequence.size() - 1));
            return;
        }
        throw new IllegalArgumentException("incompatible version");
    }

    private EvidenceRecord(EvidenceRecord evidenceRecord, ArchiveTimeStampSequence archiveTimeStampSequence, ArchiveTimeStamp archiveTimeStamp) {
        ASN1Sequence dERSequence;
        this.version = evidenceRecord.version;
        if (archiveTimeStamp != null) {
            ASN1Encodable digestAlgorithmIdentifier = archiveTimeStamp.getDigestAlgorithmIdentifier();
            ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
            Enumeration objects = evidenceRecord.digestAlgorithms.getObjects();
            Object obj = null;
            while (objects.hasMoreElements()) {
                Object instance = AlgorithmIdentifier.getInstance(objects.nextElement());
                aSN1EncodableVector.add(instance);
                if (instance.equals(digestAlgorithmIdentifier)) {
                    obj = 1;
                    break;
                }
            }
            if (obj == null) {
                aSN1EncodableVector.add(digestAlgorithmIdentifier);
                dERSequence = new DERSequence(aSN1EncodableVector);
                this.digestAlgorithms = dERSequence;
                this.cryptoInfos = evidenceRecord.cryptoInfos;
                this.encryptionInfo = evidenceRecord.encryptionInfo;
                this.archiveTimeStampSequence = archiveTimeStampSequence;
            }
        }
        dERSequence = evidenceRecord.digestAlgorithms;
        this.digestAlgorithms = dERSequence;
        this.cryptoInfos = evidenceRecord.cryptoInfos;
        this.encryptionInfo = evidenceRecord.encryptionInfo;
        this.archiveTimeStampSequence = archiveTimeStampSequence;
    }

    public EvidenceRecord(AlgorithmIdentifier[] algorithmIdentifierArr, CryptoInfos cryptoInfos, EncryptionInfo encryptionInfo, ArchiveTimeStampSequence archiveTimeStampSequence) {
        this.digestAlgorithms = new DERSequence(algorithmIdentifierArr);
        this.cryptoInfos = cryptoInfos;
        this.encryptionInfo = encryptionInfo;
        this.archiveTimeStampSequence = archiveTimeStampSequence;
    }

    public static EvidenceRecord getInstance(Object obj) {
        return obj instanceof EvidenceRecord ? (EvidenceRecord) obj : obj != null ? new EvidenceRecord(ASN1Sequence.getInstance(obj)) : null;
    }

    public static EvidenceRecord getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    public EvidenceRecord addArchiveTimeStamp(ArchiveTimeStamp archiveTimeStamp, boolean z) {
        if (z) {
            return new EvidenceRecord(this, this.archiveTimeStampSequence.append(new ArchiveTimeStampChain(archiveTimeStamp)), archiveTimeStamp);
        }
        ArchiveTimeStampChain[] archiveTimeStampChains = this.archiveTimeStampSequence.getArchiveTimeStampChains();
        archiveTimeStampChains[archiveTimeStampChains.length - 1] = archiveTimeStampChains[archiveTimeStampChains.length - 1].append(archiveTimeStamp);
        return new EvidenceRecord(this, new ArchiveTimeStampSequence(archiveTimeStampChains), null);
    }

    public ArchiveTimeStampSequence getArchiveTimeStampSequence() {
        return this.archiveTimeStampSequence;
    }

    public AlgorithmIdentifier[] getDigestAlgorithms() {
        AlgorithmIdentifier[] algorithmIdentifierArr = new AlgorithmIdentifier[this.digestAlgorithms.size()];
        for (int i = 0; i != algorithmIdentifierArr.length; i++) {
            algorithmIdentifierArr[i] = AlgorithmIdentifier.getInstance(this.digestAlgorithms.getObjectAt(i));
        }
        return algorithmIdentifierArr;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
        aSN1EncodableVector.add(this.version);
        aSN1EncodableVector.add(this.digestAlgorithms);
        ASN1Encodable aSN1Encodable = this.cryptoInfos;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        aSN1Encodable = this.encryptionInfo;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        aSN1EncodableVector.add(this.archiveTimeStampSequence);
        return new DERSequence(aSN1EncodableVector);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EvidenceRecord: Oid(");
        stringBuilder.append(OID);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
