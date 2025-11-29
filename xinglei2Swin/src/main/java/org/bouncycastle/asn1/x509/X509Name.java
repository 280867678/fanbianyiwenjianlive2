package org.bouncycastle.asn1.x509;

import androidx.exifinterface.media.ExifInterface;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.operation.RecordConstant;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import kotlin.text.Typography;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class X509Name extends ASN1Object {
    public static final ASN1ObjectIdentifier BUSINESS_CATEGORY = new ASN1ObjectIdentifier("2.5.4.15");
    public static final ASN1ObjectIdentifier C = new ASN1ObjectIdentifier("2.5.4.6");
    public static final ASN1ObjectIdentifier CN = new ASN1ObjectIdentifier("2.5.4.3");
    public static final ASN1ObjectIdentifier COUNTRY_OF_CITIZENSHIP = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.4");
    public static final ASN1ObjectIdentifier COUNTRY_OF_RESIDENCE = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.5");
    public static final ASN1ObjectIdentifier DATE_OF_BIRTH = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.1");
    public static final ASN1ObjectIdentifier DC = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.25");
    public static final ASN1ObjectIdentifier DMD_NAME = new ASN1ObjectIdentifier("2.5.4.54");
    public static final ASN1ObjectIdentifier DN_QUALIFIER = new ASN1ObjectIdentifier("2.5.4.46");
    public static final Hashtable DefaultLookUp = new Hashtable();
    public static boolean DefaultReverse = false;
    public static final Hashtable DefaultSymbols = new Hashtable();
    public static final ASN1ObjectIdentifier E = EmailAddress;
    public static final ASN1ObjectIdentifier EmailAddress = PKCSObjectIdentifiers.pkcs_9_at_emailAddress;
    private static final Boolean FALSE = new Boolean(false);
    public static final ASN1ObjectIdentifier GENDER = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.3");
    public static final ASN1ObjectIdentifier GENERATION = new ASN1ObjectIdentifier("2.5.4.44");
    public static final ASN1ObjectIdentifier GIVENNAME = new ASN1ObjectIdentifier("2.5.4.42");
    public static final ASN1ObjectIdentifier INITIALS = new ASN1ObjectIdentifier("2.5.4.43");
    public static final ASN1ObjectIdentifier L = new ASN1ObjectIdentifier("2.5.4.7");
    public static final ASN1ObjectIdentifier NAME = X509ObjectIdentifiers.id_at_name;
    public static final ASN1ObjectIdentifier NAME_AT_BIRTH = new ASN1ObjectIdentifier("1.3.36.8.3.14");
    public static final ASN1ObjectIdentifier O = new ASN1ObjectIdentifier("2.5.4.10");
    public static final Hashtable OIDLookUp = DefaultSymbols;
    public static final ASN1ObjectIdentifier OU = new ASN1ObjectIdentifier("2.5.4.11");
    public static final ASN1ObjectIdentifier PLACE_OF_BIRTH = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.2");
    public static final ASN1ObjectIdentifier POSTAL_ADDRESS = new ASN1ObjectIdentifier("2.5.4.16");
    public static final ASN1ObjectIdentifier POSTAL_CODE = new ASN1ObjectIdentifier("2.5.4.17");
    public static final ASN1ObjectIdentifier PSEUDONYM = new ASN1ObjectIdentifier("2.5.4.65");
    public static final Hashtable RFC1779Symbols = new Hashtable();
    public static final Hashtable RFC2253Symbols = new Hashtable();
    public static final ASN1ObjectIdentifier SERIALNUMBER = SN;
    public static final ASN1ObjectIdentifier SN = new ASN1ObjectIdentifier("2.5.4.5");
    public static final ASN1ObjectIdentifier ST = new ASN1ObjectIdentifier("2.5.4.8");
    public static final ASN1ObjectIdentifier STREET = new ASN1ObjectIdentifier("2.5.4.9");
    public static final ASN1ObjectIdentifier SURNAME = new ASN1ObjectIdentifier("2.5.4.4");
    public static final Hashtable SymbolLookUp = DefaultLookUp;
    public static final ASN1ObjectIdentifier T = new ASN1ObjectIdentifier("2.5.4.12");
    public static final ASN1ObjectIdentifier TELEPHONE_NUMBER = X509ObjectIdentifiers.id_at_telephoneNumber;
    private static final Boolean TRUE = new Boolean(true);
    public static final ASN1ObjectIdentifier UID = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.1");
    public static final ASN1ObjectIdentifier UNIQUE_IDENTIFIER = new ASN1ObjectIdentifier("2.5.4.45");
    public static final ASN1ObjectIdentifier UnstructuredAddress = PKCSObjectIdentifiers.pkcs_9_at_unstructuredAddress;
    public static final ASN1ObjectIdentifier UnstructuredName = PKCSObjectIdentifiers.pkcs_9_at_unstructuredName;
    private Vector added;
    private X509NameEntryConverter converter;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private Vector ordering;
    private ASN1Sequence seq;
    private Vector values;

    static {
        String str = "C";
        DefaultSymbols.put(C, str);
        String str2 = "O";
        DefaultSymbols.put(O, str2);
        DefaultSymbols.put(T, ExifInterface.GPS_DIRECTION_TRUE);
        String str3 = "OU";
        DefaultSymbols.put(OU, str3);
        String str4 = "CN";
        DefaultSymbols.put(CN, str4);
        String str5 = "L";
        DefaultSymbols.put(L, str5);
        String str6 = "ST";
        DefaultSymbols.put(ST, str6);
        DefaultSymbols.put(SN, "SERIALNUMBER");
        DefaultSymbols.put(EmailAddress, ExifInterface.LONGITUDE_EAST);
        String str7 = "DC";
        DefaultSymbols.put(DC, str7);
        String str8 = "UID";
        DefaultSymbols.put(UID, str8);
        String str9 = "STREET";
        DefaultSymbols.put(STREET, str9);
        DefaultSymbols.put(SURNAME, "SURNAME");
        DefaultSymbols.put(GIVENNAME, "GIVENNAME");
        DefaultSymbols.put(INITIALS, "INITIALS");
        DefaultSymbols.put(GENERATION, "GENERATION");
        DefaultSymbols.put(UnstructuredAddress, "unstructuredAddress");
        DefaultSymbols.put(UnstructuredName, "unstructuredName");
        DefaultSymbols.put(UNIQUE_IDENTIFIER, "UniqueIdentifier");
        DefaultSymbols.put(DN_QUALIFIER, "DN");
        DefaultSymbols.put(PSEUDONYM, "Pseudonym");
        DefaultSymbols.put(POSTAL_ADDRESS, "PostalAddress");
        DefaultSymbols.put(NAME_AT_BIRTH, "NameAtBirth");
        DefaultSymbols.put(COUNTRY_OF_CITIZENSHIP, "CountryOfCitizenship");
        DefaultSymbols.put(COUNTRY_OF_RESIDENCE, "CountryOfResidence");
        DefaultSymbols.put(GENDER, "Gender");
        DefaultSymbols.put(PLACE_OF_BIRTH, "PlaceOfBirth");
        DefaultSymbols.put(DATE_OF_BIRTH, "DateOfBirth");
        DefaultSymbols.put(POSTAL_CODE, "PostalCode");
        DefaultSymbols.put(BUSINESS_CATEGORY, "BusinessCategory");
        DefaultSymbols.put(TELEPHONE_NUMBER, "TelephoneNumber");
        DefaultSymbols.put(NAME, "Name");
        RFC2253Symbols.put(C, str);
        RFC2253Symbols.put(O, str2);
        RFC2253Symbols.put(OU, str3);
        RFC2253Symbols.put(CN, str4);
        RFC2253Symbols.put(L, str5);
        RFC2253Symbols.put(ST, str6);
        RFC2253Symbols.put(STREET, str9);
        RFC2253Symbols.put(DC, str7);
        RFC2253Symbols.put(UID, str8);
        RFC1779Symbols.put(C, str);
        RFC1779Symbols.put(O, str2);
        RFC1779Symbols.put(OU, str3);
        RFC1779Symbols.put(CN, str4);
        RFC1779Symbols.put(L, str5);
        RFC1779Symbols.put(ST, str6);
        RFC1779Symbols.put(STREET, str9);
        DefaultLookUp.put("c", C);
        DefaultLookUp.put("o", O);
        DefaultLookUp.put("t", T);
        DefaultLookUp.put("ou", OU);
        DefaultLookUp.put("cn", CN);
        DefaultLookUp.put("l", L);
        DefaultLookUp.put(RecordConstant.EFFECT_ID_STARTUP, ST);
        DefaultLookUp.put("sn", SN);
        DefaultLookUp.put("serialnumber", SN);
        DefaultLookUp.put("street", STREET);
        DefaultLookUp.put("emailaddress", E);
        DefaultLookUp.put("dc", DC);
        DefaultLookUp.put("e", E);
        DefaultLookUp.put("uid", UID);
        DefaultLookUp.put("surname", SURNAME);
        DefaultLookUp.put("givenname", GIVENNAME);
        DefaultLookUp.put("initials", INITIALS);
        DefaultLookUp.put("generation", GENERATION);
        DefaultLookUp.put("unstructuredaddress", UnstructuredAddress);
        DefaultLookUp.put("unstructuredname", UnstructuredName);
        DefaultLookUp.put("uniqueidentifier", UNIQUE_IDENTIFIER);
        DefaultLookUp.put("dn", DN_QUALIFIER);
        DefaultLookUp.put("pseudonym", PSEUDONYM);
        DefaultLookUp.put("postaladdress", POSTAL_ADDRESS);
        DefaultLookUp.put("nameofbirth", NAME_AT_BIRTH);
        DefaultLookUp.put("countryofcitizenship", COUNTRY_OF_CITIZENSHIP);
        DefaultLookUp.put("countryofresidence", COUNTRY_OF_RESIDENCE);
        DefaultLookUp.put("gender", GENDER);
        DefaultLookUp.put("placeofbirth", PLACE_OF_BIRTH);
        DefaultLookUp.put("dateofbirth", DATE_OF_BIRTH);
        DefaultLookUp.put("postalcode", POSTAL_CODE);
        DefaultLookUp.put("businesscategory", BUSINESS_CATEGORY);
        DefaultLookUp.put("telephonenumber", TELEPHONE_NUMBER);
        DefaultLookUp.put("name", NAME);
    }

    protected X509Name() {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
    }

    public X509Name(String str) {
        this(DefaultReverse, DefaultLookUp, str);
    }

    public X509Name(String str, X509NameEntryConverter x509NameEntryConverter) {
        this(DefaultReverse, DefaultLookUp, str, x509NameEntryConverter);
    }

    public X509Name(Hashtable hashtable) {
        this(null, hashtable);
    }

    public X509Name(Vector vector, Hashtable hashtable) {
        this(vector, hashtable, new X509DefaultEntryConverter());
    }

    public X509Name(Vector vector, Hashtable hashtable, X509NameEntryConverter x509NameEntryConverter) {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
        this.converter = x509NameEntryConverter;
        int i = 0;
        if (vector != null) {
            for (int i2 = 0; i2 != vector.size(); i2++) {
                this.ordering.addElement(vector.elementAt(i2));
                this.added.addElement(FALSE);
            }
        } else {
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                this.ordering.addElement(keys.nextElement());
                this.added.addElement(FALSE);
            }
        }
        while (i != this.ordering.size()) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) this.ordering.elementAt(i);
            if (hashtable.get(aSN1ObjectIdentifier) != null) {
                this.values.addElement(hashtable.get(aSN1ObjectIdentifier));
                i++;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No attribute for object id - ");
                stringBuilder.append(aSN1ObjectIdentifier.getId());
                stringBuilder.append(" - passed to distinguished name");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
    }

    public X509Name(Vector vector, Vector vector2) {
        this(vector, vector2, new X509DefaultEntryConverter());
    }

    public X509Name(Vector vector, Vector vector2, X509NameEntryConverter x509NameEntryConverter) {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
        this.converter = x509NameEntryConverter;
        if (vector.size() == vector2.size()) {
            for (int i = 0; i < vector.size(); i++) {
                this.ordering.addElement(vector.elementAt(i));
                this.values.addElement(vector2.elementAt(i));
                this.added.addElement(FALSE);
            }
            return;
        }
        throw new IllegalArgumentException("oids vector must be same length as values.");
    }

    public X509Name(org.bouncycastle.asn1.ASN1Sequence r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r7.<init>();
        r0 = 0;
        r7.converter = r0;
        r0 = new java.util.Vector;
        r0.<init>();
        r7.ordering = r0;
        r0 = new java.util.Vector;
        r0.<init>();
        r7.values = r0;
        r0 = new java.util.Vector;
        r0.<init>();
        r7.added = r0;
        r7.seq = r8;
        r8 = r8.getObjects();
    L_0x0021:
        r0 = r8.hasMoreElements();
        if (r0 == 0) goto L_0x00e0;
    L_0x0027:
        r0 = r8.nextElement();
        r0 = (org.bouncycastle.asn1.ASN1Encodable) r0;
        r0 = r0.toASN1Primitive();
        r0 = org.bouncycastle.asn1.ASN1Set.getInstance(r0);
        r1 = 0;
        r2 = 0;
    L_0x0037:
        r3 = r0.size();
        if (r2 >= r3) goto L_0x0021;
    L_0x003d:
        r3 = r0.getObjectAt(r2);
        r3 = r3.toASN1Primitive();
        r3 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r3);
        r4 = r3.size();
        r5 = 2;
        if (r4 != r5) goto L_0x00d8;
    L_0x0050:
        r4 = r7.ordering;
        r5 = r3.getObjectAt(r1);
        r5 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r5);
        r4.addElement(r5);
        r4 = 1;
        r3 = r3.getObjectAt(r4);
        r4 = r3 instanceof org.bouncycastle.asn1.ASN1String;
        if (r4 == 0) goto L_0x0098;
    L_0x0066:
        r4 = r3 instanceof org.bouncycastle.asn1.DERUniversalString;
        if (r4 != 0) goto L_0x0098;
    L_0x006a:
        r3 = (org.bouncycastle.asn1.ASN1String) r3;
        r3 = r3.getString();
        r4 = r3.length();
        if (r4 <= 0) goto L_0x0092;
    L_0x0076:
        r4 = r3.charAt(r1);
        r5 = 35;
        if (r4 != r5) goto L_0x0092;
    L_0x007e:
        r4 = r7.values;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "\\";
        r5.append(r6);
        r5.append(r3);
        r3 = r5.toString();
        goto L_0x0094;
    L_0x0092:
        r4 = r7.values;
    L_0x0094:
        r4.addElement(r3);
        goto L_0x00c0;
    L_0x0098:
        r4 = r7.values;	 Catch:{ IOException -> 0x00d0 }
        r5 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x00d0 }
        r5.<init>();	 Catch:{ IOException -> 0x00d0 }
        r6 = "#";	 Catch:{ IOException -> 0x00d0 }
        r5.append(r6);	 Catch:{ IOException -> 0x00d0 }
        r3 = r3.toASN1Primitive();	 Catch:{ IOException -> 0x00d0 }
        r6 = "DER";	 Catch:{ IOException -> 0x00d0 }
        r3 = r3.getEncoded(r6);	 Catch:{ IOException -> 0x00d0 }
        r3 = org.bouncycastle.util.encoders.Hex.encode(r3);	 Catch:{ IOException -> 0x00d0 }
        r3 = r7.bytesToString(r3);	 Catch:{ IOException -> 0x00d0 }
        r5.append(r3);	 Catch:{ IOException -> 0x00d0 }
        r3 = r5.toString();	 Catch:{ IOException -> 0x00d0 }
        r4.addElement(r3);	 Catch:{ IOException -> 0x00d0 }
    L_0x00c0:
        r3 = r7.added;
        if (r2 == 0) goto L_0x00c7;
    L_0x00c4:
        r4 = TRUE;
        goto L_0x00c9;
    L_0x00c7:
        r4 = FALSE;
    L_0x00c9:
        r3.addElement(r4);
        r2 = r2 + 1;
        goto L_0x0037;
    L_0x00d0:
        r8 = new java.lang.IllegalArgumentException;
        r0 = "cannot encode value";
        r8.<init>(r0);
        throw r8;
    L_0x00d8:
        r8 = new java.lang.IllegalArgumentException;
        r0 = "badly sized pair";
        r8.<init>(r0);
        throw r8;
    L_0x00e0:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.X509Name.<init>(org.bouncycastle.asn1.ASN1Sequence):void");
    }

    public X509Name(boolean z, String str) {
        this(z, DefaultLookUp, str);
    }

    public X509Name(boolean z, String str, X509NameEntryConverter x509NameEntryConverter) {
        this(z, DefaultLookUp, str, x509NameEntryConverter);
    }

    public X509Name(boolean z, Hashtable hashtable, String str) {
        this(z, hashtable, str, new X509DefaultEntryConverter());
    }

    public X509Name(boolean z, Hashtable hashtable, String str, X509NameEntryConverter x509NameEntryConverter) {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
        this.converter = x509NameEntryConverter;
        X509NameTokenizer x509NameTokenizer = new X509NameTokenizer(str);
        while (x509NameTokenizer.hasMoreTokens()) {
            str = x509NameTokenizer.nextToken();
            if (str.indexOf(43) > 0) {
                X509NameTokenizer x509NameTokenizer2 = new X509NameTokenizer(str, '+');
                str = x509NameTokenizer2.nextToken();
                Boolean bool = FALSE;
                while (true) {
                    addEntry(hashtable, str, bool);
                    if (!x509NameTokenizer2.hasMoreTokens()) {
                        break;
                    }
                    str = x509NameTokenizer2.nextToken();
                    bool = TRUE;
                }
            } else {
                addEntry(hashtable, str, FALSE);
            }
        }
        if (z) {
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Vector vector3 = new Vector();
            int i = 1;
            for (int i2 = 0; i2 < this.ordering.size(); i2++) {
                if (((Boolean) this.added.elementAt(i2)).booleanValue()) {
                    vector.insertElementAt(this.ordering.elementAt(i2), i);
                    vector2.insertElementAt(this.values.elementAt(i2), i);
                    vector3.insertElementAt(this.added.elementAt(i2), i);
                    i++;
                } else {
                    vector.insertElementAt(this.ordering.elementAt(i2), 0);
                    vector2.insertElementAt(this.values.elementAt(i2), 0);
                    vector3.insertElementAt(this.added.elementAt(i2), 0);
                    i = 1;
                }
            }
            this.ordering = vector;
            this.values = vector2;
            this.added = vector3;
        }
    }

    private void addEntry(Hashtable hashtable, String str, Boolean bool) {
        X509NameTokenizer x509NameTokenizer = new X509NameTokenizer(str, '=');
        str = x509NameTokenizer.nextToken();
        if (x509NameTokenizer.hasMoreTokens()) {
            String nextToken = x509NameTokenizer.nextToken();
            this.ordering.addElement(decodeOID(str, hashtable));
            this.values.addElement(unescape(nextToken));
            this.added.addElement(bool);
            return;
        }
        throw new IllegalArgumentException("badly formatted directory string");
    }

    private void appendValue(StringBuffer stringBuffer, Hashtable hashtable, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        char charAt;
        String str2 = (String) hashtable.get(aSN1ObjectIdentifier);
        if (str2 == null) {
            str2 = aSN1ObjectIdentifier.getId();
        }
        stringBuffer.append(str2);
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == IOUtils.DIR_SEPARATOR_WINDOWS && str.charAt(1) == '#') {
            length += 2;
        }
        while (true) {
            str = "\\";
            if (length >= length2 || stringBuffer.charAt(length) != ' ') {
                while (true) {
                    length2--;
                    stringBuffer.insert(length2, IOUtils.DIR_SEPARATOR_WINDOWS);
                }
            } else {
                stringBuffer.insert(length, str);
                length += 2;
                length2++;
            }
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                while (length <= length2) {
                    charAt = stringBuffer.charAt(length);
                    if (!(charAt == Typography.quote || charAt == IOUtils.DIR_SEPARATOR_WINDOWS || charAt == '+' || charAt == ',')) {
                        switch (charAt) {
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                                break;
                            default:
                                length++;
                                continue;
                                continue;
                        }
                    }
                    stringBuffer.insert(length, str);
                    length += 2;
                    length2++;
                }
            } else {
                stringBuffer.insert(length2, IOUtils.DIR_SEPARATOR_WINDOWS);
            }
        }
        while (length <= length2) {
            charAt = stringBuffer.charAt(length);
            switch (charAt) {
                case ';':
                case '<':
                case '=':
                case '>':
                    break;
                default:
                    length++;
                    continue;
                    continue;
            }
            stringBuffer.insert(length, str);
            length += 2;
            length2++;
        }
    }

    private String bytesToString(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        for (int i = 0; i != cArr.length; i++) {
            cArr[i] = (char) (bArr[i] & 255);
        }
        return new String(cArr);
    }

    private String canonicalize(String str) {
        str = Strings.toLowerCase(str.trim());
        if (str.length() <= 0 || str.charAt(0) != '#') {
            return str;
        }
        ASN1Primitive decodeObject = decodeObject(str);
        return decodeObject instanceof ASN1String ? Strings.toLowerCase(((ASN1String) decodeObject).getString().trim()) : str;
    }

    private ASN1ObjectIdentifier decodeOID(String str, Hashtable hashtable) {
        str = str.trim();
        if (Strings.toUpperCase(str).startsWith("OID.")) {
            return new ASN1ObjectIdentifier(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new ASN1ObjectIdentifier(str);
        }
        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) hashtable.get(Strings.toLowerCase(str));
        if (aSN1ObjectIdentifier != null) {
            return aSN1ObjectIdentifier;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown object id - ");
        stringBuilder.append(str);
        stringBuilder.append(" - passed to distinguished name");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private ASN1Primitive decodeObject(String str) {
        try {
            return ASN1Primitive.fromByteArray(Hex.decodeStrict(str, 1, str.length() - 1));
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown encoding in name: ");
            stringBuilder.append(e);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    private boolean equivalentStrings(String str, String str2) {
        str = canonicalize(str);
        str2 = canonicalize(str2);
        return str.equals(str2) || stripInternalSpaces(str).equals(stripInternalSpaces(str2));
    }

    public static X509Name getInstance(Object obj) {
        return obj instanceof X509Name ? (X509Name) obj : obj instanceof X500Name ? new X509Name(ASN1Sequence.getInstance(((X500Name) obj).toASN1Primitive())) : obj != null ? new X509Name(ASN1Sequence.getInstance(obj)) : null;
    }

    public static X509Name getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    private String stripInternalSpaces(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char charAt = str.charAt(0);
            stringBuffer.append(charAt);
            int i = 1;
            while (i < str.length()) {
                char charAt2 = str.charAt(i);
                if (charAt != ' ' || charAt2 != ' ') {
                    stringBuffer.append(charAt2);
                }
                i++;
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    private String unescape(String str) {
        if (str.length() != 0) {
            if (str.indexOf(92) >= 0 || str.indexOf(34) >= 0) {
                int i;
                char[] toCharArray = str.toCharArray();
                StringBuffer stringBuffer = new StringBuffer(str.length());
                if (toCharArray[0] == IOUtils.DIR_SEPARATOR_WINDOWS && toCharArray[1] == '#') {
                    i = 2;
                    stringBuffer.append("\\#");
                } else {
                    i = 0;
                }
                Object obj = null;
                int i2 = 0;
                int i3 = 0;
                Object obj2 = null;
                for (i = 
/*
Method generation error in method: org.bouncycastle.asn1.x509.X509Name.unescape(java.lang.String):java.lang.String
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r4_4 'i' int) = (r4_2 'i' int), (r4_3 'i' int) binds: {(r4_2 'i' int)=B:11:0x0031, (r4_3 'i' int)=B:12:0x0038} in method: org.bouncycastle.asn1.x509.X509Name.unescape(java.lang.String):java.lang.String
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 27 more

*/

                public boolean equals(java.lang.Object r12) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r11 = this;
                    r0 = 1;
                    if (r12 != r11) goto L_0x0004;
                L_0x0003:
                    return r0;
                L_0x0004:
                    r1 = r12 instanceof org.bouncycastle.asn1.x509.X509Name;
                    r2 = 0;
                    if (r1 != 0) goto L_0x000e;
                L_0x0009:
                    r1 = r12 instanceof org.bouncycastle.asn1.ASN1Sequence;
                    if (r1 != 0) goto L_0x000e;
                L_0x000d:
                    return r2;
                L_0x000e:
                    r1 = r12;
                    r1 = (org.bouncycastle.asn1.ASN1Encodable) r1;
                    r1 = r1.toASN1Primitive();
                    r3 = r11.toASN1Primitive();
                    r1 = r3.equals(r1);
                    if (r1 == 0) goto L_0x0020;
                L_0x001f:
                    return r0;
                L_0x0020:
                    r12 = getInstance(r12);	 Catch:{ IllegalArgumentException -> 0x0093 }
                    r1 = r11.ordering;
                    r1 = r1.size();
                    r3 = r12.ordering;
                    r3 = r3.size();
                    if (r1 == r3) goto L_0x0033;
                L_0x0032:
                    return r2;
                L_0x0033:
                    r3 = new boolean[r1];
                    r4 = r11.ordering;
                    r4 = r4.elementAt(r2);
                    r5 = r12.ordering;
                    r5 = r5.elementAt(r2);
                    r4 = r4.equals(r5);
                    r5 = -1;
                    if (r4 == 0) goto L_0x004c;
                L_0x0048:
                    r5 = r1;
                    r4 = 0;
                    r6 = 1;
                    goto L_0x004f;
                L_0x004c:
                    r4 = r1 + -1;
                    r6 = -1;
                L_0x004f:
                    if (r4 == r5) goto L_0x0092;
                L_0x0051:
                    r7 = r11.ordering;
                    r7 = r7.elementAt(r4);
                    r7 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r7;
                    r8 = r11.values;
                    r8 = r8.elementAt(r4);
                    r8 = (java.lang.String) r8;
                    r9 = 0;
                L_0x0062:
                    if (r9 >= r1) goto L_0x008c;
                L_0x0064:
                    r10 = r3[r9];
                    if (r10 == 0) goto L_0x0069;
                L_0x0068:
                    goto L_0x0089;
                L_0x0069:
                    r10 = r12.ordering;
                    r10 = r10.elementAt(r9);
                    r10 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r10;
                    r10 = r7.equals(r10);
                    if (r10 == 0) goto L_0x0089;
                L_0x0077:
                    r10 = r12.values;
                    r10 = r10.elementAt(r9);
                    r10 = (java.lang.String) r10;
                    r10 = r11.equivalentStrings(r8, r10);
                    if (r10 == 0) goto L_0x0089;
                L_0x0085:
                    r3[r9] = r0;
                    r7 = 1;
                    goto L_0x008d;
                L_0x0089:
                    r9 = r9 + 1;
                    goto L_0x0062;
                L_0x008c:
                    r7 = 0;
                L_0x008d:
                    if (r7 != 0) goto L_0x0090;
                L_0x008f:
                    return r2;
                L_0x0090:
                    r4 = r4 + r6;
                    goto L_0x004f;
                L_0x0092:
                    return r0;
                L_0x0093:
                    return r2;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.X509Name.equals(java.lang.Object):boolean");
                }

                public boolean equals(java.lang.Object r6, boolean r7) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r5 = this;
                    if (r7 != 0) goto L_0x0007;
                L_0x0002:
                    r6 = r5.equals(r6);
                    return r6;
                L_0x0007:
                    r7 = 1;
                    if (r6 != r5) goto L_0x000b;
                L_0x000a:
                    return r7;
                L_0x000b:
                    r0 = r6 instanceof org.bouncycastle.asn1.x509.X509Name;
                    r1 = 0;
                    if (r0 != 0) goto L_0x0015;
                L_0x0010:
                    r0 = r6 instanceof org.bouncycastle.asn1.ASN1Sequence;
                    if (r0 != 0) goto L_0x0015;
                L_0x0014:
                    return r1;
                L_0x0015:
                    r0 = r6;
                    r0 = (org.bouncycastle.asn1.ASN1Encodable) r0;
                    r0 = r0.toASN1Primitive();
                    r2 = r5.toASN1Primitive();
                    r0 = r2.equals(r0);
                    if (r0 == 0) goto L_0x0027;
                L_0x0026:
                    return r7;
                L_0x0027:
                    r6 = getInstance(r6);	 Catch:{ IllegalArgumentException -> 0x006f }
                    r0 = r5.ordering;
                    r0 = r0.size();
                    r2 = r6.ordering;
                    r2 = r2.size();
                    if (r0 == r2) goto L_0x003a;
                L_0x0039:
                    return r1;
                L_0x003a:
                    r2 = 0;
                L_0x003b:
                    if (r2 >= r0) goto L_0x006e;
                L_0x003d:
                    r3 = r5.ordering;
                    r3 = r3.elementAt(r2);
                    r3 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r3;
                    r4 = r6.ordering;
                    r4 = r4.elementAt(r2);
                    r4 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r4;
                    r3 = r3.equals(r4);
                    if (r3 == 0) goto L_0x006d;
                L_0x0053:
                    r3 = r5.values;
                    r3 = r3.elementAt(r2);
                    r3 = (java.lang.String) r3;
                    r4 = r6.values;
                    r4 = r4.elementAt(r2);
                    r4 = (java.lang.String) r4;
                    r3 = r5.equivalentStrings(r3, r4);
                    if (r3 != 0) goto L_0x006a;
                L_0x0069:
                    return r1;
                L_0x006a:
                    r2 = r2 + 1;
                    goto L_0x003b;
                L_0x006d:
                    return r1;
                L_0x006e:
                    return r7;
                L_0x006f:
                    return r1;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.X509Name.equals(java.lang.Object, boolean):boolean");
                }

                public Vector getOIDs() {
                    Vector vector = new Vector();
                    for (int i = 0; i != this.ordering.size(); i++) {
                        vector.addElement(this.ordering.elementAt(i));
                    }
                    return vector;
                }

                public Vector getValues() {
                    Vector vector = new Vector();
                    for (int i = 0; i != this.values.size(); i++) {
                        vector.addElement(this.values.elementAt(i));
                    }
                    return vector;
                }

                public Vector getValues(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
                    Vector vector = new Vector();
                    for (int i = 0; i != this.values.size(); i++) {
                        if (this.ordering.elementAt(i).equals(aSN1ObjectIdentifier)) {
                            Object obj = (String) this.values.elementAt(i);
                            if (obj.length() > 2 && obj.charAt(0) == IOUtils.DIR_SEPARATOR_WINDOWS && obj.charAt(1) == '#') {
                                obj = obj.substring(1);
                            }
                            vector.addElement(obj);
                        }
                    }
                    return vector;
                }

                public int hashCode() {
                    if (this.isHashCodeCalculated) {
                        return this.hashCodeValue;
                    }
                    this.isHashCodeCalculated = true;
                    for (int i = 0; i != this.ordering.size(); i++) {
                        String stripInternalSpaces = stripInternalSpaces(canonicalize((String) this.values.elementAt(i)));
                        this.hashCodeValue ^= this.ordering.elementAt(i).hashCode();
                        this.hashCodeValue = stripInternalSpaces.hashCode() ^ this.hashCodeValue;
                    }
                    return this.hashCodeValue;
                }

                public ASN1Primitive toASN1Primitive() {
                    if (this.seq == null) {
                        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                        ASN1ObjectIdentifier aSN1ObjectIdentifier = null;
                        int i = 0;
                        while (i != this.ordering.size()) {
                            ASN1Encodable dERSequence;
                            ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector(2);
                            ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) this.ordering.elementAt(i);
                            aSN1EncodableVector3.add(aSN1ObjectIdentifier2);
                            aSN1EncodableVector3.add(this.converter.getConvertedValue(aSN1ObjectIdentifier2, (String) this.values.elementAt(i)));
                            if (aSN1ObjectIdentifier != null) {
                                if (!((Boolean) this.added.elementAt(i)).booleanValue()) {
                                    aSN1EncodableVector.add(new DERSet(aSN1EncodableVector2));
                                    aSN1EncodableVector2 = new ASN1EncodableVector();
                                    dERSequence = new DERSequence(aSN1EncodableVector3);
                                    aSN1EncodableVector2.add(dERSequence);
                                    i++;
                                    aSN1ObjectIdentifier = aSN1ObjectIdentifier2;
                                }
                            }
                            dERSequence = new DERSequence(aSN1EncodableVector3);
                            aSN1EncodableVector2.add(dERSequence);
                            i++;
                            aSN1ObjectIdentifier = aSN1ObjectIdentifier2;
                        }
                        aSN1EncodableVector.add(new DERSet(aSN1EncodableVector2));
                        this.seq = new DERSequence(aSN1EncodableVector);
                    }
                    return this.seq;
                }

                public String toString() {
                    return toString(DefaultReverse, DefaultSymbols);
                }

                public String toString(boolean z, Hashtable hashtable) {
                    int i;
                    StringBuffer stringBuffer = new StringBuffer();
                    Vector vector = new Vector();
                    StringBuffer stringBuffer2 = null;
                    for (i = 0; i < this.ordering.size(); i++) {
                        if (((Boolean) this.added.elementAt(i)).booleanValue()) {
                            stringBuffer2.append('+');
                            appendValue(stringBuffer2, hashtable, (ASN1ObjectIdentifier) this.ordering.elementAt(i), (String) this.values.elementAt(i));
                        } else {
                            stringBuffer2 = new StringBuffer();
                            appendValue(stringBuffer2, hashtable, (ASN1ObjectIdentifier) this.ordering.elementAt(i), (String) this.values.elementAt(i));
                            vector.addElement(stringBuffer2);
                        }
                    }
                    i = 1;
                    int size;
                    if (z) {
                        for (size = vector.size() - 1; size >= 0; size--) {
                            if (i != 0) {
                                i = 0;
                            } else {
                                stringBuffer.append(',');
                            }
                            stringBuffer.append(vector.elementAt(size).toString());
                        }
                    } else {
                        for (size = 0; size < vector.size(); size++) {
                            if (i != 0) {
                                i = 0;
                            } else {
                                stringBuffer.append(',');
                            }
                            stringBuffer.append(vector.elementAt(size).toString());
                        }
                    }
                    return stringBuffer.toString();
                }
            }
