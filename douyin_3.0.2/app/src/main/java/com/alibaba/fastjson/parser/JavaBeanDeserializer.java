package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.p082a.FieldInfo;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.p083a.ExtraProcessable;
import com.alibaba.fastjson.parser.p083a.ExtraProcessor;
import com.alibaba.fastjson.parser.p083a.ExtraTypeProvider;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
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
    protected final Class<?> f9241a;

    /* renamed from: b */
    public final JavaBeanInfo f9242b;

    /* renamed from: c */
    private final FieldDeserializer[] f9243c;

    /* renamed from: d */
    private final FieldDeserializer[] f9244d;

    /* renamed from: e */
    private final Map<String, FieldDeserializer> f9245e;

    /* renamed from: f */
    private ConcurrentMap<String, Object> f9246f;

    /* renamed from: g */
    private transient long[] f9247g;

    /* renamed from: h */
    private transient int[] f9248h;

    public JavaBeanDeserializer(ParserConfig lVar, Class<?> cls, Type type) {
        this(lVar, cls, type, JavaBeanInfo.m29420a(cls, cls.getModifiers(), type, false, true, true, true, lVar.f9276d));
    }

    public JavaBeanDeserializer(ParserConfig lVar, Class<?> cls, Type type, JavaBeanInfo gVar) {
        String[] strArr;
        this.f9241a = cls;
        this.f9242b = gVar;
        this.f9244d = new FieldDeserializer[gVar.f9254f.length];
        int length = gVar.f9254f.length;
        HashMap hashMap = null;
        int i = 0;
        while (i < length) {
            FieldInfo aVar = gVar.f9254f[i];
            FieldDeserializer a = lVar.m29412a(lVar, cls, aVar);
            this.f9244d[i] = a;
            HashMap hashMap2 = hashMap;
            for (String str : aVar.f9113m) {
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                }
                hashMap2.put(str, a);
            }
            i++;
            hashMap = hashMap2;
        }
        this.f9245e = hashMap;
        this.f9243c = new FieldDeserializer[gVar.f9253e.length];
        int length2 = gVar.f9253e.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.f9243c[i2] = m29423a(gVar.f9253e[i2].f9101a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Object m29426a(DefaultJSONParser bVar, Type type) {
        Object obj;
        FieldInfo[] aVarArr;
        if ((type instanceof Class) && this.f9241a.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject((bVar.f9166c.f9201i & Feature.OrderedField.mask) != 0));
        } else if (this.f9242b.f9249a == null && this.f9242b.f9252d == null) {
            return null;
        } else {
            if (this.f9242b.f9252d != null && this.f9242b.f9250b > 0) {
                return null;
            }
            try {
                Constructor<?> constructor = this.f9242b.f9249a;
                if (this.f9242b.f9250b != 0) {
                    obj = constructor.newInstance(bVar.f9167d.f9267a);
                } else if (constructor != null) {
                    obj = constructor.newInstance(new Object[0]);
                } else {
                    obj = this.f9242b.f9252d.invoke(null, new Object[0]);
                }
                if (!(bVar == null || (bVar.f9166c.f9201i & Feature.InitStringFieldAsEmpty.mask) == 0)) {
                    for (FieldInfo aVar : this.f9242b.f9253e) {
                        if (aVar.f9106f == String.class) {
                            aVar.m29619a(obj, "");
                        }
                    }
                }
                return obj;
            } catch (Exception e) {
                throw new JSONException("create instance error, class " + this.f9241a.getName(), e);
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        return (T) m29421b(bVar, type, obj, null);
    }

    /* renamed from: a */
    private <T> T m29425a(DefaultJSONParser bVar, Type type, Object obj, Object obj2) {
        Enum r8;
        String str;
        JSONLexer dVar = bVar.f9166c;
        T t = (T) m29426a(bVar, type);
        int length = this.f9244d.length;
        int i = 0;
        while (i < length) {
            char c = i == length + (-1) ? ']' : ',';
            FieldDeserializer dVar2 = this.f9244d[i];
            FieldInfo aVar = dVar2.f9157b;
            Class<?> cls = aVar.f9106f;
            try {
                if (cls == Integer.TYPE) {
                    int s = (int) dVar.m29434s();
                    if (aVar.f9104d) {
                        aVar.f9103c.setInt(t, s);
                    } else {
                        dVar2.mo29402a(t, new Integer(s));
                    }
                    if (dVar.f9202j == ',') {
                        int i2 = dVar.f9203k + 1;
                        dVar.f9203k = i2;
                        dVar.f9202j = i2 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i2);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i3 = dVar.f9203k + 1;
                        dVar.f9203k = i3;
                        dVar.f9202j = i3 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i3);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else if (cls == String.class) {
                    if (dVar.f9202j == '\"') {
                        str = dVar.m29470b(Typography.quote);
                    } else if (dVar.f9202j != 'n' || !dVar.f9215w.startsWith("null", dVar.f9203k)) {
                        throw new JSONException("not match string. feild : " + obj);
                    } else {
                        dVar.f9203k += 4;
                        dVar.f9202j = dVar.f9203k >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(dVar.f9203k);
                        str = null;
                    }
                    if (aVar.f9104d) {
                        aVar.f9103c.set(t, str);
                    } else {
                        dVar2.mo29402a(t, str);
                    }
                    if (dVar.f9202j == ',') {
                        int i4 = dVar.f9203k + 1;
                        dVar.f9203k = i4;
                        dVar.f9202j = i4 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i4);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i5 = dVar.f9203k + 1;
                        dVar.f9203k = i5;
                        dVar.f9202j = i5 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i5);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else if (cls == Long.TYPE) {
                    long s2 = dVar.m29434s();
                    if (aVar.f9104d) {
                        aVar.f9103c.setLong(t, s2);
                    } else {
                        dVar2.mo29402a(t, new Long(s2));
                    }
                    if (dVar.f9202j == ',') {
                        int i6 = dVar.f9203k + 1;
                        dVar.f9203k = i6;
                        dVar.f9202j = i6 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i6);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i7 = dVar.f9203k + 1;
                        dVar.f9203k = i7;
                        dVar.f9202j = i7 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i7);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else if (cls == Boolean.TYPE) {
                    boolean q = dVar.m29436q();
                    if (aVar.f9104d) {
                        aVar.f9103c.setBoolean(t, q);
                    } else {
                        dVar2.mo29402a(t, Boolean.valueOf(q));
                    }
                    if (dVar.f9202j == ',') {
                        int i8 = dVar.f9203k + 1;
                        dVar.f9203k = i8;
                        dVar.f9202j = i8 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i8);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i9 = dVar.f9203k + 1;
                        dVar.f9203k = i9;
                        dVar.f9202j = i9 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i9);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else if (cls.isEnum()) {
                    char c2 = dVar.f9202j;
                    if (c2 == '\"') {
                        String a = dVar.m29477a(bVar.f9164a);
                        r8 = a == null ? null : Enum.valueOf(cls, a);
                    } else if (c2 < '0' || c2 > '9') {
                        throw new JSONException("illegal enum." + dVar.m29453h());
                    } else {
                        r8 = ((EnumDeserializer) ((DefaultFieldDeserializer) dVar2).m29534a(bVar.f9165b)).f9182b[(int) dVar.m29434s()];
                    }
                    dVar2.mo29402a(t, r8);
                    if (dVar.f9202j == ',') {
                        int i10 = dVar.f9203k + 1;
                        dVar.f9203k = i10;
                        dVar.f9202j = i10 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i10);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i11 = dVar.f9203k + 1;
                        dVar.f9203k = i11;
                        dVar.f9202j = i11 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i11);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else if (cls == Date.class && dVar.f9202j == '1') {
                    dVar2.mo29402a(t, new Date(dVar.m29434s()));
                    if (dVar.f9202j == ',') {
                        int i12 = dVar.f9203k + 1;
                        dVar.f9203k = i12;
                        dVar.f9202j = i12 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i12);
                        dVar.f9199g = 16;
                    } else if (dVar.f9202j == ']') {
                        int i13 = dVar.f9203k + 1;
                        dVar.f9203k = i13;
                        dVar.f9202j = i13 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i13);
                        dVar.f9199g = 15;
                    } else {
                        dVar.m29459e();
                    }
                } else {
                    if (dVar.f9202j == '[') {
                        int i14 = dVar.f9203k + 1;
                        dVar.f9203k = i14;
                        dVar.f9202j = i14 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i14);
                        dVar.f9199g = 14;
                    } else if (dVar.f9202j == '{') {
                        int i15 = dVar.f9203k + 1;
                        dVar.f9203k = i15;
                        dVar.f9202j = i15 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i15);
                        dVar.f9199g = 12;
                    } else {
                        dVar.m29459e();
                    }
                    dVar2.mo29403a(bVar, t, aVar.f9107g, null);
                    if (c == ']') {
                        if (dVar.f9199g != 15) {
                            throw new JSONException("syntax error");
                        }
                    } else if (c == ',' && dVar.f9199g != 16) {
                        throw new JSONException("syntax error");
                    }
                }
                i++;
            } catch (IllegalAccessException e) {
                throw new JSONException("set " + aVar.f9101a + IjkMediaPlayer.AbstractC6581e.f34281n, e);
            }
        }
        if (dVar.f9202j == ',') {
            int i16 = dVar.f9203k + 1;
            dVar.f9203k = i16;
            dVar.f9202j = i16 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i16);
            dVar.f9199g = 16;
        } else {
            dVar.m29459e();
        }
        return t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x040c, code lost:
        r10.m29487a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0412, code lost:
        if (r10.f9199g != 4) goto L_0x0494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0414, code lost:
        r0 = r10.m29443m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x041e, code lost:
        if ("@".equals(r0) == false) goto L_0x0424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0422, code lost:
        r6 = (T) r14.f9267a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x042a, code lost:
        if ("..".equals(r0) == false) goto L_0x0441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x042c, code lost:
        r1 = r14.f9268b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0430, code lost:
        if (r1.f9267a == null) goto L_0x0435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0432, code lost:
        r6 = (T) r1.f9267a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0435, code lost:
        r35.m29521a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1310a(r1, r0));
        r35.f9168h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0447, code lost:
        if ("$".equals(r0) == false) goto L_0x0464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0449, code lost:
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x044c, code lost:
        if (r1.f9268b == null) goto L_0x0451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x044e, code lost:
        r1 = r1.f9268b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0453, code lost:
        if (r1.f9267a == null) goto L_0x0458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0455, code lost:
        r6 = (T) r1.f9267a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0458, code lost:
        r35.m29521a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1310a(r1, r0));
        r35.f9168h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0464, code lost:
        r35.m29521a(new com.alibaba.fastjson.parser.DefaultJSONParser.C1310a(r14, r0));
        r35.f9168h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x046f, code lost:
        r10.m29468b(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0476, code lost:
        if (r10.f9199g != 13) goto L_0x048a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0478, code lost:
        r10.m29468b(16);
        r35.m29519a(r14, r6, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0482, code lost:
        if (r20 == null) goto L_0x0486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0484, code lost:
        r20.f9267a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0486, code lost:
        r35.m29520a(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0489, code lost:
        return (T) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0493, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04b0, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref, " + com.alibaba.fastjson.parser.JSONToken.m29430a(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x04b9, code lost:
        if (r3.equals(r15) == false) goto L_0x04bb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04bd, code lost:
        if (com.alibaba.fastjson.JSON.DEFAULT_TYPE_KEY == r15) goto L_0x04bf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04bf, code lost:
        r10.m29487a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04c7, code lost:
        if (r10.f9199g != 4) goto L_0x0552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x04c9, code lost:
        r2 = r10.m29443m();
        r10.m29468b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04d4, code lost:
        if ((r36 instanceof java.lang.Class) == false) goto L_0x04fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x04e1, code lost:
        if (r2.equals(((java.lang.Class) r36).getName()) == false) goto L_0x04fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x04e7, code lost:
        if (r10.f9199g != 13) goto L_0x04f4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x04e9, code lost:
        r10.m29459e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x04fe, code lost:
        r4 = m29424a(r35.f9165b, r34.f9242b, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0506, code lost:
        if (r4 != null) goto L_0x0530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0508, code lost:
        r12 = r35.f9165b.m29408a(r2, r34.f9241a, r10.f9201i);
        r0 = com.alibaba.fastjson.p082a.TypeUtils.m29582c(r36);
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
        r4 = r35.f9165b.m29407a((java.lang.reflect.Type) r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0530, code lost:
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0533, code lost:
        if ((r4 instanceof com.alibaba.fastjson.parser.JavaBeanDeserializer) == false) goto L_0x0546;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0535, code lost:
        r4 = (com.alibaba.fastjson.parser.JavaBeanDeserializer) r4;
        r0 = (T) r4.m29421b(r35, r12, r37, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x053c, code lost:
        if (r3 == null) goto L_0x054a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x053e, code lost:
        r4.m29423a(r3).mo29402a(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0546, code lost:
        r0 = (T) r4.mo29342a(r35, r12, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x054a, code lost:
        if (r1 == null) goto L_0x054e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x054c, code lost:
        r1.f9267a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x054e, code lost:
        r35.m29520a(r14);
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
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.JSONToken.m29430a(r10.f9199g));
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
    private <T> T m29421b(com.alibaba.fastjson.parser.DefaultJSONParser r35, java.lang.reflect.Type r36, java.lang.Object r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 2126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JavaBeanDeserializer.m29421b(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    protected FieldDeserializer m29429a(long j) {
        int i = 0;
        while (true) {
            FieldDeserializer[] dVarArr = this.f9244d;
            if (i >= dVarArr.length) {
                return null;
            }
            FieldDeserializer dVar = dVarArr[i];
            if (dVar.f9157b.f9112l == j) {
                return dVar;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FieldDeserializer m29423a(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        if (this.f9242b.f9256h) {
            while (true) {
                FieldDeserializer[] dVarArr = this.f9244d;
                if (i >= dVarArr.length) {
                    return null;
                }
                FieldDeserializer dVar = dVarArr[i];
                if (dVar.f9157b.f9101a.equalsIgnoreCase(str)) {
                    return dVar;
                }
                i++;
            }
        } else {
            int length = this.f9244d.length - 1;
            while (i <= length) {
                int i2 = (i + length) >>> 1;
                int compareTo = this.f9244d[i2].f9157b.f9101a.compareTo(str);
                if (compareTo < 0) {
                    i = i2 + 1;
                } else if (compareTo <= 0) {
                    return this.f9244d[i2];
                } else {
                    length = i2 - 1;
                }
            }
            Map<String, FieldDeserializer> map = this.f9245e;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
    }

    /* renamed from: a */
    private boolean m29427a(DefaultJSONParser bVar, String str, Object obj, Type type, Map<String, Object> map) {
        Field[] declaredFields;
        boolean z;
        JSONLexer dVar = bVar.f9166c;
        FieldDeserializer a = m29423a(str);
        if (a == null) {
            long c = TypeUtils.m29583c(str);
            if (this.f9247g == null) {
                long[] jArr = new long[this.f9244d.length];
                int i = 0;
                while (true) {
                    FieldDeserializer[] dVarArr = this.f9244d;
                    if (i >= dVarArr.length) {
                        break;
                    }
                    jArr[i] = TypeUtils.m29583c(dVarArr[i].f9157b.f9101a);
                    i++;
                }
                Arrays.sort(jArr);
                this.f9247g = jArr;
            }
            int binarySearch = Arrays.binarySearch(this.f9247g, c);
            if (binarySearch < 0) {
                z = str.startsWith("is");
                if (z) {
                    binarySearch = Arrays.binarySearch(this.f9247g, TypeUtils.m29583c(str.substring(2)));
                }
            } else {
                z = false;
            }
            if (binarySearch >= 0) {
                if (this.f9248h == null) {
                    int[] iArr = new int[this.f9247g.length];
                    Arrays.fill(iArr, -1);
                    int i2 = 0;
                    while (true) {
                        FieldDeserializer[] dVarArr2 = this.f9244d;
                        if (i2 >= dVarArr2.length) {
                            break;
                        }
                        int binarySearch2 = Arrays.binarySearch(this.f9247g, TypeUtils.m29583c(dVarArr2[i2].f9157b.f9101a));
                        if (binarySearch2 >= 0) {
                            iArr[binarySearch2] = i2;
                        }
                        i2++;
                    }
                    this.f9248h = iArr;
                }
                int i3 = this.f9248h[binarySearch];
                if (i3 != -1) {
                    a = this.f9244d[i3];
                    Class<?> cls = a.f9157b.f9106f;
                    if (!(!z || cls == Boolean.TYPE || cls == Boolean.class)) {
                        a = null;
                    }
                }
            }
        }
        int i4 = Feature.SupportNonPublicField.mask;
        if (a == null && !((bVar.f9166c.f9201i & i4) == 0 && (i4 & this.f9242b.f9260l) == 0)) {
            if (this.f9246f == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> cls2 = this.f9241a; cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                    for (Field field : cls2.getDeclaredFields()) {
                        String name = field.getName();
                        if (m29423a(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                concurrentHashMap.put(name, field);
                            }
                        }
                    }
                }
                this.f9246f = concurrentHashMap;
            }
            Object obj2 = this.f9246f.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    a = (FieldDeserializer) obj2;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    a = new DefaultFieldDeserializer(bVar.f9165b, this.f9241a, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0));
                    this.f9246f.put(str, a);
                }
            }
        }
        if (a == null) {
            m29428a(bVar, obj, str);
            return false;
        }
        dVar.m29487a(':');
        a.mo29403a(bVar, obj, type, map);
        return true;
    }

    /* renamed from: a */
    void m29428a(DefaultJSONParser bVar, Object obj, String str) {
        Object obj2;
        JSONLexer dVar = bVar.f9166c;
        if ((bVar.f9166c.f9201i & Feature.IgnoreNotMatch.mask) != 0) {
            dVar.m29487a(':');
            Type type = null;
            List<ExtraTypeProvider> list = bVar.f9169i;
            if (list != null) {
                for (ExtraTypeProvider cVar : list) {
                    type = cVar.m29531a(obj, str);
                }
            }
            if (type == null) {
                obj2 = bVar.m29492h();
            } else {
                obj2 = bVar.m29514a(type);
            }
            if (obj instanceof ExtraProcessable) {
                ((ExtraProcessable) obj).m29533a(str, obj2);
                return;
            }
            List<ExtraProcessor> list2 = bVar.f9170j;
            if (list2 != null) {
                for (ExtraProcessor bVar2 : list2) {
                    bVar2.m29532a(obj, str, obj2);
                }
                return;
            }
            return;
        }
        throw new JSONException("setter not found, class " + this.f9241a.getName() + ", property " + str);
    }

    /* renamed from: a */
    public Object m29422a(Map<String, Object> map, ParserConfig lVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        if (this.f9242b.f9251c == null) {
            Object a = m29426a((DefaultJSONParser) null, this.f9241a);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                FieldDeserializer a2 = m29423a(entry.getKey());
                if (a2 != null) {
                    Object value = entry.getValue();
                    Method method = a2.f9157b.f9102b;
                    if (method != null) {
                        method.invoke(a, TypeUtils.m29601a(value, method.getGenericParameterTypes()[0], lVar));
                    } else {
                        Field field = a2.f9157b.f9103c;
                        Type type = a2.f9157b.f9107g;
                        String str = a2.f9157b.f9111k;
                        if (str == null || type != Date.class || !(value instanceof String)) {
                            obj = TypeUtils.m29601a(value, type, lVar);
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
        FieldInfo[] aVarArr = this.f9242b.f9253e;
        int length = aVarArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            FieldInfo aVar = aVarArr[i];
            Object obj2 = map.get(aVar.f9101a);
            if (obj2 == null) {
                obj2 = TypeUtils.m29585c(aVar.f9106f);
            }
            objArr[i] = obj2;
        }
        if (this.f9242b.f9251c == null) {
            return null;
        }
        try {
            return this.f9242b.f9251c.newInstance(objArr);
        } catch (Exception e) {
            throw new JSONException("create instance error, " + this.f9242b.f9251c.toGenericString(), e);
        }
    }

    /* renamed from: a */
    protected JavaBeanDeserializer m29424a(ParserConfig lVar, JavaBeanInfo gVar, String str) {
        if (gVar.f9255g == null) {
            return null;
        }
        for (Class<?> cls : gVar.f9255g.seeAlso()) {
            ObjectDeserializer a = lVar.m29407a((Type) cls);
            if (a instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer fVar = (JavaBeanDeserializer) a;
                JavaBeanInfo gVar2 = fVar.f9242b;
                if (gVar2.f9258j.equals(str)) {
                    return fVar;
                }
                JavaBeanDeserializer a2 = m29424a(lVar, gVar2, str);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
