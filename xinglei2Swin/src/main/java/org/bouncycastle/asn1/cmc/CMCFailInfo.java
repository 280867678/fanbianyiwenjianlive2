package org.bouncycastle.asn1.cmc;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class CMCFailInfo extends ASN1Object {
    public static final CMCFailInfo authDataFail = new CMCFailInfo(new ASN1Integer(13));
    public static final CMCFailInfo badAlg = new CMCFailInfo(new ASN1Integer(0));
    public static final CMCFailInfo badCertId = new CMCFailInfo(new ASN1Integer(4));
    public static final CMCFailInfo badIdentity = new CMCFailInfo(new ASN1Integer(7));
    public static final CMCFailInfo badMessageCheck = new CMCFailInfo(new ASN1Integer(1));
    public static final CMCFailInfo badRequest = new CMCFailInfo(new ASN1Integer(2));
    public static final CMCFailInfo badTime = new CMCFailInfo(new ASN1Integer(3));
    public static final CMCFailInfo internalCAError = new CMCFailInfo(new ASN1Integer(11));
    public static final CMCFailInfo mustArchiveKeys = new CMCFailInfo(new ASN1Integer(6));
    public static final CMCFailInfo noKeyReuse = new CMCFailInfo(new ASN1Integer(10));
    public static final CMCFailInfo popFailed = new CMCFailInfo(new ASN1Integer(9));
    public static final CMCFailInfo popRequired = new CMCFailInfo(new ASN1Integer(8));
    private static Map range = new HashMap();
    public static final CMCFailInfo tryLater = new CMCFailInfo(new ASN1Integer(12));
    public static final CMCFailInfo unsupportedExt = new CMCFailInfo(new ASN1Integer(5));
    private final ASN1Integer value;

    static {
        Map map = range;
        CMCFailInfo cMCFailInfo = badAlg;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badMessageCheck;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badRequest;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badTime;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badCertId;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = popRequired;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = unsupportedExt;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = mustArchiveKeys;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badIdentity;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = popRequired;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = popFailed;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = badCertId;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = popRequired;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = noKeyReuse;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = internalCAError;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = tryLater;
        map.put(cMCFailInfo.value, cMCFailInfo);
        map = range;
        cMCFailInfo = authDataFail;
        map.put(cMCFailInfo.value, cMCFailInfo);
    }

    private CMCFailInfo(ASN1Integer aSN1Integer) {
        this.value = aSN1Integer;
    }

    public static CMCFailInfo getInstance(Object obj) {
        if (obj instanceof CMCFailInfo) {
            return (CMCFailInfo) obj;
        }
        if (obj == null) {
            return null;
        }
        CMCFailInfo cMCFailInfo = (CMCFailInfo) range.get(ASN1Integer.getInstance(obj));
        if (cMCFailInfo != null) {
            return cMCFailInfo;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown object in getInstance(): ");
        stringBuilder.append(obj.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public ASN1Primitive toASN1Primitive() {
        return this.value;
    }
}
