package org.bouncycastle.asn1.util;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1External;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.BERApplicationSpecific;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.BERSet;
import org.bouncycastle.asn1.BERTaggedObject;
import org.bouncycastle.asn1.DERApplicationSpecific;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERGraphicString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.DERT61String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERVideotexString;
import org.bouncycastle.asn1.DERVisibleString;
import org.bouncycastle.asn1.DLApplicationSpecific;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;
import org.eclipse.jetty.http.HttpTokens;

public class ASN1Dump {
    private static final int SAMPLE_SIZE = 32;
    private static final String TAB = "    ";

    static void _dumpAsString(String str, boolean z, ASN1Primitive aSN1Primitive, StringBuffer stringBuffer) {
        String lineSeparator = Strings.lineSeparator();
        boolean z2 = aSN1Primitive instanceof ASN1Sequence;
        String str2 = "NULL";
        String str3 = TAB;
        Enumeration objects;
        StringBuilder stringBuilder;
        Object nextElement;
        if (z2) {
            objects = ((ASN1Sequence) aSN1Primitive).getObjects();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str3);
            str3 = stringBuilder.toString();
            stringBuffer.append(str);
            str = aSN1Primitive instanceof BERSequence ? "BER Sequence" : aSN1Primitive instanceof DERSequence ? "DER Sequence" : "Sequence";
            stringBuffer.append(str);
            while (true) {
                stringBuffer.append(lineSeparator);
                while (objects.hasMoreElements()) {
                    nextElement = objects.nextElement();
                    if (nextElement != null) {
                        if (!nextElement.equals(DERNull.INSTANCE)) {
                            _dumpAsString(str3, z, nextElement instanceof ASN1Primitive ? (ASN1Primitive) nextElement : ((ASN1Encodable) nextElement).toASN1Primitive(), stringBuffer);
                        }
                    }
                    stringBuffer.append(str3);
                    stringBuffer.append(str2);
                }
                return;
            }
        } else if (aSN1Primitive instanceof ASN1TaggedObject) {
            r1 = new StringBuilder();
            r1.append(str);
            r1.append(str3);
            r1 = r1.toString();
            stringBuffer.append(str);
            stringBuffer.append(aSN1Primitive instanceof BERTaggedObject ? "BER Tagged [" : "Tagged [");
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
            stringBuffer.append(Integer.toString(aSN1TaggedObject.getTagNo()));
            stringBuffer.append(']');
            if (!aSN1TaggedObject.isExplicit()) {
                stringBuffer.append(" IMPLICIT ");
            }
            stringBuffer.append(lineSeparator);
            _dumpAsString(r1, z, aSN1TaggedObject.getObject(), stringBuffer);
        } else if (aSN1Primitive instanceof ASN1Set) {
            objects = ((ASN1Set) aSN1Primitive).getObjects();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str3);
            str3 = stringBuilder.toString();
            stringBuffer.append(str);
            str = aSN1Primitive instanceof BERSet ? "BER Set" : aSN1Primitive instanceof DERSet ? "DER Set" : "Set";
            stringBuffer.append(str);
            while (true) {
                stringBuffer.append(lineSeparator);
                while (objects.hasMoreElements()) {
                    nextElement = objects.nextElement();
                    if (nextElement == null) {
                        stringBuffer.append(str3);
                        stringBuffer.append(str2);
                    } else {
                        _dumpAsString(str3, z, nextElement instanceof ASN1Primitive ? (ASN1Primitive) nextElement : ((ASN1Encodable) nextElement).toASN1Primitive(), stringBuffer);
                    }
                }
                return;
            }
        } else {
            str2 = "] ";
            if (aSN1Primitive instanceof ASN1OctetString) {
                StringBuilder stringBuilder2;
                int length;
                ASN1OctetString aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                if (aSN1Primitive instanceof BEROctetString) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append("BER Constructed Octet String[");
                    length = aSN1OctetString.getOctets().length;
                } else {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append("DER Octet String[");
                    length = aSN1OctetString.getOctets().length;
                }
                stringBuilder2.append(length);
                stringBuilder2.append(str2);
                stringBuffer.append(stringBuilder2.toString());
                if (z) {
                    str = dumpBinaryDataAsString(str, aSN1OctetString.getOctets());
                    stringBuffer.append(str);
                    return;
                }
            }
            StringBuilder stringBuilder3;
            String str4 = ")";
            if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str);
                stringBuilder3.append("ObjectIdentifier(");
                stringBuilder3.append(((ASN1ObjectIdentifier) aSN1Primitive).getId());
            } else if (aSN1Primitive instanceof ASN1Boolean) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str);
                stringBuilder3.append("Boolean(");
                stringBuilder3.append(((ASN1Boolean) aSN1Primitive).isTrue());
            } else {
                if (aSN1Primitive instanceof ASN1Integer) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str);
                    stringBuilder3.append("Integer(");
                    nextElement = ((ASN1Integer) aSN1Primitive).getValue();
                } else {
                    if (aSN1Primitive instanceof DERBitString) {
                        DERBitString dERBitString = (DERBitString) aSN1Primitive;
                        r1 = new StringBuilder();
                        r1.append(str);
                        r1.append("DER Bit String[");
                        r1.append(dERBitString.getBytes().length);
                        r1.append(", ");
                        r1.append(dERBitString.getPadBits());
                        r1.append(str2);
                        stringBuffer.append(r1.toString());
                        if (z) {
                            str = dumpBinaryDataAsString(str, dERBitString.getBytes());
                        }
                    } else {
                        str2 = ") ";
                        if (aSN1Primitive instanceof DERIA5String) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("IA5String(");
                            str = ((DERIA5String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERUTF8String) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("UTF8String(");
                            str = ((DERUTF8String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERPrintableString) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("PrintableString(");
                            str = ((DERPrintableString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERVisibleString) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("VisibleString(");
                            str = ((DERVisibleString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERBMPString) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("BMPString(");
                            str = ((DERBMPString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERT61String) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("T61String(");
                            str = ((DERT61String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERGraphicString) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("GraphicString(");
                            str = ((DERGraphicString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERVideotexString) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("VideotexString(");
                            str = ((DERVideotexString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof ASN1UTCTime) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("UTCTime(");
                            str = ((ASN1UTCTime) aSN1Primitive).getTime();
                        } else if (aSN1Primitive instanceof ASN1GeneralizedTime) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str);
                            stringBuilder3.append("GeneralizedTime(");
                            str = ((ASN1GeneralizedTime) aSN1Primitive).getTime();
                        } else {
                            if (aSN1Primitive instanceof BERApplicationSpecific) {
                                r1 = ASN1Encoding.BER;
                            } else if (aSN1Primitive instanceof DERApplicationSpecific) {
                                r1 = ASN1Encoding.DER;
                            } else if (aSN1Primitive instanceof DLApplicationSpecific) {
                                r1 = "";
                            } else if (aSN1Primitive instanceof ASN1Enumerated) {
                                ASN1Enumerated aSN1Enumerated = (ASN1Enumerated) aSN1Primitive;
                                stringBuilder3 = new StringBuilder();
                                stringBuilder3.append(str);
                                stringBuilder3.append("DER Enumerated(");
                                nextElement = aSN1Enumerated.getValue();
                            } else if (aSN1Primitive instanceof ASN1External) {
                                ASN1External aSN1External = (ASN1External) aSN1Primitive;
                                r1 = new StringBuilder();
                                r1.append(str);
                                r1.append("External ");
                                r1.append(lineSeparator);
                                stringBuffer.append(r1.toString());
                                r1 = new StringBuilder();
                                r1.append(str);
                                r1.append(str3);
                                str = r1.toString();
                                if (aSN1External.getDirectReference() != null) {
                                    r1 = new StringBuilder();
                                    r1.append(str);
                                    r1.append("Direct Reference: ");
                                    r1.append(aSN1External.getDirectReference().getId());
                                    r1.append(lineSeparator);
                                    stringBuffer.append(r1.toString());
                                }
                                if (aSN1External.getIndirectReference() != null) {
                                    r1 = new StringBuilder();
                                    r1.append(str);
                                    r1.append("Indirect Reference: ");
                                    r1.append(aSN1External.getIndirectReference().toString());
                                    r1.append(lineSeparator);
                                    stringBuffer.append(r1.toString());
                                }
                                if (aSN1External.getDataValueDescriptor() != null) {
                                    _dumpAsString(str, z, aSN1External.getDataValueDescriptor(), stringBuffer);
                                }
                                r1 = new StringBuilder();
                                r1.append(str);
                                r1.append("Encoding: ");
                                r1.append(aSN1External.getEncoding());
                                r1.append(lineSeparator);
                                stringBuffer.append(r1.toString());
                                _dumpAsString(str, z, aSN1External.getExternalContent(), stringBuffer);
                                return;
                            } else {
                                stringBuilder3 = new StringBuilder();
                                stringBuilder3.append(str);
                                stringBuilder3.append(aSN1Primitive.toString());
                                stringBuilder3.append(lineSeparator);
                                str = stringBuilder3.toString();
                            }
                            str = outputApplicationSpecific(r1, str, z, aSN1Primitive, lineSeparator);
                        }
                        stringBuilder3.append(str);
                        stringBuilder3.append(str2);
                        stringBuilder3.append(lineSeparator);
                        str = stringBuilder3.toString();
                    }
                    stringBuffer.append(str);
                    return;
                }
                stringBuilder3.append(nextElement);
            }
            stringBuilder3.append(str4);
            stringBuilder3.append(lineSeparator);
            str = stringBuilder3.toString();
            stringBuffer.append(str);
            return;
            stringBuffer.append(lineSeparator);
        }
    }

    private static String calculateAscString(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i;
        while (i3 != i + i2) {
            if (bArr[i3] >= HttpTokens.SPACE && bArr[i3] <= (byte) 126) {
                stringBuffer.append((char) bArr[i3]);
            }
            i3++;
        }
        return stringBuffer.toString();
    }

    public static String dumpAsString(Object obj) {
        return dumpAsString(obj, false);
    }

    public static String dumpAsString(Object obj, boolean z) {
        ASN1Primitive aSN1Primitive;
        StringBuffer stringBuffer = new StringBuffer();
        String str = "";
        if (obj instanceof ASN1Primitive) {
            aSN1Primitive = (ASN1Primitive) obj;
        } else if (obj instanceof ASN1Encodable) {
            aSN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown object type ");
            stringBuilder.append(obj.toString());
            return stringBuilder.toString();
        }
        _dumpAsString(str, z, aSN1Primitive, stringBuffer);
        return stringBuffer.toString();
    }

    private static String dumpBinaryDataAsString(String str, byte[] bArr) {
        String lineSeparator = Strings.lineSeparator();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = TAB;
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        stringBuffer.append(lineSeparator);
        for (int i = 0; i < bArr.length; i += 32) {
            String calculateAscString;
            int length = bArr.length - i;
            stringBuffer.append(stringBuilder2);
            if (length > 32) {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, 32)));
                stringBuffer.append(str);
                calculateAscString = calculateAscString(bArr, i, 32);
            } else {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, bArr.length - i)));
                for (length = bArr.length - i; length != 32; length++) {
                    stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                }
                stringBuffer.append(str);
                calculateAscString = calculateAscString(bArr, i, bArr.length - i);
            }
            stringBuffer.append(calculateAscString);
            stringBuffer.append(lineSeparator);
        }
        return stringBuffer.toString();
    }

    private static String outputApplicationSpecific(String str, String str2, boolean z, ASN1Primitive aSN1Primitive, String str3) {
        ASN1ApplicationSpecific instance = ASN1ApplicationSpecific.getInstance(aSN1Primitive);
        StringBuffer stringBuffer = new StringBuffer();
        String str4 = " ApplicationSpecific[";
        if (instance.isConstructed()) {
            try {
                ASN1Sequence instance2 = ASN1Sequence.getInstance(instance.getObject(16));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                stringBuilder.append(str4);
                stringBuilder.append(instance.getApplicationTag());
                stringBuilder.append("]");
                stringBuilder.append(str3);
                stringBuffer.append(stringBuilder.toString());
                Enumeration objects = instance2.getObjects();
                while (objects.hasMoreElements()) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str2);
                    stringBuilder2.append(TAB);
                    _dumpAsString(stringBuilder2.toString(), z, (ASN1Primitive) objects.nextElement(), stringBuffer);
                }
            } catch (IOException e) {
                stringBuffer.append(e);
            }
            return stringBuffer.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str2);
        stringBuilder3.append(str);
        stringBuilder3.append(str4);
        stringBuilder3.append(instance.getApplicationTag());
        stringBuilder3.append("] (");
        stringBuilder3.append(Strings.fromByteArray(Hex.encode(instance.getContents())));
        stringBuilder3.append(")");
        stringBuilder3.append(str3);
        return stringBuilder3.toString();
    }
}
