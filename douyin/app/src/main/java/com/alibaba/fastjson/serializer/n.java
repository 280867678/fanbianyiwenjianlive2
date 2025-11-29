package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.h.a;
import com.alibaba.fastjson.h.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: JavaBeanSerializer.java */
/* loaded from: classes.dex */
public class n implements t {
    private static final char[] f = {'t', 'r', 'u', 'e'};
    private static final char[] g = {'f', 'a', 'l', 's', 'e'};

    /* renamed from: a  reason: collision with root package name */
    private final j[] f3008a;

    /* renamed from: b  reason: collision with root package name */
    private final j[] f3009b;

    /* renamed from: c  reason: collision with root package name */
    protected int f3010c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f3011d;
    protected final String e;

    public n(Class<?> cls) {
        this(cls, (PropertyNamingStrategy) null);
    }

    private static Map<String, String> a(String... strArr) {
        HashMap hashMap = new HashMap();
        for (String str : strArr) {
            hashMap.put(str, str);
        }
        return hashMap;
    }

    public n(Class<?> cls, PropertyNamingStrategy propertyNamingStrategy) {
        this(cls, cls.getModifiers(), null, false, true, true, true, propertyNamingStrategy);
    }

    public n(Class<?> cls, String... strArr) {
        this(cls, cls.getModifiers(), a(strArr), false, true, true, true, null);
    }

