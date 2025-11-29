package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.h.a;
import com.alibaba.fastjson.parser.p.b;
import com.alibaba.fastjson.parser.p.c;
import com.alibaba.fastjson.parser.p.d;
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

/* compiled from: JavaBeanDeserializer.java */
/* loaded from: classes.dex */
public class f implements com.alibaba.fastjson.parser.p.f {

    /* renamed from: a  reason: collision with root package name */
    private final d[] f2956a;

    /* renamed from: b  reason: collision with root package name */
    private final d[] f2957b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, d> f2958c;

    /* renamed from: d  reason: collision with root package name */
    protected final Class<?> f2959d;
    public final g e;
    private ConcurrentMap<String, Object> f;
    private transient long[] g;
    private transient int[] h;

    public f(l lVar, Class<?> cls, Type type) {
        this(lVar, cls, type, g.a(cls, cls.getModifiers(), type, false, true, true, true, lVar.f2973d));
    }

    private <T> T b(b bVar, Type type, Object obj, Object obj2) {
        Enum r8;
        String str;
        d dVar = bVar.s0;
        T t = (T) a(bVar, type);
        int length = this.f2957b.length;
        int i = 0;
        while (i < length) {
            char c2 = i == length + (-1) ? ']' : ',';
            d dVar2 = this.f2957b[i];
            a aVar = dVar2.f2979a;
            Class<?> cls = aVar.u0;
            try {
                if (cls == Integer.TYPE) {
                    int n = (int) dVar.n();
                    if (aVar.r0) {
                        aVar.q0.setInt(t, n);
                    } else {
                        dVar2.a(t, new Integer(n));
                    }
                    if (dVar.f2951d == ',') {
                        int i2 = dVar.e + 1;
                        dVar.e = i2;
                        dVar.f2951d = i2 >= dVar.r ? d.v : dVar.q.charAt(i2);
                        dVar.f2948a = 16;
                    } else if (dVar.f2951d == ']') {
                        int i3 = dVar.e + 1;
                        dVar.e = i3;
                        dVar.f2951d = i3 >= dVar.r ? d.v : dVar.q.charAt(i3);
                        dVar.f2948a = 15;
                    } else {
                        dVar.k();
                    }
                } else if (cls == String.class) {
                    if (dVar.f2951d == '\"') {
                        str = dVar.b(Typography.quote);
                    } else if (dVar.f2951d != 'n' || !dVar.q.startsWith("null", dVar.e)) {
                        throw new JSONException("not match string. feild : " + obj);
                    } else {
                        dVar.e += 4;
                        dVar.f2951d = dVar.e >= dVar.r ? d.v : dVar.q.charAt(dVar.e);
                        str = null;
                    }
                    if (aVar.r0) {
                        aVar.q0.set(t, str);
                    } else {
                        dVar2.a(t, str);
                    }
                    if (dVar.f2951d == ',') {
                        int i4 = dVar.e + 1;
                        dVar.e = i4;
                        dVar.f2951d = i4 >= dVar.r ? d.v : dVar.q.charAt(i4);
                        dVar.f2948a = 16;
                    } else if (dVar.f2951d == ']') {
                        int i5 = dVar.e + 1;
                        dVar.e = i5;
                        dVar.f2951d = i5 >= dVar.r ? d.v : dVar.q.charAt(i5);
                        dVar.f2948a = 15;
                    } else {
                        dVar.k();
                    }
                } else {
                    if (cls == Long.TYPE) {
                        long n2 = dVar.n();
                        if (aVar.r0) {
                            aVar.q0.setLong(t, n2);
                        } else {
                            dVar2.a(t, new Long(n2));
                        }
                        if (dVar.f2951d == ',') {
                            int i6 = dVar.e + 1;
                            dVar.e = i6;
                            dVar.f2951d = i6 >= dVar.r ? d.v : dVar.q.charAt(i6);
                            dVar.f2948a = 16;
                        } else if (dVar.f2951d == ']') {
                            int i7 = dVar.e + 1;
                            dVar.e = i7;
                            dVar.f2951d = i7 >= dVar.r ? d.v : dVar.q.charAt(i7);
                            dVar.f2948a = 15;
                        } else {
                            dVar.k();
                        }
                    } else if (cls == Boolean.TYPE) {
                        boolean m = dVar.m();
                        if (aVar.r0) {
                            aVar.q0.setBoolean(t, m);
                        } else {
                            dVar2.a(t, Boolean.valueOf(m));
                        }
                        if (dVar.f2951d == ',') {
                            int i8 = dVar.e + 1;
                            dVar.e = i8;
                            dVar.f2951d = i8 >= dVar.r ? d.v : dVar.q.charAt(i8);
                            dVar.f2948a = 16;
                        } else if (dVar.f2951d == ']') {
                            int i9 = dVar.e + 1;
                            dVar.e = i9;
                            dVar.f2951d = i9 >= dVar.r ? d.v : dVar.q.charAt(i9);
                            dVar.f2948a = 15;
                        } else {
                            dVar.k();
                        }
                    } else if (cls.isEnum()) {
                        char c3 = dVar.f2951d;
                        if (c3 == '\"') {
                            String a2 = dVar.a(bVar.o0);
                            r8 = a2 == null ? null : Enum.valueOf(cls, a2);
                        } else if (c3 < '0' || c3 > '9') {
                            throw new JSONException("illegal enum." + dVar.d());
                        } else {
                            r8 = ((c) ((a) dVar2).a(bVar.p0)).f2946c[(int) dVar.n()];
                        }
                        dVar2.a(t, r8);
                        if (dVar.f2951d == ',') {
                            int i10 = dVar.e + 1;
                            dVar.e = i10;
                            dVar.f2951d = i10 >= dVar.r ? d.v : dVar.q.charAt(i10);
                            dVar.f2948a = 16;
                        } else if (dVar.f2951d == ']') {
                            int i11 = dVar.e + 1;
                            dVar.e = i11;
                            dVar.f2951d = i11 >= dVar.r ? d.v : dVar.q.charAt(i11);
                            dVar.f2948a = 15;
                        } else {
                            dVar.k();
                        }
                    } else if (cls == Date.class && dVar.f2951d == '1') {
                        dVar2.a(t, new Date(dVar.n()));
                        if (dVar.f2951d == ',') {
                            int i12 = dVar.e + 1;
                            dVar.e = i12;
                            dVar.f2951d = i12 >= dVar.r ? d.v : dVar.q.charAt(i12);
                            dVar.f2948a = 16;
                        } else if (dVar.f2951d == ']') {
                            int i13 = dVar.e + 1;
                            dVar.e = i13;
                            dVar.f2951d = i13 >= dVar.r ? d.v : dVar.q.charAt(i13);
                            dVar.f2948a = 15;
                        } else {
                            dVar.k();
                        }
                    } else {
                        if (dVar.f2951d == '[') {
                            int i14 = dVar.e + 1;
                            dVar.e = i14;
                            dVar.f2951d = i14 >= dVar.r ? d.v : dVar.q.charAt(i14);
                            dVar.f2948a = 14;
                        } else if (dVar.f2951d == '{') {
                            int i15 = dVar.e + 1;
                            dVar.e = i15;
                            dVar.f2951d = i15 >= dVar.r ? d.v : dVar.q.charAt(i15);
                            dVar.f2948a = 12;
                        } else {
                            dVar.k();
                        }
                        dVar2.a(bVar, t, aVar.v0, null);
                        if (c2 == ']') {
                            if (dVar.f2948a != 15) {
                                throw new JSONException("syntax error");
                            }
                        } else if (c2 == ',' && dVar.f2948a != 16) {
                            throw new JSONException("syntax error");
                        }
                    }
                    i++;
                }
                i++;
            } catch (IllegalAccessException e) {
                throw new JSONException("set " + aVar.o0 + IjkMediaPlayer.f.m, e);
            }
        }
        if (dVar.f2951d == ',') {
            int i16 = dVar.e + 1;
            dVar.e = i16;
            dVar.f2951d = i16 >= dVar.r ? d.v : dVar.q.charAt(i16);
            dVar.f2948a = 16;
        } else {
            dVar.k();
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object a(b bVar, Type type) {
        Object obj;
        a[] aVarArr;
        if (!(type instanceof Class) || !this.f2959d.isInterface()) {
            g gVar = this.e;
            if (gVar.f2960a == null && gVar.f2963d == null) {
                return null;
            }
            g gVar2 = this.e;
            if (gVar2.f2963d != null && gVar2.f2961b > 0) {
                return null;
            }
            try {
                Constructor<?> constructor = this.e.f2960a;
                if (this.e.f2961b != 0) {
                    obj = constructor.newInstance(bVar.t0.f2966a);
                } else if (constructor != null) {
                    obj = constructor.newInstance(new Object[0]);
                } else {
                    obj = this.e.f2963d.invoke(null, new Object[0]);
                }
                if (!(bVar == null || (bVar.s0.f2950c & Feature.InitStringFieldAsEmpty.mask) == 0)) {
                    for (a aVar : this.e.e) {
                        if (aVar.u0 == String.class) {
                            aVar.a(obj, "");
                        }
                    }
                }
                return obj;
            } catch (Exception e) {
                throw new JSONException("create instance error, class " + this.f2959d.getName(), e);
            }
        } else {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject((bVar.s0.f2950c & Feature.OrderedField.mask) != 0));
        }
    }

    public f(l lVar, Class<?> cls, Type type, g gVar) {
        String[] strArr;
        this.f2959d = cls;
        this.e = gVar;
        a[] aVarArr = gVar.f;
        this.f2957b = new d[aVarArr.length];
        int length = aVarArr.length;
        HashMap hashMap = null;
        int i = 0;
        while (i < length) {
            a aVar = gVar.f[i];
            d a2 = lVar.a(lVar, cls, aVar);
            this.f2957b[i] = a2;
            HashMap hashMap2 = hashMap;
            for (String str : aVar.D0) {
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                }
                hashMap2.put(str, a2);
            }
            i++;
            hashMap = hashMap2;
        }
        this.f2958c = hashMap;
        a[] aVarArr2 = gVar.e;
        this.f2956a = new d[aVarArr2.length];
        int length2 = aVarArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.f2956a[i2] = a(gVar.e[i2].o0);
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        return (T) a(bVar, type, obj, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x02d0, code lost:
        if (r1 == 16) goto L_0x02d2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x02e2, code lost:
        r10.a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02e8, code lost:
        if (r10.f2948a != 4) goto L_0x036a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x02ea, code lost:
        r0 = r10.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x02f4, code lost:
        if ("@".equals(r0) == false) goto L_0x02fa;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x02f8, code lost:
        r6 = (T) r2.f2966a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0300, code lost:
        if ("..".equals(r0) == false) goto L_0x0317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0302, code lost:
        r1 = r2.f2967b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0306, code lost:
        if (r1.f2966a == null) goto L_0x030b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0308, code lost:
        r6 = (T) r1.f2966a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x030b, code lost:
        r35.a(new com.alibaba.fastjson.parser.b.a(r1, r0));
        r35.x0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x031d, code lost:
        if ("$".equals(r0) == false) goto L_0x033a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x031f, code lost:
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0322, code lost:
        if (r1.f2967b == null) goto L_0x0327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0324, code lost:
        r1 = r1.f2967b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0329, code lost:
        if (r1.f2966a == null) goto L_0x032e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x032b, code lost:
        r6 = (T) r1.f2966a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x032e, code lost:
        r35.a(new com.alibaba.fastjson.parser.b.a(r1, r0));
        r35.x0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x033a, code lost:
        r35.a(new com.alibaba.fastjson.parser.b.a(r2, r0));
        r35.x0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0345, code lost:
        r10.b(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x034c, code lost:
        if (r10.f2948a != 13) goto L_0x0360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x034e, code lost:
        r10.b(16);
        r35.a(r2, r6, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0358, code lost:
        if (r20 == null) goto L_0x035c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x035a, code lost:
        r20.f2966a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x035c, code lost:
        r35.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x035f, code lost:
        return (T) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0369, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0386, code lost:
        throw new com.alibaba.fastjson.JSONException("illegal ref, " + com.alibaba.fastjson.parser.e.a(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x038f, code lost:
        if (r3.equals(r15) == false) goto L_0x0391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0393, code lost:
        if (com.alibaba.fastjson.a.DEFAULT_TYPE_KEY == r15) goto L_0x0395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0395, code lost:
        r10.a(':');
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x039d, code lost:
        if (r10.f2948a != 4) goto L_0x0428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x039f, code lost:
        r2 = r10.t();
        r10.b(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x03aa, code lost:
        if ((r36 instanceof java.lang.Class) == false) goto L_0x03d4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x03b7, code lost:
        if (r2.equals(((java.lang.Class) r36).getName()) == false) goto L_0x03d4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x03bd, code lost:
        if (r10.f2948a != 13) goto L_0x03ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x03bf, code lost:
        r10.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x03c2, code lost:
        r13 = r6;
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x03d4, code lost:
        r4 = a(r35.p0, r34.e, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x03dc, code lost:
        if (r4 != null) goto L_0x0406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x03de, code lost:
        r12 = r35.p0.a(r2, r34.f2959d, r10.f2950c);
        r0 = com.alibaba.fastjson.h.d.a(r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x03ec, code lost:
        if (r0 == null) goto L_0x03ff;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x03ee, code lost:
        if (r12 == null) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x03f4, code lost:
        if (r0.isAssignableFrom(r12) == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x03fe, code lost:
        throw new com.alibaba.fastjson.JSONException("type not match");
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x03ff, code lost:
        r4 = r35.p0.a((java.lang.reflect.Type) r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0406, code lost:
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0409, code lost:
        if ((r4 instanceof com.alibaba.fastjson.parser.f) == false) goto L_0x041c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x040b, code lost:
        r4 = (com.alibaba.fastjson.parser.f) r4;
        r0 = (T) r4.a(r35, r12, r37, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0412, code lost:
        if (r3 == null) goto L_0x0420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0414, code lost:
        r4.a(r3).a(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x041c, code lost:
        r0 = (T) r4.a(r35, r12, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0420, code lost:
        if (r1 == null) goto L_0x0424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0422, code lost:
        r1.f2966a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0424, code lost:
        r35.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0427, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x042f, code lost:
        throw new com.alibaba.fastjson.JSONException("syntax error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x06f2, code lost:
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.e.a(r10.f2948a));
     */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0441 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:16:0x0030, B:18:0x0035, B:26:0x004a, B:28:0x0050, B:34:0x005f, B:40:0x006e, B:45:0x007a, B:47:0x0084, B:50:0x008b, B:52:0x00a0, B:53:0x00a8, B:54:0x00b1, B:58:0x00b7), top: B:505:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x058f A[Catch: all -> 0x06fb, TryCatch #9 {all -> 0x06fb, blocks: (B:331:0x0474, B:333:0x0483, B:338:0x048c, B:343:0x0495, B:348:0x049e, B:354:0x04aa, B:355:0x04b2, B:356:0x04ba, B:357:0x04bf, B:359:0x04c4, B:363:0x04d9, B:368:0x04e3, B:373:0x04ec, B:378:0x04f5, B:383:0x04fe, B:384:0x0505, B:386:0x0509, B:388:0x050d, B:389:0x0512, B:390:0x051b, B:392:0x051f, B:394:0x0523, B:395:0x0527, B:396:0x0530, B:398:0x0534, B:400:0x0538, B:401:0x053e, B:402:0x0548, B:404:0x054c, B:406:0x0550, B:407:0x0554, B:409:0x055d, B:410:0x0575, B:411:0x0576, B:412:0x057b, B:416:0x058f, B:418:0x05ab, B:420:0x05b1, B:423:0x05bc, B:425:0x05c2, B:428:0x05ca, B:430:0x05d0, B:485:0x06be, B:487:0x06c4, B:491:0x06d6, B:492:0x06f2, B:493:0x06f3, B:494:0x06fa), top: B:519:0x0474, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x05ca A[Catch: all -> 0x06fb, TryCatch #9 {all -> 0x06fb, blocks: (B:331:0x0474, B:333:0x0483, B:338:0x048c, B:343:0x0495, B:348:0x049e, B:354:0x04aa, B:355:0x04b2, B:356:0x04ba, B:357:0x04bf, B:359:0x04c4, B:363:0x04d9, B:368:0x04e3, B:373:0x04ec, B:378:0x04f5, B:383:0x04fe, B:384:0x0505, B:386:0x0509, B:388:0x050d, B:389:0x0512, B:390:0x051b, B:392:0x051f, B:394:0x0523, B:395:0x0527, B:396:0x0530, B:398:0x0534, B:400:0x0538, B:401:0x053e, B:402:0x0548, B:404:0x054c, B:406:0x0550, B:407:0x0554, B:409:0x055d, B:410:0x0575, B:411:0x0576, B:412:0x057b, B:416:0x058f, B:418:0x05ab, B:420:0x05b1, B:423:0x05bc, B:425:0x05c2, B:428:0x05ca, B:430:0x05d0, B:485:0x06be, B:487:0x06c4, B:491:0x06d6, B:492:0x06f2, B:493:0x06f3, B:494:0x06fa), top: B:519:0x0474, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <T> T a(com.alibaba.fastjson.parser.b r35, java.lang.reflect.Type r36, java.lang.Object r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 1808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.f.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    protected d a(long j) {
        int i = 0;
        while (true) {
            d[] dVarArr = this.f2957b;
            if (i >= dVarArr.length) {
                return null;
            }
            d dVar = dVarArr[i];
            if (dVar.f2979a.C0 == j) {
                return dVar;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d a(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        if (this.e.h) {
            while (true) {
                d[] dVarArr = this.f2957b;
                if (i >= dVarArr.length) {
                    return null;
                }
                d dVar = dVarArr[i];
                if (dVar.f2979a.o0.equalsIgnoreCase(str)) {
                    return dVar;
                }
                i++;
            }
        } else {
            int length = this.f2957b.length - 1;
            while (i <= length) {
                int i2 = (i + length) >>> 1;
                int compareTo = this.f2957b[i2].f2979a.o0.compareTo(str);
                if (compareTo < 0) {
                    i = i2 + 1;
                } else if (compareTo <= 0) {
                    return this.f2957b[i2];
                } else {
                    length = i2 - 1;
                }
            }
            Map<String, d> map = this.f2958c;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
    }

    private boolean a(b bVar, String str, Object obj, Type type, Map<String, Object> map) {
        Field[] declaredFields;
        boolean z;
        d dVar = bVar.s0;
        d a2 = a(str);
        if (a2 == null) {
            long b2 = com.alibaba.fastjson.h.d.b(str);
            if (this.g == null) {
                long[] jArr = new long[this.f2957b.length];
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f2957b;
                    if (i >= dVarArr.length) {
                        break;
                    }
                    jArr[i] = com.alibaba.fastjson.h.d.b(dVarArr[i].f2979a.o0);
                    i++;
                }
                Arrays.sort(jArr);
                this.g = jArr;
            }
            int binarySearch = Arrays.binarySearch(this.g, b2);
            if (binarySearch < 0) {
                z = str.startsWith("is");
                if (z) {
                    binarySearch = Arrays.binarySearch(this.g, com.alibaba.fastjson.h.d.b(str.substring(2)));
                }
            } else {
                z = false;
            }
            if (binarySearch >= 0) {
                if (this.h == null) {
                    int[] iArr = new int[this.g.length];
                    Arrays.fill(iArr, -1);
                    int i2 = 0;
                    while (true) {
                        d[] dVarArr2 = this.f2957b;
                        if (i2 >= dVarArr2.length) {
                            break;
                        }
                        int binarySearch2 = Arrays.binarySearch(this.g, com.alibaba.fastjson.h.d.b(dVarArr2[i2].f2979a.o0));
                        if (binarySearch2 >= 0) {
                            iArr[binarySearch2] = i2;
                        }
                        i2++;
                    }
                    this.h = iArr;
                }
                int i3 = this.h[binarySearch];
                if (i3 != -1) {
                    a2 = this.f2957b[i3];
                    Class<?> cls = a2.f2979a.u0;
                    if (!(!z || cls == Boolean.TYPE || cls == Boolean.class)) {
                        a2 = null;
                    }
                }
            }
        }
        int i4 = Feature.SupportNonPublicField.mask;
        if (a2 == null && !((bVar.s0.f2950c & i4) == 0 && (i4 & this.e.l) == 0)) {
            if (this.f == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> cls2 = this.f2959d; cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                    for (Field field : cls2.getDeclaredFields()) {
                        String name = field.getName();
                        if (a(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                concurrentHashMap.put(name, field);
                            }
                        }
                    }
                }
                this.f = concurrentHashMap;
            }
            Object obj2 = this.f.get(str);
            if (obj2 != null) {
                if (obj2 instanceof d) {
                    a2 = (d) obj2;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    a2 = new a(bVar.p0, this.f2959d, new a(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0));
                    this.f.put(str, a2);
                }
            }
        }
        if (a2 == null) {
            a(bVar, obj, str);
            return false;
        }
        dVar.a(':');
        a2.a(bVar, obj, type, map);
        return true;
    }

    void a(b bVar, Object obj, String str) {
        Object obj2;
        d dVar = bVar.s0;
        if ((dVar.f2950c & Feature.IgnoreNotMatch.mask) != 0) {
            dVar.a(':');
            Type type = null;
            List<c> list = bVar.y0;
            if (list != null) {
                for (c cVar : list) {
                    type = cVar.a(obj, str);
                }
            }
            if (type == null) {
                obj2 = bVar.V();
            } else {
                obj2 = bVar.b(type);
            }
            if (obj instanceof com.alibaba.fastjson.parser.p.a) {
                ((com.alibaba.fastjson.parser.p.a) obj).a(str, obj2);
                return;
            }
            List<b> list2 = bVar.z0;
            if (list2 != null) {
                for (b bVar2 : list2) {
                    bVar2.a(obj, str, obj2);
                }
                return;
            }
            return;
        }
        throw new JSONException("setter not found, class " + this.f2959d.getName() + ", property " + str);
    }

    public Object a(Map<String, Object> map, l lVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        g gVar = this.e;
        if (gVar.f2962c == null) {
            Object a2 = a((b) null, this.f2959d);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                d a3 = a(entry.getKey());
                if (a3 != null) {
                    Object value = entry.getValue();
                    a aVar = a3.f2979a;
                    Method method = aVar.p0;
                    if (method != null) {
                        method.invoke(a2, com.alibaba.fastjson.h.d.a(value, method.getGenericParameterTypes()[0], lVar));
                    } else {
                        Field field = aVar.q0;
                        Type type = aVar.v0;
                        String str = aVar.B0;
                        if (str == null || type != Date.class || !(value instanceof String)) {
                            obj = com.alibaba.fastjson.h.d.a(value, type, lVar);
                        } else {
                            try {
                                obj = new SimpleDateFormat(str).parse((String) value);
                            } catch (ParseException unused) {
                                obj = null;
                            }
                        }
                        field.set(a2, obj);
                    }
                }
            }
            return a2;
        }
        a[] aVarArr = gVar.e;
        int length = aVarArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            a aVar2 = aVarArr[i];
            Object obj2 = map.get(aVar2.o0);
            if (obj2 == null) {
                obj2 = com.alibaba.fastjson.h.d.a(aVar2.u0);
            }
            objArr[i] = obj2;
        }
        Constructor<?> constructor = this.e.f2962c;
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            throw new JSONException("create instance error, " + this.e.f2962c.toGenericString(), e);
        }
    }

    protected f a(l lVar, g gVar, String str) {
        JSONType jSONType = gVar.g;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            com.alibaba.fastjson.parser.p.f a2 = lVar.a((Type) cls);
            if (a2 instanceof f) {
                f fVar = (f) a2;
                g gVar2 = fVar.e;
                if (gVar2.j.equals(str)) {
                    return fVar;
                }
                f a3 = a(lVar, gVar2, str);
                if (a3 != null) {
                    return a3;
                }
            }
        }
        return null;
    }
}
