package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ThrowableDeserializer extends JavaBeanDeserializer {
    public ThrowableDeserializer(ParserConfig parserConfig, Class<?> cls) {
        super(parserConfig, cls, cls);
    }

    private Throwable createException(String str, Throwable th, Class<?> cls) throws Exception {
        Constructor<?>[] constructors;
        Constructor<?> constructor = null;
        Constructor<?> constructor2 = null;
        Constructor<?> constructor3 = null;
        for (Constructor<?> constructor4 : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor4.getParameterTypes();
            if (parameterTypes.length == 0) {
                constructor3 = constructor4;
            } else if (parameterTypes.length == 1 && parameterTypes[0] == String.class) {
                constructor2 = constructor4;
            } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Throwable.class) {
                constructor = constructor4;
            }
        }
        if (constructor != null) {
            return (Throwable) constructor.newInstance(str, th);
        }
        if (constructor2 != null) {
            return (Throwable) constructor2.newInstance(str);
        }
        if (constructor3 != null) {
            return (Throwable) constructor3.newInstance(new Object[0]);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (java.lang.Throwable.class.isAssignableFrom(r14) != false) goto L_0x0037;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ed, code lost:
        if (r3 != null) goto L_0x00f5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ef, code lost:
        r15 = (T) new java.lang.Exception(r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fb, code lost:
        if (java.lang.Throwable.class.isAssignableFrom(r3) == false) goto L_0x015b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fd, code lost:
        r15 = (T) createException(r5, r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0101, code lost:
        if (r15 != null) goto L_0x0108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0103, code lost:
        r15 = (T) new java.lang.Exception(r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0108, code lost:
        if (r6 == null) goto L_0x010d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010a, code lost:
        ((java.lang.Throwable) r15).setStackTrace(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010d, code lost:
        if (r14 == null) goto L_0x0151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010f, code lost:
        if (r3 == null) goto L_0x0126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0113, code lost:
        if (r3 != r12.clazz) goto L_0x0117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0115, code lost:
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0117, code lost:
        r13 = r13.getConfig().getDeserializer(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0121, code lost:
        if ((r13 instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L_0x0126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0123, code lost:
        r13 = (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0126, code lost:
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0127, code lost:
        if (r13 == null) goto L_0x0151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0129, code lost:
        r14 = r14.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0135, code lost:
        if (r14.hasNext() == false) goto L_0x0151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0137, code lost:
        r0 = (java.util.Map.Entry) r14.next();
        r0 = r0.getValue();
        r1 = r13.getFieldDeserializer((java.lang.String) r0.getKey());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014b, code lost:
        if (r1 == null) goto L_0x0131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014d, code lost:
        r1.setValue(r15, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0151, code lost:
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0152, code lost:
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015a, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error", r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
        throw new com.alibaba.fastjson.JSONException("type not match, not Throwable. " + r3.getName());
     */
    @Override // com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer, com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        Class<?> cls;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (defaultJSONParser.getResolveStatus() == 2) {
            defaultJSONParser.setResolveStatus(0);
        } else if (jSONLexer.token() != 12) {
            throw new JSONException("syntax error");
        }
        if (type != null && (type instanceof Class)) {
            cls = (Class) type;
        }
        cls = null;
        HashMap hashMap = null;
        Throwable th = null;
        String str = null;
        StackTraceElement[] stackTraceElementArr = null;
        while (true) {
            String scanSymbol = jSONLexer.scanSymbol(defaultJSONParser.getSymbolTable());
            if (scanSymbol == null) {
                if (jSONLexer.token() == 13) {
                    jSONLexer.nextToken(16);
                    break;
                } else if (jSONLexer.token() == 16 && jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                }
            }
            jSONLexer.nextTokenWithColon(4);
            if (JSON.DEFAULT_TYPE_KEY.equals(scanSymbol)) {
                if (jSONLexer.token() == 4) {
                    cls = defaultJSONParser.getConfig().checkAutoType(jSONLexer.stringVal(), Throwable.class, jSONLexer.getFeatures());
                    jSONLexer.nextToken(16);
                } else {
                    throw new JSONException("syntax error");
                }
            } else if ("message".equals(scanSymbol)) {
                if (jSONLexer.token() == 8) {
                    str = null;
                } else if (jSONLexer.token() == 4) {
                    str = jSONLexer.stringVal();
                } else {
                    throw new JSONException("syntax error");
                }
                jSONLexer.nextToken();
            } else if ("cause".equals(scanSymbol)) {
                th = (Throwable) deserialze(defaultJSONParser, null, "cause");
            } else if ("stackTrace".equals(scanSymbol)) {
                stackTraceElementArr = (StackTraceElement[]) defaultJSONParser.parseObject((Class<Object>) StackTraceElement[].class);
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                hashMap.put(scanSymbol, defaultJSONParser.parse());
            }
            if (jSONLexer.token() == 13) {
                jSONLexer.nextToken(16);
                break;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer, com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }
}
