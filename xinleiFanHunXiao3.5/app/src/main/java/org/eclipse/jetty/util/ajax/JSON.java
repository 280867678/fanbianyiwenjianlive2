package org.eclipse.jetty.util.ajax;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.services.p025s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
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
import org.eclipse.jetty.util.C9742IO;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.seamless.xhtml.XHTML;

/* loaded from: classes12.dex */
public class JSON {
    private Map<String, Convertor> _convertors = new ConcurrentHashMap();
    private int _stringBufferSize = 1024;
    static final Logger LOG = Log.getLogger(JSON.class);
    public static final JSON DEFAULT = new JSON();

    /* loaded from: classes12.dex */
    public interface Convertible {
        void fromJSON(Map map);

        void toJSON(Output output);
    }

    /* loaded from: classes12.dex */
    public interface Convertor {
        Object fromJSON(Map map);

        void toJSON(Object obj, Output output);
    }

    /* loaded from: classes12.dex */
    public interface Generator {
        void addJSON(Appendable appendable);
    }

    /* loaded from: classes12.dex */
    public interface Output {
        void add(Object obj);

        void add(String str, double d);

        void add(String str, long j);

        void add(String str, Object obj);

        void add(String str, boolean z);

        void addClass(Class cls);
    }

    /* loaded from: classes12.dex */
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
        StringBuilder sb = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.append(sb, obj);
        return sb.toString();
    }

    public static String toString(Map map) {
        StringBuilder sb = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.appendMap(sb, map);
        return sb.toString();
    }

    public static String toString(Object[] objArr) {
        StringBuilder sb = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.appendArray(sb, objArr);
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
        return DEFAULT.parse((Source) new StringSource(C9742IO.toString(inputStream)), false);
    }

    @Deprecated
    public static Object parse(InputStream inputStream, boolean z) throws IOException {
        return DEFAULT.parse(new StringSource(C9742IO.toString(inputStream)), z);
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
                appendable.append(Constants.NULL_VERSION_ID);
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
            appendable.append(Constants.NULL_VERSION_ID);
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
            Iterator<Map.Entry<?, ?>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<?, ?> next = it2.next();
                QuotedStringTokenizer.quote(appendable, next.getKey().toString());
                appendable.append(':');
                append(appendable, next.getValue());
                if (it2.hasNext()) {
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
        if (cls == null || !Convertible.class.isAssignableFrom(cls)) {
            Convertor convertor = getConvertor(cls);
            return convertor != null ? convertor.fromJSON(map) : map;
        }
        try {
            Convertible convertible = (Convertible) cls.newInstance();
            convertible.fromJSON(map);
            return convertible;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addConvertor(Class cls, Convertor convertor) {
        this._convertors.put(cls.getName(), convertor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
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
            int i = 0;
            while (convertor == null && interfaces != null && i < interfaces.length) {
                i++;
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

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
        if (r4 != '\r') goto L_0x005a;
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

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r1 != 3) goto L_0x0025;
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
                    source.next();
                }
                c = 2;
                source.next();
            } else if (c <= 1) {
                if (c < 0) {
                    if (!(peek == '\n' || peek == '\r')) {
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
                            complete(Constants.NULL_VERSION_ID, source);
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
            } else if (peek != '*') {
                if (peek == '/') {
                }
                c = 2;
                source.next();
            } else {
                c = 3;
                source.next();
            }
        }
        return null;
    }

    protected Object handleUnknown(Source source, char c) {
        throw new IllegalStateException("unknown char '" + c + "'(" + ((int) c) + ") in " + source);
    }

    protected Object parseObject(Source source) {
        if (source.next() == '{') {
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
        throw new IllegalStateException();
    }

    protected Object parseArray(Source source) {
        if (source.next() == '[') {
            ArrayList arrayList = null;
            Object obj = null;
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
                        if (i != 1) {
                            return arrayList.toArray(newArray(arrayList.size()));
                        }
                        Object[] newArray = newArray(1);
                        Array.set(newArray, 0, obj);
                        return newArray;
                    } else if (Character.isWhitespace(peek)) {
                        source.next();
                    } else {
                        i++;
                        if (i == 0) {
                            obj = contextForArray().parse(source);
                        } else if (arrayList == null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(obj);
                            arrayList2.add(contextForArray().parse(source));
                            obj = null;
                            arrayList = arrayList2;
                        } else {
                            arrayList.add(contextForArray().parse(source));
                            obj = null;
                        }
                        z = false;
                    }
                } else if (!z) {
                    source.next();
                    z = true;
                } else {
                    throw new IllegalStateException();
                }
            }
            throw new IllegalStateException("unexpected end of array");
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        if (r4 == '\"') goto L_0x00bc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        if (r4 == '/') goto L_0x00b7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        if (r4 == '\\') goto L_0x00b2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        if (r4 == 'b') goto L_0x00ab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        if (r4 == 'f') goto L_0x00a6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
        if (r4 == 'n') goto L_0x009f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r4 == 'r') goto L_0x0098;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        if (r4 == 't') goto L_0x0091;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        if (r4 == 'u') goto L_0x005d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
        r13 = r5 + 1;
        r3[r5] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        r13 = r5 + 1;
        r3[r5] = (char) ((((org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 12) + (org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 8)) + (org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()) << 4)) + org.eclipse.jetty.util.TypeUtil.convertHexDigit((byte) r21.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
        r13 = r5 + 1;
        r3[r5] = '\t';
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
        r13 = r5 + 1;
        r3[r5] = '\r';
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        r13 = r5 + 1;
        r3[r5] = '\n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
        r13 = r5 + 1;
        r3[r5] = '\f';
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
        r13 = r5 + 1;
        r3[r5] = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
        r13 = r5 + 1;
        r3[r5] = com.seven.movie.common.utils.IOUtils.DIR_SEPARATOR_WINDOWS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b7, code lost:
        r13 = r5 + 1;
        r3[r5] = com.seven.movie.common.utils.IOUtils.DIR_SEPARATOR_UNIX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
        r13 = r5 + 1;
        r3[r5] = kotlin.text.Typography.quote;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ec -> B:48:0x00ee). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String parseString(Source source) {
        boolean z;
        StringBuilder sb;
        StringBuilder sb2;
        if (source.next() == '\"') {
            char[] scratchBuffer = source.scratchBuffer();
            if (scratchBuffer != null) {
                int i = 0;
                loop0: while (true) {
                    z = false;
                    while (true) {
                        if (!source.hasNext()) {
                            sb2 = null;
                            break loop0;
                        } else if (i >= scratchBuffer.length) {
                            StringBuilder sb3 = new StringBuilder(scratchBuffer.length * 2);
                            sb3.append(scratchBuffer, 0, i);
                            sb2 = sb3;
                            break loop0;
                        } else {
                            char next = source.next();
                            if (z) {
                                break;
                            } else if (next == '\\') {
                                z = true;
                            } else if (next == '\"') {
                                return toString(scratchBuffer, 0, i);
                            } else {
                                i++;
                                scratchBuffer[i] = next;
                            }
                        }
                    }
                }
                if (sb2 == null) {
                    return toString(scratchBuffer, 0, i);
                }
                sb = sb2;
                while (source.hasNext()) {
                    char next2 = source.next();
                    if (z) {
                        if (next2 == '\"') {
                            sb.append(Typography.quote);
                        } else if (next2 == '/') {
                            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                        } else if (next2 == '\\') {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (next2 == 'b') {
                            sb.append('\b');
                        } else if (next2 == 'f') {
                            sb.append('\f');
                        } else if (next2 == 'n') {
                            sb.append('\n');
                        } else if (next2 == 'r') {
                            sb.append('\r');
                        } else if (next2 == 't') {
                            sb.append('\t');
                        } else if (next2 != 'u') {
                            sb.append(next2);
                        } else {
                            sb.append((char) ((TypeUtil.convertHexDigit((byte) source.next()) << 12) + (TypeUtil.convertHexDigit((byte) source.next()) << 8) + (TypeUtil.convertHexDigit((byte) source.next()) << 4) + TypeUtil.convertHexDigit((byte) source.next())));
                        }
                        z = false;
                        while (source.hasNext()) {
                        }
                    } else if (next2 == '\\') {
                        z = true;
                    } else if (next2 == '\"') {
                        break;
                    } else {
                        sb.append(next2);
                    }
                }
                return sb.toString();
            }
            sb = new StringBuilder(getStringBufferSize());
            z = false;
            while (source.hasNext()) {
            }
            return sb.toString();
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[LOOP:1: B:28:0x0068->B:37:0x0080, LOOP_START] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Number parseNumber(Source source) {
        StringBuilder sb;
        long j = 0;
        boolean z = false;
        while (source.hasNext()) {
            char peek = source.peek();
            if (peek != '+') {
                if (!(peek == 'E' || peek == 'e')) {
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
                                        if (!(peek2 == '+' || peek2 == 'E' || peek2 == 'e' || peek2 == '-' || peek2 == '.')) {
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
            if (j == 0) {
                z = true;
                source.next();
            } else {
                throw new IllegalStateException("bad number");
            }
        }
        sb = null;
        if (sb == null) {
        }
    }

    protected void seekTo(char c, Source source) {
        while (source.hasNext()) {
            char peek = source.peek();
            if (peek != c) {
                if (Character.isWhitespace(peek)) {
                    source.next();
                } else {
                    throw new IllegalStateException("Unexpected '" + peek + " while seeking '" + c + "'");
                }
            } else {
                return;
            }
        }
        throw new IllegalStateException("Expected '" + c + "'");
    }

    protected char seekTo(String str, Source source) {
        while (source.hasNext()) {
            char peek = source.peek();
            if (str.indexOf(peek) >= 0) {
                return peek;
            }
            if (Character.isWhitespace(peek)) {
                source.next();
            } else {
                throw new IllegalStateException("Unexpected '" + peek + "' while seeking one of '" + str + "'");
            }
        }
        throw new IllegalStateException("Expected one of '" + str + "'");
    }

    protected static void complete(String str, Source source) {
        int i = 0;
        while (source.hasNext() && i < str.length()) {
            char next = source.next();
            i++;
            if (next != str.charAt(i)) {
                throw new IllegalStateException("Unexpected '" + next + " while seeking  \"" + str + "\"");
            }
        }
        if (i < str.length()) {
            throw new IllegalStateException("Expected \"" + str + "\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes12.dex */
    public final class ConvertableOutput implements Output {
        private final Appendable _buffer;

        /* renamed from: c */
        char f4593c;

        private ConvertableOutput(Appendable appendable) {
            this.f4593c = '{';
            this._buffer = appendable;
        }

        public void complete() {
            try {
                if (this.f4593c == '{') {
                    this._buffer.append("{}");
                } else if (this.f4593c != 0) {
                    this._buffer.append(C1047i.f651d);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(Object obj) {
            if (this.f4593c != 0) {
                JSON.this.append(this._buffer, obj);
                this.f4593c = (char) 0;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void addClass(Class cls) {
            try {
                if (this.f4593c != 0) {
                    this._buffer.append(this.f4593c);
                    this._buffer.append("\"class\":");
                    JSON.this.append(this._buffer, cls.getName());
                    this.f4593c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, Object obj) {
            try {
                if (this.f4593c != 0) {
                    this._buffer.append(this.f4593c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.append(this._buffer, obj);
                    this.f4593c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, double d) {
            try {
                if (this.f4593c != 0) {
                    this._buffer.append(this.f4593c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendNumber(this._buffer, Double.valueOf(d));
                    this.f4593c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, long j) {
            try {
                if (this.f4593c != 0) {
                    this._buffer.append(this.f4593c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendNumber(this._buffer, Long.valueOf(j));
                    this.f4593c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.ajax.JSON.Output
        public void add(String str, boolean z) {
            try {
                if (this.f4593c != 0) {
                    this._buffer.append(this.f4593c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendBoolean(this._buffer, z ? Boolean.TRUE : Boolean.FALSE);
                    this.f4593c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* loaded from: classes12.dex */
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

    /* loaded from: classes12.dex */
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
            if (this._next >= 0) {
                return true;
            }
            this.scratch = null;
            return false;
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

    /* loaded from: classes12.dex */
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
