package com;

import arm.bn;
import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: ۖۢۖۢۢۢۢۖۖۖۖۢۢۖۢۖۢۖۖۢۖۢۖۢۢۢۖۢۢۢ */
/* renamed from: com.ok */
/* loaded from: classes6.dex */
public final class C8603ok {

    /* renamed from: a */
    public static final C8564ny[] f27743a = {new C8564ny(C8564ny.f27627i, ""), new C8564ny(C8564ny.f27624f, "GET"), new C8564ny(C8564ny.f27624f, "POST"), new C8564ny(C8564ny.f27625g, "/"), new C8564ny(C8564ny.f27625g, "/index.html"), new C8564ny(C8564ny.f27626h, "http"), new C8564ny(C8564ny.f27626h, "https"), new C8564ny(C8564ny.f27623e, "200"), new C8564ny(C8564ny.f27623e, ConstantUtils.QM_TASK_STATUS_204), new C8564ny(C8564ny.f27623e, "206"), new C8564ny(C8564ny.f27623e, "304"), new C8564ny(C8564ny.f27623e, "400"), new C8564ny(C8564ny.f27623e, "404"), new C8564ny(C8564ny.f27623e, "500"), new C8564ny("accept-charset", ""), new C8564ny("accept-encoding", "gzip, deflate"), new C8564ny("accept-language", ""), new C8564ny("accept-ranges", ""), new C8564ny("accept", ""), new C8564ny("access-control-allow-origin", ""), new C8564ny("age", ""), new C8564ny("allow", ""), new C8564ny("authorization", ""), new C8564ny("cache-control", ""), new C8564ny("content-disposition", ""), new C8564ny("content-encoding", ""), new C8564ny("content-language", ""), new C8564ny("content-length", ""), new C8564ny("content-location", ""), new C8564ny("content-range", ""), new C8564ny(AbstractC2772e.f5647d, ""), new C8564ny("cookie", ""), new C8564ny("date", ""), new C8564ny(TransferTable.f7672p, ""), new C8564ny("expect", ""), new C8564ny("expires", ""), new C8564ny("from", ""), new C8564ny("host", ""), new C8564ny("if-match", ""), new C8564ny("if-modified-since", ""), new C8564ny("if-none-match", ""), new C8564ny("if-range", ""), new C8564ny("if-unmodified-since", ""), new C8564ny("last-modified", ""), new C8564ny("link", ""), new C8564ny(C16310c.f50908v, ""), new C8564ny("max-forwards", ""), new C8564ny("proxy-authenticate", ""), new C8564ny("proxy-authorization", ""), new C8564ny("range", ""), new C8564ny("referer", ""), new C8564ny(C2812j.f5818l, ""), new C8564ny("retry-after", ""), new C8564ny("server", ""), new C8564ny("set-cookie", ""), new C8564ny("strict-transport-security", ""), new C8564ny("transfer-encoding", ""), new C8564ny("user-agent", ""), new C8564ny("vary", ""), new C8564ny(C16443b.f51488Y, ""), new C8564ny("www-authenticate", "")};

    /* renamed from: b */
    public static final Map<bn, Integer> f27744b;

    static {
        int i = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(f27743a.length);
        while (true) {
            C8564ny[] nyVarArr = f27743a;
            if (i < nyVarArr.length) {
                if (!linkedHashMap.containsKey(nyVarArr[i].f27628a)) {
                    linkedHashMap.put(f27743a[i].f27628a, Integer.valueOf(i));
                }
                i++;
            } else {
                f27744b = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    /* renamed from: a */
    public static C3492bg m42048a(C3492bg bgVar) {
        int size = bgVar.size();
        for (int i = 0; i < size; i++) {
            byte b = bgVar.getByte(i);
            if (b >= 65 && b <= 90) {
                StringBuilder a = C7565hQ.m44562a("PROTOCOL_ERROR response malformed: mixed case name: ");
                a.append(bgVar.utf8());
                throw new IOException(a.toString());
            }
        }
        return bgVar;
    }
}
