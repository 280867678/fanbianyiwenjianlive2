package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bouncycastle.util.Arrays;

public class ASN1ObjectIdentifier extends ASN1Primitive {
    private static final long LONG_LIMIT = 72057594037927808L;
    private static final ConcurrentMap<ASN1ObjectIdentifier$OidHandle, ASN1ObjectIdentifier> pool = new ConcurrentHashMap();
    private byte[] body;
    private final String identifier;

    public ASN1ObjectIdentifier(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        } else if (isValidIdentifier(str)) {
            this.identifier = str;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("string ");
            stringBuilder.append(str);
            stringBuilder.append(" not an OID");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    ASN1ObjectIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        if (isValidBranchID(str, 0)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(aSN1ObjectIdentifier.getId());
            stringBuilder.append(".");
            stringBuilder.append(str);
            this.identifier = stringBuilder.toString();
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("string ");
        stringBuilder.append(str);
        stringBuilder.append(" not a valid OID branch");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    ASN1ObjectIdentifier(byte[] bArr) {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = this;
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        long j = 0;
        BigInteger bigInteger = null;
        Object obj = 1;
        for (int i = 0; i != bArr2.length; i++) {
            int i2 = bArr2[i] & 255;
            if (j <= LONG_LIMIT) {
                j += (long) (i2 & 127);
                if ((i2 & 128) == 0) {
                    if (obj != null) {
                        if (j < 40) {
                            stringBuffer.append('0');
                        } else if (j < 80) {
                            stringBuffer.append('1');
                            j -= 40;
                        } else {
                            stringBuffer.append('2');
                            j -= 80;
                        }
                        obj = null;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j);
                    j = 0;
                } else {
                    j <<= 7;
                }
            } else {
                if (bigInteger == null) {
                    bigInteger = BigInteger.valueOf(j);
                }
                Object or = bigInteger.or(BigInteger.valueOf((long) (i2 & 127)));
                if ((i2 & 128) == 0) {
                    if (obj != null) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80));
                        obj = null;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    j = 0;
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
        }
        aSN1ObjectIdentifier.identifier = stringBuffer.toString();
        aSN1ObjectIdentifier.body = Arrays.clone(bArr);
    }

    private void doOutput(ByteArrayOutputStream byteArrayOutputStream) {
        OIDTokenizer oIDTokenizer = new OIDTokenizer(this.identifier);
        int parseInt = Integer.parseInt(oIDTokenizer.nextToken()) * 40;
        String nextToken = oIDTokenizer.nextToken();
        if (nextToken.length() <= 18) {
            writeField(byteArrayOutputStream, ((long) parseInt) + Long.parseLong(nextToken));
        } else {
            writeField(byteArrayOutputStream, new BigInteger(nextToken).add(BigInteger.valueOf((long) parseInt)));
        }
        while (oIDTokenizer.hasMoreTokens()) {
            String nextToken2 = oIDTokenizer.nextToken();
            if (nextToken2.length() <= 18) {
                writeField(byteArrayOutputStream, Long.parseLong(nextToken2));
            } else {
                writeField(byteArrayOutputStream, new BigInteger(nextToken2));
            }
        }
    }

    static ASN1ObjectIdentifier fromOctetString(byte[] bArr) {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) pool.get(new ASN1ObjectIdentifier$OidHandle(bArr));
        return aSN1ObjectIdentifier == null ? new ASN1ObjectIdentifier(bArr) : aSN1ObjectIdentifier;
    }

    private synchronized byte[] getBody() {
        if (this.body == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            doOutput(byteArrayOutputStream);
            this.body = byteArrayOutputStream.toByteArray();
        }
        return this.body;
    }

    public static ASN1ObjectIdentifier getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof ASN1ObjectIdentifier)) {
                if (obj instanceof ASN1Encodable) {
                    ASN1Primitive toASN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
                    if (toASN1Primitive instanceof ASN1ObjectIdentifier) {
                        return (ASN1ObjectIdentifier) toASN1Primitive;
                    }
                }
                StringBuilder stringBuilder;
                if (obj instanceof byte[]) {
                    try {
                        return (ASN1ObjectIdentifier) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (IOException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to construct object identifier from byte[]: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1ObjectIdentifier) obj;
    }

    public static ASN1ObjectIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof ASN1ObjectIdentifier)) {
                return fromOctetString(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isValidBranchID(java.lang.String r7, int r8) {
        /*
        r0 = r7.length();
        r1 = 0;
    L_0x0005:
        r2 = 0;
    L_0x0006:
        r0 = r0 + -1;
        r3 = 48;
        r4 = 1;
        if (r0 < r8) goto L_0x002c;
    L_0x000d:
        r5 = r7.charAt(r0);
        r6 = 46;
        if (r5 != r6) goto L_0x0022;
    L_0x0015:
        if (r2 == 0) goto L_0x0021;
    L_0x0017:
        if (r2 <= r4) goto L_0x0005;
    L_0x0019:
        r2 = r0 + 1;
        r2 = r7.charAt(r2);
        if (r2 != r3) goto L_0x0005;
    L_0x0021:
        return r1;
    L_0x0022:
        if (r3 > r5) goto L_0x002b;
    L_0x0024:
        r3 = 57;
        if (r5 > r3) goto L_0x002b;
    L_0x0028:
        r2 = r2 + 1;
        goto L_0x0006;
    L_0x002b:
        return r1;
    L_0x002c:
        if (r2 == 0) goto L_0x0039;
    L_0x002e:
        if (r2 <= r4) goto L_0x0038;
    L_0x0030:
        r0 = r0 + r4;
        r7 = r7.charAt(r0);
        if (r7 != r3) goto L_0x0038;
    L_0x0037:
        goto L_0x0039;
    L_0x0038:
        return r4;
    L_0x0039:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ASN1ObjectIdentifier.isValidBranchID(java.lang.String, int):boolean");
    }

    private static boolean isValidIdentifier(String str) {
        if (str.length() >= 3) {
            if (str.charAt(1) == '.') {
                char charAt = str.charAt(0);
                if (charAt >= '0') {
                    if (charAt <= '2') {
                        return isValidBranchID(str, 2);
                    }
                }
            }
        }
        return false;
    }

    private void writeField(ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[9];
        int i = 8;
        bArr[8] = (byte) (((int) j) & 127);
        while (j >= 128) {
            j >>= 7;
            i--;
            bArr[i] = (byte) ((((int) j) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i, 9 - i);
    }

    private void writeField(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        bitLength--;
        BigInteger bigInteger2 = bigInteger;
        for (int i = bitLength; i >= 0; i--) {
            bArr[i] = (byte) ((bigInteger2.intValue() & 127) | 128);
            bigInteger2 = bigInteger2.shiftRight(7);
        }
        bArr[bitLength] = (byte) (bArr[bitLength] & 127);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return aSN1Primitive == this ? true : !(aSN1Primitive instanceof ASN1ObjectIdentifier) ? false : this.identifier.equals(((ASN1ObjectIdentifier) aSN1Primitive).identifier);
    }

    public ASN1ObjectIdentifier branch(String str) {
        return new ASN1ObjectIdentifier(this, str);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 6, getBody());
    }

    int encodedLength() throws IOException {
        int length = getBody().length;
        return (StreamUtil.calculateBodyLength(length) + 1) + length;
    }

    public String getId() {
        return this.identifier;
    }

    public int hashCode() {
        return this.identifier.hashCode();
    }

    public ASN1ObjectIdentifier intern() {
        ASN1ObjectIdentifier$OidHandle aSN1ObjectIdentifier$OidHandle = new ASN1ObjectIdentifier$OidHandle(getBody());
        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) pool.get(aSN1ObjectIdentifier$OidHandle);
        if (aSN1ObjectIdentifier != null) {
            return aSN1ObjectIdentifier;
        }
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) pool.putIfAbsent(aSN1ObjectIdentifier$OidHandle, this);
        return aSN1ObjectIdentifier2 == null ? this : aSN1ObjectIdentifier2;
    }

    boolean isConstructed() {
        return false;
    }

    public boolean on(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String id = getId();
        String id2 = aSN1ObjectIdentifier.getId();
        return id.length() > id2.length() && id.charAt(id2.length()) == '.' && id.startsWith(id2);
    }

    public String toString() {
        return getId();
    }
}
