package org.eclipse.jetty.util.ajax;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Typography;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.seamless.xhtml.XHTML;

/* loaded from: classes5.dex */
public class JSON {
    private Map<String, Convertor> _convertors = new ConcurrentHashMap();
    private int _stringBufferSize = 1024;
    static final Logger LOG = Log.getLogger(JSON.class);
    public static final JSON DEFAULT = new JSON();

    /* loaded from: classes5.dex */
    public interface Convertible {
        void fromJSON(Map map);

        void toJSON(Output output);
    }

    /* loaded from: classes5.dex */
    public interface Convertor {
        Object fromJSON(Map map);

        void toJSON(Object obj, Output output);
    }

    /* loaded from: classes5.dex */
    public interface Generator {
        void addJSON(Appendable appendable);
    }

    /* loaded from: classes5.dex */
    public interface Output {
        void add(Object obj);

        void add(String str, double d);

        void add(String str, long j);

        void add(String str, Object obj);

        void add(String str, boolean z);

        void addClass(Class cls);
    }

    /* loaded from: classes5.dex */
    public interface Source {
        boolean hasNext();

        char next();

        char peek();

        char[] scratchBuffer();
    }

    @Deprecated
    public static void setDefault(JSON json) {
    }

    protected JSON contextFor(String str) {
        return this;
    }

    protected JSON contextForArray() {
        return this;
    }

    public int getStringBufferSize() {
        return this._stringBufferSize;
    }

    public void setStringBufferSize(int i) {
        this._stringBufferSize = i;
    }

    public static void registerConvertor(Class cls, Convertor convertor) {
        DEFAULT.addConvertor(cls, convertor);
    }

    public static JSON getDefault() {
        return DEFAULT;
    }

    public static String toString(Object obj) {
        JSON json = DEFAULT;
        StringBuilder sb = new StringBuilder(json.getStringBufferSize());
        json.append(sb, obj);
        return sb.toString();
    }

    public static String toString(Map map) {
        JSON json = DEFAULT;
        StringBuilder sb = new StringBuilder(json.getStringBufferSize());
        json.appendMap(sb, map);
        return sb.toString();
    }

    public static String toString(Object[] objArr) {
        JSON json = DEFAULT;
        StringBuilder sb = new StringBuilder(json.getStringBufferSize());
        json.appendArray(sb, objArr);
        return sb.toString();
    }

    public static Object parse(String str) {
        return DEFAULT.parse((Source) new StringSource(str), false);
    }

    public static Object parse(String str, boolean z) {
        return DEFAULT.parse(new StringSource(str), z);
    }

    public static Object parse(Reader reader) throws IOException {
        return DEFAULT.parse((Source) new ReaderSource(reader), false);
    }

    public static Object parse(Reader reader, boolean z) throws IOException {
        return DEFAULT.parse(new ReaderSource(reader), z);
    }

    @Deprecated
    public static Object parse(InputStream inputStream) throws IOException {
        return DEFAULT.parse((Source) new StringSource(IO.toString(inputStream)), false);
    }

    @Deprecated
    public static Object parse(InputStream inputStream, boolean z) throws IOException {
        return DEFAULT.parse(new StringSource(IO.toString(inputStream)), z);
    }

    public String toJSON(Object obj) {
        StringBuilder sb = new StringBuilder(getStringBufferSize());
        append(sb, obj);
        return sb.toString();
    }

    public Object fromJSON(String str) {
        return parse(new StringSource(str));
    }

    @Deprecated
    public void append(StringBuffer stringBuffer, Object obj) {
        append((Appendable) stringBuffer, obj);
    }

