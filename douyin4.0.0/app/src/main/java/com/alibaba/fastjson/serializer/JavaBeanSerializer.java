package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.p089a.FieldInfo;
import com.alibaba.fastjson.p089a.TypeUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.alibaba.fastjson.serializer.n */
/* loaded from: classes.dex */
public class JavaBeanSerializer implements ObjectSerializer {

    /* renamed from: d */
    private static final char[] f10863d = {'t', 'r', 'u', 'e'};

    /* renamed from: e */
    private static final char[] f10864e = {'f', 'a', 'l', 's', 'e'};

    /* renamed from: a */
    protected int f10865a;

    /* renamed from: b */
    protected final String f10866b;

    /* renamed from: c */
    protected final String f10867c;

    /* renamed from: f */
    private final FieldSerializer[] f10868f;

    /* renamed from: g */
    private final FieldSerializer[] f10869g;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (PropertyNamingStrategy) null);
    }

    public JavaBeanSerializer(Class<?> cls, PropertyNamingStrategy propertyNamingStrategy) {
        this(cls, cls.getModifiers(), null, false, true, true, true, propertyNamingStrategy);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, cls.getModifiers(), m33189a(strArr), false, true, true, true, null);
    }

    /* renamed from: a */
    private static Map<String, String> m33189a(String... strArr) {
        HashMap hashMap = new HashMap();
        for (String str : strArr) {
            hashMap.put(str, str);
        }
        return hashMap;
    }

    public JavaBeanSerializer(Class<?> cls, int i, Map<String, String> map, boolean z, boolean z2, boolean z3, boolean z4, PropertyNamingStrategy propertyNamingStrategy) {
        PropertyNamingStrategy propertyNamingStrategy2;
        String str;
        String str2;
        PropertyNamingStrategy naming;
        this.f10865a = 0;
        String[] strArr = null;
        JSONType jSONType = z2 ? (JSONType) cls.getAnnotation(JSONType.class) : null;
        if (jSONType != null) {
            this.f10865a = SerializerFeature.m33242of(jSONType.serialzeFeatures());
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
        this.f10866b = str2;
        this.f10867c = str;
        List<FieldInfo> a = TypeUtils.m33457a(cls, i, z, jSONType, map, false, z3, z4, propertyNamingStrategy2);
        ArrayList arrayList = new ArrayList();
        for (FieldInfo aVar : a) {
            arrayList.add(new FieldSerializer(aVar));
        }
        this.f10868f = (FieldSerializer[]) arrayList.toArray(new FieldSerializer[arrayList.size()]);
        strArr = jSONType != null ? jSONType.orders() : strArr;
        if (strArr == null || strArr.length == 0) {
            FieldSerializer[] jVarArr = this.f10868f;
            FieldSerializer[] jVarArr2 = new FieldSerializer[jVarArr.length];
            System.arraycopy(jVarArr, 0, jVarArr2, 0, jVarArr.length);
            Arrays.sort(jVarArr2);
            if (Arrays.equals(jVarArr2, this.f10868f)) {
                this.f10869g = this.f10868f;
            } else {
                this.f10869g = jVarArr2;
            }
        } else {
            List<FieldInfo> a2 = TypeUtils.m33457a(cls, i, z, jSONType, map, true, z3, z4, propertyNamingStrategy2);
            ArrayList arrayList2 = new ArrayList();
            for (FieldInfo aVar2 : a2) {
                arrayList2.add(new FieldSerializer(aVar2));
            }
            this.f10869g = (FieldSerializer[]) arrayList2.toArray(new FieldSerializer[arrayList2.size()]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027d A[Catch: all -> 0x060a, Exception -> 0x0610, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02dd A[Catch: all -> 0x060a, Exception -> 0x0610, LOOP:3: B:188:0x02d7->B:190:0x02dd, LOOP_END, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x041a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x045c A[Catch: all -> 0x060a, Exception -> 0x0610, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0532 A[Catch: all -> 0x060a, Exception -> 0x0610, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0647 A[Catch: all -> 0x060a, Exception -> 0x0610, TRY_ENTER, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0660 A[Catch: all -> 0x060a, Exception -> 0x0610, TRY_ENTER, TryCatch #9 {Exception -> 0x0610, all -> 0x060a, blocks: (B:115:0x017e, B:117:0x0199, B:119:0x019d, B:122:0x01ab, B:124:0x01af, B:128:0x01c3, B:129:0x01c7, B:131:0x01cd, B:137:0x01e8, B:139:0x01ef, B:141:0x01f3, B:142:0x0201, B:144:0x0205, B:145:0x0214, B:147:0x0218, B:148:0x0227, B:149:0x0236, B:152:0x0246, B:154:0x024c, B:155:0x0255, B:157:0x0259, B:158:0x0262, B:160:0x0266, B:163:0x0273, B:164:0x0277, B:166:0x027d, B:177:0x02ad, B:179:0x02b1, B:180:0x02b8, B:182:0x02bc, B:183:0x02c3, B:185:0x02c7, B:187:0x02d0, B:188:0x02d7, B:190:0x02dd, B:196:0x02fa, B:198:0x02fe, B:199:0x0305, B:201:0x0309, B:202:0x0310, B:204:0x0314, B:205:0x031a, B:206:0x0320, B:208:0x0326, B:213:0x0342, B:215:0x0350, B:217:0x035b, B:219:0x035f, B:223:0x036a, B:225:0x036e, B:227:0x0373, B:231:0x0382, B:233:0x038d, B:235:0x0391, B:238:0x0398, B:240:0x039b, B:244:0x03a6, B:246:0x03ae, B:248:0x03b9, B:250:0x03bd, B:253:0x03c4, B:255:0x03c7, B:257:0x03cc, B:259:0x03d4, B:261:0x03dc, B:263:0x03e7, B:265:0x03eb, B:268:0x03f2, B:270:0x03f5, B:272:0x03fa, B:275:0x0405, B:277:0x0409, B:285:0x041e, B:287:0x0422, B:289:0x0426, B:291:0x042a, B:293:0x042e, B:295:0x0432, B:297:0x0436, B:299:0x043a, B:302:0x0444, B:304:0x0448, B:306:0x044c, B:310:0x045c, B:312:0x0465, B:314:0x0469, B:315:0x046d, B:316:0x0471, B:318:0x0484, B:322:0x048e, B:323:0x0492, B:326:0x049c, B:327:0x049f, B:330:0x04a9, B:332:0x04b4, B:334:0x04b8, B:336:0x04be, B:340:0x04df, B:341:0x04e9, B:344:0x04f0, B:348:0x04f8, B:353:0x0506, B:355:0x050c, B:357:0x0510, B:358:0x0512, B:360:0x051a, B:362:0x051e, B:363:0x0522, B:366:0x0532, B:368:0x053d, B:369:0x0540, B:371:0x0544, B:372:0x054e, B:375:0x0554, B:376:0x0562, B:381:0x0579, B:383:0x0580, B:385:0x0589, B:388:0x0591, B:389:0x0595, B:390:0x059b, B:392:0x059f, B:393:0x05a3, B:395:0x05aa, B:398:0x05b2, B:400:0x05bb, B:405:0x05cf, B:406:0x05d4, B:407:0x05d9, B:408:0x05e4, B:409:0x05e9, B:410:0x05ee, B:422:0x0624, B:423:0x062c, B:425:0x0632, B:430:0x0647, B:432:0x0650, B:435:0x0660, B:437:0x0664, B:438:0x0668), top: B:463:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x068e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0123 A[Catch: all -> 0x00a0, Exception -> 0x00a5, TRY_ENTER, TryCatch #8 {Exception -> 0x00a5, all -> 0x00a0, blocks: (B:40:0x0093, B:42:0x0097, B:43:0x009b, B:51:0x00b5, B:53:0x00be, B:57:0x00cd, B:60:0x00d8, B:62:0x00e1, B:64:0x00e5, B:70:0x00f1, B:72:0x00f7, B:74:0x00fb, B:75:0x00fe, B:76:0x0102, B:78:0x0109, B:79:0x0111, B:88:0x0123, B:89:0x0129, B:91:0x012f, B:98:0x0148), top: B:464:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0148 A[Catch: all -> 0x00a0, Exception -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x00a5, all -> 0x00a0, blocks: (B:40:0x0093, B:42:0x0097, B:43:0x009b, B:51:0x00b5, B:53:0x00be, B:57:0x00cd, B:60:0x00d8, B:62:0x00e1, B:64:0x00e5, B:70:0x00f1, B:72:0x00f7, B:74:0x00fb, B:75:0x00fe, B:76:0x0102, B:78:0x0109, B:79:0x0111, B:88:0x0123, B:89:0x0129, B:91:0x012f, B:98:0x0148), top: B:464:0x0093 }] */
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo33185a(com.alibaba.fastjson.serializer.JSONSerializer r35, java.lang.Object r36, java.lang.Object r37, java.lang.reflect.Type r38) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.JavaBeanSerializer.mo33185a(com.alibaba.fastjson.serializer.m, java.lang.Object, java.lang.Object, java.lang.reflect.Type):void");
    }

    /* renamed from: a */
    public Map<String, Object> m33190a(Object obj) throws Exception {
        FieldSerializer[] jVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f10869g.length);
        for (FieldSerializer jVar : this.f10869g) {
            linkedHashMap.put(jVar.f10839a.f10631a, jVar.m33223a(obj));
        }
        return linkedHashMap;
    }
}
