package tencent.p507pi;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import tencent.p127dc.C1557u;
import tencent.p127dc.C1565y;
import tencent.p444nh.LSJUtil;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* renamed from: tencent.pi.a */
/* loaded from: classes.dex */
public final class ManManLuHandler {

    /* renamed from: a */
    public static final ManManLuHandler f17258a = null;

    /* renamed from: b */
    public static EnumC4689a f17259b = EnumC4689a.ManManLu;

    static {
        C5964j.m2154d(ManManLuHandler.class.getSimpleName(), "ManManLuHandler::class.java.simpleName");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008d, code lost:
        if (r3.equals("REQUEST_DATA_ACTION_FROM_HAN_MAN_LIAN_ZAI_ZHONG") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
        r3 = "/v2/comic/korea?end=" + r4 + "&counts=15&pages=" + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
        if (r3.equals("REQUEST_DATA_ACTION_FROM_HAN_MAN_WAN_JIE") != false) goto L17;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m4904a(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            java.lang.String r0 = "actionFrom"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            java.lang.String r0 = "param"
            tencent.p703vs.C5964j.m2153e(r4, r0)
            java.lang.String r0 = tencent.p127dc.C1557u.f7728c
            int r1 = r3.hashCode()
            java.lang.String r2 = "&counts=15&pages="
            switch(r1) {
                case -1286871928: goto L87;
                case 122004537: goto L60;
                case 286493684: goto L40;
                case 770442923: goto L37;
                case 1624966933: goto L17;
                default: goto L15;
            }
        L15:
            goto Lab
        L17:
            java.lang.String r1 = "REQUEST_DATA_ACTION_FROM_NEW_SECTION"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto Lab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = "/v2/comic/new?type="
            r3.append(r1)
            r3.append(r4)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto La6
        L37:
            java.lang.String r1 = "REQUEST_DATA_ACTION_FROM_HAN_MAN_WAN_JIE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto Lab
            goto L8f
        L40:
            java.lang.String r1 = "REQUEST_DATA_ACTION_FROM_TUI_JIAN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto Lab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = "/v2/comic/recommend?type="
            r3.append(r1)
            r3.append(r4)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto La6
        L60:
            java.lang.String r1 = "REQUEST_DATA_ACTION_FROM_SEARCH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto Lab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = "/v2/search/comic?keywords="
            r3.append(r1)
            r3.append(r4)
            java.lang.String r4 = "&sort=1&pages="
            r3.append(r4)
            r3.append(r5)
            java.lang.String r4 = "&counts=15"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto La6
        L87:
            java.lang.String r1 = "REQUEST_DATA_ACTION_FROM_HAN_MAN_LIAN_ZAI_ZHONG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto Lab
        L8f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = "/v2/comic/korea?end="
            r3.append(r1)
            r3.append(r4)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
        La6:
            java.lang.String r3 = tencent.p703vs.C5964j.m2149i(r0, r3)
            return r3
        Lab:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p507pi.ManManLuHandler.m4904a(java.lang.String, java.lang.String, int):java.lang.String");
    }

    /* renamed from: b */
    public static final String m4903b() {
        String str;
        String str2;
        if (LSJUtil.m6764B(f17259b.type)) {
            str2 = C1557u.f7733h;
            str = "TOKEN";
        } else {
            str2 = C1565y.f7785c;
            str = "HOST_URL";
        }
        C5964j.m2154d(str2, str);
        return str2;
    }

    /* renamed from: c */
    public static final Map<String, String> m4902c(String str) {
        C5964j.m2153e(str, "path");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            HashMap<String, String> hashMap = C1557u.f7738m;
            C5964j.m2154d(hashMap, "COMMON_HEADERS");
            linkedHashMap.putAll(hashMap);
            String valueOf = String.valueOf(ThreadLocalRandom.current().nextLong(1000000000L, 9999999999L));
            C5964j.m2154d(valueOf, "payload");
            linkedHashMap.put("payload", valueOf);
            String o = LSJUtil.m6745o(valueOf, str);
            C5964j.m2154d(o, "generateEbody(payload, path)");
            linkedHashMap.put("ebody", o);
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }
}