    public void append(Appendable appendable, Object obj) {
        try {
            if (obj == null) {
                appendable.append("null");
            } else if (obj instanceof Map) {
                appendMap(appendable, (Map) obj);
            } else if (obj instanceof String) {
                appendString(appendable, (String) obj);
            } else if (obj instanceof Number) {
                appendNumber(appendable, (Number) obj);
            } else if (obj instanceof Boolean) {
                appendBoolean(appendable, (Boolean) obj);
            } else if (obj.getClass().isArray()) {
                appendArray(appendable, obj);
            } else if (obj instanceof Character) {
                appendString(appendable, obj.toString());
            } else if (obj instanceof Convertible) {
                appendJSON(appendable, (Convertible) obj);
            } else if (obj instanceof Generator) {
                appendJSON(appendable, (Generator) obj);
            } else {
                Convertor convertor = getConvertor(obj.getClass());
                if (convertor != null) {
                    appendJSON(appendable, convertor, obj);
                } else if (obj instanceof Collection) {
                    appendArray(appendable, (Collection) obj);
                } else {
                    appendString(appendable, obj.toString());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendNull(StringBuffer stringBuffer) {
        appendNull((Appendable) stringBuffer);
    }

    public void appendNull(Appendable appendable) {
        try {
            appendable.append("null");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendJSON(StringBuffer stringBuffer, Convertor convertor, Object obj) {
        appendJSON((Appendable) stringBuffer, convertor, obj);
    }

    public void appendJSON(Appendable appendable, final Convertor convertor, final Object obj) {
        appendJSON(appendable, new Convertible() { // from class: org.eclipse.jetty.util.ajax.JSON.1
            @Override // org.eclipse.jetty.util.ajax.JSON.Convertible
            public void fromJSON(Map map) {
            }

            @Override // org.eclipse.jetty.util.ajax.JSON.Convertible
            public void toJSON(Output output) {
                convertor.toJSON(obj, output);
            }
        });
    }

    @Deprecated
    public void appendJSON(StringBuffer stringBuffer, Convertible convertible) {
        appendJSON((Appendable) stringBuffer, convertible);
    }

    public void appendJSON(Appendable appendable, Convertible convertible) {
        ConvertableOutput convertableOutput = new ConvertableOutput(appendable);
        convertible.toJSON(convertableOutput);
        convertableOutput.complete();
    }

    @Deprecated
    public void appendJSON(StringBuffer stringBuffer, Generator generator) {
        generator.addJSON(stringBuffer);
    }

    public void appendJSON(Appendable appendable, Generator generator) {
        generator.addJSON(appendable);
    }

    @Deprecated
    public void appendMap(StringBuffer stringBuffer, Map<?, ?> map) {
        appendMap((Appendable) stringBuffer, map);
    }

    public void appendMap(Appendable appendable, Map<?, ?> map) {
        try {
            if (map == null) {
                appendNull(appendable);
                return;
            }
            appendable.append('{');
            Iterator<Map.Entry<?, ?>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                QuotedStringTokenizer.quote(appendable, next.getKey().toString());
                appendable.append(':');
                append(appendable, next.getValue());
                if (it.hasNext()) {
                    appendable.append(',');
                }
            }
            appendable.append('}');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendArray(StringBuffer stringBuffer, Collection collection) {
        appendArray((Appendable) stringBuffer, collection);
    }

    public void appendArray(Appendable appendable, Collection collection) {
        try {
            if (collection == null) {
                appendNull(appendable);
                return;
            }
            appendable.append('[');
            boolean z = true;
            for (Object obj : collection) {
                if (!z) {
                    appendable.append(',');
                }
                z = false;
                append(appendable, obj);
            }
            appendable.append(']');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendArray(StringBuffer stringBuffer, Object obj) {
        appendArray((Appendable) stringBuffer, obj);
    }

    public void appendArray(Appendable appendable, Object obj) {
        try {
            if (obj == null) {
                appendNull(appendable);
                return;
            }
            appendable.append('[');
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                if (i != 0) {
                    appendable.append(',');
                }
                append(appendable, Array.get(obj, i));
            }
            appendable.append(']');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendBoolean(StringBuffer stringBuffer, Boolean bool) {
        appendBoolean((Appendable) stringBuffer, bool);
    }

    public void appendBoolean(Appendable appendable, Boolean bool) {
        try {
            if (bool == null) {
                appendNull(appendable);
            } else {
                appendable.append(bool.booleanValue() ? "true" : "false");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendNumber(StringBuffer stringBuffer, Number number) {
        appendNumber((Appendable) stringBuffer, number);
    }

    public void appendNumber(Appendable appendable, Number number) {
        try {
            if (number == null) {
                appendNull(appendable);
            } else {
                appendable.append(String.valueOf(number));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void appendString(StringBuffer stringBuffer, String str) {
        appendString((Appendable) stringBuffer, str);
    }

    public void appendString(Appendable appendable, String str) {
        if (str == null) {
            appendNull(appendable);
        } else {
            QuotedStringTokenizer.quote(appendable, str);
        }
    }

    protected String toString(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    protected Map<String, Object> newMap() {
        return new HashMap();
    }

    protected Object[] newArray(int i) {
        return new Object[i];
    }

    protected Object convertTo(Class cls, Map map) {
        if (cls != null && Convertible.class.isAssignableFrom(cls)) {
            try {
                Convertible convertible = (Convertible) cls.newInstance();
                convertible.fromJSON(map);
                return convertible;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        Convertor convertor = getConvertor(cls);
        return convertor != null ? convertor.fromJSON(map) : map;
    }

    public void addConvertor(Class cls, Convertor convertor) {
        this._convertors.put(cls.getName(), convertor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        r5 = r5.getSuperclass();
        r0 = r4._convertors.get(r5.getName());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Convertor getConvertor(Class cls) {
        JSON json;
        Convertor convertor = this._convertors.get(cls.getName());
        if (convertor == null && this != (json = DEFAULT)) {
            convertor = json.getConvertor(cls);
        }
        while (convertor == null && cls != Object.class) {
            Class<?>[] interfaces = cls.getInterfaces();
            for (int i = 0; convertor == null && interfaces != null && i < interfaces.length; i++) {
                convertor = this._convertors.get(interfaces[i].getName());
            }
        }
        return convertor;
    }

    public void addConvertorFor(String str, Convertor convertor) {
        this._convertors.put(str, convertor);
    }

    public Convertor getConvertorFor(String str) {
        JSON json;
        Convertor convertor = this._convertors.get(str);
        return (convertor != null || this == (json = DEFAULT)) ? convertor : json.getConvertorFor(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0043, code lost:
        if (r4 != '\r') goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object parse(Source source, boolean z) {
        if (!z) {
            return parse(source);
        }
        Object obj = null;
        char c = 0;
        char c2 = 1;
        while (source.hasNext()) {
            char peek = source.peek();
            if (c == 1) {
                if (peek == '*') {
                    if (c2 == 1) {
                        c = 0;
                        c2 = 2;
                    }
                    c = 2;
                } else if (peek == '/') {
                    c = 65535;
                }
                source.next();
            } else {
                if (c > 1) {
                    if (peek != '*') {
                        if (peek == '/' && c == 3) {
                            if (c2 == 2) {
                                return obj;
                            }
                            c = 0;
                        }
                        c = 2;
                    }
                    c = 3;
                } else if (c < 0) {
                    if (peek != '\n') {
                    }
                    c = 0;
                } else if (!Character.isWhitespace(peek)) {
                    if (peek == '/') {
                        c = 1;
                    } else if (peek == '*') {
                        c = 3;
                    } else if (obj == null) {
                        obj = parse(source);
                    }
                }
                source.next();
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
        if (r1 != 3) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object parse(Source source) {
        char c = 0;
        while (source.hasNext()) {
            char peek = source.peek();
            if (c == 1) {
                if (peek != '*') {
                    if (peek == '/') {
                        c = 65535;
                    }
                }
                c = 2;
            } else if (c > 1) {
                if (peek != '*') {
                    if (peek == '/') {
                    }
                    c = 2;
                } else {
                    c = 3;
                }
            } else if (c < 0) {
                if (peek != '\n' && peek != '\r') {
                }
                c = 0;
            } else if (peek == '\"') {
                return parseString(source);
            } else {
                if (peek == '-') {
                    return parseNumber(source);
                }
                if (peek == '/') {
                    c = 1;
                } else if (peek == 'N') {
                    complete("NaN", source);
                    return null;
                } else if (peek == '[') {
                    return parseArray(source);
                } else {
                    if (peek == 'f') {
                        complete("false", source);
                        return Boolean.FALSE;
                    } else if (peek == 'n') {
                        complete("null", source);
                        return null;
                    } else if (peek == '{') {
                        return parseObject(source);
                    } else {
                        if (peek == 't') {
                            complete("true", source);
                            return Boolean.TRUE;
                        } else if (peek == 'u') {
                            complete("undefined", source);
                            return null;
                        } else if (Character.isDigit(peek)) {
                            return parseNumber(source);
                        } else {
                            if (!Character.isWhitespace(peek)) {
                                return handleUnknown(source, peek);
                            }
                        }
                    }
                }
            }
            source.next();
        }
        return null;
    }

    protected Object handleUnknown(Source source, char c) {
        throw new IllegalStateException("unknown char '" + c + "'(" + ((int) c) + ") in " + source);
    }

    protected Object parseObject(Source source) {
        if (source.next() != '{') {
            throw new IllegalStateException();
        }
        Map<String, Object> newMap = newMap();
        char seekTo = seekTo("\"}", source);
        while (true) {
            if (!source.hasNext()) {
                break;
            } else if (seekTo == '}') {
                source.next();
                break;
            } else {
                String parseString = parseString(source);
                seekTo(':', source);
                source.next();
                newMap.put(parseString, contextFor(parseString).parse(source));
                seekTo(",}", source);
                if (source.next() == '}') {
                    break;
                }
                seekTo = seekTo("\"}", source);
            }
        }
        String str = (String) newMap.get("x-class");
        if (str != null) {
            Convertor convertorFor = getConvertorFor(str);
            if (convertorFor != null) {
                return convertorFor.fromJSON(newMap);
            }
            LOG.warn("No Convertor for x-class '{}'", str);
        }
        String str2 = (String) newMap.get(XHTML.ATTR.CLASS);
        if (str2 != null) {
            try {
                return convertTo(Loader.loadClass(JSON.class, str2), newMap);
            } catch (ClassNotFoundException unused) {
                LOG.warn("No Class for '{}'", str2);
            }
        }
        return newMap;
    }

    protected Object parseArray(Source source) {
        if (source.next() != '[') {
            throw new IllegalStateException();
        }
        Object obj = null;
        ArrayList arrayList = null;
        boolean z = true;
        int i = 0;
        while (source.hasNext()) {
            char peek = source.peek();
            if (peek != ',') {
                if (peek == ']') {
                    source.next();
                    if (i == 0) {
                        return newArray(0);
                    }
                    if (i == 1) {
                        Object[] newArray = newArray(1);
                        Array.set(newArray, 0, obj);
                        return newArray;
                    }
                    return arrayList.toArray(newArray(arrayList.size()));
                } else if (Character.isWhitespace(peek)) {
                    source.next();
                } else {
                    int i2 = i + 1;
                    if (i == 0) {
                        obj = contextForArray().parse(source);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayList.add(obj);
                            arrayList.add(contextForArray().parse(source));
                        } else {
                            arrayList.add(contextForArray().parse(source));
                        }
                        obj = null;
                    }
                    i = i2;
                    z = false;
                }
            } else if (z) {
                throw new IllegalStateException();
            } else {
                source.next();
                z = true;
            }
        }
        throw new IllegalStateException("unexpected end of array");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
        if (r4 == '\"') goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
        if (r4 == '/') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
        if (r4 == '\\') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
        if (r4 == 'b') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
        if (r4 == 'f') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0050, code lost:
        if (r4 == 'n') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0052, code lost:
        if (r4 == 'r') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
        if (r4 == 't') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
        r4 = r5 + 1;
        r3[r5] = '\t';
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c1, code lost:
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0056, code lost:
        if (r4 == 'u') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0058, code lost:
        r14 = r5 + 1;
        r3[r5] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0090, code lost:
        r5 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005d, code lost:
        r14 = r5 + 1;
        r3[r5] = (char) ((((org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 12) + (org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 8)) + (org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 4)) + org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
        r4 = r5 + 1;
        r3[r5] = '\r';
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a0, code lost:
        r4 = r5 + 1;
        r3[r5] = '\n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        r4 = r5 + 1;
        r3[r5] = '\f';
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
        r4 = r5 + 1;
        r3[r5] = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b3, code lost:
        r4 = r5 + 1;
        r3[r5] = '\\';
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b8, code lost:
        r4 = r5 + 1;
        r3[r5] = '/';
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bd, code lost:
        r4 = r5 + 1;
        r3[r5] = kotlin.text.Typography.quote;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00da, code lost:
        if (r16 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e0, code lost:
        return toString(r3, 0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e1, code lost:
        r3 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ed -> B:17:0x00ef). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String parseString(Source source) {
        boolean z;
        StringBuilder sb;
        if (source.next() != '\"') {
            throw new IllegalStateException();
        }
        char[] scratchBuffer = source.scratchBuffer();
        if (scratchBuffer == null) {
            StringBuilder sb2 = new StringBuilder(getStringBufferSize());
            z = false;
            while (source.hasNext()) {
                char next = source.next();
                if (z) {
                    if (next == '\"') {
                        sb2.append(Typography.quote);
                    } else if (next == '/') {
                        sb2.append('/');
                    } else if (next == '\\') {
                        sb2.append('\\');
                    } else if (next == 'b') {
                        sb2.append('\b');
                    } else if (next == 'f') {
                        sb2.append('\f');
                    } else if (next == 'n') {
                        sb2.append('\n');
                    } else if (next == 'r') {
                        sb2.append('\r');
                    } else if (next == 't') {
                        sb2.append('\t');
                    } else if (next == 'u') {
                        sb2.append((char) ((TypeUtil.convertHexDigit((byte) source.next()) << 12) + (TypeUtil.convertHexDigit((byte) source.next()) << 8) + (TypeUtil.convertHexDigit((byte) source.next()) << 4) + TypeUtil.convertHexDigit((byte) source.next())));
                    } else {
                        sb2.append(next);
                    }
                    z = false;
                    while (source.hasNext()) {
                    }
                } else if (next == '\\') {
                    z = true;
                } else if (next == '\"') {
                    break;
                } else {
                    sb2.append(next);
                }
            }
            return sb2.toString();
        }
        int i = 0;
        loop0: while (true) {
            z = false;
            while (true) {
                if (!source.hasNext()) {
                    sb = null;
                    break loop0;
                } else if (i >= scratchBuffer.length) {
                    StringBuilder sb3 = new StringBuilder(scratchBuffer.length * 2);
                    sb3.append(scratchBuffer, 0, i);
                    sb = sb3;
                    break loop0;
                } else {
                    char next2 = source.next();
                    if (z) {
                        break;
                    } else if (next2 == '\\') {
                        z = true;
                    } else if (next2 == '\"') {
                        return toString(scratchBuffer, 0, i);
                    } else {
                        scratchBuffer[i] = next2;
                        i++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067 A[LOOP:1: B:31:0x0067->B:44:0x007f, LOOP_START] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Number parseNumber(Source source) {
        StringBuilder sb;
        boolean z = false;
        long j = 0;
        while (source.hasNext()) {
            char peek = source.peek();
            if (peek != '+') {
                if (peek != 'E' && peek != 'e') {
                    if (peek != '-') {
                        if (peek != '.') {
                            switch (peek) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    j = (j * 10) + (peek - '0');
                                    source.next();
                                default:
                                    sb = null;
                                    if (sb == null) {
                                        if (z) {
                                            j *= -1;
                                        }
                                        return Long.valueOf(j);
                                    }
                                    while (source.hasNext()) {
                                        char peek2 = source.peek();
                                        if (peek2 != '+' && peek2 != 'E' && peek2 != 'e' && peek2 != '-' && peek2 != '.') {
                                            switch (peek2) {
                                                case '0':
                                                case '1':
                                                case '2':
                                                case '3':
                                                case '4':
                                                case '5':
                                                case '6':
                                                case '7':
                                                case '8':
                                                case '9':
                                                    break;
                                                default:
                                                    return new Double(sb.toString());
                                            }
                                        }
                                        sb.append(peek2);
                                        source.next();
                                    }
                                    return new Double(sb.toString());
                            }
                        }
                    }
                }
                sb = new StringBuilder(16);
                if (z) {
                    sb.append('-');
                }
                sb.append(j);
                sb.append(peek);
                source.next();
                if (sb == null) {
                }
            }
            if (j != 0) {
                throw new IllegalStateException("bad number");
            }
            z = true;
            source.next();
        }
        sb = null;
        if (sb == null) {
        }
    }

    protected void seekTo(char c, Source source) {
        while (source.hasNext()) {
            char peek = source.peek();
            if (peek == c) {
                return;
            }
            if (!Character.isWhitespace(peek)) {
                throw new IllegalStateException("Unexpected '" + peek + " while seeking '" + c + "'");
            }
            source.next();
        }
        throw new IllegalStateException("Expected '" + c + "'");
    }

    protected char seekTo(String str, Source source) {
        while (source.hasNext()) {
            char peek = source.peek();
            if (str.indexOf(peek) >= 0) {
                return peek;
            }
            if (!Character.isWhitespace(peek)) {
                throw new IllegalStateException("Unexpected '" + peek + "' while seeking one of '" + str + "'");
            }
            source.next();
        }
        throw new IllegalStateException("Expected one of '" + str + "'");
    }

    protected static void complete(String str, Source source) {
        int i = 0;
        while (source.hasNext() && i < str.length()) {
            char next = source.next();
            int i2 = i + 1;
            if (next != str.charAt(i)) {
                throw new IllegalStateException("Unexpected '" + next + " while seeking  \"" + str + "\"");
            }
            i = i2;
        }
        if (i >= str.length()) {
            return;
        }
        throw new IllegalStateException("Expected \"" + str + "\"");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public final class ConvertableOutput implements Output {
        private final Appendable _buffer;
        char c;

        private ConvertableOutput(Appendable appendable) {
            this.c = '{';
            this._buffer = appendable;
        }

        public void complete() {
            try {
                char c = this.c;
                if (c == '{') {
                    this._buffer.append("{}");
                } else if (c == 0) {
                } else {
                    this._buffer.append("}");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(Object obj) {
            if (this.c == 0) {
                throw new IllegalStateException();
            }
            JSON.this.append(this._buffer, obj);
            this.c = (char) 0;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void addClass(Class cls) {
            try {
                char c = this.c;
                if (c == 0) {
                    throw new IllegalStateException();
                }
                this._buffer.append(c);
                this._buffer.append("\"class\":");
                JSON.this.append(this._buffer, cls.getName());
                this.c = ',';
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, Object obj) {
            try {
                char c = this.c;
                if (c == 0) {
                    throw new IllegalStateException();
                }
                this._buffer.append(c);
                QuotedStringTokenizer.quote(this._buffer, str);
                this._buffer.append(':');
                JSON.this.append(this._buffer, obj);
                this.c = ',';
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, double d) {
            try {
                char c = this.c;
                if (c == 0) {
                    throw new IllegalStateException();
                }
                this._buffer.append(c);
                QuotedStringTokenizer.quote(this._buffer, str);
                this._buffer.append(':');
                JSON.this.appendNumber(this._buffer, Double.valueOf(d));
                this.c = ',';
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, long j) {
            try {
                char c = this.c;
                if (c == 0) {
                    throw new IllegalStateException();
                }
                this._buffer.append(c);
                QuotedStringTokenizer.quote(this._buffer, str);
                this._buffer.append(':');
                JSON.this.appendNumber(this._buffer, Long.valueOf(j));
                this.c = ',';
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, boolean z) {
            try {
                char c = this.c;
                if (c == 0) {
                    throw new IllegalStateException();
                }
                this._buffer.append(c);
                QuotedStringTokenizer.quote(this._buffer, str);
                this._buffer.append(':');
                JSON.this.appendBoolean(this._buffer, z ? Boolean.TRUE : Boolean.FALSE);
                this.c = ',';
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class StringSource implements Source {
        private int index;
        private char[] scratch;
        private final String string;

        public StringSource(String str) {
            this.string = str;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public boolean hasNext() {
            if (this.index < this.string.length()) {
                return true;
            }
            this.scratch = null;
            return false;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char next() {
            String str = this.string;
            int i = this.index;
            this.index = i + 1;
            return str.charAt(i);
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char peek() {
            return this.string.charAt(this.index);
        }

        public String toString() {
            return this.string.substring(0, this.index) + "|||" + this.string.substring(this.index);
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char[] scratchBuffer() {
            if (this.scratch == null) {
                this.scratch = new char[this.string.length()];
            }
            return this.scratch;
        }
    }

    /* loaded from: classes5.dex */
    public static class ReaderSource implements Source {
        private int _next = -1;
        private Reader _reader;
        private char[] scratch;

        public ReaderSource(Reader reader) {
            this._reader = reader;
        }

        public void setReader(Reader reader) {
            this._reader = reader;
            this._next = -1;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public boolean hasNext() {
            getNext();
            if (this._next < 0) {
                this.scratch = null;
                return false;
            }
            return true;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char next() {
            getNext();
            char c = (char) this._next;
            this._next = -1;
            return c;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char peek() {
            getNext();
            return (char) this._next;
        }

        private void getNext() {
            if (this._next < 0) {
                try {
                    this._next = this._reader.read();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Source
        public char[] scratchBuffer() {
            if (this.scratch == null) {
                this.scratch = new char[1024];
            }
            return this.scratch;
        }
    }

    /* loaded from: classes5.dex */
    public static class Literal implements Generator {
        private String _json;

        public Literal(String str) {
            if (JSON.LOG.isDebugEnabled()) {
                JSON.parse(str);
            }
            this._json = str;
        }

        public String toString() {
            return this._json;
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Generator
        public void addJSON(Appendable appendable) {
            try {
                appendable.append(this._json);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
