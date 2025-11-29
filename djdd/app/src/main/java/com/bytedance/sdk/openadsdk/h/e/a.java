package com.bytedance.sdk.openadsdk.h.e;

import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.bytedance.sdk.openadsdk.h.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.InputStream;
import java.util.List;

/* compiled from: AbsResponseWrapper.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    List<i.b> f3250a;

    /* renamed from: b  reason: collision with root package name */
    f f3251b;

    /* renamed from: ًًٌٌٍََُّْٖٖٜٜٕٟٖٜٟٖٜٖٔٝ٘ٓٞٞ٘ٙٓٛٔ٘ٓ٘ٗٗٙٛ  reason: not valid java name and contains not printable characters */
    private static int m2195(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1206915679);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍٍَُِّّّّّْٜٖٖٕٟٓٙ٘ٞٙٛٗٗٞٙ٘ٓٛٝٚٞٝٞٗ  reason: not valid java name and contains not printable characters */
    private static String m2196(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63279));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61217));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50180));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public abstract int a();

    /* JADX INFO: Access modifiers changed from: protected */
    public i.b a(String str) {
        List<i.b> list;
        if (!(str == null || (list = this.f3250a) == null || list.size() <= 0)) {
            for (i.b bVar : this.f3250a) {
                if (str.equals(bVar.f3327a)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(int i2) {
        switch (i2) {
            case 200:
                return m2196("\uf760\uef6a").intern();
            case 201:
                return m2196("\uf76c\uef53쑡ﾞ\uf75b\uef44쑠").intern();
            case 202:
                return m2196("\uf76e\uef42쑧ﾚ\uf75f\uef55쑡ﾛ").intern();
            case 203:
                return m2196("\uf761\uef4e쑪ￒ\uf76e\uef54쑰ﾗ\uf740\uef53쑭ﾋ\uf74e\uef55쑭ﾉ\uf74a").intern();
            case 204:
                return m2196("\uf761\uef4e쐤ﾼ\uf740\uef4f쑰ﾚ\uf741\uef55").intern();
            case 205:
                return m2196("\uf77d\uef44쑷ﾚ\uf75b\uef01쑇ﾐ\uf741\uef55쑡ﾑ\uf75b").intern();
            case 206:
                return m2196("\uf77f\uef40쑶ﾋ\uf746\uef40쑨\uffdf\uf76c\uef4e쑪ﾋ\uf74a\uef4f쑰").intern();
            default:
                switch (i2) {
                    case 300:
                        return m2196("\uf762\uef54쑨ﾋ\uf746\uef51쑨ﾚ\uf70f\uef62쑬ﾐ\uf746\uef42쑡ﾌ").intern();
                    case 301:
                        return m2196("\uf762\uef4e쑲ﾚ\uf74b\uef01쑔ﾚ\uf75d\uef4c쑥ﾑ\uf74a\uef4f쑰ﾓ\uf756").intern();
                    case 302:
                        return m2196("\uf77b\uef44쑩ﾏ\uf740\uef53쑥ﾍ\uf756\uef01쑖ﾚ\uf74b\uef48쑶ﾚ\uf74c\uef55").intern();
                    case 303:
                        return m2196("\uf77c\uef44쑡\uffdf\uf760\uef55쑬ﾚ\uf75d").intern();
                    case 304:
                        return m2196("\uf761\uef4e쑰\uffdf\uf762\uef4e쑠ﾖ\uf749\uef48쑡ﾛ").intern();
                    case 305:
                        return m2196("\uf77a\uef52쑡\uffdf\uf77f\uef53쑫ﾇ\uf756").intern();
                    default:
                        switch (i2) {
                            case RpcException.ErrorCode.LIMIT_ERROR /* 400 */:
                                return m2196("\uf76d\uef40쑠\uffdf\uf77d\uef44쑵ﾊ\uf74a\uef52쑰").intern();
                            case RpcException.ErrorCode.ANTI_REFRESH /* 401 */:
                                return m2196("\uf77a\uef4f쑥ﾊ\uf75b\uef49쑫ﾍ\uf746\uef5b쑡ﾛ").intern();
                            case RpcException.ErrorCode.EXPIRED_REQUEST /* 402 */:
                                return m2196("\uf77f\uef40쑽ﾒ\uf74a\uef4f쑰\uffdf\uf77d\uef44쑵ﾊ\uf746\uef53쑡ﾛ").intern();
                            case RpcException.ErrorCode.ILLEGEL_SIGN /* 403 */:
                                return m2196("\uf769\uef4e쑶ﾝ\uf746\uef45쑠ﾚ\uf741").intern();
                            case 404:
                                return m2196("\uf761\uef4e쑰\uffdf\uf769\uef4e쑱ﾑ\uf74b").intern();
                            case 405:
                                return m2196("\uf762\uef44쑰ﾗ\uf740\uef45쐤ﾱ\uf740\uef55쐤ﾾ\uf743\uef4d쑫ﾈ\uf74a\uef45").intern();
                            case RpcException.ErrorCode.SYSTEM_ERROR /* 406 */:
                                return m2196("\uf761\uef4e쑰\uffdf\uf76e\uef42쑧ﾚ\uf75f\uef55쑥ﾝ\uf743\uef44").intern();
                            case RpcException.ErrorCode.SESSION_INVALID /* 407 */:
                                return m2196("\uf77f\uef53쑫ﾇ\uf756\uef01쑅ﾊ\uf75b\uef49쑡ﾑ\uf75b\uef48쑧ﾞ\uf75b\uef48쑫ﾑ\uf70f\uef73쑡ﾎ\uf75a\uef48쑶ﾚ\uf74b").intern();
                            case RpcException.ErrorCode.API_UNAUTHORIZED /* 408 */:
                                return m2196("\uf77d\uef44쑵ﾊ\uf74a\uef52쑰\uffdf\uf77b\uef48쑩ﾚ\uf702\uef6e쑱ﾋ").intern();
                            case 409:
                                return m2196("\uf76c\uef4e쑪ﾙ\uf743\uef48쑧ﾋ").intern();
                            case 410:
                                return m2196("\uf768\uef4e쑪ﾚ").intern();
                            case 411:
                                return m2196("\uf763\uef44쑪ﾘ\uf75b\uef49쐤ﾭ\uf74a\uef50쑱ﾖ\uf75d\uef44쑠").intern();
                            case 412:
                                return m2196("\uf77f\uef53쑡ﾜ\uf740\uef4f쑠ﾖ\uf75b\uef48쑫ﾑ\uf70f\uef67쑥ﾖ\uf743\uef44쑠").intern();
                            case 413:
                                return m2196("\uf77d\uef44쑵ﾊ\uf74a\uef52쑰\uffdf\uf76a\uef4f쑰ﾖ\uf75b\uef58쐤ﾫ\uf740\uef4e쐤ﾳ\uf74e\uef53쑣ﾚ").intern();
                            case 414:
                                return m2196("\uf77d\uef44쑵ﾊ\uf74a\uef52쑰ￒ\uf77a\uef73쑍\uffdf\uf77b\uef4e쑫\uffdf\uf763\uef40쑶ﾘ\uf74a").intern();
                            case 415:
                                return m2196("\uf77a\uef4f쑷ﾊ\uf75f\uef51쑫ﾍ\uf75b\uef44쑠\uffdf\uf762\uef44쑠ﾖ\uf74e\uef01쑐ﾆ\uf75f\uef44").intern();
                            default:
                                switch (i2) {
                                    case 500:
                                        return m2196("\uf766\uef4f쑰ﾚ\uf75d\uef4f쑥ﾓ\uf70f\uef72쑡ﾍ\uf759\uef44쑶\uffdf\uf76a\uef53쑶ﾐ\uf75d").intern();
                                    case 501:
                                        return m2196("\uf761\uef4e쑰\uffdf\uf766\uef4c쑴ﾓ\uf74a\uef4c쑡ﾑ\uf75b\uef44쑠").intern();
                                    case 502:
                                        return m2196("\uf76d\uef40쑠\uffdf\uf768\uef40쑰ﾚ\uf758\uef40쑽").intern();
                                    case 503:
                                        return m2196("\uf77c\uef44쑶ﾉ\uf746\uef42쑡\uffdf\uf77a\uef4f쑥ﾉ\uf74e\uef48쑨ﾞ\uf74d\uef4d쑡").intern();
                                    case 504:
                                        return m2196("\uf768\uef40쑰ﾚ\uf758\uef40쑽\uffdf\uf77b\uef48쑩ﾚ\uf740\uef54쑰").intern();
                                    case 505:
                                        return m2196("\uf767\uef75쑐ﾯ\uf70f\uef77쑡ﾍ\uf75c\uef48쑫ﾑ\uf70f\uef6f쑫ﾋ\uf70f\uef72쑱ﾏ\uf75f\uef4e쑶ﾋ\uf74a\uef45").intern();
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    public abstract String a(String str, String str2);

    public abstract boolean b();

    public abstract List<i.b> c();

    public abstract InputStream d();

    public abstract String e();

    public abstract String f();

    public f g() {
        return this.f3251b;
    }
}