    public n(Class<?> cls, int i, Map<String, String> map, boolean z, boolean z2, boolean z3, boolean z4, PropertyNamingStrategy propertyNamingStrategy) {
        PropertyNamingStrategy propertyNamingStrategy2;
        String str;
        String str2;
        PropertyNamingStrategy naming;
        this.f3010c = 0;
        String[] strArr = null;
        JSONType jSONType = z2 ? (JSONType) cls.getAnnotation(JSONType.class) : null;
        if (jSONType != null) {
            this.f3010c = SerializerFeature.of(jSONType.serialzeFeatures());
            str2 = jSONType.typeName();
            if (str2.length() == 0) {
                str2 = null;
                str = null;
            } else {
                str = null;
                for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    JSONType jSONType2 = (JSONType) superclass.getAnnotation(JSONType.class);
                    if (jSONType2 == null) {
                        break;
                    }
                    str = jSONType2.typeKey();
                    if (str.length() != 0) {
                        break;
                    }
                }
                for (Class<?> cls2 : cls.getInterfaces()) {
                    JSONType jSONType3 = (JSONType) cls2.getAnnotation(JSONType.class);
                    if (jSONType3 != null) {
                        str = jSONType3.typeKey();
                        if (str.length() != 0) {
                            break;
                        }
                    }
                }
                if (str != null && str.length() == 0) {
                    str = null;
                }
            }
            propertyNamingStrategy2 = (propertyNamingStrategy != null || (naming = jSONType.naming()) == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : naming;
        } else {
            propertyNamingStrategy2 = propertyNamingStrategy;
            str2 = null;
            str = null;
        }
        this.f3011d = str2;
        this.e = str;
        List<a> a2 = d.a(cls, i, z, jSONType, map, false, z3, z4, propertyNamingStrategy2);
        ArrayList arrayList = new ArrayList();
        for (a aVar : a2) {
            arrayList.add(new j(aVar));
        }
        this.f3008a = (j[]) arrayList.toArray(new j[arrayList.size()]);
        strArr = jSONType != null ? jSONType.orders() : strArr;
        if (strArr == null || strArr.length == 0) {
            j[] jVarArr = this.f3008a;
            j[] jVarArr2 = new j[jVarArr.length];
            System.arraycopy(jVarArr, 0, jVarArr2, 0, jVarArr.length);
            Arrays.sort(jVarArr2);
            if (Arrays.equals(jVarArr2, this.f3008a)) {
                this.f3009b = this.f3008a;
            } else {
                this.f3009b = jVarArr2;
            }
        } else {
            List<a> a3 = d.a(cls, i, z, jSONType, map, true, z3, z4, propertyNamingStrategy2);
            ArrayList arrayList2 = new ArrayList();
            for (a aVar2 : a3) {
                arrayList2.add(new j(aVar2));
            }
            this.f3009b = (j[]) arrayList2.toArray(new j[arrayList2.size()]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x024d A[Catch: all -> 0x05c9, Exception -> 0x05cf, TryCatch #9 {Exception -> 0x05cf, all -> 0x05c9, blocks: (B:115:0x0176, B:117:0x0191, B:119:0x0195, B:122:0x019a, B:124:0x019e, B:128:0x01a9, B:129:0x01ad, B:131:0x01b3, B:137:0x01ce, B:139:0x01d5, B:141:0x01d9, B:144:0x01e7, B:146:0x01eb, B:147:0x01f6, B:149:0x01fa, B:150:0x0207, B:151:0x020e, B:155:0x021e, B:157:0x0224, B:159:0x022d, B:161:0x0231, B:162:0x0236, B:164:0x023a, B:167:0x0243, B:168:0x0247, B:170:0x024d, B:182:0x027c, B:184:0x0280, B:186:0x0287, B:188:0x028b, B:189:0x0290, B:191:0x0294, B:193:0x029b, B:194:0x02a2, B:196:0x02a8, B:202:0x02c5, B:204:0x02c9, B:206:0x02d0, B:208:0x02d4, B:209:0x02d9, B:211:0x02dd, B:212:0x02e2, B:213:0x02e8, B:215:0x02ee, B:223:0x030e, B:225:0x031a, B:227:0x0327, B:229:0x032b, B:233:0x0336, B:235:0x0339, B:237:0x033e, B:240:0x034d, B:242:0x0358, B:244:0x035c, B:247:0x0363, B:249:0x0366, B:252:0x036f, B:254:0x0377, B:256:0x0382, B:258:0x0386, B:261:0x038d, B:263:0x0390, B:265:0x0395, B:266:0x039b, B:268:0x03a3, B:270:0x03ae, B:272:0x03b2, B:275:0x03b9, B:277:0x03bc, B:279:0x03c1, B:281:0x03ca, B:283:0x03ce, B:291:0x03e5, B:293:0x03e9, B:295:0x03ed, B:297:0x03f1, B:299:0x03f5, B:301:0x03f9, B:303:0x03fd, B:305:0x0401, B:308:0x040b, B:310:0x040f, B:312:0x0413, B:316:0x0423, B:318:0x042c, B:320:0x0430, B:321:0x0434, B:322:0x0438, B:324:0x044b, B:328:0x0455, B:329:0x0459, B:333:0x0463, B:334:0x0466, B:337:0x046e, B:339:0x0479, B:341:0x047d, B:343:0x0483, B:347:0x04a4, B:348:0x04ae, B:351:0x04b5, B:355:0x04bd, B:360:0x04c9, B:362:0x04cf, B:364:0x04d3, B:365:0x04d5, B:367:0x04dd, B:369:0x04e1, B:370:0x04e5, B:373:0x04f5, B:374:0x04ff, B:375:0x0502, B:377:0x0506, B:378:0x050f, B:381:0x0515, B:382:0x0522, B:386:0x0535, B:388:0x053c, B:390:0x0545, B:393:0x054d, B:394:0x0552, B:395:0x0559, B:397:0x055d, B:398:0x0562, B:399:0x0569, B:402:0x0571, B:404:0x057a, B:409:0x058e, B:410:0x0593, B:411:0x0598, B:412:0x05a3, B:413:0x05a8, B:414:0x05ad, B:426:0x05e3, B:427:0x05eb, B:429:0x05f1, B:433:0x0603, B:435:0x060c, B:438:0x061c, B:440:0x0620, B:441:0x0624), top: B:466:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a8 A[Catch: all -> 0x05c9, Exception -> 0x05cf, LOOP:3: B:194:0x02a2->B:196:0x02a8, LOOP_END, TryCatch #9 {Exception -> 0x05cf, all -> 0x05c9, blocks: (B:115:0x0176, B:117:0x0191, B:119:0x0195, B:122:0x019a, B:124:0x019e, B:128:0x01a9, B:129:0x01ad, B:131:0x01b3, B:137:0x01ce, B:139:0x01d5, B:141:0x01d9, B:144:0x01e7, B:146:0x01eb, B:147:0x01f6, B:149:0x01fa, B:150:0x0207, B:151:0x020e, B:155:0x021e, B:157:0x0224, B:159:0x022d, B:161:0x0231, B:162:0x0236, B:164:0x023a, B:167:0x0243, B:168:0x0247, B:170:0x024d, B:182:0x027c, B:184:0x0280, B:186:0x0287, B:188:0x028b, B:189:0x0290, B:191:0x0294, B:193:0x029b, B:194:0x02a2, B:196:0x02a8, B:202:0x02c5, B:204:0x02c9, B:206:0x02d0, B:208:0x02d4, B:209:0x02d9, B:211:0x02dd, B:212:0x02e2, B:213:0x02e8, B:215:0x02ee, B:223:0x030e, B:225:0x031a, B:227:0x0327, B:229:0x032b, B:233:0x0336, B:235:0x0339, B:237:0x033e, B:240:0x034d, B:242:0x0358, B:244:0x035c, B:247:0x0363, B:249:0x0366, B:252:0x036f, B:254:0x0377, B:256:0x0382, B:258:0x0386, B:261:0x038d, B:263:0x0390, B:265:0x0395, B:266:0x039b, B:268:0x03a3, B:270:0x03ae, B:272:0x03b2, B:275:0x03b9, B:277:0x03bc, B:279:0x03c1, B:281:0x03ca, B:283:0x03ce, B:291:0x03e5, B:293:0x03e9, B:295:0x03ed, B:297:0x03f1, B:299:0x03f5, B:301:0x03f9, B:303:0x03fd, B:305:0x0401, B:308:0x040b, B:310:0x040f, B:312:0x0413, B:316:0x0423, B:318:0x042c, B:320:0x0430, B:321:0x0434, B:322:0x0438, B:324:0x044b, B:328:0x0455, B:329:0x0459, B:333:0x0463, B:334:0x0466, B:337:0x046e, B:339:0x0479, B:341:0x047d, B:343:0x0483, B:347:0x04a4, B:348:0x04ae, B:351:0x04b5, B:355:0x04bd, B:360:0x04c9, B:362:0x04cf, B:364:0x04d3, B:365:0x04d5, B:367:0x04dd, B:369:0x04e1, B:370:0x04e5, B:373:0x04f5, B:374:0x04ff, B:375:0x0502, B:377:0x0506, B:378:0x050f, B:381:0x0515, B:382:0x0522, B:386:0x0535, B:388:0x053c, B:390:0x0545, B:393:0x054d, B:394:0x0552, B:395:0x0559, B:397:0x055d, B:398:0x0562, B:399:0x0569, B:402:0x0571, B:404:0x057a, B:409:0x058e, B:410:0x0593, B:411:0x0598, B:412:0x05a3, B:413:0x05a8, B:414:0x05ad, B:426:0x05e3, B:427:0x05eb, B:429:0x05f1, B:433:0x0603, B:435:0x060c, B:438:0x061c, B:440:0x0620, B:441:0x0624), top: B:466:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04f5 A[Catch: all -> 0x05c9, Exception -> 0x05cf, TryCatch #9 {Exception -> 0x05cf, all -> 0x05c9, blocks: (B:115:0x0176, B:117:0x0191, B:119:0x0195, B:122:0x019a, B:124:0x019e, B:128:0x01a9, B:129:0x01ad, B:131:0x01b3, B:137:0x01ce, B:139:0x01d5, B:141:0x01d9, B:144:0x01e7, B:146:0x01eb, B:147:0x01f6, B:149:0x01fa, B:150:0x0207, B:151:0x020e, B:155:0x021e, B:157:0x0224, B:159:0x022d, B:161:0x0231, B:162:0x0236, B:164:0x023a, B:167:0x0243, B:168:0x0247, B:170:0x024d, B:182:0x027c, B:184:0x0280, B:186:0x0287, B:188:0x028b, B:189:0x0290, B:191:0x0294, B:193:0x029b, B:194:0x02a2, B:196:0x02a8, B:202:0x02c5, B:204:0x02c9, B:206:0x02d0, B:208:0x02d4, B:209:0x02d9, B:211:0x02dd, B:212:0x02e2, B:213:0x02e8, B:215:0x02ee, B:223:0x030e, B:225:0x031a, B:227:0x0327, B:229:0x032b, B:233:0x0336, B:235:0x0339, B:237:0x033e, B:240:0x034d, B:242:0x0358, B:244:0x035c, B:247:0x0363, B:249:0x0366, B:252:0x036f, B:254:0x0377, B:256:0x0382, B:258:0x0386, B:261:0x038d, B:263:0x0390, B:265:0x0395, B:266:0x039b, B:268:0x03a3, B:270:0x03ae, B:272:0x03b2, B:275:0x03b9, B:277:0x03bc, B:279:0x03c1, B:281:0x03ca, B:283:0x03ce, B:291:0x03e5, B:293:0x03e9, B:295:0x03ed, B:297:0x03f1, B:299:0x03f5, B:301:0x03f9, B:303:0x03fd, B:305:0x0401, B:308:0x040b, B:310:0x040f, B:312:0x0413, B:316:0x0423, B:318:0x042c, B:320:0x0430, B:321:0x0434, B:322:0x0438, B:324:0x044b, B:328:0x0455, B:329:0x0459, B:333:0x0463, B:334:0x0466, B:337:0x046e, B:339:0x0479, B:341:0x047d, B:343:0x0483, B:347:0x04a4, B:348:0x04ae, B:351:0x04b5, B:355:0x04bd, B:360:0x04c9, B:362:0x04cf, B:364:0x04d3, B:365:0x04d5, B:367:0x04dd, B:369:0x04e1, B:370:0x04e5, B:373:0x04f5, B:374:0x04ff, B:375:0x0502, B:377:0x0506, B:378:0x050f, B:381:0x0515, B:382:0x0522, B:386:0x0535, B:388:0x053c, B:390:0x0545, B:393:0x054d, B:394:0x0552, B:395:0x0559, B:397:0x055d, B:398:0x0562, B:399:0x0569, B:402:0x0571, B:404:0x057a, B:409:0x058e, B:410:0x0593, B:411:0x0598, B:412:0x05a3, B:413:0x05a8, B:414:0x05ad, B:426:0x05e3, B:427:0x05eb, B:429:0x05f1, B:433:0x0603, B:435:0x060c, B:438:0x061c, B:440:0x0620, B:441:0x0624), top: B:466:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0603 A[Catch: all -> 0x05c9, Exception -> 0x05cf, TRY_ENTER, TryCatch #9 {Exception -> 0x05cf, all -> 0x05c9, blocks: (B:115:0x0176, B:117:0x0191, B:119:0x0195, B:122:0x019a, B:124:0x019e, B:128:0x01a9, B:129:0x01ad, B:131:0x01b3, B:137:0x01ce, B:139:0x01d5, B:141:0x01d9, B:144:0x01e7, B:146:0x01eb, B:147:0x01f6, B:149:0x01fa, B:150:0x0207, B:151:0x020e, B:155:0x021e, B:157:0x0224, B:159:0x022d, B:161:0x0231, B:162:0x0236, B:164:0x023a, B:167:0x0243, B:168:0x0247, B:170:0x024d, B:182:0x027c, B:184:0x0280, B:186:0x0287, B:188:0x028b, B:189:0x0290, B:191:0x0294, B:193:0x029b, B:194:0x02a2, B:196:0x02a8, B:202:0x02c5, B:204:0x02c9, B:206:0x02d0, B:208:0x02d4, B:209:0x02d9, B:211:0x02dd, B:212:0x02e2, B:213:0x02e8, B:215:0x02ee, B:223:0x030e, B:225:0x031a, B:227:0x0327, B:229:0x032b, B:233:0x0336, B:235:0x0339, B:237:0x033e, B:240:0x034d, B:242:0x0358, B:244:0x035c, B:247:0x0363, B:249:0x0366, B:252:0x036f, B:254:0x0377, B:256:0x0382, B:258:0x0386, B:261:0x038d, B:263:0x0390, B:265:0x0395, B:266:0x039b, B:268:0x03a3, B:270:0x03ae, B:272:0x03b2, B:275:0x03b9, B:277:0x03bc, B:279:0x03c1, B:281:0x03ca, B:283:0x03ce, B:291:0x03e5, B:293:0x03e9, B:295:0x03ed, B:297:0x03f1, B:299:0x03f5, B:301:0x03f9, B:303:0x03fd, B:305:0x0401, B:308:0x040b, B:310:0x040f, B:312:0x0413, B:316:0x0423, B:318:0x042c, B:320:0x0430, B:321:0x0434, B:322:0x0438, B:324:0x044b, B:328:0x0455, B:329:0x0459, B:333:0x0463, B:334:0x0466, B:337:0x046e, B:339:0x0479, B:341:0x047d, B:343:0x0483, B:347:0x04a4, B:348:0x04ae, B:351:0x04b5, B:355:0x04bd, B:360:0x04c9, B:362:0x04cf, B:364:0x04d3, B:365:0x04d5, B:367:0x04dd, B:369:0x04e1, B:370:0x04e5, B:373:0x04f5, B:374:0x04ff, B:375:0x0502, B:377:0x0506, B:378:0x050f, B:381:0x0515, B:382:0x0522, B:386:0x0535, B:388:0x053c, B:390:0x0545, B:393:0x054d, B:394:0x0552, B:395:0x0559, B:397:0x055d, B:398:0x0562, B:399:0x0569, B:402:0x0571, B:404:0x057a, B:409:0x058e, B:410:0x0593, B:411:0x0598, B:412:0x05a3, B:413:0x05a8, B:414:0x05ad, B:426:0x05e3, B:427:0x05eb, B:429:0x05f1, B:433:0x0603, B:435:0x060c, B:438:0x061c, B:440:0x0620, B:441:0x0624), top: B:466:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x061c A[Catch: all -> 0x05c9, Exception -> 0x05cf, TRY_ENTER, TryCatch #9 {Exception -> 0x05cf, all -> 0x05c9, blocks: (B:115:0x0176, B:117:0x0191, B:119:0x0195, B:122:0x019a, B:124:0x019e, B:128:0x01a9, B:129:0x01ad, B:131:0x01b3, B:137:0x01ce, B:139:0x01d5, B:141:0x01d9, B:144:0x01e7, B:146:0x01eb, B:147:0x01f6, B:149:0x01fa, B:150:0x0207, B:151:0x020e, B:155:0x021e, B:157:0x0224, B:159:0x022d, B:161:0x0231, B:162:0x0236, B:164:0x023a, B:167:0x0243, B:168:0x0247, B:170:0x024d, B:182:0x027c, B:184:0x0280, B:186:0x0287, B:188:0x028b, B:189:0x0290, B:191:0x0294, B:193:0x029b, B:194:0x02a2, B:196:0x02a8, B:202:0x02c5, B:204:0x02c9, B:206:0x02d0, B:208:0x02d4, B:209:0x02d9, B:211:0x02dd, B:212:0x02e2, B:213:0x02e8, B:215:0x02ee, B:223:0x030e, B:225:0x031a, B:227:0x0327, B:229:0x032b, B:233:0x0336, B:235:0x0339, B:237:0x033e, B:240:0x034d, B:242:0x0358, B:244:0x035c, B:247:0x0363, B:249:0x0366, B:252:0x036f, B:254:0x0377, B:256:0x0382, B:258:0x0386, B:261:0x038d, B:263:0x0390, B:265:0x0395, B:266:0x039b, B:268:0x03a3, B:270:0x03ae, B:272:0x03b2, B:275:0x03b9, B:277:0x03bc, B:279:0x03c1, B:281:0x03ca, B:283:0x03ce, B:291:0x03e5, B:293:0x03e9, B:295:0x03ed, B:297:0x03f1, B:299:0x03f5, B:301:0x03f9, B:303:0x03fd, B:305:0x0401, B:308:0x040b, B:310:0x040f, B:312:0x0413, B:316:0x0423, B:318:0x042c, B:320:0x0430, B:321:0x0434, B:322:0x0438, B:324:0x044b, B:328:0x0455, B:329:0x0459, B:333:0x0463, B:334:0x0466, B:337:0x046e, B:339:0x0479, B:341:0x047d, B:343:0x0483, B:347:0x04a4, B:348:0x04ae, B:351:0x04b5, B:355:0x04bd, B:360:0x04c9, B:362:0x04cf, B:364:0x04d3, B:365:0x04d5, B:367:0x04dd, B:369:0x04e1, B:370:0x04e5, B:373:0x04f5, B:374:0x04ff, B:375:0x0502, B:377:0x0506, B:378:0x050f, B:381:0x0515, B:382:0x0522, B:386:0x0535, B:388:0x053c, B:390:0x0545, B:393:0x054d, B:394:0x0552, B:395:0x0559, B:397:0x055d, B:398:0x0562, B:399:0x0569, B:402:0x0571, B:404:0x057a, B:409:0x058e, B:410:0x0593, B:411:0x0598, B:412:0x05a3, B:413:0x05a8, B:414:0x05ad, B:426:0x05e3, B:427:0x05eb, B:429:0x05f1, B:433:0x0603, B:435:0x060c, B:438:0x061c, B:440:0x0620, B:441:0x0624), top: B:466:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x064a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011b A[Catch: all -> 0x0098, Exception -> 0x009d, TRY_ENTER, TryCatch #8 {Exception -> 0x009d, all -> 0x0098, blocks: (B:40:0x008b, B:42:0x008f, B:43:0x0093, B:51:0x00ad, B:53:0x00b6, B:57:0x00c5, B:60:0x00d0, B:62:0x00d9, B:64:0x00dd, B:70:0x00e9, B:72:0x00ef, B:74:0x00f3, B:75:0x00f6, B:76:0x00fa, B:78:0x0101, B:79:0x0109, B:88:0x011b, B:89:0x0121, B:91:0x0127, B:98:0x0140), top: B:467:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0140 A[Catch: all -> 0x0098, Exception -> 0x009d, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x009d, all -> 0x0098, blocks: (B:40:0x008b, B:42:0x008f, B:43:0x0093, B:51:0x00ad, B:53:0x00b6, B:57:0x00c5, B:60:0x00d0, B:62:0x00d9, B:64:0x00dd, B:70:0x00e9, B:72:0x00ef, B:74:0x00f3, B:75:0x00f6, B:76:0x00fa, B:78:0x0101, B:79:0x0109, B:88:0x011b, B:89:0x0121, B:91:0x0127, B:98:0x0140), top: B:467:0x008b }] */
    @Override // com.alibaba.fastjson.serializer.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.alibaba.fastjson.serializer.m r36, java.lang.Object r37, java.lang.Object r38, java.lang.reflect.Type r39) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.n.a(com.alibaba.fastjson.serializer.m, java.lang.Object, java.lang.Object, java.lang.reflect.Type):void");
    }

    public Map<String, Object> a(Object obj) throws Exception {
        j[] jVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f3009b.length);
        for (j jVar : this.f3009b) {
            linkedHashMap.put(jVar.o0.o0, jVar.a(obj));
        }
        return linkedHashMap;
    }
}
