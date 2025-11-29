package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.p089a.FieldInfo;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.ExtraProcessable;
import com.alibaba.fastjson.parser.p090a.ExtraProcessor;
import com.alibaba.fastjson.parser.p090a.ExtraTypeProvider;
import com.alibaba.fastjson.parser.p090a.FieldDeserializer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.text.Typography;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.alibaba.fastjson.parser.f */
/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    protected final Class<?> f10771a;

    /* renamed from: b */
    public final JavaBeanInfo f10772b;

    /* renamed from: c */
    private final FieldDeserializer[] f10773c;

    /* renamed from: d */
    private final FieldDeserializer[] f10774d;

    /* renamed from: e */
    private final Map<String, FieldDeserializer> f10775e;

    /* renamed from: f */
    private ConcurrentMap<String, Object> f10776f;

    /* renamed from: g */
    private transient long[] f10777g;

    /* renamed from: h */
    private transient int[] f10778h;

    public JavaBeanDeserializer(ParserConfig lVar, Class<?> cls, Type type) {
        this(lVar, cls, type, JavaBeanInfo.m33264a(cls, cls.getModifiers(), type, false, true, true, true, lVar.f10806d));
    }

    public JavaBeanDeserializer(ParserConfig lVar, Class<?> cls, Type type, JavaBeanInfo gVar) {
        String[] strArr;
        this.f10771a = cls;
        this.f10772b = gVar;
        this.f10774d = new FieldDeserializer[gVar.f10784f.length];
        int length = gVar.f10784f.length;
        HashMap hashMap = null;
        int i = 0;
        while (i < length) {
            FieldInfo aVar = gVar.f10784f[i];
            FieldDeserializer a = lVar.m33256a(lVar, cls, aVar);
            this.f10774d[i] = a;
            HashMap hashMap2 = hashMap;
            for (String str : aVar.f10643m) {
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                }
                hashMap2.put(str, a);
            }
            i++;
            hashMap = hashMap2;
        }
        this.f10775e = hashMap;
        this.f10773c = new FieldDeserializer[gVar.f10783e.length];
        int length2 = gVar.f10783e.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.f10773c[i2] = m33267a(gVar.f10783e[i2].f10631a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Object m33270a(DefaultJSONParser bVar, Type type) {
        Object obj;
        FieldInfo[] aVarArr;
        if ((type instanceof Class) && this.f10771a.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject((bVar.f10696c.f10731i & Feature.OrderedField.mask) != 0));
        } else if (this.f10772b.f10779a == null && this.f10772b.f10782d == null) {
            return null;
        } else {
            if (this.f10772b.f10782d != null && this.f10772b.f10780b > 0) {
                return null;
            }
            try {
                Constructor<?> constructor = this.f10772b.f10779a;
                if (this.f10772b.f10780b != 0) {
                    obj = constructor.newInstance(bVar.f10697d.f10797a);
                } else if (constructor != null) {
                    obj = constructor.newInstance(new Object[0]);
                } else {
                    obj = this.f10772b.f10782d.invoke(null, new Object[0]);
                }
                if (!(bVar == null || (bVar.f10696c.f10731i & Feature.InitStringFieldAsEmpty.mask) == 0)) {
                    for (FieldInfo aVar : this.f10772b.f10783e) {
                        if (aVar.f10636f == String.class) {
                            aVar.m33463a(obj, "");
                        }
                    }
                }
                return obj;
            } catch (Exception e) {
                throw new JSONException("create instance error, class " + this.f10771a.getName(), e);
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        return (T) m33265b(bVar, type, obj, null);
    }

    /* renamed from: a */
    private <T> T m33269a(DefaultJSONParser bVar, Type type, Object obj, Object obj2) {
        Enum r8;
        String str;
        JSONLexer dVar = bVar.f10696c;
        T t = (T) m33270a(bVar, type);
        int length = this.f10774d.length;
        int i = 0;
        while (i < length) {
            char c = i == length + (-1) ? ']' : ',';
            FieldDeserializer dVar2 = this.f10774d[i];
            FieldInfo aVar = dVar2.f10687b;
            Class<?> cls = aVar.f10636f;
            try {
                if (cls == Integer.TYPE) {
                    int s = (int) dVar.m33278s();
                    if (aVar.f10634d) {
                        aVar.f10633c.setInt(t, s);
                    } else {
                        dVar2.mo33246a(t, new Integer(s));
                    }
                    if (dVar.f10732j == ',') {
                        int i2 = dVar.f10733k + 1;
                        dVar.f10733k = i2;
                        dVar.f10732j = i2 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i2);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i3 = dVar.f10733k + 1;
                        dVar.f10733k = i3;
                        dVar.f10732j = i3 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i3);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else if (cls == String.class) {
                    if (dVar.f10732j == '\"') {
                        str = dVar.m33314b(Typography.quote);
                    } else if (dVar.f10732j != 'n' || !dVar.f10745w.startsWith("null", dVar.f10733k)) {
                        throw new JSONException("not match string. feild : " + obj);
                    } else {
                        dVar.f10733k += 4;
                        dVar.f10732j = dVar.f10733k >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(dVar.f10733k);
                        str = null;
                    }
                    if (aVar.f10634d) {
                        aVar.f10633c.set(t, str);
                    } else {
                        dVar2.mo33246a(t, str);
                    }
                    if (dVar.f10732j == ',') {
                        int i4 = dVar.f10733k + 1;
                        dVar.f10733k = i4;
                        dVar.f10732j = i4 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i4);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i5 = dVar.f10733k + 1;
                        dVar.f10733k = i5;
                        dVar.f10732j = i5 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i5);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else if (cls == Long.TYPE) {
                    long s2 = dVar.m33278s();
                    if (aVar.f10634d) {
                        aVar.f10633c.setLong(t, s2);
                    } else {
                        dVar2.mo33246a(t, new Long(s2));
                    }
                    if (dVar.f10732j == ',') {
                        int i6 = dVar.f10733k + 1;
                        dVar.f10733k = i6;
                        dVar.f10732j = i6 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i6);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i7 = dVar.f10733k + 1;
                        dVar.f10733k = i7;
                        dVar.f10732j = i7 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i7);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else if (cls == Boolean.TYPE) {
                    boolean q = dVar.m33280q();
                    if (aVar.f10634d) {
                        aVar.f10633c.setBoolean(t, q);
                    } else {
                        dVar2.mo33246a(t, Boolean.valueOf(q));
                    }
                    if (dVar.f10732j == ',') {
                        int i8 = dVar.f10733k + 1;
                        dVar.f10733k = i8;
                        dVar.f10732j = i8 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i8);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i9 = dVar.f10733k + 1;
                        dVar.f10733k = i9;
                        dVar.f10732j = i9 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i9);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else if (cls.isEnum()) {
                    char c2 = dVar.f10732j;
                    if (c2 == '\"') {
                        String a = dVar.m33321a(bVar.f10694a);
                        r8 = a == null ? null : Enum.valueOf(cls, a);
                    } else if (c2 < '0' || c2 > '9') {
                        throw new JSONException("illegal enum." + dVar.m33297h());
                    } else {
                        r8 = ((EnumDeserializer) ((DefaultFieldDeserializer) dVar2).m33378a(bVar.f10695b)).f10712b[(int) dVar.m33278s()];
                    }
                    dVar2.mo33246a(t, r8);
                    if (dVar.f10732j == ',') {
                        int i10 = dVar.f10733k + 1;
                        dVar.f10733k = i10;
                        dVar.f10732j = i10 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i10);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i11 = dVar.f10733k + 1;
                        dVar.f10733k = i11;
                        dVar.f10732j = i11 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i11);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else if (cls == Date.class && dVar.f10732j == '1') {
                    dVar2.mo33246a(t, new Date(dVar.m33278s()));
                    if (dVar.f10732j == ',') {
                        int i12 = dVar.f10733k + 1;
                        dVar.f10733k = i12;
                        dVar.f10732j = i12 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i12);
                        dVar.f10729g = 16;
                    } else if (dVar.f10732j == ']') {
                        int i13 = dVar.f10733k + 1;
                        dVar.f10733k = i13;
                        dVar.f10732j = i13 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i13);
                        dVar.f10729g = 15;
                    } else {
                        dVar.m33303e();
                    }
                } else {
                    if (dVar.f10732j == '[') {
                        int i14 = dVar.f10733k + 1;
                        dVar.f10733k = i14;
                        dVar.f10732j = i14 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i14);
                        dVar.f10729g = 14;
                    } else if (dVar.f10732j == '{') {
                        int i15 = dVar.f10733k + 1;
                        dVar.f10733k = i15;
                        dVar.f10732j = i15 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i15);
                        dVar.f10729g = 12;
                    } else {
                        dVar.m33303e();
                    }
                    dVar2.mo33247a(bVar, t, aVar.f10637g, null);
                    if (c == ']') {
                        if (dVar.f10729g != 15) {
                            throw new JSONException("syntax error");
                        }
                    } else if (c == ',' && dVar.f10729g != 16) {
                        throw new JSONException("syntax error");
                    }
                }
                i++;
            } catch (IllegalAccessException e) {
                throw new JSONException("set " + aVar.f10631a + IjkMediaPlayer.AbstractC7649e.f37799n, e);
            }
        }
        if (dVar.f10732j == ',') {
            int i16 = dVar.f10733k + 1;
            dVar.f10733k = i16;
            dVar.f10732j = i16 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i16);
            dVar.f10729g = 16;
        } else {
            dVar.m33303e();
        }
        return t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x040c, code lost:
        r10.m33331a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0412, code lost:
        if (r10.f10729g != 4) goto L_0x0494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0414, code lost:
        r0 = r10.m33287m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x041e, code lost:
        if ("@".equals(r0) == false) goto L_0x0424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0422, code lost:
        r6 = (T) r14.f10797a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x042a, code lost:
        if ("..".equals(r0) == false) goto L_0x0441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x042c, code lost:
        r1 = r14.f10798b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0430, code lost:
        if (r1.f10797a == null) goto L_0x0435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0432, code lost:
        r6 = (T) r1.f10797a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0435, code lost:
        r35.m33365a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1522a(r1, r0));
        r35.f10698h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0447, code lost:
        if ("$".equals(r0) == false) goto L_0x0464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0449, code lost:
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x044c, code lost:
        if (r1.f10798b == null) goto L_0x0451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x044e, code lost:
        r1 = r1.f10798b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0453, code lost:
        if (r1.f10797a == null) goto L_0x0458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0455, code lost:
        r6 = (T) r1.f10797a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0458, code lost:
        r35.m33365a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1522a(r1, r0));
        r35.f10698h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0464, code lost:
        r35.m33365a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1522a(r14, r0));
        r35.f10698h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x046f, code lost:
        r10.m33312b(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0476, code lost:
        if (r10.f10729g != 13) goto L_0x048a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0478, code lost:
        r10.m33312b(16);
        r35.m33363a(r14, r6, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0482, code lost:
        if (r20 == null) goto L_0x0486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0484, code lost:
        r20.f10797a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0486, code lost:
        r35.m33364a(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0489, code lost:
        return (T) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0493, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04b0, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref, " + com.alibaba.fastjson.parser.JSONToken.m33274a(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x04b9, code lost:
        if (r3.equals(r15) == false) goto L_0x04bb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04bd, code lost:
        if (com.alibaba.fastjson.JSON.DEFAULT_TYPE_KEY == r15) goto L_0x04bf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04bf, code lost:
        r10.m33331a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04c7, code lost:
        if (r10.f10729g != 4) goto L_0x0552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x04c9, code lost:
        r2 = r10.m33287m();
        r10.m33312b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04d4, code lost:
        if ((r36 instanceof java.lang.Class) == false) goto L_0x04fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x04e1, code lost:
        if (r2.equals(((java.lang.Class) r36).getName()) == false) goto L_0x04fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x04e7, code lost:
        if (r10.f10729g != 13) goto L_0x04f4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x04e9, code lost:
        r10.m33303e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x04fe, code lost:
        r4 = m33268a(r35.f10695b, r34.f10772b, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0506, code lost:
        if (r4 != null) goto L_0x0530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0508, code lost:
        r12 = r35.f10695b.m33252a(r2, r34.f10771a, r10.f10731i);
        r0 = com.alibaba.fastjson.p089a.TypeUtils.m33426c(r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0516, code lost:
        if (r0 == null) goto L_0x0529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0518, code lost:
        if (r12 == null) goto L_0x0521;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x051e, code lost:
        if (r0.isAssignableFrom(r12) == false) goto L_0x0521;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0528, code lost:
        throw new com.alibaba.fastjson.JSONException("type not match");
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0529, code lost:
        r4 = r35.f10695b.m33251a((java.lang.reflect.Type) r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0530, code lost:
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0533, code lost:
        if ((r4 instanceof com.alibaba.fastjson.parser.JavaBeanDeserializer) == false) goto L_0x0546;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0535, code lost:
        r4 = (com.alibaba.fastjson.parser.JavaBeanDeserializer) r4;
        r0 = (T) r4.m33265b(r35, r12, r37, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x053c, code lost:
        if (r3 == null) goto L_0x054a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x053e, code lost:
        r4.m33267a(r3).mo33246a(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0546, code lost:
        r0 = (T) r4.mo33186a(r35, r12, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x054a, code lost:
        if (r1 == null) goto L_0x054e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x054c, code lost:
        r1.f10797a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x054e, code lost:
        r35.m33364a(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0551, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0559, code lost:
        throw new com.alibaba.fastjson.JSONException("syntax error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0711, code lost:
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0830, code lost:
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.JSONToken.m33274a(r10.f10729g));
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:17:0x0032, B:19:0x0037, B:27:0x004c, B:29:0x0052, B:35:0x0061, B:41:0x0070, B:46:0x007c, B:48:0x0086, B:51:0x008d, B:53:0x00a2, B:54:0x00aa, B:55:0x00b3, B:59:0x00b9), top: B:508:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0708 A[Catch: all -> 0x0839, TryCatch #8 {all -> 0x0839, blocks: (B:334:0x05a4, B:336:0x05b3, B:341:0x05bc, B:346:0x05c5, B:351:0x05ce, B:357:0x05dc, B:358:0x05e7, B:359:0x05f2, B:360:0x05fa, B:361:0x0601, B:365:0x0614, B:370:0x061e, B:375:0x0627, B:380:0x0630, B:385:0x0639, B:386:0x0640, B:388:0x0644, B:390:0x0648, B:391:0x064d, B:392:0x0656, B:394:0x065a, B:396:0x065e, B:397:0x0662, B:398:0x066b, B:400:0x066f, B:402:0x0673, B:403:0x0679, B:404:0x0683, B:406:0x0687, B:408:0x068b, B:409:0x068f, B:411:0x0698, B:412:0x06b0, B:413:0x06b1, B:414:0x06b6, B:418:0x06ca, B:420:0x06e6, B:422:0x06ec, B:424:0x06f7, B:426:0x06fd, B:429:0x0708, B:431:0x070e, B:486:0x07fc, B:488:0x0802, B:492:0x0814, B:493:0x0830, B:494:0x0831, B:495:0x0838), top: B:519:0x05a4, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0843  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <T> T m33265b(com.alibaba.fastjson.parser.DefaultJSONParser r35, java.lang.reflect.Type r36, java.lang.Object r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 2126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JavaBeanDeserializer.m33265b(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    protected FieldDeserializer m33273a(long j) {
        int i = 0;
        while (true) {
            FieldDeserializer[] dVarArr = this.f10774d;
            if (i >= dVarArr.length) {
                return null;
            }
            FieldDeserializer dVar = dVarArr[i];
            if (dVar.f10687b.f10642l == j) {
                return dVar;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FieldDeserializer m33267a(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        if (this.f10772b.f10786h) {
            while (true) {
                FieldDeserializer[] dVarArr = this.f10774d;
                if (i >= dVarArr.length) {
                    return null;
                }
                FieldDeserializer dVar = dVarArr[i];
                if (dVar.f10687b.f10631a.equalsIgnoreCase(str)) {
                    return dVar;
                }
                i++;
            }
        } else {
            int length = this.f10774d.length - 1;
            while (i <= length) {
                int i2 = (i + length) >>> 1;
                int compareTo = this.f10774d[i2].f10687b.f10631a.compareTo(str);
                if (compareTo < 0) {
                    i = i2 + 1;
                } else if (compareTo <= 0) {
                    return this.f10774d[i2];
                } else {
                    length = i2 - 1;
                }
            }
            Map<String, FieldDeserializer> map = this.f10775e;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
    }

    /* renamed from: a */
    private boolean m33271a(DefaultJSONParser bVar, String str, Object obj, Type type, Map<String, Object> map) {
        Field[] declaredFields;
        boolean z;
        JSONLexer dVar = bVar.f10696c;
        FieldDeserializer a = m33267a(str);
        if (a == null) {
            long c = TypeUtils.m33427c(str);
            if (this.f10777g == null) {
                long[] jArr = new long[this.f10774d.length];
                int i = 0;
                while (true) {
                    FieldDeserializer[] dVarArr = this.f10774d;
                    if (i >= dVarArr.length) {
                        break;
                    }
                    jArr[i] = TypeUtils.m33427c(dVarArr[i].f10687b.f10631a);
                    i++;
                }
                Arrays.sort(jArr);
                this.f10777g = jArr;
            }
            int binarySearch = Arrays.binarySearch(this.f10777g, c);
            if (binarySearch < 0) {
                z = str.startsWith("is");
                if (z) {
                    binarySearch = Arrays.binarySearch(this.f10777g, TypeUtils.m33427c(str.substring(2)));
                }
            } else {
                z = false;
            }
            if (binarySearch >= 0) {
                if (this.f10778h == null) {
                    int[] iArr = new int[this.f10777g.length];
                    Arrays.fill(iArr, -1);
                    int i2 = 0;
                    while (true) {
                        FieldDeserializer[] dVarArr2 = this.f10774d;
                        if (i2 >= dVarArr2.length) {
                            break;
                        }
                        int binarySearch2 = Arrays.binarySearch(this.f10777g, TypeUtils.m33427c(dVarArr2[i2].f10687b.f10631a));
                        if (binarySearch2 >= 0) {
                            iArr[binarySearch2] = i2;
                        }
                        i2++;
                    }
                    this.f10778h = iArr;
                }
                int i3 = this.f10778h[binarySearch];
                if (i3 != -1) {
                    a = this.f10774d[i3];
                    Class<?> cls = a.f10687b.f10636f;
                    if (!(!z || cls == Boolean.TYPE || cls == Boolean.class)) {
                        a = null;
                    }
                }
            }
        }
        int i4 = Feature.SupportNonPublicField.mask;
        if (a == null && !((bVar.f10696c.f10731i & i4) == 0 && (i4 & this.f10772b.f10790l) == 0)) {
            if (this.f10776f == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> cls2 = this.f10771a; cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                    for (Field field : cls2.getDeclaredFields()) {
                        String name = field.getName();
                        if (m33267a(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                concurrentHashMap.put(name, field);
                            }
                        }
                    }
                }
                this.f10776f = concurrentHashMap;
            }
            Object obj2 = this.f10776f.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    a = (FieldDeserializer) obj2;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    a = new DefaultFieldDeserializer(bVar.f10695b, this.f10771a, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0));
                    this.f10776f.put(str, a);
                }
            }
        }
        if (a == null) {
            m33272a(bVar, obj, str);
            return false;
        }
        dVar.m33331a(':');
        a.mo33247a(bVar, obj, type, map);
        return true;
    }

    /* renamed from: a */
    void m33272a(DefaultJSONParser bVar, Object obj, String str) {
        Object obj2;
        JSONLexer dVar = bVar.f10696c;
        if ((bVar.f10696c.f10731i & Feature.IgnoreNotMatch.mask) != 0) {
            dVar.m33331a(':');
            Type type = null;
            List<ExtraTypeProvider> list = bVar.f10699i;
            if (list != null) {
                for (ExtraTypeProvider cVar : list) {
                    type = cVar.m33375a(obj, str);
                }
            }
            if (type == null) {
                obj2 = bVar.m33336h();
            } else {
                obj2 = bVar.m33358a(type);
            }
            if (obj instanceof ExtraProcessable) {
                ((ExtraProcessable) obj).m33377a(str, obj2);
                return;
            }
            List<ExtraProcessor> list2 = bVar.f10700j;
            if (list2 != null) {
                for (ExtraProcessor bVar2 : list2) {
                    bVar2.m33376a(obj, str, obj2);
                }
                return;
            }
            return;
        }
        throw new JSONException("setter not found, class " + this.f10771a.getName() + ", property " + str);
    }

    /* renamed from: a */
    public Object m33266a(Map<String, Object> map, ParserConfig lVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        if (this.f10772b.f10781c == null) {
            Object a = m33270a((DefaultJSONParser) null, this.f10771a);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                FieldDeserializer a2 = m33267a(entry.getKey());
                if (a2 != null) {
                    Object value = entry.getValue();
                    Method method = a2.f10687b.f10632b;
                    if (method != null) {
                        method.invoke(a, TypeUtils.m33445a(value, method.getGenericParameterTypes()[0], lVar));
                    } else {
                        Field field = a2.f10687b.f10633c;
                        Type type = a2.f10687b.f10637g;
                        String str = a2.f10687b.f10641k;
                        if (str == null || type != Date.class || !(value instanceof String)) {
                            obj = TypeUtils.m33445a(value, type, lVar);
                        } else {
                            try {
                                obj = new SimpleDateFormat(str).parse((String) value);
                            } catch (ParseException unused) {
                                obj = null;
                            }
                        }
                        field.set(a, obj);
                    }
                }
            }
            return a;
        }
        FieldInfo[] aVarArr = this.f10772b.f10783e;
        int length = aVarArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            FieldInfo aVar = aVarArr[i];
            Object obj2 = map.get(aVar.f10631a);
            if (obj2 == null) {
                obj2 = TypeUtils.m33429c(aVar.f10636f);
            }
            objArr[i] = obj2;
        }
        if (this.f10772b.f10781c == null) {
            return null;
        }
        try {
            return this.f10772b.f10781c.newInstance(objArr);
        } catch (Exception e) {
            throw new JSONException("create instance error, " + this.f10772b.f10781c.toGenericString(), e);
        }
    }

    /* renamed from: a */
    protected JavaBeanDeserializer m33268a(ParserConfig lVar, JavaBeanInfo gVar, String str) {
        if (gVar.f10785g == null) {
            return null;
        }
        for (Class<?> cls : gVar.f10785g.seeAlso()) {
            ObjectDeserializer a = lVar.m33251a((Type) cls);
            if (a instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer fVar = (JavaBeanDeserializer) a;
                JavaBeanInfo gVar2 = fVar.f10772b;
                if (gVar2.f10788j.equals(str)) {
                    return fVar;
                }
                JavaBeanDeserializer a2 = m33268a(lVar, gVar2, str);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
