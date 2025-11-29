package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.p083a.ExtraProcessor;
import com.alibaba.fastjson.parser.p083a.ExtraTypeProvider;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import com.alibaba.fastjson.parser.p083a.FieldTypeResolver;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.StringCodec;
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
import kotlin.text.Typography;

/* renamed from: com.alibaba.fastjson.parser.b */
/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {

    /* renamed from: e */
    public static final int f9161e = 0;

    /* renamed from: f */
    public static final int f9162f = 1;

    /* renamed from: g */
    public static final int f9163g = 2;

    /* renamed from: a */
    public final SymbolTable f9164a;

    /* renamed from: b */
    public ParserConfig f9165b;

    /* renamed from: c */
    public final JSONLexer f9166c;

    /* renamed from: d */
    protected ParseContext f9167d;

    /* renamed from: h */
    public int f9168h;

    /* renamed from: i */
    protected List<ExtraTypeProvider> f9169i;

    /* renamed from: j */
    protected List<ExtraProcessor> f9170j;

    /* renamed from: k */
    public FieldTypeResolver f9171k;

    /* renamed from: l */
    private String f9172l;

    /* renamed from: m */
    private DateFormat f9173m;

    /* renamed from: n */
    private ParseContext[] f9174n;

    /* renamed from: o */
    private int f9175o;

    /* renamed from: p */
    private List<C1310a> f9176p;

    /* renamed from: a */
    public String m29524a() {
        return this.f9172l;
    }

    /* renamed from: b */
    public DateFormat m29504b() {
        if (this.f9173m == null) {
            this.f9173m = new SimpleDateFormat(this.f9172l, this.f9166c.f9212t);
            this.f9173m.setTimeZone(this.f9166c.f9211s);
        }
        return this.f9173m;
    }

    /* renamed from: a */
    public void m29515a(String str) {
        this.f9172l = str;
        this.f9173m = null;
    }

    /* renamed from: a */
    public void m29510a(DateFormat dateFormat) {
        this.f9173m = dateFormat;
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.f9272a, JSON.DEFAULT_PARSER_FEATURE);
    }

    public DefaultJSONParser(String str, ParserConfig lVar) {
        this(new JSONLexer(str, JSON.DEFAULT_PARSER_FEATURE), lVar);
    }

    public DefaultJSONParser(String str, ParserConfig lVar, int i) {
        this(new JSONLexer(str, i), lVar);
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig lVar, int i2) {
        this(new JSONLexer(cArr, i, i2), lVar);
    }

    public DefaultJSONParser(JSONLexer dVar) {
        this(dVar, ParserConfig.f9272a);
    }

    public DefaultJSONParser(JSONLexer dVar, ParserConfig lVar) {
        this.f9172l = JSON.DEFFAULT_DATE_FORMAT;
        this.f9175o = 0;
        this.f9168h = 0;
        this.f9169i = null;
        this.f9170j = null;
        this.f9171k = null;
        this.f9166c = dVar;
        this.f9165b = lVar;
        this.f9164a = lVar.f9274b;
        char c = dVar.f9202j;
        char c2 = JSONLexer.f9192a;
        if (c == '{') {
            int i = dVar.f9203k + 1;
            dVar.f9203k = i;
            dVar.f9202j = i < dVar.f9216x ? dVar.f9215w.charAt(i) : c2;
            dVar.f9199g = 12;
        } else if (dVar.f9202j == '[') {
            int i2 = dVar.f9203k + 1;
            dVar.f9203k = i2;
            dVar.f9202j = i2 < dVar.f9216x ? dVar.f9215w.charAt(i2) : c2;
            dVar.f9199g = 14;
        } else {
            dVar.m29459e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0238, code lost:
        r3.m29468b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x023f, code lost:
        if (r3.f9199g != 13) goto L_0x02ac;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0241, code lost:
        r3.m29468b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0244, code lost:
        r2 = r16.f9165b.m29407a((java.lang.reflect.Type) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x024c, code lost:
        if ((r2 instanceof com.alibaba.fastjson.parser.JavaBeanDeserializer) == false) goto L_0x0280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x024e, code lost:
        r2 = (com.alibaba.fastjson.parser.JavaBeanDeserializer) r2;
        r3 = r2.m29426a((com.alibaba.fastjson.parser.DefaultJSONParser) r16, r6);
        r0 = r17.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0260, code lost:
        if (r0.hasNext() == false) goto L_0x0281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0262, code lost:
        r4 = (java.util.Map.Entry) r0.next();
        r7 = r4.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x026e, code lost:
        if ((r7 instanceof java.lang.String) == false) goto L_0x025c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0270, code lost:
        r7 = r2.m29423a((java.lang.String) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0276, code lost:
        if (r7 == null) goto L_0x025c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0278, code lost:
        r7.mo29402a(r3, r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0280, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0281, code lost:
        if (r3 != null) goto L_0x029e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0285, code lost:
        if (r6 != java.lang.Cloneable.class) goto L_0x028d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0287, code lost:
        r3 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0293, code lost:
        if ("java.util.Collections$EmptyMap".equals(r5) == false) goto L_0x029a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0295, code lost:
        r3 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x029a, code lost:
        r3 = r6.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029e, code lost:
        if (r13 != false) goto L_0x02a2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02a0, code lost:
        r16.f9167d = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a2, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02a3, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02ab, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02ac, code lost:
        r16.f9168h = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02b1, code lost:
        if (r16.f9167d == null) goto L_0x02ba;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02b5, code lost:
        if ((r18 instanceof java.lang.Integer) != false) goto L_0x02ba;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b7, code lost:
        m29493g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02be, code lost:
        if (r17.size() <= 0) goto L_0x02ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02c0, code lost:
        r0 = com.alibaba.fastjson.p082a.TypeUtils.m29604a((java.lang.Object) r17, (java.lang.Class<java.lang.Object>) r6, r16.f9165b);
        m29516a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c9, code lost:
        if (r13 != false) goto L_0x02cd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02cb, code lost:
        r16.f9167d = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02cd, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02ce, code lost:
        r0 = r16.f9165b.m29407a((java.lang.reflect.Type) r6).mo29342a(r16, r6, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d8, code lost:
        if (r13 != false) goto L_0x02dc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02da, code lost:
        r16.f9167d = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02dc, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04d6 A[Catch: all -> 0x06c8, TryCatch #0 {all -> 0x06c8, blocks: (B:20:0x0064, B:23:0x006e, B:26:0x0077, B:29:0x0086, B:31:0x0090, B:34:0x0098, B:35:0x00b8, B:38:0x00bf, B:41:0x00c9, B:42:0x00cf, B:48:0x00e2, B:50:0x00ec, B:51:0x00ef, B:54:0x00f7, B:55:0x010f, B:65:0x0122, B:66:0x0128, B:68:0x012d, B:69:0x0132, B:71:0x0138, B:72:0x013c, B:75:0x0144, B:76:0x015e, B:77:0x015f, B:78:0x0179, B:84:0x0183, B:87:0x0192, B:89:0x019c, B:90:0x01bc, B:91:0x01bd, B:94:0x01ca, B:97:0x01d6, B:98:0x01dc, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:120:0x0210, B:122:0x0218, B:124:0x022b, B:125:0x0238, B:127:0x0241, B:128:0x0244, B:130:0x024e, B:131:0x025c, B:133:0x0262, B:135:0x0270, B:137:0x0278, B:142:0x0287, B:143:0x028d, B:145:0x0295, B:146:0x029a, B:151:0x02a4, B:152:0x02ab, B:153:0x02ac, B:155:0x02b3, B:157:0x02b7, B:158:0x02ba, B:160:0x02c0, B:164:0x02ce, B:171:0x02e4, B:173:0x02ec, B:175:0x02f3, B:177:0x0302, B:179:0x030a, B:182:0x030f, B:184:0x0313, B:186:0x031a, B:188:0x0322, B:190:0x0326, B:191:0x0329, B:192:0x0334, B:195:0x033d, B:197:0x0341, B:198:0x0344, B:200:0x0348, B:201:0x034c, B:202:0x0358, B:204:0x0363, B:206:0x0367, B:210:0x0371, B:211:0x038b, B:212:0x038c, B:213:0x03a8, B:216:0x03ad, B:222:0x03be, B:224:0x03c4, B:226:0x03cf, B:227:0x03d5, B:229:0x03da, B:230:0x03df, B:237:0x03f0, B:240:0x03fd, B:243:0x040d, B:244:0x0413, B:246:0x041c, B:251:0x0429, B:252:0x042c, B:254:0x0436, B:255:0x043a, B:256:0x043d, B:258:0x0441, B:265:0x0455, B:266:0x046f, B:269:0x0474, B:272:0x0480, B:273:0x0486, B:275:0x0497, B:276:0x04a2, B:279:0x04ab, B:281:0x04b1, B:284:0x04b7, B:286:0x04bd, B:288:0x04c5, B:291:0x04d6, B:294:0x04de, B:295:0x04e0, B:297:0x04e5, B:299:0x04ee, B:300:0x04f2, B:302:0x04f7, B:303:0x04fa, B:305:0x0500, B:307:0x0507, B:314:0x0518, B:315:0x0532, B:318:0x0537, B:320:0x0543, B:323:0x0556, B:325:0x0562, B:326:0x056f, B:330:0x0579, B:333:0x0585, B:336:0x0592, B:337:0x0598, B:340:0x05a4, B:343:0x05b1, B:344:0x05b7, B:346:0x05c0, B:349:0x05cd, B:350:0x05d3, B:353:0x05de, B:356:0x05eb, B:357:0x05f1, B:360:0x05fc, B:363:0x0609, B:364:0x060f, B:365:0x0616, B:367:0x061b, B:371:0x0625, B:372:0x063f, B:373:0x0640, B:375:0x0651, B:376:0x0655, B:378:0x065e, B:383:0x066a, B:386:0x0677, B:387:0x0691, B:388:0x0692, B:389:0x06ac, B:390:0x06ad, B:391:0x06c7), top: B:396:0x0064, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04e5 A[Catch: all -> 0x06c8, TryCatch #0 {all -> 0x06c8, blocks: (B:20:0x0064, B:23:0x006e, B:26:0x0077, B:29:0x0086, B:31:0x0090, B:34:0x0098, B:35:0x00b8, B:38:0x00bf, B:41:0x00c9, B:42:0x00cf, B:48:0x00e2, B:50:0x00ec, B:51:0x00ef, B:54:0x00f7, B:55:0x010f, B:65:0x0122, B:66:0x0128, B:68:0x012d, B:69:0x0132, B:71:0x0138, B:72:0x013c, B:75:0x0144, B:76:0x015e, B:77:0x015f, B:78:0x0179, B:84:0x0183, B:87:0x0192, B:89:0x019c, B:90:0x01bc, B:91:0x01bd, B:94:0x01ca, B:97:0x01d6, B:98:0x01dc, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:120:0x0210, B:122:0x0218, B:124:0x022b, B:125:0x0238, B:127:0x0241, B:128:0x0244, B:130:0x024e, B:131:0x025c, B:133:0x0262, B:135:0x0270, B:137:0x0278, B:142:0x0287, B:143:0x028d, B:145:0x0295, B:146:0x029a, B:151:0x02a4, B:152:0x02ab, B:153:0x02ac, B:155:0x02b3, B:157:0x02b7, B:158:0x02ba, B:160:0x02c0, B:164:0x02ce, B:171:0x02e4, B:173:0x02ec, B:175:0x02f3, B:177:0x0302, B:179:0x030a, B:182:0x030f, B:184:0x0313, B:186:0x031a, B:188:0x0322, B:190:0x0326, B:191:0x0329, B:192:0x0334, B:195:0x033d, B:197:0x0341, B:198:0x0344, B:200:0x0348, B:201:0x034c, B:202:0x0358, B:204:0x0363, B:206:0x0367, B:210:0x0371, B:211:0x038b, B:212:0x038c, B:213:0x03a8, B:216:0x03ad, B:222:0x03be, B:224:0x03c4, B:226:0x03cf, B:227:0x03d5, B:229:0x03da, B:230:0x03df, B:237:0x03f0, B:240:0x03fd, B:243:0x040d, B:244:0x0413, B:246:0x041c, B:251:0x0429, B:252:0x042c, B:254:0x0436, B:255:0x043a, B:256:0x043d, B:258:0x0441, B:265:0x0455, B:266:0x046f, B:269:0x0474, B:272:0x0480, B:273:0x0486, B:275:0x0497, B:276:0x04a2, B:279:0x04ab, B:281:0x04b1, B:284:0x04b7, B:286:0x04bd, B:288:0x04c5, B:291:0x04d6, B:294:0x04de, B:295:0x04e0, B:297:0x04e5, B:299:0x04ee, B:300:0x04f2, B:302:0x04f7, B:303:0x04fa, B:305:0x0500, B:307:0x0507, B:314:0x0518, B:315:0x0532, B:318:0x0537, B:320:0x0543, B:323:0x0556, B:325:0x0562, B:326:0x056f, B:330:0x0579, B:333:0x0585, B:336:0x0592, B:337:0x0598, B:340:0x05a4, B:343:0x05b1, B:344:0x05b7, B:346:0x05c0, B:349:0x05cd, B:350:0x05d3, B:353:0x05de, B:356:0x05eb, B:357:0x05f1, B:360:0x05fc, B:363:0x0609, B:364:0x060f, B:365:0x0616, B:367:0x061b, B:371:0x0625, B:372:0x063f, B:373:0x0640, B:375:0x0651, B:376:0x0655, B:378:0x065e, B:383:0x066a, B:386:0x0677, B:387:0x0691, B:388:0x0692, B:389:0x06ac, B:390:0x06ad, B:391:0x06c7), top: B:396:0x0064, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04ee A[Catch: all -> 0x06c8, TryCatch #0 {all -> 0x06c8, blocks: (B:20:0x0064, B:23:0x006e, B:26:0x0077, B:29:0x0086, B:31:0x0090, B:34:0x0098, B:35:0x00b8, B:38:0x00bf, B:41:0x00c9, B:42:0x00cf, B:48:0x00e2, B:50:0x00ec, B:51:0x00ef, B:54:0x00f7, B:55:0x010f, B:65:0x0122, B:66:0x0128, B:68:0x012d, B:69:0x0132, B:71:0x0138, B:72:0x013c, B:75:0x0144, B:76:0x015e, B:77:0x015f, B:78:0x0179, B:84:0x0183, B:87:0x0192, B:89:0x019c, B:90:0x01bc, B:91:0x01bd, B:94:0x01ca, B:97:0x01d6, B:98:0x01dc, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:120:0x0210, B:122:0x0218, B:124:0x022b, B:125:0x0238, B:127:0x0241, B:128:0x0244, B:130:0x024e, B:131:0x025c, B:133:0x0262, B:135:0x0270, B:137:0x0278, B:142:0x0287, B:143:0x028d, B:145:0x0295, B:146:0x029a, B:151:0x02a4, B:152:0x02ab, B:153:0x02ac, B:155:0x02b3, B:157:0x02b7, B:158:0x02ba, B:160:0x02c0, B:164:0x02ce, B:171:0x02e4, B:173:0x02ec, B:175:0x02f3, B:177:0x0302, B:179:0x030a, B:182:0x030f, B:184:0x0313, B:186:0x031a, B:188:0x0322, B:190:0x0326, B:191:0x0329, B:192:0x0334, B:195:0x033d, B:197:0x0341, B:198:0x0344, B:200:0x0348, B:201:0x034c, B:202:0x0358, B:204:0x0363, B:206:0x0367, B:210:0x0371, B:211:0x038b, B:212:0x038c, B:213:0x03a8, B:216:0x03ad, B:222:0x03be, B:224:0x03c4, B:226:0x03cf, B:227:0x03d5, B:229:0x03da, B:230:0x03df, B:237:0x03f0, B:240:0x03fd, B:243:0x040d, B:244:0x0413, B:246:0x041c, B:251:0x0429, B:252:0x042c, B:254:0x0436, B:255:0x043a, B:256:0x043d, B:258:0x0441, B:265:0x0455, B:266:0x046f, B:269:0x0474, B:272:0x0480, B:273:0x0486, B:275:0x0497, B:276:0x04a2, B:279:0x04ab, B:281:0x04b1, B:284:0x04b7, B:286:0x04bd, B:288:0x04c5, B:291:0x04d6, B:294:0x04de, B:295:0x04e0, B:297:0x04e5, B:299:0x04ee, B:300:0x04f2, B:302:0x04f7, B:303:0x04fa, B:305:0x0500, B:307:0x0507, B:314:0x0518, B:315:0x0532, B:318:0x0537, B:320:0x0543, B:323:0x0556, B:325:0x0562, B:326:0x056f, B:330:0x0579, B:333:0x0585, B:336:0x0592, B:337:0x0598, B:340:0x05a4, B:343:0x05b1, B:344:0x05b7, B:346:0x05c0, B:349:0x05cd, B:350:0x05d3, B:353:0x05de, B:356:0x05eb, B:357:0x05f1, B:360:0x05fc, B:363:0x0609, B:364:0x060f, B:365:0x0616, B:367:0x061b, B:371:0x0625, B:372:0x063f, B:373:0x0640, B:375:0x0651, B:376:0x0655, B:378:0x065e, B:383:0x066a, B:386:0x0677, B:387:0x0691, B:388:0x0692, B:389:0x06ac, B:390:0x06ad, B:391:0x06c7), top: B:396:0x0064, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04f2 A[Catch: all -> 0x06c8, TryCatch #0 {all -> 0x06c8, blocks: (B:20:0x0064, B:23:0x006e, B:26:0x0077, B:29:0x0086, B:31:0x0090, B:34:0x0098, B:35:0x00b8, B:38:0x00bf, B:41:0x00c9, B:42:0x00cf, B:48:0x00e2, B:50:0x00ec, B:51:0x00ef, B:54:0x00f7, B:55:0x010f, B:65:0x0122, B:66:0x0128, B:68:0x012d, B:69:0x0132, B:71:0x0138, B:72:0x013c, B:75:0x0144, B:76:0x015e, B:77:0x015f, B:78:0x0179, B:84:0x0183, B:87:0x0192, B:89:0x019c, B:90:0x01bc, B:91:0x01bd, B:94:0x01ca, B:97:0x01d6, B:98:0x01dc, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:120:0x0210, B:122:0x0218, B:124:0x022b, B:125:0x0238, B:127:0x0241, B:128:0x0244, B:130:0x024e, B:131:0x025c, B:133:0x0262, B:135:0x0270, B:137:0x0278, B:142:0x0287, B:143:0x028d, B:145:0x0295, B:146:0x029a, B:151:0x02a4, B:152:0x02ab, B:153:0x02ac, B:155:0x02b3, B:157:0x02b7, B:158:0x02ba, B:160:0x02c0, B:164:0x02ce, B:171:0x02e4, B:173:0x02ec, B:175:0x02f3, B:177:0x0302, B:179:0x030a, B:182:0x030f, B:184:0x0313, B:186:0x031a, B:188:0x0322, B:190:0x0326, B:191:0x0329, B:192:0x0334, B:195:0x033d, B:197:0x0341, B:198:0x0344, B:200:0x0348, B:201:0x034c, B:202:0x0358, B:204:0x0363, B:206:0x0367, B:210:0x0371, B:211:0x038b, B:212:0x038c, B:213:0x03a8, B:216:0x03ad, B:222:0x03be, B:224:0x03c4, B:226:0x03cf, B:227:0x03d5, B:229:0x03da, B:230:0x03df, B:237:0x03f0, B:240:0x03fd, B:243:0x040d, B:244:0x0413, B:246:0x041c, B:251:0x0429, B:252:0x042c, B:254:0x0436, B:255:0x043a, B:256:0x043d, B:258:0x0441, B:265:0x0455, B:266:0x046f, B:269:0x0474, B:272:0x0480, B:273:0x0486, B:275:0x0497, B:276:0x04a2, B:279:0x04ab, B:281:0x04b1, B:284:0x04b7, B:286:0x04bd, B:288:0x04c5, B:291:0x04d6, B:294:0x04de, B:295:0x04e0, B:297:0x04e5, B:299:0x04ee, B:300:0x04f2, B:302:0x04f7, B:303:0x04fa, B:305:0x0500, B:307:0x0507, B:314:0x0518, B:315:0x0532, B:318:0x0537, B:320:0x0543, B:323:0x0556, B:325:0x0562, B:326:0x056f, B:330:0x0579, B:333:0x0585, B:336:0x0592, B:337:0x0598, B:340:0x05a4, B:343:0x05b1, B:344:0x05b7, B:346:0x05c0, B:349:0x05cd, B:350:0x05d3, B:353:0x05de, B:356:0x05eb, B:357:0x05f1, B:360:0x05fc, B:363:0x0609, B:364:0x060f, B:365:0x0616, B:367:0x061b, B:371:0x0625, B:372:0x063f, B:373:0x0640, B:375:0x0651, B:376:0x0655, B:378:0x065e, B:383:0x066a, B:386:0x0677, B:387:0x0691, B:388:0x0692, B:389:0x06ac, B:390:0x06ad, B:391:0x06c7), top: B:396:0x0064, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04f7 A[Catch: all -> 0x06c8, TryCatch #0 {all -> 0x06c8, blocks: (B:20:0x0064, B:23:0x006e, B:26:0x0077, B:29:0x0086, B:31:0x0090, B:34:0x0098, B:35:0x00b8, B:38:0x00bf, B:41:0x00c9, B:42:0x00cf, B:48:0x00e2, B:50:0x00ec, B:51:0x00ef, B:54:0x00f7, B:55:0x010f, B:65:0x0122, B:66:0x0128, B:68:0x012d, B:69:0x0132, B:71:0x0138, B:72:0x013c, B:75:0x0144, B:76:0x015e, B:77:0x015f, B:78:0x0179, B:84:0x0183, B:87:0x0192, B:89:0x019c, B:90:0x01bc, B:91:0x01bd, B:94:0x01ca, B:97:0x01d6, B:98:0x01dc, B:114:0x01fb, B:117:0x0205, B:118:0x020a, B:120:0x0210, B:122:0x0218, B:124:0x022b, B:125:0x0238, B:127:0x0241, B:128:0x0244, B:130:0x024e, B:131:0x025c, B:133:0x0262, B:135:0x0270, B:137:0x0278, B:142:0x0287, B:143:0x028d, B:145:0x0295, B:146:0x029a, B:151:0x02a4, B:152:0x02ab, B:153:0x02ac, B:155:0x02b3, B:157:0x02b7, B:158:0x02ba, B:160:0x02c0, B:164:0x02ce, B:171:0x02e4, B:173:0x02ec, B:175:0x02f3, B:177:0x0302, B:179:0x030a, B:182:0x030f, B:184:0x0313, B:186:0x031a, B:188:0x0322, B:190:0x0326, B:191:0x0329, B:192:0x0334, B:195:0x033d, B:197:0x0341, B:198:0x0344, B:200:0x0348, B:201:0x034c, B:202:0x0358, B:204:0x0363, B:206:0x0367, B:210:0x0371, B:211:0x038b, B:212:0x038c, B:213:0x03a8, B:216:0x03ad, B:222:0x03be, B:224:0x03c4, B:226:0x03cf, B:227:0x03d5, B:229:0x03da, B:230:0x03df, B:237:0x03f0, B:240:0x03fd, B:243:0x040d, B:244:0x0413, B:246:0x041c, B:251:0x0429, B:252:0x042c, B:254:0x0436, B:255:0x043a, B:256:0x043d, B:258:0x0441, B:265:0x0455, B:266:0x046f, B:269:0x0474, B:272:0x0480, B:273:0x0486, B:275:0x0497, B:276:0x04a2, B:279:0x04ab, B:281:0x04b1, B:284:0x04b7, B:286:0x04bd, B:288:0x04c5, B:291:0x04d6, B:294:0x04de, B:295:0x04e0, B:297:0x04e5, B:299:0x04ee, B:300:0x04f2, B:302:0x04f7, B:303:0x04fa, B:305:0x0500, B:307:0x0507, B:314:0x0518, B:315:0x0532, B:318:0x0537, B:320:0x0543, B:323:0x0556, B:325:0x0562, B:326:0x056f, B:330:0x0579, B:333:0x0585, B:336:0x0592, B:337:0x0598, B:340:0x05a4, B:343:0x05b1, B:344:0x05b7, B:346:0x05c0, B:349:0x05cd, B:350:0x05d3, B:353:0x05de, B:356:0x05eb, B:357:0x05f1, B:360:0x05fc, B:363:0x0609, B:364:0x060f, B:365:0x0616, B:367:0x061b, B:371:0x0625, B:372:0x063f, B:373:0x0640, B:375:0x0651, B:376:0x0655, B:378:0x065e, B:383:0x066a, B:386:0x0677, B:387:0x0691, B:388:0x0692, B:389:0x06ac, B:390:0x06ad, B:391:0x06c7), top: B:396:0x0064, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0500 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.alibaba.fastjson.parser.b] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.alibaba.fastjson.parser.d] */
    /* JADX WARN: Type inference failed for: r6v57, types: [com.alibaba.fastjson.parser.d] */
    /* JADX WARN: Type inference failed for: r6v97, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v98, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v99, types: [java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 3 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m29506a(java.util.Map r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.m29506a(java.util.Map, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    public <T> T m29518a(Class<T> cls) {
        return (T) m29513a(cls, (Object) null);
    }

    /* renamed from: a */
    public <T> T m29514a(Type type) {
        return (T) m29513a(type, (Object) null);
    }

    /* renamed from: a */
    public <T> T m29513a(Type type, Object obj) {
        if (this.f9166c.f9199g == 8) {
            this.f9166c.m29459e();
            return null;
        }
        if (this.f9166c.f9199g == 4) {
            if (type == byte[].class) {
                T t = (T) this.f9166c.m29445l();
                this.f9166c.m29459e();
                return t;
            } else if (type == char[].class) {
                String m = this.f9166c.m29443m();
                this.f9166c.m29459e();
                return (T) m.toCharArray();
            }
        }
        try {
            return (T) this.f9165b.m29407a(type).mo29342a(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }

    /* renamed from: b */
    public <T> List<T> m29503b(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        m29517a((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public void m29517a(Class<?> cls, Collection collection) {
        m29512a((Type) cls, collection);
    }

    /* renamed from: a */
    public void m29512a(Type type, Collection collection) {
        m29511a(type, collection, (Object) null);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public void m29511a(Type type, Collection collection, Object obj) {
        ObjectDeserializer fVar;
        String str;
        if (this.f9166c.f9199g == 21 || this.f9166c.f9199g == 22) {
            this.f9166c.m29459e();
        }
        if (this.f9166c.f9199g == 14) {
            if (Integer.TYPE == type) {
                fVar = IntegerCodec.f9317a;
                this.f9166c.m29468b(2);
            } else if (String.class == type) {
                fVar = StringCodec.f9298a;
                this.f9166c.m29468b(4);
            } else {
                fVar = this.f9165b.m29407a(type);
                this.f9166c.m29468b(12);
            }
            ParseContext kVar = this.f9167d;
            if (!this.f9166c.f9218z) {
                m29519a(this.f9167d, collection, obj);
            }
            int i = 0;
            while (true) {
                try {
                    if (this.f9166c.f9199g == 16) {
                        this.f9166c.m29459e();
                    } else if (this.f9166c.f9199g == 15) {
                        this.f9167d = kVar;
                        this.f9166c.m29468b(16);
                        return;
                    } else {
                        Object obj2 = null;
                        if (Integer.TYPE == type) {
                            collection.add(IntegerCodec.f9317a.mo29342a(this, null, null));
                        } else if (String.class == type) {
                            if (this.f9166c.f9199g == 4) {
                                str = this.f9166c.m29443m();
                                this.f9166c.m29468b(16);
                            } else {
                                Object h = m29492h();
                                str = h == null ? null : h.toString();
                            }
                            collection.add(str);
                        } else {
                            if (this.f9166c.f9199g == 8) {
                                this.f9166c.m29459e();
                            } else {
                                obj2 = fVar.mo29342a(this, type, Integer.valueOf(i));
                            }
                            collection.add(obj2);
                            if (this.f9168h == 1) {
                                m29509a(collection);
                            }
                        }
                        if (this.f9166c.f9199g == 16) {
                            this.f9166c.m29459e();
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    this.f9167d = kVar;
                    throw th;
                }
            }
        } else {
            throw new JSONException("exepct '[', but " + JSONToken.m29430a(this.f9166c.f9199g) + ", " + this.f9166c.m29453h());
        }
    }

    /* renamed from: a */
    public Object[] m29505a(Type[] typeArr) {
        Object obj;
        boolean z;
        Class<?> cls;
        if (this.f9166c.f9199g == 8) {
            this.f9166c.m29468b(16);
            return null;
        } else if (this.f9166c.f9199g == 14) {
            Object[] objArr = new Object[typeArr.length];
            if (typeArr.length == 0) {
                this.f9166c.m29468b(15);
                if (this.f9166c.f9199g == 15) {
                    this.f9166c.m29468b(16);
                    return new Object[0];
                }
                throw new JSONException("syntax error, " + this.f9166c.m29453h());
            }
            this.f9166c.m29468b(2);
            for (int i = 0; i < typeArr.length; i++) {
                if (this.f9166c.f9199g == 8) {
                    this.f9166c.m29468b(16);
                    obj = null;
                } else {
                    Type type = typeArr[i];
                    if (type == Integer.TYPE || type == Integer.class) {
                        if (this.f9166c.f9199g == 2) {
                            obj = Integer.valueOf(this.f9166c.m29447k());
                            this.f9166c.m29468b(16);
                        } else {
                            obj = TypeUtils.m29601a(m29492h(), type, this.f9165b);
                        }
                    } else if (type != String.class) {
                        if (i != typeArr.length - 1 || !(type instanceof Class)) {
                            cls = null;
                            z = false;
                        } else {
                            Class cls2 = (Class) type;
                            z = cls2.isArray();
                            cls = cls2.getComponentType();
                        }
                        if (!z || this.f9166c.f9199g == 14) {
                            obj = this.f9165b.m29407a(type).mo29342a(this, type, null);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            ObjectDeserializer a = this.f9165b.m29407a((Type) cls);
                            if (this.f9166c.f9199g != 15) {
                                while (true) {
                                    arrayList.add(a.mo29342a(this, type, null));
                                    if (this.f9166c.f9199g != 16) {
                                        break;
                                    }
                                    this.f9166c.m29468b(12);
                                }
                                if (this.f9166c.f9199g != 15) {
                                    throw new JSONException("syntax error, " + this.f9166c.m29453h());
                                }
                            }
                            obj = TypeUtils.m29601a(arrayList, type, this.f9165b);
                        }
                    } else if (this.f9166c.f9199g == 4) {
                        obj = this.f9166c.m29443m();
                        this.f9166c.m29468b(16);
                    } else {
                        obj = TypeUtils.m29601a(m29492h(), type, this.f9165b);
                    }
                }
                objArr[i] = obj;
                if (this.f9166c.f9199g == 15) {
                    break;
                } else if (this.f9166c.f9199g == 16) {
                    if (i == typeArr.length - 1) {
                        this.f9166c.m29468b(15);
                    } else {
                        this.f9166c.m29468b(2);
                    }
                } else {
                    throw new JSONException("syntax error, " + this.f9166c.m29453h());
                }
            }
            if (this.f9166c.f9199g == 15) {
                this.f9166c.m29468b(16);
                return objArr;
            }
            throw new JSONException("syntax error, " + this.f9166c.m29453h());
        } else {
            throw new JSONException("syntax error, " + this.f9166c.m29453h());
        }
    }

    /* renamed from: a */
    public void m29516a(Object obj) {
        Object obj2;
        Class<?> cls = obj.getClass();
        ObjectDeserializer a = this.f9165b.m29407a((Type) cls);
        JavaBeanDeserializer fVar = a instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) a : null;
        int i = this.f9166c.f9199g;
        if (i == 12 || i == 16) {
            while (true) {
                String a2 = this.f9166c.m29477a(this.f9164a);
                if (a2 == null) {
                    if (this.f9166c.f9199g == 13) {
                        this.f9166c.m29468b(16);
                        return;
                    } else if (this.f9166c.f9199g == 16) {
                        continue;
                    }
                }
                FieldDeserializer a3 = fVar != null ? fVar.m29423a(a2) : null;
                if (a3 != null) {
                    Class<?> cls2 = a3.f9157b.f9106f;
                    Type type = a3.f9157b.f9107g;
                    if (cls2 == Integer.TYPE) {
                        this.f9166c.m29487a(':');
                        obj2 = IntegerCodec.f9317a.mo29342a(this, type, null);
                    } else if (cls2 == String.class) {
                        this.f9166c.m29487a(':');
                        obj2 = m29491i();
                    } else if (cls2 == Long.TYPE) {
                        this.f9166c.m29487a(':');
                        obj2 = IntegerCodec.f9317a.mo29342a(this, type, null);
                    } else {
                        ObjectDeserializer a4 = this.f9165b.m29409a(cls2, type);
                        this.f9166c.m29487a(':');
                        obj2 = a4.mo29342a(this, type, null);
                    }
                    a3.mo29402a(obj, obj2);
                    if (this.f9166c.f9199g != 16 && this.f9166c.f9199g == 13) {
                        this.f9166c.m29468b(16);
                        return;
                    }
                } else if ((this.f9166c.f9201i & Feature.IgnoreNotMatch.mask) != 0) {
                    this.f9166c.m29487a(':');
                    m29492h();
                    if (this.f9166c.f9199g == 13) {
                        this.f9166c.m29459e();
                        return;
                    }
                } else {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + a2);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + JSONToken.m29430a(i));
        }
    }

    /* renamed from: b */
    public Object m29501b(Type type) {
        if (this.f9166c.f9199g == 8) {
            this.f9166c.m29459e();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length == 1) {
            Type type2 = actualTypeArguments[0];
            if (type2 instanceof Class) {
                ArrayList arrayList = new ArrayList();
                m29517a((Class) type2, (Collection) arrayList);
                return arrayList;
            } else if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type2;
                Type type3 = wildcardType.getUpperBounds()[0];
                if (!Object.class.equals(type3)) {
                    ArrayList arrayList2 = new ArrayList();
                    m29517a((Class) type3, (Collection) arrayList2);
                    return arrayList2;
                } else if (wildcardType.getLowerBounds().length == 0) {
                    return m29492h();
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
                            m29517a((Class) type4, (Collection) arrayList3);
                            return arrayList3;
                        }
                    } else {
                        throw new JSONException("not support : " + typeVariable);
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ArrayList arrayList4 = new ArrayList();
                    m29512a((Type) ((ParameterizedType) type2), (Collection) arrayList4);
                    return arrayList4;
                }
                throw new JSONException("TODO : " + type);
            }
        } else {
            throw new JSONException("not support type " + type);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29509a(Collection collection) {
        if (collection instanceof List) {
            C1310a d = m29496d();
            d.f9177a = new ResolveFieldDeserializer(this, (List) collection, collection.size() - 1);
            d.f9178b = this.f9167d;
            this.f9168h = 0;
            return;
        }
        C1310a d2 = m29496d();
        d2.f9177a = new ResolveFieldDeserializer(collection);
        d2.f9178b = this.f9167d;
        this.f9168h = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m29499b(Map map, Object obj) {
        ResolveFieldDeserializer mVar = new ResolveFieldDeserializer(map, obj);
        C1310a d = m29496d();
        d.f9177a = mVar;
        d.f9178b = this.f9167d;
        this.f9168h = 0;
    }

    /* renamed from: a */
    public Object m29507a(Map map) {
        return m29506a(map, (Object) null);
    }

    /* renamed from: c */
    public JSONObject m29498c() {
        return (JSONObject) m29506a((this.f9166c.f9201i & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), (Object) null);
    }

    /* renamed from: b */
    public final void m29500b(Collection collection) {
        m29508a(collection, (Object) null);
    }

    /* renamed from: a */
    public final void m29508a(Collection collection, Object obj) {
        boolean z;
        Number number;
        JSONObject jSONObject;
        int i = this.f9166c.f9199g;
        if (i == 21 || i == 22) {
            this.f9166c.m29459e();
            i = this.f9166c.f9199g;
        }
        if (i == 14) {
            boolean z2 = this.f9166c.f9218z;
            ParseContext kVar = this.f9167d;
            if (!z2) {
                m29519a(kVar, collection, obj);
            }
            try {
                char c = this.f9166c.f9202j;
                char c2 = ']';
                if (c != '\"') {
                    if (c == ']') {
                        this.f9166c.m29463c();
                        this.f9166c.m29468b(16);
                        if (z2) {
                            return;
                        }
                        return;
                    }
                    if (c == '{') {
                        JSONLexer dVar = this.f9166c;
                        int i2 = dVar.f9203k + 1;
                        dVar.f9203k = i2;
                        this.f9166c.f9202j = i2 >= this.f9166c.f9216x ? JSONLexer.f9192a : this.f9166c.f9215w.charAt(i2);
                        this.f9166c.f9199g = 12;
                    } else {
                        this.f9166c.m29468b(12);
                    }
                    z = false;
                } else if ((this.f9166c.f9201i & Feature.AllowISO8601DateFormat.mask) == 0) {
                    z = true;
                } else {
                    this.f9166c.m29468b(4);
                    z = false;
                }
                int i3 = 0;
                while (true) {
                    if (z && this.f9166c.f9202j == '\"') {
                        String b = this.f9166c.m29470b(Typography.quote);
                        char c3 = this.f9166c.f9202j;
                        if (c3 == ',') {
                            JSONLexer dVar2 = this.f9166c;
                            int i4 = dVar2.f9203k + 1;
                            dVar2.f9203k = i4;
                            JSONLexer dVar3 = this.f9166c;
                            char charAt = i4 >= this.f9166c.f9216x ? JSONLexer.f9192a : this.f9166c.f9215w.charAt(i4);
                            dVar3.f9202j = charAt;
                            collection.add(b);
                            if (this.f9168h == 1) {
                                m29509a(collection);
                            }
                            if (charAt == '\"') {
                                i3++;
                                c2 = ']';
                            } else {
                                this.f9166c.m29459e();
                                z = false;
                            }
                        } else if (c3 == c2) {
                            JSONLexer dVar4 = this.f9166c;
                            int i5 = dVar4.f9203k + 1;
                            dVar4.f9203k = i5;
                            this.f9166c.f9202j = i5 >= this.f9166c.f9216x ? JSONLexer.f9192a : this.f9166c.f9215w.charAt(i5);
                            collection.add(b);
                            if (this.f9168h == 1) {
                                m29509a(collection);
                            }
                            this.f9166c.m29468b(16);
                            if (!z2) {
                                this.f9167d = kVar;
                                return;
                            }
                            return;
                        } else {
                            this.f9166c.m29459e();
                        }
                    }
                    int i6 = this.f9166c.f9199g;
                    while (i6 == 16) {
                        this.f9166c.m29459e();
                        i6 = this.f9166c.f9199g;
                    }
                    Number number2 = null;
                    number2 = null;
                    switch (i6) {
                        case 2:
                            Number g = this.f9166c.m29455g();
                            this.f9166c.m29468b(16);
                            number2 = g;
                            break;
                        case 3:
                            if ((this.f9166c.f9201i & Feature.UseBigDecimal.mask) != 0) {
                                number = this.f9166c.m29474a(true);
                            } else {
                                number = this.f9166c.m29474a(false);
                            }
                            this.f9166c.m29468b(16);
                            number2 = number;
                            break;
                        case 4:
                            String m = this.f9166c.m29443m();
                            this.f9166c.m29468b(16);
                            number2 = m;
                            if ((this.f9166c.f9201i & Feature.AllowISO8601DateFormat.mask) != 0) {
                                JSONLexer dVar5 = new JSONLexer(m);
                                Date date = m;
                                if (dVar5.m29464b(true)) {
                                    date = dVar5.f9213u.getTime();
                                }
                                dVar5.m29471b();
                                number2 = date;
                                break;
                            }
                            break;
                        case 6:
                            Boolean bool = Boolean.TRUE;
                            this.f9166c.m29468b(16);
                            number2 = bool;
                            break;
                        case 7:
                            Boolean bool2 = Boolean.FALSE;
                            this.f9166c.m29468b(16);
                            number2 = bool2;
                            break;
                        case 8:
                            this.f9166c.m29468b(4);
                            break;
                        case 12:
                            if ((this.f9166c.f9201i & Feature.OrderedField.mask) != 0) {
                                jSONObject = new JSONObject(new LinkedHashMap());
                            } else {
                                jSONObject = new JSONObject();
                            }
                            number2 = m29506a(jSONObject, Integer.valueOf(i3));
                            break;
                        case 14:
                            JSONArray jSONArray = new JSONArray();
                            m29508a(jSONArray, Integer.valueOf(i3));
                            number2 = jSONArray;
                            break;
                        case 15:
                            this.f9166c.m29468b(16);
                            if (!z2) {
                                this.f9167d = kVar;
                                return;
                            }
                            return;
                        case 20:
                            throw new JSONException("unclosed jsonArray");
                        case 23:
                            this.f9166c.m29468b(4);
                            break;
                        default:
                            number2 = m29492h();
                            break;
                    }
                    collection.add(number2);
                    if (this.f9168h == 1) {
                        m29509a(collection);
                    }
                    if (this.f9166c.f9199g == 16) {
                        char c4 = this.f9166c.f9202j;
                        if (c4 == '\"') {
                            this.f9166c.f9200h = this.f9166c.f9203k;
                            this.f9166c.m29449j();
                        } else if (c4 >= '0' && c4 <= '9') {
                            this.f9166c.f9200h = this.f9166c.f9203k;
                            this.f9166c.m29437p();
                        } else if (c4 == '{') {
                            this.f9166c.f9199g = 12;
                            JSONLexer dVar6 = this.f9166c;
                            int i7 = dVar6.f9203k + 1;
                            dVar6.f9203k = i7;
                            this.f9166c.f9202j = i7 >= this.f9166c.f9216x ? JSONLexer.f9192a : this.f9166c.f9215w.charAt(i7);
                        } else {
                            this.f9166c.m29459e();
                        }
                    }
                    i3++;
                    c2 = ']';
                }
            } finally {
                if (!z2) {
                    this.f9167d = kVar;
                }
            }
        } else {
            throw new JSONException("syntax error, expect [, actual " + JSONToken.m29430a(i) + ", pos " + this.f9166c.f9200h);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29521a(C1310a aVar) {
        if (this.f9176p == null) {
            this.f9176p = new ArrayList(2);
        }
        this.f9176p.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C1310a m29496d() {
        List<C1310a> list = this.f9176p;
        return list.get(list.size() - 1);
    }

    /* renamed from: e */
    public List<ExtraProcessor> m29495e() {
        if (this.f9170j == null) {
            this.f9170j = new ArrayList(2);
        }
        return this.f9170j;
    }

    /* renamed from: f */
    public List<ExtraTypeProvider> m29494f() {
        if (this.f9169i == null) {
            this.f9169i = new ArrayList(2);
        }
        return this.f9169i;
    }

    /* renamed from: a */
    public void m29520a(ParseContext kVar) {
        if (!this.f9166c.f9218z) {
            this.f9167d = kVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m29493g() {
        this.f9167d = this.f9167d.f9268b;
        ParseContext[] kVarArr = this.f9174n;
        int i = this.f9175o;
        kVarArr[i - 1] = null;
        this.f9175o = i - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ParseContext m29519a(ParseContext kVar, Object obj, Object obj2) {
        if (this.f9166c.f9218z) {
            return null;
        }
        this.f9167d = new ParseContext(kVar, obj, obj2);
        int i = this.f9175o;
        this.f9175o = i + 1;
        ParseContext[] kVarArr = this.f9174n;
        if (kVarArr == null) {
            this.f9174n = new ParseContext[8];
        } else if (i >= kVarArr.length) {
            ParseContext[] kVarArr2 = new ParseContext[(kVarArr.length * 3) / 2];
            System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
            this.f9174n = kVarArr2;
        }
        ParseContext[] kVarArr3 = this.f9174n;
        ParseContext kVar2 = this.f9167d;
        kVarArr3[i] = kVar2;
        return kVar2;
    }

    /* renamed from: h */
    public Object m29492h() {
        return m29502b((Object) null);
    }

    /* renamed from: b */
    public Object m29502b(Object obj) {
        boolean z = true;
        switch (this.f9166c.f9199g) {
            case 2:
                Number g = this.f9166c.m29455g();
                this.f9166c.m29459e();
                return g;
            case 3:
                if ((this.f9166c.f9201i & Feature.UseBigDecimal.mask) == 0) {
                    z = false;
                }
                Number a = this.f9166c.m29474a(z);
                this.f9166c.m29459e();
                return a;
            case 4:
                String m = this.f9166c.m29443m();
                this.f9166c.m29468b(16);
                if ((this.f9166c.f9201i & Feature.AllowISO8601DateFormat.mask) != 0) {
                    JSONLexer dVar = new JSONLexer(m);
                    try {
                        if (dVar.m29464b(true)) {
                            return dVar.f9213u.getTime();
                        }
                    } finally {
                        dVar.m29471b();
                    }
                }
                return m;
            case 5:
            case 10:
            case 11:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
                throw new JSONException("syntax error, " + this.f9166c.m29453h());
            case 6:
                this.f9166c.m29468b(16);
                return Boolean.TRUE;
            case 7:
                this.f9166c.m29468b(16);
                return Boolean.FALSE;
            case 8:
            case 23:
                this.f9166c.m29459e();
                return null;
            case 9:
                this.f9166c.m29468b(18);
                if (this.f9166c.f9199g == 18) {
                    this.f9166c.m29468b(10);
                    m29523a(10);
                    long longValue = this.f9166c.m29455g().longValue();
                    m29523a(2);
                    m29523a(11);
                    return new Date(longValue);
                }
                throw new JSONException("syntax error, " + this.f9166c.m29453h());
            case 12:
                return m29506a((this.f9166c.f9201i & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), obj);
            case 14:
                JSONArray jSONArray = new JSONArray();
                m29508a(jSONArray, obj);
                return jSONArray;
            case 20:
                if (this.f9166c.m29441n()) {
                    return null;
                }
                throw new JSONException("syntax error, " + this.f9166c.m29453h());
            case 21:
                this.f9166c.m29459e();
                HashSet hashSet = new HashSet();
                m29508a(hashSet, obj);
                return hashSet;
            case 22:
                this.f9166c.m29459e();
                TreeSet treeSet = new TreeSet();
                m29508a(treeSet, obj);
                return treeSet;
        }
    }

    /* renamed from: a */
    public void m29522a(Feature feature, boolean z) {
        this.f9166c.m29478a(feature, z);
    }

    /* renamed from: a */
    public final void m29523a(int i) {
        if (this.f9166c.f9199g == i) {
            this.f9166c.m29459e();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.m29430a(i) + ", actual " + JSONToken.m29430a(this.f9166c.f9199g));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            if (this.f9166c.f9199g != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.m29430a(this.f9166c.f9199g));
            }
        } finally {
            this.f9166c.m29471b();
        }
    }

    /* renamed from: c */
    public void m29497c(Object obj) {
        List<C1310a> list = this.f9176p;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1310a aVar = this.f9176p.get(i);
                FieldDeserializer dVar = aVar.f9177a;
                if (dVar != null) {
                    Object obj2 = null;
                    Object obj3 = aVar.f9178b != null ? aVar.f9178b.f9267a : null;
                    String str = aVar.f9180d;
                    if (str.startsWith("$")) {
                        for (int i2 = 0; i2 < this.f9175o; i2++) {
                            if (str.equals(this.f9174n[i2].toString())) {
                                obj2 = this.f9174n[i2].f9267a;
                            }
                        }
                    } else {
                        obj2 = aVar.f9179c.f9267a;
                    }
                    dVar.mo29402a(obj3, obj2);
                }
            }
        }
    }

    /* renamed from: i */
    public String m29491i() {
        int i = this.f9166c.f9199g;
        if (i == 4) {
            String m = this.f9166c.m29443m();
            char c = this.f9166c.f9202j;
            char c2 = JSONLexer.f9192a;
            if (c == ',') {
                JSONLexer dVar = this.f9166c;
                int i2 = dVar.f9203k + 1;
                dVar.f9203k = i2;
                JSONLexer dVar2 = this.f9166c;
                if (i2 < dVar2.f9216x) {
                    c2 = this.f9166c.f9215w.charAt(i2);
                }
                dVar2.f9202j = c2;
                this.f9166c.f9199g = 16;
            } else if (this.f9166c.f9202j == ']') {
                JSONLexer dVar3 = this.f9166c;
                int i3 = dVar3.f9203k + 1;
                dVar3.f9203k = i3;
                JSONLexer dVar4 = this.f9166c;
                if (i3 < dVar4.f9216x) {
                    c2 = this.f9166c.f9215w.charAt(i3);
                }
                dVar4.f9202j = c2;
                this.f9166c.f9199g = 15;
            } else if (this.f9166c.f9202j == '}') {
                JSONLexer dVar5 = this.f9166c;
                int i4 = dVar5.f9203k + 1;
                dVar5.f9203k = i4;
                JSONLexer dVar6 = this.f9166c;
                if (i4 < dVar6.f9216x) {
                    c2 = this.f9166c.f9215w.charAt(i4);
                }
                dVar6.f9202j = c2;
                this.f9166c.f9199g = 13;
            } else {
                this.f9166c.m29459e();
            }
            return m;
        } else if (i == 2) {
            String d = this.f9166c.m29461d();
            this.f9166c.m29468b(16);
            return d;
        } else {
            Object h = m29492h();
            if (h == null) {
                return null;
            }
            return h.toString();
        }
    }

    /* compiled from: DefaultJSONParser.java */
    /* renamed from: com.alibaba.fastjson.parser.b$a */
    /* loaded from: classes.dex */
    public static class C1310a {

        /* renamed from: a */
        public FieldDeserializer f9177a;

        /* renamed from: b */
        public ParseContext f9178b;

        /* renamed from: c */
        private final ParseContext f9179c;

        /* renamed from: d */
        private final String f9180d;

        public C1310a(ParseContext kVar, String str) {
            this.f9179c = kVar;
            this.f9180d = str;
        }
    }
}
