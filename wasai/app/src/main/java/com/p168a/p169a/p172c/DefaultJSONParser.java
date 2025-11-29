package com.p168a.p169a.p172c;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONArray;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.JSONPath;
import com.p168a.p169a.p172c.p173a.ExtraProcessable;
import com.p168a.p169a.p172c.p173a.ExtraProcessor;
import com.p168a.p169a.p172c.p173a.ExtraTypeProvider;
import com.p168a.p169a.p172c.p173a.FieldDeserializer;
import com.p168a.p169a.p172c.p173a.FieldTypeResolver;
import com.p168a.p169a.p172c.p173a.JavaBeanDeserializer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p172c.p173a.ResolveFieldDeserializer;
import com.p168a.p169a.p174d.IntegerCodec;
import com.p168a.p169a.p174d.LongCodec;
import com.p168a.p169a.p174d.StringCodec;
import java.io.Closeable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.a.a.c.a */
/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {

    /* renamed from: h */
    private static final Set<Class<?>> f7452h = new HashSet();

    /* renamed from: a */
    public final Object f7453a;

    /* renamed from: b */
    public final SymbolTable f7454b;

    /* renamed from: c */
    protected ParserConfig f7455c;

    /* renamed from: d */
    public final JSONLexer f7456d;

    /* renamed from: e */
    protected ParseContext f7457e;

    /* renamed from: f */
    public int f7458f;

    /* renamed from: g */
    protected FieldTypeResolver f7459g;

    /* renamed from: i */
    private String f7460i;

    /* renamed from: j */
    private DateFormat f7461j;

    /* renamed from: k */
    private ParseContext[] f7462k;

    /* renamed from: l */
    private int f7463l;

    /* renamed from: m */
    private List<C1720a> f7464m;

    /* renamed from: n */
    private List<ExtraTypeProvider> f7465n;

    /* renamed from: o */
    private List<ExtraProcessor> f7466o;

    /* renamed from: p */
    private String[] f7467p;

    static {
        for (Class<?> cls : new Class[]{Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class}) {
            f7452h.add(cls);
        }
    }

    /* renamed from: a */
    public String m17348a() {
        return this.f7460i;
    }

    /* renamed from: b */
    public DateFormat m17328b() {
        if (this.f7461j == null) {
            this.f7461j = new SimpleDateFormat(this.f7460i, this.f7456d.mo17181w());
            this.f7461j.setTimeZone(this.f7456d.mo17182v());
        }
        return this.f7461j;
    }

    public DefaultJSONParser(String str, ParserConfig iVar) {
        this(str, new JSONScanner(str, JSON.f7385f), iVar);
    }

    public DefaultJSONParser(String str, ParserConfig iVar, int i) {
        this(str, new JSONScanner(str, i), iVar);
    }

    public DefaultJSONParser(Object obj, JSONLexer cVar, ParserConfig iVar) {
        this.f7460i = JSON.f7384e;
        this.f7463l = 0;
        this.f7458f = 0;
        this.f7465n = null;
        this.f7466o = null;
        this.f7459g = null;
        this.f7467p = null;
        this.f7456d = cVar;
        this.f7453a = obj;
        this.f7455c = iVar;
        this.f7454b = iVar.f7591d;
        char e = cVar.mo17203e();
        if (e == '{') {
            cVar.mo17156f();
            ((JSONLexerBase) cVar).f7559a = 12;
        } else if (e == '[') {
            cVar.mo17156f();
            ((JSONLexerBase) cVar).f7559a = 14;
        } else {
            cVar.mo17205d();
        }
    }

    /* renamed from: c */
    public SymbolTable m17321c() {
        return this.f7454b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022b, code lost:
        r0 = r17.f7455c.m17138a((java.lang.reflect.Type) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0233, code lost:
        if ((r0 instanceof com.p168a.p169a.p172c.p173a.JavaBeanDeserializer) == false) goto L_0x023c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0235, code lost:
        r0 = ((com.p168a.p169a.p172c.p173a.JavaBeanDeserializer) r0).m17259a(r17, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x023c, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x023d, code lost:
        if (r0 != null) goto L_0x025a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0241, code lost:
        if (r7 != java.lang.Cloneable.class) goto L_0x0249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0243, code lost:
        r0 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x024f, code lost:
        if ("java.util.Collections$EmptyMap".equals(r5) == false) goto L_0x0256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0251, code lost:
        r0 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0256, code lost:
        r0 = r7.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x025d, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x025e, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0266, code lost:
        throw new com.p168a.p169a.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0267, code lost:
        m17347a(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x026c, code lost:
        if (r17.f7457e == null) goto L_0x027d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0270, code lost:
        if ((r19 instanceof java.lang.Integer) != false) goto L_0x027d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0278, code lost:
        if ((r17.f7457e.f7582c instanceof java.lang.Integer) != false) goto L_0x027d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x027a, code lost:
        m17311l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0281, code lost:
        if (r18.size() <= 0) goto L_0x0290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0283, code lost:
        r0 = com.p168a.p169a.p177f.TypeUtils.m16895a((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r7, r17.f7455c);
        m17340a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x028f, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x029d, code lost:
        return r17.f7455c.m17138a((java.lang.reflect.Type) r7).mo16974a(r17, r7, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x021b, code lost:
        r3.mo17221a(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0226, code lost:
        if (r3.mo17222a() != 13) goto L_0x0267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0228, code lost:
        r3.mo17221a(16);
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0338 A[Catch: all -> 0x05a4, TRY_LEAVE, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0341 A[Catch: all -> 0x05a4, TRY_ENTER, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04cf A[Catch: all -> 0x05a4, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04e8 A[Catch: all -> 0x05a4, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04f0 A[Catch: all -> 0x05a4, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04f5 A[Catch: all -> 0x05a4, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x050a A[Catch: all -> 0x05a4, TRY_ENTER, TryCatch #1 {all -> 0x05a4, blocks: (B:17:0x005d, B:20:0x0070, B:23:0x008b, B:26:0x009d, B:27:0x00bf, B:29:0x00c2, B:31:0x00cd, B:33:0x00d1, B:35:0x00d7, B:37:0x00dd, B:38:0x00e0, B:45:0x00ef, B:47:0x00f7, B:50:0x0109, B:51:0x0123, B:52:0x0124, B:53:0x012b, B:60:0x0138, B:61:0x013e, B:63:0x0144, B:64:0x014a, B:66:0x014f, B:69:0x0158, B:70:0x0172, B:71:0x0173, B:72:0x018d, B:78:0x0197, B:80:0x019f, B:83:0x01b0, B:84:0x01d2, B:85:0x01d3, B:86:0x01da, B:87:0x01db, B:89:0x01e5, B:90:0x01eb, B:92:0x01f6, B:94:0x01fe, B:96:0x020f, B:97:0x021b, B:99:0x0228, B:100:0x022b, B:102:0x0235, B:107:0x0243, B:108:0x0249, B:110:0x0251, B:111:0x0256, B:115:0x025f, B:116:0x0266, B:117:0x0267, B:119:0x026e, B:121:0x0272, B:123:0x027a, B:124:0x027d, B:126:0x0283, B:129:0x0290, B:135:0x02a4, B:137:0x02ac, B:139:0x02b7, B:141:0x02c8, B:143:0x02cc, B:145:0x02d4, B:148:0x02d9, B:150:0x02dd, B:152:0x02e4, B:154:0x02ec, B:156:0x02f0, B:157:0x02f3, B:158:0x02ff, B:161:0x0308, B:163:0x030c, B:164:0x030f, B:166:0x0313, B:167:0x0317, B:168:0x0324, B:170:0x0330, B:172:0x0338, B:175:0x0341, B:176:0x0348, B:177:0x0349, B:178:0x0367, B:180:0x036a, B:182:0x036e, B:184:0x0374, B:186:0x037a, B:187:0x037e, B:192:0x0388, B:196:0x0395, B:200:0x03a1, B:202:0x03b0, B:204:0x03bb, B:205:0x03c3, B:206:0x03c6, B:210:0x03d0, B:212:0x03d9, B:213:0x03de, B:214:0x03e8, B:215:0x03eb, B:217:0x03f4, B:219:0x03ff, B:222:0x040f, B:223:0x0431, B:226:0x0436, B:228:0x0440, B:230:0x0448, B:231:0x044b, B:233:0x0456, B:234:0x045a, B:236:0x0465, B:239:0x046c, B:242:0x047a, B:243:0x0481, B:246:0x0486, B:248:0x048b, B:252:0x0496, B:254:0x04a3, B:256:0x04a9, B:259:0x04af, B:261:0x04b5, B:263:0x04bd, B:266:0x04cf, B:269:0x04d7, B:270:0x04d9, B:272:0x04e8, B:273:0x04f0, B:275:0x04f5, B:276:0x04f8, B:278:0x0500, B:281:0x050a, B:284:0x0514, B:285:0x051c, B:286:0x0524, B:287:0x053e, B:288:0x053f, B:290:0x054e, B:291:0x0552, B:293:0x055d, B:296:0x0564, B:299:0x0571, B:300:0x0593, B:301:0x0594, B:302:0x059b, B:303:0x059c, B:304:0x05a3), top: B:309:0x005d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0500 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m17329a(java.util.Map r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.DefaultJSONParser.m17329a(java.util.Map, java.lang.Object):java.lang.Object");
    }

    /* renamed from: d */
    public ParserConfig m17319d() {
        return this.f7455c;
    }

    /* renamed from: a */
    public <T> T m17341a(Class<T> cls) {
        return (T) m17335a((Type) cls, (Object) null);
    }

    /* renamed from: a */
    public <T> T m17336a(Type type) {
        return (T) m17335a(type, (Object) null);
    }

    /* renamed from: a */
    public <T> T m17335a(Type type, Object obj) {
        int a = this.f7456d.mo17222a();
        if (a == 8) {
            this.f7456d.mo17205d();
            return null;
        }
        if (a == 4) {
            if (type == byte[].class) {
                T t = (T) this.f7456d.mo17149t();
                this.f7456d.mo17205d();
                return t;
            } else if (type == char[].class) {
                String l = this.f7456d.mo17152l();
                this.f7456d.mo17205d();
                return (T) l.toCharArray();
            }
        }
        try {
            return (T) this.f7455c.m17138a(type).mo16974a(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public void m17334a(Type type, Collection collection) {
        m17333a(type, collection, (Object) null);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public void m17333a(Type type, Collection collection, Object obj) {
        ObjectDeserializer sVar;
        int a = this.f7456d.mo17222a();
        if (a == 21 || a == 22) {
            this.f7456d.mo17205d();
            a = this.f7456d.mo17222a();
        }
        if (a == 14) {
            if (Integer.TYPE == type) {
                sVar = IntegerCodec.f7629a;
                this.f7456d.mo17221a(2);
            } else if (String.class == type) {
                sVar = StringCodec.f7741a;
                this.f7456d.mo17221a(4);
            } else {
                sVar = this.f7455c.m17138a(type);
                this.f7456d.mo17221a(sVar.mo16970b_());
            }
            ParseContext hVar = this.f7457e;
            m17339a((Object) collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (this.f7456d.mo17220a(Feature.AllowArbitraryCommas)) {
                        while (this.f7456d.mo17222a() == 16) {
                            this.f7456d.mo17205d();
                        }
                    }
                    if (this.f7456d.mo17222a() == 15) {
                        m17343a(hVar);
                        this.f7456d.mo17221a(16);
                        return;
                    }
                    Object obj2 = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.f7629a.mo16974a(this, null, null));
                    } else if (String.class == type) {
                        if (this.f7456d.mo17222a() == 4) {
                            obj2 = this.f7456d.mo17152l();
                            this.f7456d.mo17221a(16);
                        } else {
                            Object m = m17310m();
                            if (m != null) {
                                obj2 = m.toString();
                            }
                        }
                        collection.add(obj2);
                    } else {
                        if (this.f7456d.mo17222a() == 8) {
                            this.f7456d.mo17205d();
                        } else {
                            obj2 = sVar.mo16974a(this, type, Integer.valueOf(i));
                        }
                        collection.add(obj2);
                        m17332a(collection);
                    }
                    if (this.f7456d.mo17222a() == 16) {
                        this.f7456d.mo17221a(sVar.mo16970b_());
                    }
                    i++;
                } catch (Throwable th) {
                    m17343a(hVar);
                    throw th;
                }
            }
        } else {
            throw new JSONException("exepct '[', but " + JSONToken.m17147a(a) + ", " + this.f7456d.mo17148x());
        }
    }

    /* renamed from: a */
    public void m17340a(Object obj) {
        Object obj2;
        Class<?> cls = obj.getClass();
        ObjectDeserializer a = this.f7455c.m17138a((Type) cls);
        JavaBeanDeserializer nVar = a instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) a : null;
        if (this.f7456d.mo17222a() == 12 || this.f7456d.mo17222a() == 16) {
            while (true) {
                String a2 = this.f7456d.mo17219a(this.f7454b);
                if (a2 == null) {
                    if (this.f7456d.mo17222a() == 13) {
                        this.f7456d.mo17221a(16);
                        return;
                    } else if (this.f7456d.mo17222a() == 16 && this.f7456d.mo17220a(Feature.AllowArbitraryCommas)) {
                    }
                }
                FieldDeserializer a3 = nVar != null ? nVar.m17251a(a2) : null;
                if (a3 != null) {
                    Class<?> cls2 = a3.f7490b.f7800d;
                    Type type = a3.f7490b.f7801e;
                    if (cls2 == Integer.TYPE) {
                        this.f7456d.mo17206c(2);
                        obj2 = IntegerCodec.f7629a.mo16974a(this, type, null);
                    } else if (cls2 == String.class) {
                        this.f7456d.mo17206c(4);
                        obj2 = StringCodec.m16996a(this);
                    } else if (cls2 == Long.TYPE) {
                        this.f7456d.mo17206c(2);
                        obj2 = LongCodec.f7646a.mo16974a(this, type, null);
                    } else {
                        ObjectDeserializer a4 = this.f7455c.m17143a(cls2, type);
                        this.f7456d.mo17206c(a4.mo16970b_());
                        obj2 = a4.mo16974a(this, type, null);
                    }
                    a3.mo17236a(obj, obj2);
                    if (this.f7456d.mo17222a() != 16 && this.f7456d.mo17222a() == 13) {
                        this.f7456d.mo17221a(16);
                        return;
                    }
                } else if (this.f7456d.mo17220a(Feature.IgnoreNotMatch)) {
                    this.f7456d.mo17186o();
                    m17310m();
                    if (this.f7456d.mo17222a() == 13) {
                        this.f7456d.mo17205d();
                        return;
                    }
                } else {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + a2);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + this.f7456d.mo17212b());
        }
    }

    /* renamed from: a */
    public void m17337a(String str) {
        JSONLexer cVar = this.f7456d;
        cVar.mo17186o();
        if (cVar.mo17222a() != 4) {
            throw new JSONException("type not match error");
        } else if (str.equals(cVar.mo17152l())) {
            cVar.mo17205d();
            if (cVar.mo17222a() == 16) {
                cVar.mo17205d();
            }
        } else {
            throw new JSONException("type not match error");
        }
    }

    /* renamed from: e */
    public int m17318e() {
        return this.f7458f;
    }

    /* renamed from: a */
    public void m17347a(int i) {
        this.f7458f = i;
    }

    /* renamed from: b */
    public Object m17324b(String str) {
        for (int i = 0; i < this.f7463l; i++) {
            if (str.equals(this.f7462k[i].toString())) {
                return this.f7462k[i].f7580a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m17332a(Collection collection) {
        if (this.f7458f != 1) {
            return;
        }
        if (collection instanceof List) {
            C1720a h = m17315h();
            h.f7470c = new ResolveFieldDeserializer(this, (List) collection, collection.size() - 1);
            h.f7471d = this.f7457e;
            m17347a(0);
            return;
        }
        C1720a h2 = m17315h();
        h2.f7470c = new ResolveFieldDeserializer(collection);
        h2.f7471d = this.f7457e;
        m17347a(0);
    }

    /* renamed from: b */
    public void m17322b(Map map, Object obj) {
        if (this.f7458f == 1) {
            ResolveFieldDeserializer vVar = new ResolveFieldDeserializer(map, obj);
            C1720a h = m17315h();
            h.f7470c = vVar;
            h.f7471d = this.f7457e;
            m17347a(0);
        }
    }

    /* renamed from: a */
    public Object m17330a(Map map) {
        return m17329a(map, (Object) null);
    }

    /* renamed from: f */
    public JSONObject m17317f() {
        return (JSONObject) m17330a((Map) new JSONObject(this.f7456d.mo17220a(Feature.OrderedField)));
    }

    /* renamed from: b */
    public final void m17323b(Collection collection) {
        m17331a(collection, (Object) null);
    }

    /* renamed from: a */
    public final void m17331a(Collection collection, Object obj) {
        Number number;
        JSONLexer cVar = this.f7456d;
        if (cVar.mo17222a() == 21 || cVar.mo17222a() == 22) {
            cVar.mo17205d();
        }
        if (cVar.mo17222a() == 14) {
            cVar.mo17221a(4);
            ParseContext hVar = this.f7457e;
            m17339a((Object) collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (cVar.mo17220a(Feature.AllowArbitraryCommas)) {
                        while (cVar.mo17222a() == 16) {
                            cVar.mo17205d();
                        }
                    }
                    Number number2 = null;
                    number2 = null;
                    switch (cVar.mo17222a()) {
                        case 2:
                            Number j = cVar.mo17191j();
                            cVar.mo17221a(16);
                            number2 = j;
                            break;
                        case 3:
                            if (cVar.mo17220a(Feature.UseBigDecimal)) {
                                number = cVar.mo17215a(true);
                            } else {
                                number = cVar.mo17215a(false);
                            }
                            cVar.mo17221a(16);
                            number2 = number;
                            break;
                        case 4:
                            String l = cVar.mo17152l();
                            cVar.mo17221a(16);
                            number2 = l;
                            if (cVar.mo17220a(Feature.AllowISO8601DateFormat)) {
                                JSONScanner fVar = new JSONScanner(l);
                                Date date = l;
                                if (fVar.m17176J()) {
                                    date = fVar.m17229D().getTime();
                                }
                                fVar.close();
                                number2 = date;
                                break;
                            }
                            break;
                        case 6:
                            Boolean bool = Boolean.TRUE;
                            cVar.mo17221a(16);
                            number2 = bool;
                            break;
                        case 7:
                            Boolean bool2 = Boolean.FALSE;
                            cVar.mo17221a(16);
                            number2 = bool2;
                            break;
                        case 8:
                            cVar.mo17221a(4);
                            break;
                        case 12:
                            number2 = m17329a((Map) new JSONObject(cVar.mo17220a(Feature.OrderedField)), (Object) Integer.valueOf(i));
                            break;
                        case 14:
                            JSONArray bVar = new JSONArray();
                            m17331a((Collection) bVar, (Object) Integer.valueOf(i));
                            number2 = bVar;
                            if (cVar.mo17220a(Feature.UseObjectArray)) {
                                number2 = bVar.toArray();
                                break;
                            }
                            break;
                        case 15:
                            cVar.mo17221a(16);
                            return;
                        case 20:
                            throw new JSONException("unclosed jsonArray");
                        case 23:
                            cVar.mo17221a(4);
                            break;
                        default:
                            number2 = m17310m();
                            break;
                    }
                    collection.add(number2);
                    m17332a(collection);
                    if (cVar.mo17222a() == 16) {
                        cVar.mo17221a(4);
                    }
                    i++;
                } finally {
                    m17343a(hVar);
                }
            }
        } else {
            throw new JSONException("syntax error, expect [, actual " + JSONToken.m17147a(cVar.mo17222a()) + ", pos " + cVar.mo17194i());
        }
    }

    /* renamed from: g */
    public ParseContext m17316g() {
        return this.f7457e;
    }

    /* renamed from: a */
    public void m17346a(C1720a aVar) {
        if (this.f7464m == null) {
            this.f7464m = new ArrayList(2);
        }
        this.f7464m.add(aVar);
    }

    /* renamed from: h */
    public C1720a m17315h() {
        List<C1720a> list = this.f7464m;
        return list.get(list.size() - 1);
    }

    /* renamed from: i */
    public List<ExtraProcessor> m17314i() {
        if (this.f7466o == null) {
            this.f7466o = new ArrayList(2);
        }
        return this.f7466o;
    }

    /* renamed from: j */
    public List<ExtraTypeProvider> m17313j() {
        if (this.f7465n == null) {
            this.f7465n = new ArrayList(2);
        }
        return this.f7465n;
    }

    /* renamed from: k */
    public FieldTypeResolver m17312k() {
        return this.f7459g;
    }

    /* renamed from: a */
    public void m17345a(FieldTypeResolver lVar) {
        this.f7459g = lVar;
    }

    /* renamed from: a */
    public void m17343a(ParseContext hVar) {
        if (!this.f7456d.mo17220a(Feature.DisableCircularReferenceDetect)) {
            this.f7457e = hVar;
        }
    }

    /* renamed from: l */
    public void m17311l() {
        if (!this.f7456d.mo17220a(Feature.DisableCircularReferenceDetect)) {
            this.f7457e = this.f7457e.f7581b;
            int i = this.f7463l;
            if (i > 0) {
                this.f7463l = i - 1;
                this.f7462k[this.f7463l] = null;
            }
        }
    }

    /* renamed from: a */
    public ParseContext m17339a(Object obj, Object obj2) {
        if (this.f7456d.mo17220a(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return m17342a(this.f7457e, obj, obj2);
    }

    /* renamed from: a */
    public ParseContext m17342a(ParseContext hVar, Object obj, Object obj2) {
        if (this.f7456d.mo17220a(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        this.f7457e = new ParseContext(hVar, obj, obj2);
        m17326b(this.f7457e);
        return this.f7457e;
    }

    /* renamed from: b */
    private void m17326b(ParseContext hVar) {
        int i = this.f7463l;
        this.f7463l = i + 1;
        ParseContext[] hVarArr = this.f7462k;
        if (hVarArr == null) {
            this.f7462k = new ParseContext[8];
        } else if (i >= hVarArr.length) {
            ParseContext[] hVarArr2 = new ParseContext[(hVarArr.length * 3) / 2];
            System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
            this.f7462k = hVarArr2;
        }
        this.f7462k[i] = hVar;
    }

    /* renamed from: m */
    public Object m17310m() {
        return m17325b((Object) null);
    }

    /* renamed from: b */
    public Object m17325b(Object obj) {
        JSONLexer cVar = this.f7456d;
        int a = cVar.mo17222a();
        if (a == 12) {
            return m17329a((Map) new JSONObject(cVar.mo17220a(Feature.OrderedField)), obj);
        }
        if (a == 14) {
            JSONArray bVar = new JSONArray();
            m17331a((Collection) bVar, obj);
            return cVar.mo17220a(Feature.UseObjectArray) ? bVar.toArray() : bVar;
        } else if (a != 26) {
            switch (a) {
                case 2:
                    Number j = cVar.mo17191j();
                    cVar.mo17205d();
                    return j;
                case 3:
                    Number a2 = cVar.mo17215a(cVar.mo17220a(Feature.UseBigDecimal));
                    cVar.mo17205d();
                    return a2;
                case 4:
                    String l = cVar.mo17152l();
                    cVar.mo17221a(16);
                    if (cVar.mo17220a(Feature.AllowISO8601DateFormat)) {
                        JSONScanner fVar = new JSONScanner(l);
                        try {
                            if (fVar.m17176J()) {
                                return fVar.m17229D().getTime();
                            }
                        } finally {
                            fVar.close();
                        }
                    }
                    return l;
                default:
                    switch (a) {
                        case 6:
                            cVar.mo17205d();
                            return Boolean.TRUE;
                        case 7:
                            cVar.mo17205d();
                            return Boolean.FALSE;
                        case 8:
                            cVar.mo17205d();
                            return null;
                        case 9:
                            cVar.mo17221a(18);
                            if (cVar.mo17222a() == 18) {
                                cVar.mo17221a(10);
                                m17327b(10);
                                long longValue = cVar.mo17191j().longValue();
                                m17327b(2);
                                m17327b(11);
                                return new Date(longValue);
                            }
                            throw new JSONException("syntax error");
                        default:
                            switch (a) {
                                case 20:
                                    if (cVar.mo17178p()) {
                                        return null;
                                    }
                                    throw new JSONException("unterminated json string, " + cVar.mo17148x());
                                case 21:
                                    cVar.mo17205d();
                                    HashSet hashSet = new HashSet();
                                    m17331a((Collection) hashSet, obj);
                                    return hashSet;
                                case 22:
                                    cVar.mo17205d();
                                    TreeSet treeSet = new TreeSet();
                                    m17331a((Collection) treeSet, obj);
                                    return treeSet;
                                case 23:
                                    cVar.mo17205d();
                                    return null;
                                default:
                                    throw new JSONException("syntax error, " + cVar.mo17148x());
                            }
                    }
            }
        } else {
            byte[] t = cVar.mo17149t();
            cVar.mo17205d();
            return t;
        }
    }

    /* renamed from: a */
    public boolean m17344a(Feature bVar) {
        return this.f7456d.mo17220a(bVar);
    }

    /* renamed from: n */
    public JSONLexer m17309n() {
        return this.f7456d;
    }

    /* renamed from: b */
    public final void m17327b(int i) {
        JSONLexer cVar = this.f7456d;
        if (cVar.mo17222a() == i) {
            cVar.mo17205d();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.m17147a(i) + ", actual " + JSONToken.m17147a(cVar.mo17222a()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer cVar = this.f7456d;
        try {
            if (cVar.mo17220a(Feature.AutoCloseSource) && cVar.mo17222a() != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.m17147a(cVar.mo17222a()));
            }
        } finally {
            cVar.close();
        }
    }

    /* renamed from: c */
    public void m17320c(Object obj) {
        List<C1720a> list = this.f7464m;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1720a aVar = this.f7464m.get(i);
                String str = aVar.f7469b;
                Object obj2 = null;
                if (aVar.f7471d != null) {
                    obj2 = aVar.f7471d.f7580a;
                }
                Object b = str.startsWith("$") ? m17324b(str) : aVar.f7468a.f7580a;
                FieldDeserializer kVar = aVar.f7470c;
                if (kVar != null) {
                    if (b != null && b.getClass() == JSONObject.class && kVar.f7490b != null && !Map.class.isAssignableFrom(kVar.f7490b.f7800d)) {
                        b = JSONPath.m16851a(this.f7462k[0].f7580a, str);
                    }
                    kVar.mo17236a(obj2, b);
                }
            }
        }
    }

    /* compiled from: DefaultJSONParser.java */
    /* renamed from: com.a.a.c.a$a */
    /* loaded from: classes.dex */
    public static class C1720a {

        /* renamed from: a */
        public final ParseContext f7468a;

        /* renamed from: b */
        public final String f7469b;

        /* renamed from: c */
        public FieldDeserializer f7470c;

        /* renamed from: d */
        public ParseContext f7471d;

        public C1720a(ParseContext hVar, String str) {
            this.f7468a = hVar;
            this.f7469b = str;
        }
    }

    /* renamed from: a */
    public void m17338a(Object obj, String str) {
        Object obj2;
        this.f7456d.mo17186o();
        List<ExtraTypeProvider> list = this.f7465n;
        Type type = null;
        if (list != null) {
            for (ExtraTypeProvider jVar : list) {
                type = jVar.m17268a(obj, str);
            }
        }
        if (type == null) {
            obj2 = m17310m();
        } else {
            obj2 = m17336a(type);
        }
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).m17270a(str, obj2);
            return;
        }
        List<ExtraProcessor> list2 = this.f7466o;
        if (list2 != null) {
            for (ExtraProcessor iVar : list2) {
                iVar.m17269a(obj, str, obj2);
            }
        }
        if (this.f7458f == 1) {
            this.f7458f = 0;
        }
    }
}
