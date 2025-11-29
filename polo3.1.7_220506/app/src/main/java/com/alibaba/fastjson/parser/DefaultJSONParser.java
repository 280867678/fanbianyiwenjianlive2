package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.JSONPathException;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.MapDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessable;
import com.alibaba.fastjson.parser.deserializer.ResolveFieldDeserializer;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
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

/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    public static final Set<Class<?>> primitiveClasses = new HashSet();
    public String[] autoTypeAccept;
    public boolean autoTypeEnable;
    public ParserConfig config;
    public ParseContext context;
    public ParseContext[] contextArray;
    public int contextArrayIndex;
    public DateFormat dateFormat;
    public String dateFormatPattern;
    public List<ExtraProcessor> extraProcessors;
    public List<ExtraTypeProvider> extraTypeProviders;
    public FieldTypeResolver fieldTypeResolver;
    public final Object input;
    public transient BeanContext lastBeanContext;
    public final JSONLexer lexer;
    public int objectKeyLevel;
    public int resolveStatus;
    public List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    /* loaded from: classes.dex */
    public static class ResolveTask {
        public final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        public final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }

    static {
        for (Class<?> cls : new Class[]{Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class}) {
            primitiveClasses.add(cls);
        }
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    private void addContext(ParseContext parseContext) {
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        this.contextArray[i] = parseContext;
    }

    public final void accept(int i) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(jSONLexer.token()));
    }

    public void acceptType(String str) {
        JSONLexer jSONLexer = this.lexer;
        jSONLexer.nextTokenWithColon();
        if (jSONLexer.token() != 4) {
            throw new JSONException("type not match error");
        } else if (str.equals(jSONLexer.stringVal())) {
            jSONLexer.nextToken();
            if (jSONLexer.token() == 16) {
                jSONLexer.nextToken();
            }
        } else {
            throw new JSONException("type not match error");
        }
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public void checkListResolve(Collection collection) {
        if (this.resolveStatus != 1) {
            return;
        }
        if (collection instanceof List) {
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, collection.size() - 1);
            lastResolveTask.ownerContext = this.context;
            setResolveStatus(0);
            return;
        }
        ResolveTask lastResolveTask2 = getLastResolveTask();
        lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(collection);
        lastResolveTask2.ownerContext = this.context;
        setResolveStatus(0);
    }

    public void checkMapResolve(Map map, Object obj) {
        if (this.resolveStatus == 1) {
            ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
            lastResolveTask.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer jSONLexer = this.lexer;
        try {
            if (jSONLexer.isEnabled(Feature.AutoCloseSource) && jSONLexer.token() != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.name(jSONLexer.token()));
            }
        } finally {
            jSONLexer.close();
        }
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public ParseContext getContext() {
        return this.context;
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            this.dateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
            this.dateFormat.setTimeZone(this.lexer.getTimeZone());
        }
        return this.dateFormat;
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public FieldTypeResolver getFieldTypeResolver() {
        return this.fieldTypeResolver;
    }

    public String getInput() {
        Object obj = this.input;
        if (obj instanceof char[]) {
            return new String((char[]) obj);
        }
        return obj.toString();
    }

    public ResolveTask getLastResolveTask() {
        List<ResolveTask> list = this.resolveTaskList;
        return list.get(list.size() - 1);
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public Object getObject(String str) {
        for (int i = 0; i < this.contextArrayIndex; i++) {
            if (str.equals(this.contextArray[i].toString())) {
                return this.contextArray[i].object;
            }
        }
        return null;
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        return this.resolveTaskList;
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public void handleResovleTask(Object obj) {
        Object obj2;
        FieldInfo fieldInfo;
        List<ResolveTask> list = this.resolveTaskList;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ResolveTask resolveTask = this.resolveTaskList.get(i);
                String str = resolveTask.referenceValue;
                Object obj3 = null;
                ParseContext parseContext = resolveTask.ownerContext;
                if (parseContext != null) {
                    obj3 = parseContext.object;
                }
                if (str.startsWith("$")) {
                    obj2 = getObject(str);
                    if (obj2 == null) {
                        try {
                            JSONPath compile = JSONPath.compile(str);
                            if (compile.isRef()) {
                                obj2 = compile.eval(obj);
                            }
                        } catch (JSONPathException unused) {
                        }
                    }
                } else {
                    obj2 = resolveTask.context.object;
                }
                FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
                if (fieldDeserializer != null) {
                    if (obj2 != null && obj2.getClass() == JSONObject.class && (fieldInfo = fieldDeserializer.fieldInfo) != null && !Map.class.isAssignableFrom(fieldInfo.fieldClass)) {
                        Object obj4 = this.contextArray[0].object;
                        JSONPath compile2 = JSONPath.compile(str);
                        if (compile2.isRef()) {
                            obj2 = compile2.eval(obj4);
                        }
                    }
                    fieldDeserializer.setValue(obj3, obj2);
                }
            }
        }
    }

    public boolean isEnabled(Feature feature) {
        return this.lexer.isEnabled(feature);
    }

    public Object parse() {
        return parse(null);
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length == 1) {
            Type type2 = actualTypeArguments[0];
            if (type2 instanceof Class) {
                ArrayList arrayList = new ArrayList();
                parseArray((Class) type2, (Collection) arrayList);
                return arrayList;
            } else if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type2;
                Type type3 = wildcardType.getUpperBounds()[0];
                if (!Object.class.equals(type3)) {
                    ArrayList arrayList2 = new ArrayList();
                    parseArray((Class) type3, (Collection) arrayList2);
                    return arrayList2;
                } else if (wildcardType.getLowerBounds().length == 0) {
                    return parse();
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
                            parseArray((Class) type4, (Collection) arrayList3);
                            return arrayList3;
                        }
                    } else {
                        throw new JSONException("not support : " + typeVariable);
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ArrayList arrayList4 = new ArrayList();
                    parseArray((ParameterizedType) type2, arrayList4);
                    return arrayList4;
                }
                throw new JSONException("TODO : " + type);
            }
        } else {
            throw new JSONException("not support type " + type);
        }
    }

    public void parseExtra(Object obj, String str) {
        Object obj2;
        this.lexer.nextTokenWithColon();
        List<ExtraTypeProvider> list = this.extraTypeProviders;
        Type type = null;
        if (list != null) {
            for (ExtraTypeProvider extraTypeProvider : list) {
                type = extraTypeProvider.getExtraType(obj, str);
            }
        }
        if (type == null) {
            obj2 = parse();
        } else {
            obj2 = parseObject(type);
        }
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).processExtra(str, obj2);
            return;
        }
        List<ExtraProcessor> list2 = this.extraProcessors;
        if (list2 != null) {
            for (ExtraProcessor extraProcessor : list2) {
                extraProcessor.processExtra(obj, str, obj2);
            }
        }
        if (this.resolveStatus == 1) {
            this.resolveStatus = 0;
        }
    }

    public Object parseKey() {
        if (this.lexer.token() != 18) {
            return parse(null);
        }
        String stringVal = this.lexer.stringVal();
        this.lexer.nextToken(16);
        return stringVal;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x028f, code lost:
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x029a, code lost:
        if (r3.token() != 13) goto L_0x02ed;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x029c, code lost:
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02a7, code lost:
        if ((r17.config.getDeserializer(r6) instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L_0x02b0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a9, code lost:
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r6, r17.config);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02b0, code lost:
        r0 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02b1, code lost:
        if (r0 != null) goto L_0x02e0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02b5, code lost:
        if (r6 != java.lang.Cloneable.class) goto L_0x02bd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02b7, code lost:
        r0 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02c3, code lost:
        if ("java.util.Collections$EmptyMap".equals(r5) == false) goto L_0x02ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02c5, code lost:
        r0 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02d0, code lost:
        if ("java.util.Collections$UnmodifiableMap".equals(r5) == false) goto L_0x02dc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02d2, code lost:
        r0 = java.util.Collections.unmodifiableMap(new java.util.HashMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02dc, code lost:
        r0 = r6.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02e0, code lost:
        setContext(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02e3, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02e4, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02ec, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ed, code lost:
        setResolveStatus(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02f3, code lost:
        if (r17.context == null) goto L_0x0306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f5, code lost:
        if (r19 == null) goto L_0x0306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02f9, code lost:
        if ((r19 instanceof java.lang.Integer) != false) goto L_0x0306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0301, code lost:
        if ((r17.context.fieldName instanceof java.lang.Integer) != false) goto L_0x0306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0303, code lost:
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x030a, code lost:
        if (r18.size() <= 0) goto L_0x031d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x030c, code lost:
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r6, r17.config);
        setResolveStatus(0);
        parseObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0319, code lost:
        setContext(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x031c, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x031d, code lost:
        r0 = r17.config.getDeserializer(r6);
        r3 = r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x032d, code lost:
        if (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class.isAssignableFrom(r3) == false) goto L_0x033c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0331, code lost:
        if (r3 == com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class) goto L_0x033c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0335, code lost:
        if (r3 == com.alibaba.fastjson.parser.deserializer.ThrowableDeserializer.class) goto L_0x033c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0337, code lost:
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x033e, code lost:
        if ((r0 instanceof com.alibaba.fastjson.parser.deserializer.MapDeserializer) == false) goto L_0x0344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0340, code lost:
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0344, code lost:
        r0 = r0.deserialze(r17, r6, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0348, code lost:
        setContext(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x034b, code lost:
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021a A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0414 A[Catch: all -> 0x069e, TRY_LEAVE, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x041d A[Catch: all -> 0x069e, TRY_ENTER, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x045a A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0488 A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04e2 A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05e8 A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05f4 A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0600 A[Catch: all -> 0x069e, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0615 A[Catch: all -> 0x069e, TRY_ENTER, TryCatch #3 {all -> 0x069e, blocks: (B:28:0x007f, B:31:0x0092, B:34:0x00aa, B:37:0x00bc, B:38:0x00da, B:41:0x00df, B:43:0x00ea, B:45:0x00ee, B:47:0x00f4, B:49:0x00fa, B:50:0x00fd, B:57:0x010c, B:59:0x0114, B:62:0x0126, B:63:0x013e, B:64:0x013f, B:65:0x0144, B:75:0x0157, B:76:0x015d, B:78:0x0164, B:79:0x0169, B:80:0x016d, B:85:0x017a, B:86:0x017f, B:89:0x0187, B:90:0x01a1, B:91:0x01a2, B:92:0x01bc, B:98:0x01c6, B:100:0x01ce, B:103:0x01df, B:104:0x01ff, B:105:0x0200, B:106:0x0205, B:107:0x0206, B:109:0x0210, B:111:0x021a, B:112:0x0220, B:114:0x022b, B:116:0x0233, B:120:0x0249, B:122:0x0257, B:124:0x025e, B:126:0x0264, B:131:0x0271, B:134:0x0277, B:137:0x0287, B:138:0x028f, B:140:0x029c, B:141:0x029f, B:143:0x02a9, B:148:0x02b7, B:149:0x02bd, B:151:0x02c5, B:152:0x02ca, B:154:0x02d2, B:155:0x02dc, B:159:0x02e5, B:160:0x02ec, B:161:0x02ed, B:164:0x02f7, B:166:0x02fb, B:168:0x0303, B:169:0x0306, B:171:0x030c, B:174:0x031d, B:180:0x0337, B:181:0x033c, B:183:0x0340, B:184:0x0344, B:192:0x0355, B:194:0x035b, B:196:0x0363, B:198:0x036d, B:200:0x037e, B:203:0x0388, B:205:0x0390, B:207:0x0394, B:209:0x039c, B:212:0x03a2, B:214:0x03a6, B:215:0x03ab, B:217:0x03b3, B:219:0x03b7, B:220:0x03ba, B:221:0x03c6, B:224:0x03cf, B:226:0x03d3, B:227:0x03d6, B:229:0x03da, B:230:0x03de, B:231:0x03ea, B:233:0x03f4, B:235:0x0401, B:236:0x040c, B:238:0x0414, B:241:0x041d, B:242:0x0437, B:243:0x0438, B:244:0x0456, B:247:0x045a, B:249:0x045e, B:251:0x0464, B:253:0x046a, B:254:0x046e, B:259:0x0478, B:265:0x0488, B:267:0x0497, B:269:0x04a2, B:270:0x04aa, B:271:0x04ad, B:278:0x04bd, B:280:0x04c7, B:281:0x04cc, B:282:0x04d6, B:283:0x04d9, B:285:0x04e2, B:289:0x04ef, B:292:0x04ff, B:293:0x051f, B:296:0x0524, B:298:0x052e, B:300:0x0536, B:301:0x0539, B:303:0x0544, B:304:0x0548, B:306:0x0553, B:309:0x055a, B:312:0x0566, B:313:0x056b, B:316:0x0570, B:318:0x0575, B:322:0x0580, B:324:0x0588, B:326:0x059d, B:327:0x05a8, B:328:0x05af, B:330:0x05bc, B:332:0x05c2, B:335:0x05c8, B:337:0x05ce, B:339:0x05d6, B:342:0x05e8, B:345:0x05f0, B:347:0x05f4, B:348:0x05fb, B:350:0x0600, B:351:0x0603, B:353:0x060b, B:356:0x0615, B:359:0x061f, B:360:0x0624, B:361:0x0629, B:362:0x0643, B:363:0x0644, B:365:0x0656, B:368:0x065d, B:371:0x0669, B:372:0x0689, B:373:0x068a, B:374:0x0691, B:375:0x0692, B:376:0x0697, B:377:0x0698, B:378:0x069d), top: B:389:0x007f, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x060b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x04eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseObject(Map map, Object obj) {
        ParseContext parseContext;
        Throwable th;
        Object obj2;
        boolean z;
        char current;
        Object obj3;
        Object obj4;
        char current2;
        Number number;
        Map map2;
        boolean z2;
        Object obj5;
        Object obj6;
        Class<?> cls;
        Object obj7;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken();
            return null;
        } else if (jSONLexer.token() == 13) {
            jSONLexer.nextToken();
            return map;
        } else if (jSONLexer.token() == 4 && jSONLexer.stringVal().length() == 0) {
            jSONLexer.nextToken();
            return map;
        } else if (jSONLexer.token() == 12 || jSONLexer.token() == 16) {
            ParseContext parseContext2 = this.context;
            try {
                boolean z3 = map instanceof JSONObject;
                Map<String, Object> innerMap = z3 ? ((JSONObject) map).getInnerMap() : map;
                parseContext = parseContext2;
                boolean z4 = false;
                while (true) {
                    try {
                        jSONLexer.skipWhitespace();
                        char current3 = jSONLexer.getCurrent();
                        if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                            while (current3 == ',') {
                                jSONLexer.next();
                                jSONLexer.skipWhitespace();
                                current3 = jSONLexer.getCurrent();
                            }
                        }
                        boolean z5 = true;
                        if (current3 == '\"') {
                            Object scanSymbol = jSONLexer.scanSymbol(this.symbolTable, '\"');
                            jSONLexer.skipWhitespace();
                            obj2 = scanSymbol;
                            if (jSONLexer.getCurrent() != ':') {
                                throw new JSONException("expect ':' at " + jSONLexer.pos() + ", name " + scanSymbol);
                            }
                        } else if (current3 == '}') {
                            jSONLexer.next();
                            jSONLexer.resetStringPosition();
                            jSONLexer.nextToken();
                            if (!z4) {
                                if (this.context != null && obj == this.context.fieldName && map == this.context.object) {
                                    parseContext = this.context;
                                } else {
                                    ParseContext context = setContext(map, obj);
                                    if (parseContext == null) {
                                        parseContext = context;
                                    }
                                }
                            }
                            setContext(parseContext);
                            return map;
                        } else if (current3 == '\'') {
                            if (jSONLexer.isEnabled(Feature.AllowSingleQuotes)) {
                                Object scanSymbol2 = jSONLexer.scanSymbol(this.symbolTable, '\'');
                                jSONLexer.skipWhitespace();
                                if (jSONLexer.getCurrent() == ':') {
                                    obj2 = scanSymbol2;
                                } else {
                                    throw new JSONException("expect ':' at " + jSONLexer.pos());
                                }
                            } else {
                                throw new JSONException("syntax error");
                            }
                        } else if (current3 == 26) {
                            throw new JSONException("syntax error");
                        } else if (current3 == ',') {
                            throw new JSONException("syntax error");
                        } else if ((current3 < '0' || current3 > '9') && current3 != '-') {
                            if (!(current3 == '{' || current3 == '[')) {
                                if (jSONLexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                                    Object scanSymbolUnQuoted = jSONLexer.scanSymbolUnQuoted(this.symbolTable);
                                    jSONLexer.skipWhitespace();
                                    char current4 = jSONLexer.getCurrent();
                                    if (current4 == ':') {
                                        obj2 = scanSymbolUnQuoted;
                                    } else {
                                        throw new JSONException("expect ':' at " + jSONLexer.pos() + ", actual " + current4);
                                    }
                                } else {
                                    throw new JSONException("syntax error");
                                }
                            }
                            int i = this.objectKeyLevel;
                            this.objectKeyLevel = i + 1;
                            if (i <= 512) {
                                jSONLexer.nextToken();
                                obj2 = parse();
                                z = true;
                                if (!z) {
                                    jSONLexer.next();
                                    jSONLexer.skipWhitespace();
                                }
                                current = jSONLexer.getCurrent();
                                jSONLexer.resetStringPosition();
                                if (obj2 == JSON.DEFAULT_TYPE_KEY || jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                    obj3 = null;
                                    if (obj2 == "$ref" || parseContext == null || (!(map == null || map.size() == 0) || jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect))) {
                                        if (!z4) {
                                            if (this.context != null && obj == this.context.fieldName && map == this.context.object) {
                                                parseContext = this.context;
                                            } else {
                                                parseContext = setContext(map, obj);
                                                if (parseContext != null) {
                                                    parseContext = parseContext;
                                                }
                                                z4 = true;
                                            }
                                        }
                                        if (map.getClass() == JSONObject.class && obj2 == null) {
                                            obj2 = "null";
                                        }
                                        if (current != '\"') {
                                            jSONLexer.scanString();
                                            String stringVal = jSONLexer.stringVal();
                                            Number number2 = stringVal;
                                            if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                                                JSONScanner jSONScanner = new JSONScanner(stringVal);
                                                Date date = stringVal;
                                                if (jSONScanner.scanISO8601DateIfMatch()) {
                                                    date = jSONScanner.getCalendar().getTime();
                                                }
                                                jSONScanner.close();
                                                number2 = date;
                                            }
                                            innerMap.put(obj2, number2);
                                            obj4 = number2;
                                        } else if ((current >= '0' && current <= '9') || current == '-') {
                                            jSONLexer.scanNumber();
                                            if (jSONLexer.token() == 2) {
                                                number = jSONLexer.integerValue();
                                            } else {
                                                number = jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
                                            }
                                            innerMap.put(obj2, number);
                                            obj4 = number;
                                        } else if (current == '[') {
                                            jSONLexer.nextToken();
                                            Collection jSONArray = new JSONArray();
                                            if (obj != null) {
                                                obj.getClass();
                                            }
                                            if (obj == null) {
                                                setContext(parseContext);
                                            }
                                            parseArray(jSONArray, obj2);
                                            Object[] objArr = jSONArray;
                                            if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                                objArr = jSONArray.toArray();
                                            }
                                            innerMap.put(obj2, objArr);
                                            if (jSONLexer.token() == 13) {
                                                jSONLexer.nextToken();
                                                setContext(parseContext);
                                                return map;
                                            } else if (jSONLexer.token() != 16) {
                                                throw new JSONException("syntax error");
                                            }
                                        } else if (current == '{') {
                                            jSONLexer.nextToken();
                                            boolean z6 = obj != null && obj.getClass() == Integer.class;
                                            if (jSONLexer.isEnabled(Feature.CustomMapDeserializer)) {
                                                MapDeserializer mapDeserializer = (MapDeserializer) this.config.getDeserializer(Map.class);
                                                if ((jSONLexer.getFeatures() & Feature.OrderedField.mask) != 0) {
                                                    map2 = mapDeserializer.createMap(Map.class, jSONLexer.getFeatures());
                                                } else {
                                                    map2 = mapDeserializer.createMap(Map.class);
                                                }
                                            } else {
                                                map2 = new JSONObject(jSONLexer.isEnabled(Feature.OrderedField));
                                            }
                                            ParseContext context2 = !z6 ? setContext(parseContext, map2, obj2) : null;
                                            if (this.fieldTypeResolver != null) {
                                                Type resolve = this.fieldTypeResolver.resolve(map, obj2 != null ? obj2.toString() : null);
                                                if (resolve != null) {
                                                    obj5 = this.config.getDeserializer(resolve).deserialze(this, resolve, obj2);
                                                    z2 = true;
                                                    if (!z2) {
                                                        obj5 = parseObject(map2, obj2);
                                                    }
                                                    if (!(context2 == null || map2 == obj5)) {
                                                        context2.object = map;
                                                    }
                                                    if (obj2 != null) {
                                                        checkMapResolve(map, obj2.toString());
                                                    }
                                                    innerMap.put(obj2, obj5);
                                                    if (z6) {
                                                        setContext(obj5, obj2);
                                                    }
                                                    if (jSONLexer.token() != 13) {
                                                        jSONLexer.nextToken();
                                                        setContext(parseContext);
                                                        setContext(parseContext);
                                                        return map;
                                                    } else if (jSONLexer.token() != 16) {
                                                        throw new JSONException("syntax error, " + jSONLexer.tokenName());
                                                    } else if (z6) {
                                                        popContext();
                                                    } else {
                                                        setContext(parseContext);
                                                    }
                                                }
                                            }
                                            obj5 = null;
                                            z2 = false;
                                            if (!z2) {
                                            }
                                            if (context2 == null) {
                                                context2.object = map;
                                            }
                                            if (obj2 != null) {
                                            }
                                            innerMap.put(obj2, obj5);
                                            if (z6) {
                                            }
                                            if (jSONLexer.token() != 13) {
                                            }
                                        } else {
                                            jSONLexer.nextToken();
                                            innerMap.put(obj2, parse());
                                            if (jSONLexer.token() == 13) {
                                                jSONLexer.nextToken();
                                                setContext(parseContext);
                                                return map;
                                            } else if (jSONLexer.token() != 16) {
                                                throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + obj2);
                                            }
                                        }
                                        jSONLexer.skipWhitespace();
                                        current2 = jSONLexer.getCurrent();
                                        if (current2 != ',') {
                                            jSONLexer.next();
                                        } else if (current2 == '}') {
                                            jSONLexer.next();
                                            jSONLexer.resetStringPosition();
                                            jSONLexer.nextToken();
                                            setContext(obj4, obj2);
                                            setContext(parseContext);
                                            return map;
                                        } else {
                                            throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + obj2);
                                        }
                                    } else {
                                        jSONLexer.nextToken(4);
                                        if (jSONLexer.token() == 4) {
                                            String stringVal2 = jSONLexer.stringVal();
                                            jSONLexer.nextToken(13);
                                            if (jSONLexer.token() == 16) {
                                                innerMap.put(obj2, stringVal2);
                                            } else if ("@".equals(stringVal2)) {
                                                if (this.context != null) {
                                                    ParseContext parseContext3 = this.context;
                                                    obj6 = parseContext3.object;
                                                    if (!(obj6 instanceof Object[]) && !(obj6 instanceof Collection)) {
                                                        if (parseContext3.parent != null) {
                                                            obj6 = parseContext3.parent.object;
                                                        }
                                                    }
                                                    if (jSONLexer.token() != 13) {
                                                        jSONLexer.nextToken(16);
                                                        setContext(parseContext);
                                                        return obj6;
                                                    }
                                                    throw new JSONException("syntax error, " + jSONLexer.info());
                                                }
                                                obj6 = null;
                                                if (jSONLexer.token() != 13) {
                                                }
                                            } else if ("..".equals(stringVal2)) {
                                                if (parseContext.object != null) {
                                                    obj6 = parseContext.object;
                                                    if (jSONLexer.token() != 13) {
                                                    }
                                                } else {
                                                    addResolveTask(new ResolveTask(parseContext, stringVal2));
                                                    setResolveStatus(1);
                                                    obj6 = null;
                                                    if (jSONLexer.token() != 13) {
                                                    }
                                                }
                                            } else if ("$".equals(stringVal2)) {
                                                ParseContext parseContext4 = parseContext;
                                                while (parseContext4.parent != null) {
                                                    parseContext4 = parseContext4.parent;
                                                }
                                                if (parseContext4.object != null) {
                                                    obj6 = parseContext4.object;
                                                    if (jSONLexer.token() != 13) {
                                                    }
                                                } else {
                                                    addResolveTask(new ResolveTask(parseContext4, stringVal2));
                                                    setResolveStatus(1);
                                                    obj6 = null;
                                                    if (jSONLexer.token() != 13) {
                                                    }
                                                }
                                            } else if (JSONPath.compile(stringVal2).isRef()) {
                                                addResolveTask(new ResolveTask(parseContext, stringVal2));
                                                setResolveStatus(1);
                                                obj6 = null;
                                                if (jSONLexer.token() != 13) {
                                                }
                                            } else {
                                                obj6 = new JSONObject().fluentPut("$ref", stringVal2);
                                                if (jSONLexer.token() != 13) {
                                                }
                                            }
                                        } else {
                                            throw new JSONException("illegal ref, " + JSONToken.name(jSONLexer.token()));
                                        }
                                    }
                                } else {
                                    String scanSymbol3 = jSONLexer.scanSymbol(this.symbolTable, '\"');
                                    if (!jSONLexer.isEnabled(Feature.IgnoreAutoType)) {
                                        if (map == null || !map.getClass().getName().equals(scanSymbol3)) {
                                            for (int i2 = 0; i2 < scanSymbol3.length(); i2++) {
                                                char charAt = scanSymbol3.charAt(i2);
                                                if (charAt >= '0' && charAt <= '9') {
                                                }
                                                z5 = false;
                                            }
                                            if (!z5) {
                                                obj3 = null;
                                                cls = this.config.checkAutoType(scanSymbol3, null, jSONLexer.getFeatures());
                                            } else {
                                                obj3 = null;
                                                cls = null;
                                            }
                                        } else {
                                            cls = map.getClass();
                                            obj3 = null;
                                        }
                                        if (cls != null) {
                                            break;
                                        }
                                        innerMap.put(JSON.DEFAULT_TYPE_KEY, scanSymbol3);
                                    } else {
                                        obj3 = null;
                                    }
                                }
                            } else {
                                throw new JSONException("object key level > 512");
                            }
                        } else {
                            jSONLexer.resetStringPosition();
                            jSONLexer.scanNumber();
                            try {
                                if (jSONLexer.token() == 2) {
                                    obj7 = jSONLexer.integerValue();
                                } else {
                                    obj7 = jSONLexer.decimalValue(true);
                                }
                                if (!jSONLexer.isEnabled(Feature.NonStringKeyAsString)) {
                                    if (z3) {
                                    }
                                    if (jSONLexer.getCurrent() != ':') {
                                        obj2 = obj7;
                                    } else {
                                        throw new JSONException("parse number key error" + jSONLexer.info());
                                    }
                                }
                                obj7 = obj7.toString();
                                if (jSONLexer.getCurrent() != ':') {
                                }
                            } catch (NumberFormatException unused) {
                                throw new JSONException("parse number key error" + jSONLexer.info());
                            }
                        }
                        z = false;
                        if (!z) {
                        }
                        current = jSONLexer.getCurrent();
                        jSONLexer.resetStringPosition();
                        if (obj2 == JSON.DEFAULT_TYPE_KEY) {
                        }
                        obj3 = null;
                        if (obj2 == "$ref") {
                        }
                        if (!z4) {
                        }
                        if (map.getClass() == JSONObject.class) {
                            obj2 = "null";
                        }
                        if (current != '\"') {
                        }
                        jSONLexer.skipWhitespace();
                        current2 = jSONLexer.getCurrent();
                        if (current2 != ',') {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        setContext(parseContext);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                parseContext = parseContext2;
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + jSONLexer.tokenName() + ", " + jSONLexer.info());
        }
    }

    public void popContext() {
        if (!this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            this.context = this.context.parent;
            int i = this.contextArrayIndex;
            if (i > 0) {
                this.contextArrayIndex = i - 1;
                this.contextArray[this.contextArrayIndex] = null;
            }
        }
    }

    public Object resolveReference(String str) {
        if (this.contextArray == null) {
            return null;
        }
        int i = 0;
        while (true) {
            ParseContext[] parseContextArr = this.contextArray;
            if (i >= parseContextArr.length || i >= this.contextArrayIndex) {
                break;
            }
            ParseContext parseContext = parseContextArr[i];
            if (parseContext.toString().equals(str)) {
                return parseContext.object;
            }
            i++;
        }
        return null;
    }

    public void setConfig(ParserConfig parserConfig) {
        this.config = parserConfig;
    }

    public void setContext(ParseContext parseContext) {
        if (!this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            this.context = parseContext;
        }
    }

    public void setDateFomrat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public void setFieldTypeResolver(FieldTypeResolver fieldTypeResolver) {
        this.fieldTypeResolver = fieldTypeResolver;
    }

    public void setResolveStatus(int i) {
        this.resolveStatus = i;
    }

    public void throwException(int i) {
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(this.lexer.token()));
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(str, new JSONScanner(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public Object parse(Object obj) {
        JSONLexer jSONLexer = this.lexer;
        int i = jSONLexer.token();
        if (i == 2) {
            Number integerValue = jSONLexer.integerValue();
            jSONLexer.nextToken();
            return integerValue;
        } else if (i == 3) {
            Number decimalValue = jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
            jSONLexer.nextToken();
            return decimalValue;
        } else if (i == 4) {
            String stringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                JSONScanner jSONScanner = new JSONScanner(stringVal);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch()) {
                        return jSONScanner.getCalendar().getTime();
                    }
                } finally {
                    jSONScanner.close();
                }
            }
            return stringVal;
        } else if (i == 12) {
            return parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), obj);
        } else {
            if (i == 14) {
                JSONArray jSONArray = new JSONArray();
                parseArray(jSONArray, obj);
                return jSONLexer.isEnabled(Feature.UseObjectArray) ? jSONArray.toArray() : jSONArray;
            } else if (i != 18) {
                if (i != 26) {
                    switch (i) {
                        case 6:
                            jSONLexer.nextToken();
                            return Boolean.TRUE;
                        case 7:
                            jSONLexer.nextToken();
                            return Boolean.FALSE;
                        case 8:
                            jSONLexer.nextToken();
                            return null;
                        case 9:
                            jSONLexer.nextToken(18);
                            if (jSONLexer.token() == 18) {
                                jSONLexer.nextToken(10);
                                accept(10);
                                long longValue = jSONLexer.integerValue().longValue();
                                accept(2);
                                accept(11);
                                return new Date(longValue);
                            }
                            throw new JSONException("syntax error");
                        default:
                            switch (i) {
                                case 20:
                                    if (jSONLexer.isBlankInput()) {
                                        return null;
                                    }
                                    throw new JSONException("unterminated json string, " + jSONLexer.info());
                                case 21:
                                    jSONLexer.nextToken();
                                    HashSet hashSet = new HashSet();
                                    parseArray(hashSet, obj);
                                    return hashSet;
                                case 22:
                                    jSONLexer.nextToken();
                                    TreeSet treeSet = new TreeSet();
                                    parseArray(treeSet, obj);
                                    return treeSet;
                                case 23:
                                    jSONLexer.nextToken();
                                    return null;
                                default:
                                    throw new JSONException("syntax error, " + jSONLexer.info());
                            }
                    }
                } else {
                    byte[] bytesValue = jSONLexer.bytesValue();
                    jSONLexer.nextToken();
                    return bytesValue;
                }
            } else if ("NaN".equals(jSONLexer.stringVal())) {
                jSONLexer.nextToken();
                return null;
            } else {
                throw new JSONException("syntax error, " + jSONLexer.info());
            }
        }
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(str, new JSONScanner(str, i), parserConfig);
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public ParseContext setContext(Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return setContext(this.context, obj, obj2);
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(cArr, new JSONScanner(cArr, i, i2), parserConfig);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.getGlobalInstance());
    }

    /* JADX WARN: Finally extract failed */
    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer objectDeserializer;
        int i = this.lexer.token();
        if (i == 21 || i == 22) {
            this.lexer.nextToken();
            i = this.lexer.token();
        }
        if (i == 14) {
            if (Integer.TYPE == type) {
                objectDeserializer = IntegerCodec.instance;
                this.lexer.nextToken(2);
            } else if (String.class == type) {
                objectDeserializer = StringCodec.instance;
                this.lexer.nextToken(4);
            } else {
                objectDeserializer = this.config.getDeserializer(type);
                this.lexer.nextToken(objectDeserializer.getFastMatchToken());
            }
            ParseContext parseContext = this.context;
            setContext(collection, obj);
            int i2 = 0;
            while (true) {
                try {
                    if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (this.lexer.token() == 16) {
                            this.lexer.nextToken();
                        }
                    }
                    if (this.lexer.token() == 15) {
                        setContext(parseContext);
                        this.lexer.nextToken(16);
                        return;
                    }
                    Object obj2 = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.instance.deserialze(this, null, null));
                    } else if (String.class == type) {
                        if (this.lexer.token() == 4) {
                            obj2 = this.lexer.stringVal();
                            this.lexer.nextToken(16);
                        } else {
                            Object parse = parse();
                            if (parse != null) {
                                obj2 = parse.toString();
                            }
                        }
                        collection.add(obj2);
                    } else {
                        if (this.lexer.token() == 8) {
                            this.lexer.nextToken();
                        } else {
                            obj2 = objectDeserializer.deserialze(this, type, Integer.valueOf(i2));
                        }
                        collection.add(obj2);
                        checkListResolve(collection);
                    }
                    if (this.lexer.token() == 16) {
                        this.lexer.nextToken(objectDeserializer.getFastMatchToken());
                    }
                    i2++;
                } catch (Throwable th) {
                    setContext(parseContext);
                    throw th;
                }
            }
        } else {
            throw new JSONException("expect '[', but " + JSONToken.name(i) + ", " + this.lexer.info());
        }
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        this.context = new ParseContext(parseContext, obj, obj2);
        addContext(this.context);
        return this.context;
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this((Object) null, jSONLexer, parserConfig);
    }

    public final void accept(int i, int i2) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken(i2);
        } else {
            throwException(i);
        }
    }

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.objectKeyLevel = 0;
        this.autoTypeAccept = null;
        this.lexer = jSONLexer;
        this.input = obj;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char current = jSONLexer.getCurrent();
        if (current == '{') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 12;
        } else if (current == '[') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 14;
        } else {
            jSONLexer.nextToken();
        }
    }

    public Object[] parseArray(Type[] typeArr) {
        Object obj;
        Class<?> cls;
        boolean z;
        Class cls2;
        int i = 8;
        if (this.lexer.token() == 8) {
            this.lexer.nextToken(16);
            return null;
        }
        int i2 = 14;
        if (this.lexer.token() == 14) {
            Object[] objArr = new Object[typeArr.length];
            if (typeArr.length == 0) {
                this.lexer.nextToken(15);
                if (this.lexer.token() == 15) {
                    this.lexer.nextToken(16);
                    return new Object[0];
                }
                throw new JSONException("syntax error");
            }
            this.lexer.nextToken(2);
            int i3 = 0;
            while (i3 < typeArr.length) {
                if (this.lexer.token() == i) {
                    this.lexer.nextToken(16);
                    obj = null;
                } else {
                    Type type = typeArr[i3];
                    if (type == Integer.TYPE || type == Integer.class) {
                        if (this.lexer.token() == 2) {
                            obj = Integer.valueOf(this.lexer.intValue());
                            this.lexer.nextToken(16);
                        } else {
                            obj = TypeUtils.cast(parse(), type, this.config);
                        }
                    } else if (type != String.class) {
                        if (i3 != typeArr.length - 1 || !(type instanceof Class) || (((cls2 = (Class) type) == byte[].class || cls2 == char[].class) && this.lexer.token() == 4)) {
                            cls = null;
                            z = false;
                        } else {
                            z = cls2.isArray();
                            cls = cls2.getComponentType();
                        }
                        if (!z || this.lexer.token() == i2) {
                            obj = this.config.getDeserializer(type).deserialze(this, type, Integer.valueOf(i3));
                        } else {
                            ArrayList arrayList = new ArrayList();
                            ObjectDeserializer deserializer = this.config.getDeserializer(cls);
                            int fastMatchToken = deserializer.getFastMatchToken();
                            if (this.lexer.token() != 15) {
                                while (true) {
                                    arrayList.add(deserializer.deserialze(this, type, null));
                                    if (this.lexer.token() != 16) {
                                        break;
                                    }
                                    this.lexer.nextToken(fastMatchToken);
                                }
                                if (this.lexer.token() != 15) {
                                    throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
                                }
                            }
                            obj = TypeUtils.cast(arrayList, type, this.config);
                        }
                    } else if (this.lexer.token() == 4) {
                        obj = this.lexer.stringVal();
                        this.lexer.nextToken(16);
                    } else {
                        obj = TypeUtils.cast(parse(), type, this.config);
                    }
                }
                objArr[i3] = obj;
                if (this.lexer.token() == 15) {
                    break;
                } else if (this.lexer.token() == 16) {
                    if (i3 == typeArr.length - 1) {
                        this.lexer.nextToken(15);
                    } else {
                        this.lexer.nextToken(2);
                    }
                    i3++;
                    i = 8;
                    i2 = 14;
                } else {
                    throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
                }
            }
            if (this.lexer.token() == 15) {
                this.lexer.nextToken(16);
                return objArr;
            }
            throw new JSONException("syntax error");
        }
        throw new JSONException("syntax error : " + this.lexer.tokenName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0236, code lost:
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object parse(PropertyProcessable propertyProcessable, Object obj) {
        String str;
        int i = 0;
        if (this.lexer.token() != 12) {
            String str2 = "syntax error, expect {, actual " + this.lexer.tokenName();
            if (obj instanceof String) {
                str2 = (str2 + ", fieldName ") + obj;
            }
            String str3 = (str2 + ", ") + this.lexer.info();
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            if (jSONArray.size() == 1) {
                Object obj2 = jSONArray.get(0);
                if (obj2 instanceof JSONObject) {
                    return (JSONObject) obj2;
                }
            }
            throw new JSONException(str3);
        }
        ParseContext parseContext = this.context;
        while (true) {
            try {
                this.lexer.skipWhitespace();
                char current = this.lexer.getCurrent();
                if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current == ',') {
                        this.lexer.next();
                        this.lexer.skipWhitespace();
                        current = this.lexer.getCurrent();
                    }
                }
                if (current == '\"') {
                    str = this.lexer.scanSymbol(this.symbolTable, '\"');
                    this.lexer.skipWhitespace();
                    if (this.lexer.getCurrent() != ':') {
                        throw new JSONException("expect ':' at " + this.lexer.pos());
                    }
                } else if (current == '}') {
                    this.lexer.next();
                    this.lexer.resetStringPosition();
                    this.lexer.nextToken(16);
                    return propertyProcessable;
                } else if (current == '\'') {
                    if (this.lexer.isEnabled(Feature.AllowSingleQuotes)) {
                        str = this.lexer.scanSymbol(this.symbolTable, '\'');
                        this.lexer.skipWhitespace();
                        if (this.lexer.getCurrent() != ':') {
                            throw new JSONException("expect ':' at " + this.lexer.pos());
                        }
                    } else {
                        throw new JSONException("syntax error");
                    }
                } else if (this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                    str = this.lexer.scanSymbolUnQuoted(this.symbolTable);
                    this.lexer.skipWhitespace();
                    char current2 = this.lexer.getCurrent();
                    if (current2 != ':') {
                        throw new JSONException("expect ':' at " + this.lexer.pos() + ", actual " + current2);
                    }
                } else {
                    throw new JSONException("syntax error");
                }
                this.lexer.next();
                this.lexer.skipWhitespace();
                this.lexer.getCurrent();
                this.lexer.resetStringPosition();
                Object obj3 = null;
                if (str != JSON.DEFAULT_TYPE_KEY || this.lexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                    this.lexer.nextToken();
                    if (i != 0) {
                        setContext(parseContext);
                    }
                    Type type = propertyProcessable.getType(str);
                    if (this.lexer.token() == 8) {
                        this.lexer.nextToken();
                    } else {
                        obj3 = parseObject(type, str);
                    }
                    propertyProcessable.apply(str, obj3);
                    setContext(parseContext, obj3, str);
                    setContext(parseContext);
                    int i2 = this.lexer.token();
                    if (i2 == 20 || i2 == 15) {
                        break;
                    } else if (i2 == 13) {
                        this.lexer.nextToken();
                        return propertyProcessable;
                    }
                } else {
                    Class<?> checkAutoType = this.config.checkAutoType(this.lexer.scanSymbol(this.symbolTable, '\"'), null, this.lexer.getFeatures());
                    if (Map.class.isAssignableFrom(checkAutoType)) {
                        this.lexer.nextToken(16);
                        if (this.lexer.token() == 13) {
                            this.lexer.nextToken(16);
                            return propertyProcessable;
                        }
                    } else {
                        ObjectDeserializer deserializer = this.config.getDeserializer(checkAutoType);
                        this.lexer.nextToken(16);
                        setResolveStatus(2);
                        if (parseContext != null && !(obj instanceof Integer)) {
                            popContext();
                        }
                        return (Map) deserializer.deserialze(this, checkAutoType, obj);
                    }
                }
                i++;
            } finally {
                setContext(parseContext);
            }
        }
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    public final void parseArray(Collection collection, Object obj) {
        Number number;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 21 || jSONLexer.token() == 22) {
            jSONLexer.nextToken();
        }
        if (jSONLexer.token() == 14) {
            jSONLexer.nextToken(4);
            ParseContext parseContext = this.context;
            if (parseContext == null || parseContext.level <= 512) {
                ParseContext parseContext2 = this.context;
                setContext(collection, obj);
                int i = 0;
                while (true) {
                    try {
                        if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                            while (jSONLexer.token() == 16) {
                                jSONLexer.nextToken();
                            }
                        }
                        int i2 = jSONLexer.token();
                        Number number2 = null;
                        number2 = null;
                        if (i2 == 2) {
                            Number integerValue = jSONLexer.integerValue();
                            jSONLexer.nextToken(16);
                            number2 = integerValue;
                        } else if (i2 == 3) {
                            if (jSONLexer.isEnabled(Feature.UseBigDecimal)) {
                                number = jSONLexer.decimalValue(true);
                            } else {
                                number = jSONLexer.decimalValue(false);
                            }
                            jSONLexer.nextToken(16);
                            number2 = number;
                        } else if (i2 == 4) {
                            String stringVal = jSONLexer.stringVal();
                            jSONLexer.nextToken(16);
                            number2 = stringVal;
                            if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                                JSONScanner jSONScanner = new JSONScanner(stringVal);
                                Date date = stringVal;
                                if (jSONScanner.scanISO8601DateIfMatch()) {
                                    date = jSONScanner.getCalendar().getTime();
                                }
                                jSONScanner.close();
                                number2 = date;
                            }
                        } else if (i2 == 6) {
                            Boolean bool = Boolean.TRUE;
                            jSONLexer.nextToken(16);
                            number2 = bool;
                        } else if (i2 == 7) {
                            Boolean bool2 = Boolean.FALSE;
                            jSONLexer.nextToken(16);
                            number2 = bool2;
                        } else if (i2 == 8) {
                            jSONLexer.nextToken(4);
                        } else if (i2 == 12) {
                            number2 = parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), Integer.valueOf(i));
                        } else if (i2 == 20) {
                            throw new JSONException("unclosed jsonArray");
                        } else if (i2 == 23) {
                            jSONLexer.nextToken(4);
                        } else if (i2 == 14) {
                            JSONArray jSONArray = new JSONArray();
                            parseArray(jSONArray, Integer.valueOf(i));
                            number2 = jSONArray;
                            if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                number2 = jSONArray.toArray();
                            }
                        } else if (i2 != 15) {
                            number2 = parse();
                        } else {
                            jSONLexer.nextToken(16);
                            return;
                        }
                        collection.add(number2);
                        checkListResolve(collection);
                        if (jSONLexer.token() == 16) {
                            jSONLexer.nextToken(4);
                        }
                        i++;
                    } finally {
                        setContext(parseContext2);
                    }
                }
            } else {
                throw new JSONException("array level > 512");
            }
        } else {
            throw new JSONException("syntax error, expect [, actual " + JSONToken.name(jSONLexer.token()) + ", pos " + jSONLexer.pos() + ", fieldName " + obj);
        }
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    public <T> T parseObject(Type type, Object obj) {
        int i = this.lexer.token();
        if (i == 8) {
            this.lexer.nextToken();
            return null;
        }
        if (i == 4) {
            if (type == byte[].class) {
                T t = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t;
            } else if (type == char[].class) {
                String stringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) stringVal.toCharArray();
            }
        }
        ObjectDeserializer deserializer = this.config.getDeserializer(type);
        try {
            if (deserializer.getClass() != JavaBeanDeserializer.class) {
                return (T) deserializer.deserialze(this, type, obj);
            }
            if (!(this.lexer.token() == 12 || this.lexer.token() == 14)) {
                throw new JSONException("syntax error,except start with { or [,but actually start with " + this.lexer.tokenName());
            }
            return (T) ((JavaBeanDeserializer) deserializer).deserialze(this, type, obj, 0);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    public void parseObject(Object obj) {
        Object obj2;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
        if (this.lexer.token() == 12 || this.lexer.token() == 16) {
            while (true) {
                String scanSymbol = this.lexer.scanSymbol(this.symbolTable);
                if (scanSymbol == null) {
                    if (this.lexer.token() == 13) {
                        this.lexer.nextToken(16);
                        return;
                    } else if (this.lexer.token() == 16 && this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    }
                }
                FieldDeserializer fieldDeserializer = javaBeanDeserializer != null ? javaBeanDeserializer.getFieldDeserializer(scanSymbol) : null;
                if (fieldDeserializer != null) {
                    FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                    Class<?> cls2 = fieldInfo.fieldClass;
                    Type type = fieldInfo.fieldType;
                    if (cls2 == Integer.TYPE) {
                        this.lexer.nextTokenWithColon(2);
                        obj2 = IntegerCodec.instance.deserialze(this, type, null);
                    } else if (cls2 == String.class) {
                        this.lexer.nextTokenWithColon(4);
                        obj2 = StringCodec.deserialze(this);
                    } else if (cls2 == Long.TYPE) {
                        this.lexer.nextTokenWithColon(2);
                        obj2 = LongCodec.instance.deserialze(this, type, null);
                    } else {
                        ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                        this.lexer.nextTokenWithColon(deserializer2.getFastMatchToken());
                        obj2 = deserializer2.deserialze(this, type, null);
                    }
                    fieldDeserializer.setValue(obj, obj2);
                    if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                        this.lexer.nextToken(16);
                        return;
                    }
                } else if (this.lexer.isEnabled(Feature.IgnoreNotMatch)) {
                    this.lexer.nextTokenWithColon();
                    parse();
                    if (this.lexer.token() == 13) {
                        this.lexer.nextToken();
                        return;
                    }
                } else {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + scanSymbol);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + this.lexer.tokenName());
        }
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public JSONObject parseObject() {
        Object parseObject = parseObject((Map) new JSONObject(this.lexer.isEnabled(Feature.OrderedField)));
        if (parseObject instanceof JSONObject) {
            return (JSONObject) parseObject;
        }
        if (parseObject == null) {
            return null;
        }
        return new JSONObject((Map) parseObject);
    }
}
