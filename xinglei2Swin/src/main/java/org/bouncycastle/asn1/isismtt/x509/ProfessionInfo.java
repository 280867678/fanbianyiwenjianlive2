package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.DirectoryString;

public class ProfessionInfo extends ASN1Object {
    public static final ASN1ObjectIdentifier Notar;
    public static final ASN1ObjectIdentifier Notariatsverwalter;
    public static final ASN1ObjectIdentifier Notariatsverwalterin;
    public static final ASN1ObjectIdentifier Notarin;
    public static final ASN1ObjectIdentifier Notarvertreter;
    public static final ASN1ObjectIdentifier Notarvertreterin;
    public static final ASN1ObjectIdentifier Patentanwalt;
    public static final ASN1ObjectIdentifier Patentanwltin;
    public static final ASN1ObjectIdentifier Rechtsanwalt;
    public static final ASN1ObjectIdentifier Rechtsanwltin;
    public static final ASN1ObjectIdentifier Rechtsbeistand;
    public static final ASN1ObjectIdentifier Steuerberater;
    public static final ASN1ObjectIdentifier Steuerberaterin;
    public static final ASN1ObjectIdentifier Steuerbevollmchtigte;
    public static final ASN1ObjectIdentifier Steuerbevollmchtigter;
    public static final ASN1ObjectIdentifier VereidigteBuchprferin;
    public static final ASN1ObjectIdentifier VereidigterBuchprfer;
    public static final ASN1ObjectIdentifier Wirtschaftsprfer;
    public static final ASN1ObjectIdentifier Wirtschaftsprferin;
    private ASN1OctetString addProfessionInfo;
    private NamingAuthority namingAuthority;
    private ASN1Sequence professionItems;
    private ASN1Sequence professionOIDs;
    private String registrationNumber;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".1");
        Rechtsanwltin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".2");
        Rechtsanwalt = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".3");
        Rechtsbeistand = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".4");
        Steuerberaterin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".5");
        Steuerberater = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".6");
        Steuerbevollmchtigte = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".7");
        Steuerbevollmchtigter = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".8");
        Notarin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".9");
        Notar = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".10");
        Notarvertreterin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".11");
        Notarvertreter = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".12");
        Notariatsverwalterin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".13");
        Notariatsverwalter = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".14");
        Wirtschaftsprferin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".15");
        Wirtschaftsprfer = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".16");
        VereidigteBuchprferin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".17");
        VereidigterBuchprfer = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".18");
        Patentanwltin = new ASN1ObjectIdentifier(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern);
        stringBuilder.append(".19");
        Patentanwalt = new ASN1ObjectIdentifier(stringBuilder.toString());
    }

    private ProfessionInfo(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() <= 5) {
            ASN1Encodable aSN1Encodable;
            StringBuilder stringBuilder;
            Enumeration objects = aSN1Sequence.getObjects();
            Object obj = (ASN1Encodable) objects.nextElement();
            if (obj instanceof ASN1TaggedObject) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) obj;
                if (aSN1TaggedObject.getTagNo() == 0) {
                    this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject, true);
                    obj = (ASN1Encodable) objects.nextElement();
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Bad tag number: ");
                    stringBuilder2.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(stringBuilder2.toString());
                }
            }
            this.professionItems = ASN1Sequence.getInstance(obj);
            String str = "Bad object encountered: ";
            if (objects.hasMoreElements()) {
                aSN1Encodable = (ASN1Encodable) objects.nextElement();
                if (aSN1Encodable instanceof ASN1Sequence) {
                    this.professionOIDs = ASN1Sequence.getInstance(aSN1Encodable);
                } else if (aSN1Encodable instanceof DERPrintableString) {
                    this.registrationNumber = DERPrintableString.getInstance(aSN1Encodable).getString();
                } else if (aSN1Encodable instanceof ASN1OctetString) {
                    this.addProfessionInfo = ASN1OctetString.getInstance(aSN1Encodable);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(aSN1Encodable.getClass());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            if (objects.hasMoreElements()) {
                aSN1Encodable = (ASN1Encodable) objects.nextElement();
                if (aSN1Encodable instanceof DERPrintableString) {
                    this.registrationNumber = DERPrintableString.getInstance(aSN1Encodable).getString();
                } else if (aSN1Encodable instanceof DEROctetString) {
                    this.addProfessionInfo = (DEROctetString) aSN1Encodable;
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(aSN1Encodable.getClass());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            if (objects.hasMoreElements()) {
                ASN1Encodable aSN1Encodable2 = (ASN1Encodable) objects.nextElement();
                if (aSN1Encodable2 instanceof DEROctetString) {
                    this.addProfessionInfo = (DEROctetString) aSN1Encodable2;
                    return;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(aSN1Encodable2.getClass());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            return;
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Bad sequence size: ");
        stringBuilder2.append(aSN1Sequence.size());
        throw new IllegalArgumentException(stringBuilder2.toString());
    }

    public ProfessionInfo(NamingAuthority namingAuthority, DirectoryString[] directoryStringArr, ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr, String str, ASN1OctetString aSN1OctetString) {
        this.namingAuthority = namingAuthority;
        this.professionItems = new DERSequence(directoryStringArr);
        if (aSN1ObjectIdentifierArr != null) {
            this.professionOIDs = new DERSequence(aSN1ObjectIdentifierArr);
        }
        this.registrationNumber = str;
        this.addProfessionInfo = aSN1OctetString;
    }

    public static ProfessionInfo getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof ProfessionInfo)) {
                if (obj instanceof ASN1Sequence) {
                    return new ProfessionInfo((ASN1Sequence) obj);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ProfessionInfo) obj;
    }

    public ASN1OctetString getAddProfessionInfo() {
        return this.addProfessionInfo;
    }

    public NamingAuthority getNamingAuthority() {
        return this.namingAuthority;
    }

    public DirectoryString[] getProfessionItems() {
        DirectoryString[] directoryStringArr = new DirectoryString[this.professionItems.size()];
        Enumeration objects = this.professionItems.getObjects();
        int i = 0;
        while (objects.hasMoreElements()) {
            int i2 = i + 1;
            directoryStringArr[i] = DirectoryString.getInstance(objects.nextElement());
            i = i2;
        }
        return directoryStringArr;
    }

    public ASN1ObjectIdentifier[] getProfessionOIDs() {
        ASN1Sequence aSN1Sequence = this.professionOIDs;
        int i = 0;
        if (aSN1Sequence == null) {
            return new ASN1ObjectIdentifier[0];
        }
        ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[aSN1Sequence.size()];
        Enumeration objects = this.professionOIDs.getObjects();
        while (objects.hasMoreElements()) {
            int i2 = i + 1;
            aSN1ObjectIdentifierArr[i] = ASN1ObjectIdentifier.getInstance(objects.nextElement());
            i = i2;
        }
        return aSN1ObjectIdentifierArr;
    }

    public String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
        ASN1Encodable aSN1Encodable = this.namingAuthority;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, aSN1Encodable));
        }
        aSN1EncodableVector.add(this.professionItems);
        aSN1Encodable = this.professionOIDs;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        String str = this.registrationNumber;
        if (str != null) {
            aSN1EncodableVector.add(new DERPrintableString(str, true));
        }
        aSN1Encodable = this.addProfessionInfo;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
