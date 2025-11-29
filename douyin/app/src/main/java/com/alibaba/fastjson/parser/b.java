package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.p.c;
import com.alibaba.fastjson.parser.p.d;
import com.alibaba.fastjson.parser.p.e;
import com.alibaba.fastjson.parser.p.f;
import com.alibaba.fastjson.serializer.b0;
import com.alibaba.fastjson.serializer.k;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: DefaultJSONParser.java */
/* loaded from: classes.dex */
public class b implements Closeable {
    public static final int B0 = 0;
    public static final int C0 = 1;
    public static final int D0 = 2;
    public e A0;
    public final n o0;
    public l p0;
    private String q0;
    private DateFormat r0;
    public final d s0;
    protected k t0;
    private k[] u0;
    private int v0;
    private List<a> w0;
    public int x0;
    protected List<c> y0;
    protected List<com.alibaba.fastjson.parser.p.b> z0;

    /* compiled from: DefaultJSONParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final k f2940a;

        /* renamed from: b  reason: collision with root package name */
        private final String f2941b;

        /* renamed from: c  reason: collision with root package name */
        public d f2942c;

        /* renamed from: d  reason: collision with root package name */
        public k f2943d;

        public a(k kVar, String str) {
            this.f2940a = kVar;
            this.f2941b = str;
        }
    }

    public b(String str) {
        this(str, l.g, com.alibaba.fastjson.a.DEFAULT_PARSER_FEATURE);
    }

    public String Q() {
        return this.q0;
    }

    public DateFormat R() {
        if (this.r0 == null) {
            this.r0 = new SimpleDateFormat(this.q0, this.s0.n);
            this.r0.setTimeZone(this.s0.m);
        }
        return this.r0;
    }

    public List<com.alibaba.fastjson.parser.p.b> S() {
        if (this.z0 == null) {
            this.z0 = new ArrayList(2);
        }
        return this.z0;
    }

    public List<c> T() {
        if (this.y0 == null) {
            this.y0 = new ArrayList(2);
        }
        return this.y0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a U() {
        List<a> list = this.w0;
        return list.get(list.size() - 1);
    }

    public Object V() {
        return b((Object) null);
    }

    public JSONObject W() {
        return (JSONObject) b((this.s0.f2950c & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), null);
    }

    public String X() {
        d dVar = this.s0;
        int i = dVar.f2948a;
        if (i == 4) {
            String t = dVar.t();
            d dVar2 = this.s0;
            char c2 = dVar2.f2951d;
            char c3 = d.v;
            if (c2 == ',') {
                int i2 = dVar2.e + 1;
                dVar2.e = i2;
                if (i2 < dVar2.r) {
                    c3 = dVar2.q.charAt(i2);
                }
                dVar2.f2951d = c3;
                this.s0.f2948a = 16;
            } else if (c2 == ']') {
                int i3 = dVar2.e + 1;
                dVar2.e = i3;
                if (i3 < dVar2.r) {
                    c3 = dVar2.q.charAt(i3);
                }
                dVar2.f2951d = c3;
                this.s0.f2948a = 15;
            } else if (c2 == '}') {
                int i4 = dVar2.e + 1;
                dVar2.e = i4;
                if (i4 < dVar2.r) {
                    c3 = dVar2.q.charAt(i4);
                }
                dVar2.f2951d = c3;
                this.s0.f2948a = 13;
            } else {
                dVar2.k();
            }
            return t;
        } else if (i == 2) {
            String l = dVar.l();
            this.s0.b(16);
            return l;
        } else {
            Object V = V();
            if (V == null) {
                return null;
            }
            return V.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Y() {
        this.t0 = this.t0.f2967b;
        k[] kVarArr = this.u0;
        int i = this.v0;
        kVarArr[i - 1] = null;
        this.v0 = i - 1;
    }

    public void a(DateFormat dateFormat) {
        this.r0 = dateFormat;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0233, code lost:
        r3.b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x023a, code lost:
        if (r3.f2948a != 13) goto L_0x02a7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x023c, code lost:
        r3.b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x023f, code lost:
        r2 = r18.p0.a((java.lang.reflect.Type) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0247, code lost:
        if ((r2 instanceof com.alibaba.fastjson.parser.f) == false) goto L_0x027b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0249, code lost:
        r2 = (com.alibaba.fastjson.parser.f) r2;
        r3 = r2.a(r18, r6);
        r0 = r19.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x025b, code lost:
        if (r0.hasNext() == false) goto L_0x027c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x025d, code lost:
        r4 = (java.util.Map.Entry) r0.next();
        r7 = r4.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0269, code lost:
        if ((r7 instanceof java.lang.String) == false) goto L_0x0257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x026b, code lost:
        r7 = r2.a((java.lang.String) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0271, code lost:
        if (r7 == null) goto L_0x0257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0273, code lost:
        r7.a(r3, r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x027b, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x027c, code lost:
        if (r3 != null) goto L_0x0299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0280, code lost:
        if (r6 != java.lang.Cloneable.class) goto L_0x0288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0282, code lost:
        r3 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x028e, code lost:
        if ("java.util.Collections$EmptyMap".equals(r5) == false) goto L_0x0295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0290, code lost:
        r3 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0295, code lost:
        r3 = r6.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0299, code lost:
        if (r13 != false) goto L_0x029d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029b, code lost:
        r18.t0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x029d, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x029e, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02a6, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a7, code lost:
        r18.x0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02ac, code lost:
        if (r18.t0 == null) goto L_0x02b5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02b0, code lost:
        if ((r20 instanceof java.lang.Integer) != false) goto L_0x02b5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b2, code lost:
        Y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02b9, code lost:
        if (r19.size() <= 0) goto L_0x02c9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02bb, code lost:
        r0 = com.alibaba.fastjson.h.d.a((java.lang.Object) r19, (java.lang.Class<java.lang.Object>) r6, r18.p0);
        c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c4, code lost:
        if (r13 != false) goto L_0x02c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02c6, code lost:
        r18.t0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02c8, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02c9, code lost:
        r0 = r18.p0.a((java.lang.reflect.Type) r6).a(r18, r6, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d3, code lost:
        if (r13 != false) goto L_0x02d7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02d5, code lost:
        r18.t0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02d7, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0200 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0362 A[Catch: all -> 0x06b2, TRY_LEAVE, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x036c A[Catch: all -> 0x06b2, TRY_ENTER, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03b7 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04d4 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04e3 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04ec A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04f0 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04f5 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x057c A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0597 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c5 A[Catch: all -> 0x06b2, TryCatch #1 {all -> 0x06b2, blocks: (B:20:0x0063, B:23:0x006d, B:26:0x0076, B:29:0x0089, B:31:0x0093, B:34:0x009b, B:35:0x00b9, B:39:0x00c2, B:42:0x00cd, B:43:0x00d3, B:49:0x00e6, B:51:0x00f2, B:52:0x00f5, B:55:0x00fa, B:56:0x0110, B:66:0x0123, B:67:0x0129, B:69:0x012e, B:70:0x0133, B:72:0x013b, B:73:0x013f, B:76:0x0145, B:77:0x015f, B:78:0x0160, B:79:0x017a, B:85:0x0184, B:88:0x0193, B:89:0x0199, B:90:0x01b7, B:91:0x01b8, B:94:0x01c5, B:97:0x01d2, B:98:0x01d8, B:114:0x01f7, B:116:0x0200, B:117:0x0204, B:119:0x020b, B:121:0x0213, B:123:0x0226, B:125:0x0233, B:127:0x023c, B:128:0x023f, B:130:0x0249, B:131:0x0257, B:133:0x025d, B:135:0x026b, B:137:0x0273, B:142:0x0282, B:143:0x0288, B:145:0x0290, B:146:0x0295, B:151:0x029f, B:152:0x02a6, B:153:0x02a7, B:155:0x02ae, B:157:0x02b2, B:158:0x02b5, B:160:0x02bb, B:164:0x02c9, B:171:0x02df, B:173:0x02e7, B:175:0x02ee, B:177:0x02fd, B:179:0x0305, B:182:0x030a, B:184:0x030e, B:185:0x0313, B:187:0x031b, B:189:0x031f, B:190:0x0322, B:191:0x032e, B:194:0x0337, B:196:0x033b, B:197:0x033e, B:199:0x0342, B:200:0x0346, B:201:0x0352, B:203:0x035e, B:205:0x0362, B:209:0x036c, B:210:0x0384, B:211:0x0385, B:212:0x03a1, B:215:0x03a6, B:221:0x03b7, B:223:0x03bd, B:225:0x03c9, B:226:0x03cf, B:228:0x03d4, B:229:0x03d8, B:236:0x03e8, B:240:0x03f7, B:243:0x0408, B:244:0x040e, B:246:0x0417, B:251:0x0424, B:252:0x0427, B:254:0x0431, B:255:0x0435, B:256:0x0438, B:258:0x043c, B:265:0x044e, B:266:0x0466, B:269:0x046b, B:272:0x0478, B:273:0x047e, B:275:0x048f, B:276:0x049a, B:279:0x04a3, B:281:0x04a9, B:284:0x04af, B:286:0x04b9, B:288:0x04c1, B:292:0x04d4, B:295:0x04dc, B:296:0x04de, B:298:0x04e3, B:300:0x04ec, B:301:0x04f0, B:303:0x04f5, B:304:0x04f8, B:306:0x04fe, B:308:0x0505, B:314:0x0512, B:315:0x052a, B:318:0x0531, B:320:0x053d, B:323:0x0550, B:325:0x055c, B:326:0x0569, B:330:0x0573, B:333:0x057c, B:336:0x0589, B:337:0x058f, B:341:0x059b, B:344:0x05a8, B:345:0x05ae, B:347:0x05b7, B:350:0x05c4, B:351:0x05ca, B:354:0x05d5, B:357:0x05e2, B:358:0x05e8, B:361:0x05f3, B:364:0x0600, B:365:0x0606, B:366:0x060d, B:368:0x0612, B:372:0x061c, B:373:0x0634, B:374:0x0635, B:376:0x0646, B:377:0x064a, B:379:0x0653, B:384:0x065f, B:387:0x0667, B:388:0x067f, B:389:0x0680, B:390:0x0698, B:391:0x0699, B:392:0x06b1), top: B:398:0x0063, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.util.Map r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.b.b(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public void c(Object obj) {
        Object obj2;
        Class<?> cls = obj.getClass();
        f a2 = this.p0.a((Type) cls);
        f fVar = a2 instanceof f ? (f) a2 : null;
        int i = this.s0.f2948a;
        if (i == 12 || i == 16) {
            while (true) {
                String a3 = this.s0.a(this.o0);
                if (a3 == null) {
                    d dVar = this.s0;
                    int i2 = dVar.f2948a;
                    if (i2 == 13) {
                        dVar.b(16);
                        return;
                    } else if (i2 == 16) {
                        continue;
                    }
                }
                d a4 = fVar != null ? fVar.a(a3) : null;
                if (a4 == null) {
                    d dVar2 = this.s0;
                    if ((dVar2.f2950c & Feature.IgnoreNotMatch.mask) != 0) {
                        dVar2.a(':');
                        V();
                        d dVar3 = this.s0;
                        if (dVar3.f2948a == 13) {
                            dVar3.k();
                            return;
                        }
                    } else {
                        throw new JSONException("setter not found, class " + cls.getName() + ", property " + a3);
                    }
                } else {
                    com.alibaba.fastjson.h.a aVar = a4.f2979a;
                    Class<?> cls2 = aVar.u0;
                    Type type = aVar.v0;
                    if (cls2 == Integer.TYPE) {
                        this.s0.a(':');
                        obj2 = k.f3003a.a(this, type, null);
                    } else if (cls2 == String.class) {
                        this.s0.a(':');
                        obj2 = X();
                    } else if (cls2 == Long.TYPE) {
                        this.s0.a(':');
                        obj2 = k.f3003a.a(this, type, null);
                    } else {
                        f a5 = this.p0.a(cls2, type);
                        this.s0.a(':');
                        obj2 = a5.a(this, type, null);
                    }
                    a4.a(obj, obj2);
                    d dVar4 = this.s0;
                    int i3 = dVar4.f2948a;
                    if (i3 != 16 && i3 == 13) {
                        dVar4.b(16);
                        return;
                    }
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + e.a(i));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            if (this.s0.f2948a != 20) {
                throw new JSONException("not close json text, token : " + e.a(this.s0.f2948a));
            }
        } finally {
            this.s0.b();
        }
    }

    public void e(String str) {
        this.q0 = str;
        this.r0 = null;
    }

    public final void h(int i) {
        d dVar = this.s0;
        if (dVar.f2948a == i) {
            dVar.k();
            return;
        }
        throw new JSONException("syntax error, expect " + e.a(i) + ", actual " + e.a(this.s0.f2948a));
    }

    public b(String str, l lVar) {
        this(new d(str, com.alibaba.fastjson.a.DEFAULT_PARSER_FEATURE), lVar);
    }

    public <T> T a(Type type, Object obj) {
        d dVar = this.s0;
        int i = dVar.f2948a;
        if (i == 8) {
            dVar.k();
            return null;
        }
        if (i == 4) {
            if (type == byte[].class) {
                T t = (T) dVar.a();
                this.s0.k();
                return t;
            } else if (type == char[].class) {
                String t2 = dVar.t();
                this.s0.k();
                return (T) t2.toCharArray();
            }
        }
        try {
            return (T) this.p0.a(type).a(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }

    public b(String str, l lVar, int i) {
        this(new d(str, i), lVar);
    }

    public b(char[] cArr, int i, l lVar, int i2) {
        this(new d(cArr, i, i2), lVar);
    }

    public b(d dVar) {
        this(dVar, l.g);
    }

    public b(d dVar, l lVar) {
        this.q0 = com.alibaba.fastjson.a.DEFFAULT_DATE_FORMAT;
        this.v0 = 0;
        this.x0 = 0;
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        this.s0 = dVar;
        this.p0 = lVar;
        this.o0 = lVar.f2971b;
        char c2 = dVar.f2951d;
        char c3 = d.v;
        if (c2 == '{') {
            int i = dVar.e + 1;
            dVar.e = i;
            dVar.f2951d = i < dVar.r ? dVar.q.charAt(i) : c3;
            dVar.f2948a = 12;
        } else if (c2 == '[') {
            int i2 = dVar.e + 1;
            dVar.e = i2;
            dVar.f2951d = i2 < dVar.r ? dVar.q.charAt(i2) : c3;
            dVar.f2948a = 14;
        } else {
            dVar.k();
        }
    }

    public <T> List<T> a(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        a((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public void a(Class<?> cls, Collection collection) {
        a((Type) cls, collection);
    }

    public void a(Type type, Collection collection) {
        a(type, collection, (Object) null);
    }

    /* JADX WARN: Finally extract failed */
    public void a(Type type, Collection collection, Object obj) {
        f fVar;
        int i = this.s0.f2948a;
        if (i == 21 || i == 22) {
            this.s0.k();
        }
        d dVar = this.s0;
        if (dVar.f2948a == 14) {
            if (Integer.TYPE == type) {
                fVar = k.f3003a;
                dVar.b(2);
            } else if (String.class == type) {
                fVar = b0.f2991a;
                dVar.b(4);
            } else {
                fVar = this.p0.a(type);
                this.s0.b(12);
            }
            k kVar = this.t0;
            if (!this.s0.t) {
                a(kVar, collection, obj);
            }
            int i2 = 0;
            while (true) {
                try {
                    if (this.s0.f2948a == 16) {
                        this.s0.k();
                    } else if (this.s0.f2948a == 15) {
                        this.t0 = kVar;
                        this.s0.b(16);
                        return;
                    } else {
                        Object obj2 = null;
                        if (Integer.TYPE == type) {
                            collection.add(k.f3003a.a(this, null, null));
                        } else if (String.class == type) {
                            if (this.s0.f2948a == 4) {
                                obj2 = this.s0.t();
                                this.s0.b(16);
                            } else {
                                Object V = V();
                                if (V != null) {
                                    obj2 = V.toString();
                                }
                            }
                            collection.add(obj2);
                        } else {
                            if (this.s0.f2948a == 8) {
                                this.s0.k();
                            } else {
                                obj2 = fVar.a(this, type, Integer.valueOf(i2));
                            }
                            collection.add(obj2);
                            if (this.x0 == 1) {
                                a(collection);
                            }
                        }
                        if (this.s0.f2948a == 16) {
                            this.s0.k();
                        }
                        i2++;
                    }
                } catch (Throwable th) {
                    this.t0 = kVar;
                    throw th;
                }
            }
        } else {
            throw new JSONException("exepct '[', but " + e.a(this.s0.f2948a) + ", " + this.s0.d());
        }
    }

    public Object[] a(Type[] typeArr) {
        Object obj;
        boolean z;
        Class<?> cls;
        int i;
        d dVar = this.s0;
        int i2 = dVar.f2948a;
        int i3 = 8;
        if (i2 == 8) {
            dVar.b(16);
            return null;
        } else if (i2 == 14) {
            Object[] objArr = new Object[typeArr.length];
            if (typeArr.length == 0) {
                dVar.b(15);
                d dVar2 = this.s0;
                if (dVar2.f2948a == 15) {
                    dVar2.b(16);
                    return new Object[0];
                }
                throw new JSONException("syntax error, " + this.s0.d());
            }
            dVar.b(2);
            int i4 = 0;
            while (i4 < typeArr.length) {
                d dVar3 = this.s0;
                int i5 = dVar3.f2948a;
                if (i5 == i3) {
                    dVar3.b(16);
                    obj = null;
                } else {
                    Type type = typeArr[i4];
                    if (type == Integer.TYPE || type == Integer.class) {
                        d dVar4 = this.s0;
                        if (dVar4.f2948a == 2) {
                            obj = Integer.valueOf(dVar4.e());
                            this.s0.b(16);
                        } else {
                            obj = com.alibaba.fastjson.h.d.a(V(), type, this.p0);
                        }
                    } else if (type != String.class) {
                        if (i4 != typeArr.length - 1 || !(type instanceof Class)) {
                            cls = null;
                            z = false;
                        } else {
                            Class cls2 = (Class) type;
                            z = cls2.isArray();
                            cls = cls2.getComponentType();
                        }
                        if (!z || this.s0.f2948a == 14) {
                            obj = this.p0.a(type).a(this, type, null);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            f a2 = this.p0.a((Type) cls);
                            if (this.s0.f2948a != 15) {
                                while (true) {
                                    arrayList.add(a2.a(this, type, null));
                                    d dVar5 = this.s0;
                                    i = dVar5.f2948a;
                                    if (i != 16) {
                                        break;
                                    }
                                    dVar5.b(12);
                                }
                                if (i != 15) {
                                    throw new JSONException("syntax error, " + this.s0.d());
                                }
                            }
                            obj = com.alibaba.fastjson.h.d.a(arrayList, type, this.p0);
                        }
                    } else if (i5 == 4) {
                        obj = dVar3.t();
                        this.s0.b(16);
                    } else {
                        obj = com.alibaba.fastjson.h.d.a(V(), type, this.p0);
                    }
                }
                objArr[i4] = obj;
                d dVar6 = this.s0;
                int i6 = dVar6.f2948a;
                if (i6 == 15) {
                    break;
                } else if (i6 == 16) {
                    if (i4 == typeArr.length - 1) {
                        dVar6.b(15);
                    } else {
                        dVar6.b(2);
                    }
                    i4++;
                    i3 = 8;
                } else {
                    throw new JSONException("syntax error, " + this.s0.d());
                }
            }
            d dVar7 = this.s0;
            if (dVar7.f2948a == 15) {
                dVar7.b(16);
                return objArr;
            }
            throw new JSONException("syntax error, " + this.s0.d());
        } else {
            throw new JSONException("syntax error, " + this.s0.d());
        }
    }

    public Object a(Type type) {
        d dVar = this.s0;
        if (dVar.f2948a == 8) {
            dVar.k();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length == 1) {
            Type type2 = actualTypeArguments[0];
            if (type2 instanceof Class) {
                ArrayList arrayList = new ArrayList();
                a((Class) type2, (Collection) arrayList);
                return arrayList;
            } else if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type2;
                Type type3 = wildcardType.getUpperBounds()[0];
                if (!Object.class.equals(type3)) {
                    ArrayList arrayList2 = new ArrayList();
                    a((Class) type3, (Collection) arrayList2);
                    return arrayList2;
                } else if (wildcardType.getLowerBounds().length == 0) {
                    return V();
                } else {
                    throw new JSONException("not support type : " + type);
                }
            } else {
                if (type2 instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) type2;
                    Type[] bounds = typeVariable.getBounds();
                    if (bounds.length == 1) {
                        Type type4 = bounds[0];
                        if (type4 instanceof Class) {
                            ArrayList arrayList3 = new ArrayList();
                            a((Class) type4, (Collection) arrayList3);
                            return arrayList3;
                        }
                    } else {
                        throw new JSONException("not support : " + typeVariable);
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ArrayList arrayList4 = new ArrayList();
                    a((Type) ((ParameterizedType) type2), (Collection) arrayList4);
                    return arrayList4;
                }
                throw new JSONException("TODO : " + type);
            }
        } else {
            throw new JSONException("not support type " + type);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Collection collection) {
        if (collection instanceof List) {
            a U = U();
            U.f2942c = new m(this, (List) collection, collection.size() - 1);
            U.f2943d = this.t0;
            this.x0 = 0;
            return;
        }
        a U2 = U();
        U2.f2942c = new m(collection);
        U2.f2943d = this.t0;
        this.x0 = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Map map, Object obj) {
        m mVar = new m(map, obj);
        a U = U();
        U.f2942c = mVar;
        U.f2943d = this.t0;
        this.x0 = 0;
    }

    public Object a(Map map) {
        return b(map, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0202 A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:23:0x0061, B:24:0x0069, B:25:0x0070, B:27:0x0077, B:30:0x0084, B:33:0x008d, B:35:0x0093, B:37:0x00a1, B:40:0x00b3, B:41:0x00bb, B:43:0x00c4, B:47:0x00ce, B:49:0x00d7, B:52:0x00e9, B:53:0x00f1, B:55:0x00fa, B:56:0x00fd, B:60:0x0107, B:61:0x010c, B:63:0x0112, B:84:0x0141, B:86:0x0149, B:90:0x0153, B:91:0x0160, B:92:0x0168, B:93:0x016f, B:94:0x0170, B:96:0x017d, B:97:0x0188, B:98:0x018d, B:99:0x0196, B:100:0x019e, B:101:0x01a8, B:102:0x01b2, B:104:0x01ca, B:106:0x01d5, B:107:0x01db, B:108:0x01e0, B:110:0x01ed, B:111:0x01f5, B:112:0x01fc, B:113:0x0202, B:114:0x0210, B:116:0x0217, B:117:0x021a, B:119:0x0220, B:121:0x0226, B:126:0x023d, B:129:0x0250, B:132:0x0266, B:133:0x026e, B:134:0x0271), top: B:142:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0217 A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:23:0x0061, B:24:0x0069, B:25:0x0070, B:27:0x0077, B:30:0x0084, B:33:0x008d, B:35:0x0093, B:37:0x00a1, B:40:0x00b3, B:41:0x00bb, B:43:0x00c4, B:47:0x00ce, B:49:0x00d7, B:52:0x00e9, B:53:0x00f1, B:55:0x00fa, B:56:0x00fd, B:60:0x0107, B:61:0x010c, B:63:0x0112, B:84:0x0141, B:86:0x0149, B:90:0x0153, B:91:0x0160, B:92:0x0168, B:93:0x016f, B:94:0x0170, B:96:0x017d, B:97:0x0188, B:98:0x018d, B:99:0x0196, B:100:0x019e, B:101:0x01a8, B:102:0x01b2, B:104:0x01ca, B:106:0x01d5, B:107:0x01db, B:108:0x01e0, B:110:0x01ed, B:111:0x01f5, B:112:0x01fc, B:113:0x0202, B:114:0x0210, B:116:0x0217, B:117:0x021a, B:119:0x0220, B:121:0x0226, B:126:0x023d, B:129:0x0250, B:132:0x0266, B:133:0x026e, B:134:0x0271), top: B:142:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0220 A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:23:0x0061, B:24:0x0069, B:25:0x0070, B:27:0x0077, B:30:0x0084, B:33:0x008d, B:35:0x0093, B:37:0x00a1, B:40:0x00b3, B:41:0x00bb, B:43:0x00c4, B:47:0x00ce, B:49:0x00d7, B:52:0x00e9, B:53:0x00f1, B:55:0x00fa, B:56:0x00fd, B:60:0x0107, B:61:0x010c, B:63:0x0112, B:84:0x0141, B:86:0x0149, B:90:0x0153, B:91:0x0160, B:92:0x0168, B:93:0x016f, B:94:0x0170, B:96:0x017d, B:97:0x0188, B:98:0x018d, B:99:0x0196, B:100:0x019e, B:101:0x01a8, B:102:0x01b2, B:104:0x01ca, B:106:0x01d5, B:107:0x01db, B:108:0x01e0, B:110:0x01ed, B:111:0x01f5, B:112:0x01fc, B:113:0x0202, B:114:0x0210, B:116:0x0217, B:117:0x021a, B:119:0x0220, B:121:0x0226, B:126:0x023d, B:129:0x0250, B:132:0x0266, B:133:0x026e, B:134:0x0271), top: B:142:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1 A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:23:0x0061, B:24:0x0069, B:25:0x0070, B:27:0x0077, B:30:0x0084, B:33:0x008d, B:35:0x0093, B:37:0x00a1, B:40:0x00b3, B:41:0x00bb, B:43:0x00c4, B:47:0x00ce, B:49:0x00d7, B:52:0x00e9, B:53:0x00f1, B:55:0x00fa, B:56:0x00fd, B:60:0x0107, B:61:0x010c, B:63:0x0112, B:84:0x0141, B:86:0x0149, B:90:0x0153, B:91:0x0160, B:92:0x0168, B:93:0x016f, B:94:0x0170, B:96:0x017d, B:97:0x0188, B:98:0x018d, B:99:0x0196, B:100:0x019e, B:101:0x01a8, B:102:0x01b2, B:104:0x01ca, B:106:0x01d5, B:107:0x01db, B:108:0x01e0, B:110:0x01ed, B:111:0x01f5, B:112:0x01fc, B:113:0x0202, B:114:0x0210, B:116:0x0217, B:117:0x021a, B:119:0x0220, B:121:0x0226, B:126:0x023d, B:129:0x0250, B:132:0x0266, B:133:0x026e, B:134:0x0271), top: B:142:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112 A[Catch: all -> 0x0280, LOOP:1: B:62:0x0110->B:63:0x0112, LOOP_END, TryCatch #0 {all -> 0x0280, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:23:0x0061, B:24:0x0069, B:25:0x0070, B:27:0x0077, B:30:0x0084, B:33:0x008d, B:35:0x0093, B:37:0x00a1, B:40:0x00b3, B:41:0x00bb, B:43:0x00c4, B:47:0x00ce, B:49:0x00d7, B:52:0x00e9, B:53:0x00f1, B:55:0x00fa, B:56:0x00fd, B:60:0x0107, B:61:0x010c, B:63:0x0112, B:84:0x0141, B:86:0x0149, B:90:0x0153, B:91:0x0160, B:92:0x0168, B:93:0x016f, B:94:0x0170, B:96:0x017d, B:97:0x0188, B:98:0x018d, B:99:0x0196, B:100:0x019e, B:101:0x01a8, B:102:0x01b2, B:104:0x01ca, B:106:0x01d5, B:107:0x01db, B:108:0x01e0, B:110:0x01ed, B:111:0x01f5, B:112:0x01fc, B:113:0x0202, B:114:0x0210, B:116:0x0217, B:117:0x021a, B:119:0x0220, B:121:0x0226, B:126:0x023d, B:129:0x0250, B:132:0x0266, B:133:0x026e, B:134:0x0271), top: B:142:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.Collection r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.b.a(java.util.Collection, java.lang.Object):void");
    }

    public <T> T b(Class<T> cls) {
        return (T) a(cls, (Object) null);
    }

    public <T> T b(Type type) {
        return (T) a(type, (Object) null);
    }

    public final void b(Collection collection) {
        a(collection, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Object b(Object obj) {
        d dVar = this.s0;
        int i = dVar.f2948a;
        if (i != 2) {
            boolean z = true;
            if (i == 3) {
                if ((dVar.f2950c & Feature.UseBigDecimal.mask) == 0) {
                    z = false;
                }
                Number a2 = this.s0.a(z);
                this.s0.k();
                return a2;
            } else if (i == 4) {
                String t = dVar.t();
                this.s0.b(16);
                if ((this.s0.f2950c & Feature.AllowISO8601DateFormat.mask) != 0) {
                    d dVar2 = new d(t);
                    try {
                        if (dVar2.b(true)) {
                            return dVar2.o.getTime();
                        }
                    } finally {
                        dVar2.b();
                    }
                }
                return t;
            } else if (i == 12) {
                return b((dVar.f2950c & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), obj);
            } else if (i != 14) {
                switch (i) {
                    case 6:
                        dVar.b(16);
                        return Boolean.TRUE;
                    case 7:
                        dVar.b(16);
                        return Boolean.FALSE;
                    case 8:
                        break;
                    case 9:
                        dVar.b(18);
                        d dVar3 = this.s0;
                        if (dVar3.f2948a == 18) {
                            dVar3.b(10);
                            h(10);
                            long longValue = this.s0.f().longValue();
                            h(2);
                            h(11);
                            return new Date(longValue);
                        }
                        throw new JSONException("syntax error, " + this.s0.d());
                    default:
                        switch (i) {
                            case 20:
                                if (dVar.g()) {
                                    return null;
                                }
                                throw new JSONException("syntax error, " + this.s0.d());
                            case 21:
                                dVar.k();
                                HashSet hashSet = new HashSet();
                                a(hashSet, obj);
                                return hashSet;
                            case 22:
                                dVar.k();
                                TreeSet treeSet = new TreeSet();
                                a(treeSet, obj);
                                return treeSet;
                            case 23:
                                break;
                            default:
                                throw new JSONException("syntax error, " + this.s0.d());
                        }
                }
                this.s0.k();
                return null;
            } else {
                JSONArray jSONArray = new JSONArray();
                a(jSONArray, obj);
                return jSONArray;
            }
        } else {
            Number f = dVar.f();
            this.s0.k();
            return f;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(a aVar) {
        if (this.w0 == null) {
            this.w0 = new ArrayList(2);
        }
        this.w0.add(aVar);
    }

    public void a(k kVar) {
        if (!this.s0.t) {
            this.t0 = kVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public k a(k kVar, Object obj, Object obj2) {
        if (this.s0.t) {
            return null;
        }
        this.t0 = new k(kVar, obj, obj2);
        int i = this.v0;
        this.v0 = i + 1;
        k[] kVarArr = this.u0;
        if (kVarArr == null) {
            this.u0 = new k[8];
        } else if (i >= kVarArr.length) {
            k[] kVarArr2 = new k[(kVarArr.length * 3) / 2];
            System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
            this.u0 = kVarArr2;
        }
        k[] kVarArr3 = this.u0;
        k kVar2 = this.t0;
        kVarArr3[i] = kVar2;
        return kVar2;
    }

    public void a(Feature feature, boolean z) {
        this.s0.a(feature, z);
    }

    public void a(Object obj) {
        List<a> list = this.w0;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a aVar = this.w0.get(i);
                d dVar = aVar.f2942c;
                if (dVar != null) {
                    k kVar = aVar.f2943d;
                    Object obj2 = null;
                    Object obj3 = kVar != null ? kVar.f2966a : null;
                    String str = aVar.f2941b;
                    if (str.startsWith("$")) {
                        for (int i2 = 0; i2 < this.v0; i2++) {
                            if (str.equals(this.u0[i2].toString())) {
                                obj2 = this.u0[i2].f2966a;
                            }
                        }
                    } else {
                        obj2 = aVar.f2940a.f2966a;
                    }
                    dVar.a(obj3, obj2);
                }
            }
        }
    }
}
