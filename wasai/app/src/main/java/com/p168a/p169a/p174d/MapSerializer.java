package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.am */
/* loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {

    /* renamed from: a */
    public static MapSerializer f7647a = new MapSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        m17055a(agVar, obj, obj2, type, i, false);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ee A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:24:0x0044, B:25:0x0047, B:27:0x0053, B:33:0x0067, B:38:0x0072, B:40:0x0083, B:41:0x0090, B:43:0x0096, B:45:0x00a8, B:48:0x00b0, B:51:0x00b5, B:53:0x00bf, B:55:0x00c3, B:58:0x00d1, B:61:0x00de, B:63:0x00e2, B:66:0x00ea, B:69:0x00ef, B:71:0x00f9, B:73:0x00fd, B:76:0x010b, B:79:0x0118, B:81:0x011c, B:84:0x0124, B:87:0x0129, B:89:0x0133, B:91:0x0137, B:94:0x0145, B:97:0x0152, B:99:0x0156, B:102:0x015e, B:105:0x0163, B:107:0x016d, B:109:0x0171, B:112:0x017f, B:115:0x018c, B:117:0x0190, B:120:0x0198, B:123:0x019d, B:125:0x01a7, B:127:0x01ab, B:128:0x01b4, B:129:0x01ba, B:131:0x01be, B:134:0x01c6, B:137:0x01cb, B:139:0x01d5, B:141:0x01d9, B:142:0x01e3, B:145:0x01ee, B:148:0x01f3, B:149:0x020d, B:151:0x0225, B:154:0x0232, B:156:0x0238, B:158:0x023d, B:159:0x0240, B:161:0x0248, B:162:0x024b, B:164:0x0251, B:165:0x0254, B:167:0x025c, B:169:0x0264, B:172:0x026d, B:173:0x0271, B:174:0x0278, B:176:0x027f, B:177:0x0288, B:179:0x0290, B:180:0x02a0), top: B:195:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0225 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:24:0x0044, B:25:0x0047, B:27:0x0053, B:33:0x0067, B:38:0x0072, B:40:0x0083, B:41:0x0090, B:43:0x0096, B:45:0x00a8, B:48:0x00b0, B:51:0x00b5, B:53:0x00bf, B:55:0x00c3, B:58:0x00d1, B:61:0x00de, B:63:0x00e2, B:66:0x00ea, B:69:0x00ef, B:71:0x00f9, B:73:0x00fd, B:76:0x010b, B:79:0x0118, B:81:0x011c, B:84:0x0124, B:87:0x0129, B:89:0x0133, B:91:0x0137, B:94:0x0145, B:97:0x0152, B:99:0x0156, B:102:0x015e, B:105:0x0163, B:107:0x016d, B:109:0x0171, B:112:0x017f, B:115:0x018c, B:117:0x0190, B:120:0x0198, B:123:0x019d, B:125:0x01a7, B:127:0x01ab, B:128:0x01b4, B:129:0x01ba, B:131:0x01be, B:134:0x01c6, B:137:0x01cb, B:139:0x01d5, B:141:0x01d9, B:142:0x01e3, B:145:0x01ee, B:148:0x01f3, B:149:0x020d, B:151:0x0225, B:154:0x0232, B:156:0x0238, B:158:0x023d, B:159:0x0240, B:161:0x0248, B:162:0x024b, B:164:0x0251, B:165:0x0254, B:167:0x025c, B:169:0x0264, B:172:0x026d, B:173:0x0271, B:174:0x0278, B:176:0x027f, B:177:0x0288, B:179:0x0290, B:180:0x02a0), top: B:195:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0238 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:24:0x0044, B:25:0x0047, B:27:0x0053, B:33:0x0067, B:38:0x0072, B:40:0x0083, B:41:0x0090, B:43:0x0096, B:45:0x00a8, B:48:0x00b0, B:51:0x00b5, B:53:0x00bf, B:55:0x00c3, B:58:0x00d1, B:61:0x00de, B:63:0x00e2, B:66:0x00ea, B:69:0x00ef, B:71:0x00f9, B:73:0x00fd, B:76:0x010b, B:79:0x0118, B:81:0x011c, B:84:0x0124, B:87:0x0129, B:89:0x0133, B:91:0x0137, B:94:0x0145, B:97:0x0152, B:99:0x0156, B:102:0x015e, B:105:0x0163, B:107:0x016d, B:109:0x0171, B:112:0x017f, B:115:0x018c, B:117:0x0190, B:120:0x0198, B:123:0x019d, B:125:0x01a7, B:127:0x01ab, B:128:0x01b4, B:129:0x01ba, B:131:0x01be, B:134:0x01c6, B:137:0x01cb, B:139:0x01d5, B:141:0x01d9, B:142:0x01e3, B:145:0x01ee, B:148:0x01f3, B:149:0x020d, B:151:0x0225, B:154:0x0232, B:156:0x0238, B:158:0x023d, B:159:0x0240, B:161:0x0248, B:162:0x024b, B:164:0x0251, B:165:0x0254, B:167:0x025c, B:169:0x0264, B:172:0x026d, B:173:0x0271, B:174:0x0278, B:176:0x027f, B:177:0x0288, B:179:0x0290, B:180:0x02a0), top: B:195:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0232 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:24:0x0044, B:25:0x0047, B:27:0x0053, B:33:0x0067, B:38:0x0072, B:40:0x0083, B:41:0x0090, B:43:0x0096, B:45:0x00a8, B:48:0x00b0, B:51:0x00b5, B:53:0x00bf, B:55:0x00c3, B:58:0x00d1, B:61:0x00de, B:63:0x00e2, B:66:0x00ea, B:69:0x00ef, B:71:0x00f9, B:73:0x00fd, B:76:0x010b, B:79:0x0118, B:81:0x011c, B:84:0x0124, B:87:0x0129, B:89:0x0133, B:91:0x0137, B:94:0x0145, B:97:0x0152, B:99:0x0156, B:102:0x015e, B:105:0x0163, B:107:0x016d, B:109:0x0171, B:112:0x017f, B:115:0x018c, B:117:0x0190, B:120:0x0198, B:123:0x019d, B:125:0x01a7, B:127:0x01ab, B:128:0x01b4, B:129:0x01ba, B:131:0x01be, B:134:0x01c6, B:137:0x01cb, B:139:0x01d5, B:141:0x01d9, B:142:0x01e3, B:145:0x01ee, B:148:0x01f3, B:149:0x020d, B:151:0x0225, B:154:0x0232, B:156:0x0238, B:158:0x023d, B:159:0x0240, B:161:0x0248, B:162:0x024b, B:164:0x0251, B:165:0x0254, B:167:0x025c, B:169:0x0264, B:172:0x026d, B:173:0x0271, B:174:0x0278, B:176:0x027f, B:177:0x0288, B:179:0x0290, B:180:0x02a0), top: B:195:0x0044 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m17055a(com.p168a.p169a.p174d.JSONSerializer r21, java.lang.Object r22, java.lang.Object r23, java.lang.reflect.Type r24, int r25, boolean r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.MapSerializer.m17055a(com.a.a.d.ag, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
    }
}
