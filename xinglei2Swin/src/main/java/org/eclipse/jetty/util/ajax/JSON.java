package org.eclipse.jetty.util.ajax;

import com.alipay.sdk.util.i;
import com.amazonaws.services.s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Typography;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class JSON {
    public static final JSON DEFAULT = new JSON();
    static final Logger LOG = Log.getLogger(JSON.class);
    private Map<String, Convertor> _convertors = new ConcurrentHashMap();
    private int _stringBufferSize = 1024;

    public interface Convertible {
        void fromJSON(Map map);

        void toJSON(Output output);
    }

    public interface Output {
        void add(Object obj);

        void add(String str, double d);

        void add(String str, long j);

        void add(String str, Object obj);

        void add(String str, boolean z);

        void addClass(Class cls);
    }

    private final class ConvertableOutput implements Output {
        private final Appendable _buffer;
        char c;

        private ConvertableOutput(Appendable appendable) {
            this.c = '{';
            this._buffer = appendable;
        }

        public void complete() {
            try {
                if (this.c == '{') {
                    this._buffer.append("{}");
                } else if (this.c != '\u0000') {
                    this._buffer.append(i.d);
                }
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }

        public void add(Object obj) {
            if (this.c != '\u0000') {
                JSON.this.append(this._buffer, obj);
                this.c = null;
                return;
            }
            throw new IllegalStateException();
        }

        public void addClass(Class cls) {
            try {
                if (this.c != '\u0000') {
                    this._buffer.append(this.c);
                    this._buffer.append("\"class\":");
                    JSON.this.append(this._buffer, cls.getName());
                    this.c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (Class cls2) {
                throw new RuntimeException(cls2);
            }
        }

        public void add(String str, Object obj) {
            try {
                if (this.c != '\u0000') {
                    this._buffer.append(this.c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.append(this._buffer, obj);
                    this.c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (String str2) {
                throw new RuntimeException(str2);
            }
        }

        public void add(String str, double d) {
            try {
                if (this.c != '\u0000') {
                    this._buffer.append(this.c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendNumber(this._buffer, Double.valueOf(d));
                    this.c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (String str2) {
                throw new RuntimeException(str2);
            }
        }

        public void add(String str, long j) {
            try {
                if (this.c != '\u0000') {
                    this._buffer.append(this.c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendNumber(this._buffer, Long.valueOf(j));
                    this.c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (String str2) {
                throw new RuntimeException(str2);
            }
        }

        public void add(String str, boolean z) {
            try {
                if (this.c != '\u0000') {
                    this._buffer.append(this.c);
                    QuotedStringTokenizer.quote(this._buffer, str);
                    this._buffer.append(':');
                    JSON.this.appendBoolean(this._buffer, z ? Boolean.TRUE : Boolean.FALSE);
                    this.c = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (String str2) {
                throw new RuntimeException(str2);
            }
        }
    }

    public interface Convertor {
        Object fromJSON(Map map);

        void toJSON(Object obj, Output output);
    }

    public interface Generator {
        void addJSON(Appendable appendable);
    }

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

        public void addJSON(Appendable appendable) {
            try {
                appendable.append(this._json);
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
    }

    public interface Source {
        boolean hasNext();

        char next();

        char peek();

        char[] scratchBuffer();
    }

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

        public boolean hasNext() {
            getNext();
            if (this._next >= 0) {
                return true;
            }
            this.scratch = null;
            return false;
        }

        public char next() {
            getNext();
            char c = (char) this._next;
            this._next = -1;
            return c;
        }

        public char peek() {
            getNext();
            return (char) this._next;
        }

        private void getNext() {
            if (this._next < 0) {
                try {
                    this._next = this._reader.read();
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public char[] scratchBuffer() {
            if (this.scratch == null) {
                this.scratch = new char[1024];
            }
            return this.scratch;
        }
    }

    public static class StringSource implements Source {
        private int index;
        private char[] scratch;
        private final String string;

        public StringSource(String str) {
            this.string = str;
        }

        public boolean hasNext() {
            if (this.index < this.string.length()) {
                return true;
            }
            this.scratch = null;
            return false;
        }

        public char next() {
            String str = this.string;
            int i = this.index;
            this.index = i + 1;
            return str.charAt(i);
        }

        public char peek() {
            return this.string.charAt(this.index);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.string.substring(0, this.index));
            stringBuilder.append("|||");
            stringBuilder.append(this.string.substring(this.index));
            return stringBuilder.toString();
        }

        public char[] scratchBuffer() {
            if (this.scratch == null) {
                this.scratch = new char[this.string.length()];
            }
            return this.scratch;
        }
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
        Appendable stringBuilder = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.append(stringBuilder, obj);
        return stringBuilder.toString();
    }

    public static String toString(Map map) {
        Appendable stringBuilder = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.appendMap(stringBuilder, map);
        return stringBuilder.toString();
    }

    public static String toString(Object[] objArr) {
        Appendable stringBuilder = new StringBuilder(DEFAULT.getStringBufferSize());
        DEFAULT.appendArray(stringBuilder, (Object) objArr);
        return stringBuilder.toString();
    }

    public static Object parse(String str) {
        return DEFAULT.parse(new StringSource(str), (boolean) null);
    }

    public static Object parse(String str, boolean z) {
        return DEFAULT.parse(new StringSource(str), z);
    }

    public static Object parse(Reader reader) throws IOException {
        return DEFAULT.parse(new ReaderSource(reader), (boolean) null);
    }

    public static Object parse(Reader reader, boolean z) throws IOException {
        return DEFAULT.parse(new ReaderSource(reader), z);
    }

    @Deprecated
    public static Object parse(InputStream inputStream) throws IOException {
        return DEFAULT.parse(new StringSource(IO.toString(inputStream)), (boolean) null);
    }

    @Deprecated
    public static Object parse(InputStream inputStream, boolean z) throws IOException {
        return DEFAULT.parse(new StringSource(IO.toString(inputStream)), z);
    }

    public String toJSON(Object obj) {
        Appendable stringBuilder = new StringBuilder(getStringBufferSize());
        append(stringBuilder, obj);
        return stringBuilder.toString();
    }

    public Object fromJSON(String str) {
        return parse(new StringSource(str));
    }

    @Deprecated
    public void append(StringBuffer stringBuffer, Object obj) {
        append((Appendable) stringBuffer, obj);
    }

    public void append(Appendable appendable, Object obj) {
        if (obj == null) {
            try {
                appendable.append(Constants.NULL_VERSION_ID);
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        } else if (obj instanceof Map) {
            appendMap(appendable2, (Map) obj);
        } else if (obj instanceof String) {
            appendString(appendable2, (String) obj);
        } else if (obj instanceof Number) {
            appendNumber(appendable2, (Number) obj);
        } else if (obj instanceof Boolean) {
            appendBoolean(appendable2, (Boolean) obj);
        } else if (obj.getClass().isArray()) {
            appendArray(appendable2, obj);
        } else if (obj instanceof Character) {
            appendString(appendable2, obj.toString());
        } else if (obj instanceof Convertible) {
            appendJSON(appendable2, (Convertible) obj);
        } else if (obj instanceof Generator) {
            appendJSON(appendable2, (Generator) obj);
        } else {
            Convertor convertor = getConvertor(obj.getClass());
            if (convertor != null) {
                appendJSON(appendable2, convertor, obj);
            } else if (obj instanceof Collection) {
                appendArray(appendable2, (Collection) obj);
            } else {
                appendString(appendable2, obj.toString());
            }
        }
    }

    @Deprecated
    public void appendNull(StringBuffer stringBuffer) {
        appendNull((Appendable) stringBuffer);
    }

    public void appendNull(Appendable appendable) {
        try {
            appendable.append(Constants.NULL_VERSION_ID);
        } catch (Appendable appendable2) {
            throw new RuntimeException(appendable2);
        }
    }

    @Deprecated
    public void appendJSON(StringBuffer stringBuffer, Convertor convertor, Object obj) {
        appendJSON((Appendable) stringBuffer, convertor, obj);
    }

    public void appendJSON(Appendable appendable, final Convertor convertor, final Object obj) {
        appendJSON(appendable, new Convertible() {
            public void fromJSON(Map map) {
            }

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
        Object convertableOutput = new ConvertableOutput(appendable);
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
        appendMap((Appendable) stringBuffer, (Map) map);
    }

    public void appendMap(Appendable appendable, Map<?, ?> map) {
        if (map == null) {
            try {
                appendNull(appendable);
                return;
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
        appendable2.append('{');
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            QuotedStringTokenizer.quote(appendable2, entry.getKey().toString());
            appendable2.append(':');
            append(appendable2, entry.getValue());
            if (map.hasNext()) {
                appendable2.append(',');
            }
        }
        appendable2.append('}');
    }

    @Deprecated
    public void appendArray(StringBuffer stringBuffer, Collection collection) {
        appendArray((Appendable) stringBuffer, collection);
    }

    public void appendArray(Appendable appendable, Collection collection) {
        if (collection == null) {
            try {
                appendNull(appendable);
                return;
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
        appendable2.append('[');
        Object obj = 1;
        for (Object append : collection) {
            if (obj == null) {
                appendable2.append(',');
            }
            obj = null;
            append(appendable2, append);
        }
        appendable2.append(']');
    }

    @Deprecated
    public void appendArray(StringBuffer stringBuffer, Object obj) {
        appendArray((Appendable) stringBuffer, obj);
    }

    public void appendArray(Appendable appendable, Object obj) {
        if (obj == null) {
            try {
                appendNull(appendable);
                return;
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
        appendable2.append('[');
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                appendable2.append(',');
            }
            append(appendable2, Array.get(obj, i));
        }
        appendable2.append(']');
    }

    @Deprecated
    public void appendBoolean(StringBuffer stringBuffer, Boolean bool) {
        appendBoolean((Appendable) stringBuffer, bool);
    }

    public void appendBoolean(Appendable appendable, Boolean bool) {
        if (bool == null) {
            try {
                appendNull(appendable);
                return;
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
        appendable2.append(bool.booleanValue() != null ? "true" : "false");
    }

    @Deprecated
    public void appendNumber(StringBuffer stringBuffer, Number number) {
        appendNumber((Appendable) stringBuffer, number);
    }

    public void appendNumber(Appendable appendable, Number number) {
        if (number == null) {
            try {
                appendNull(appendable);
                return;
            } catch (Appendable appendable2) {
                throw new RuntimeException(appendable2);
            }
        }
        appendable2.append(String.valueOf(number));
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
            cls = getConvertor(cls);
            return cls != null ? cls.fromJSON(map) : map;
        } else {
            try {
                Convertible convertible = (Convertible) cls.newInstance();
                convertible.fromJSON(map);
                return convertible;
            } catch (Class cls2) {
                throw new RuntimeException(cls2);
            }
        }
    }

    public void addConvertor(Class cls, Convertor convertor) {
        this._convertors.put(cls.getName(), convertor);
    }

    protected Convertor getConvertor(Class cls) {
        Convertor convertor = (Convertor) this._convertors.get(cls.getName());
        if (convertor == null) {
            JSON json = DEFAULT;
            if (this != json) {
                convertor = json.getConvertor(cls);
            }
        }
        while (convertor == null && cls != Object.class) {
            Class[] interfaces = cls.getInterfaces();
            int i = 0;
            while (convertor == null && interfaces != null && i < interfaces.length) {
                convertor = (Convertor) this._convertors.get(interfaces[i].getName());
                i++;
            }
            if (convertor == null) {
                cls = cls.getSuperclass();
                convertor = (Convertor) this._convertors.get(cls.getName());
            }
        }
        return convertor;
    }

    public void addConvertorFor(String str, Convertor convertor) {
        this._convertors.put(str, convertor);
    }

    public Convertor getConvertorFor(String str) {
        Convertor convertor = (Convertor) this._convertors.get(str);
        if (convertor != null) {
            return convertor;
        }
        JSON json = DEFAULT;
        return this != json ? json.getConvertorFor(str) : convertor;
    }

    public Object parse(Source source, boolean z) {
        if (!z) {
            return parse(source);
        }
        z = false;
        int i = 0;
        int i2 = 1;
        while (source.hasNext()) {
            char peek = source.peek();
            if (i == 1) {
                if (peek != '*') {
                    if (peek == IOUtils.DIR_SEPARATOR_UNIX) {
                        i = -1;
                    }
                } else if (i2 == 1) {
                    i = 0;
                    i2 = 2;
                }
                source.next();
            } else {
                if (i > 1) {
                    if (peek != '*') {
                        if (peek == IOUtils.DIR_SEPARATOR_UNIX && i == 3) {
                            if (i2 == 2) {
                                return z;
                            }
                        }
                    }
                    i = 3;
                    source.next();
                } else {
                    if (i < 0) {
                        if (!(peek == '\n' || peek == '\r')) {
                        }
                    } else if (!Character.isWhitespace(peek)) {
                        if (peek == IOUtils.DIR_SEPARATOR_UNIX) {
                            i = 1;
                        } else if (peek == '*') {
                            i = 3;
                        } else if (!z) {
                            z = parse(source);
                        }
                    }
                    source.next();
                }
                i = 0;
                source.next();
            }
            i = 2;
            source.next();
        }
        return z;
    }

    public Object parse(Source source) {
        int i = 0;
        while (source.hasNext()) {
            char peek = source.peek();
            if (i != 1) {
                if (i <= 1) {
                    if (i < 0) {
                        if (!(peek == '\n' || peek == '\r')) {
                        }
                    } else if (peek == Typography.quote) {
                        return parseString(source);
                    } else {
                        if (peek == '-') {
                            return parseNumber(source);
                        }
                        if (peek == IOUtils.DIR_SEPARATOR_UNIX) {
                            i = 1;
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
                } else if (peek == '*') {
                    i = 3;
                    source.next();
                } else if (peek == IOUtils.DIR_SEPARATOR_UNIX && i == 3) {
                }
                i = 0;
                source.next();
            } else if (peek != '*') {
                if (peek == IOUtils.DIR_SEPARATOR_UNIX) {
                    i = -1;
                }
                source.next();
            }
            i = 2;
            source.next();
        }
        return null;
    }

    protected Object handleUnknown(Source source, char c) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown char '");
        stringBuilder.append(c);
        stringBuilder.append("'(");
        stringBuilder.append(c);
        stringBuilder.append(") in ");
        stringBuilder.append(source);
        throw new IllegalStateException(stringBuilder.toString());
    }

    protected java.lang.Object parseObject(org.eclipse.jetty.util.ajax.JSON.Source r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r6.next();
        r1 = 123; // 0x7b float:1.72E-43 double:6.1E-322;
        if (r0 != r1) goto L_0x008b;
    L_0x0008:
        r0 = r5.newMap();
        r1 = "\"}";
        r2 = r5.seekTo(r1, r6);
    L_0x0012:
        r3 = r6.hasNext();
        if (r3 == 0) goto L_0x0048;
    L_0x0018:
        r3 = 125; // 0x7d float:1.75E-43 double:6.2E-322;
        if (r2 != r3) goto L_0x0020;
    L_0x001c:
        r6.next();
        goto L_0x0048;
    L_0x0020:
        r2 = r5.parseString(r6);
        r4 = 58;
        r5.seekTo(r4, r6);
        r6.next();
        r4 = r5.contextFor(r2);
        r4 = r4.parse(r6);
        r0.put(r2, r4);
        r2 = ",}";
        r5.seekTo(r2, r6);
        r2 = r6.next();
        if (r2 != r3) goto L_0x0043;
    L_0x0042:
        goto L_0x0048;
    L_0x0043:
        r2 = r5.seekTo(r1, r6);
        goto L_0x0012;
    L_0x0048:
        r6 = "x-class";
        r6 = r0.get(r6);
        r6 = (java.lang.String) r6;
        r1 = 0;
        r2 = 1;
        if (r6 == 0) goto L_0x006a;
    L_0x0054:
        r3 = r5.getConvertorFor(r6);
        if (r3 == 0) goto L_0x005f;
    L_0x005a:
        r6 = r3.fromJSON(r0);
        return r6;
    L_0x005f:
        r3 = LOG;
        r4 = new java.lang.Object[r2];
        r4[r1] = r6;
        r6 = "No Convertor for x-class '{}'";
        r3.warn(r6, r4);
    L_0x006a:
        r6 = "class";
        r6 = r0.get(r6);
        r6 = (java.lang.String) r6;
        if (r6 == 0) goto L_0x008a;
    L_0x0074:
        r3 = org.eclipse.jetty.util.ajax.JSON.class;	 Catch:{ ClassNotFoundException -> 0x007f }
        r3 = org.eclipse.jetty.util.Loader.loadClass(r3, r6);	 Catch:{ ClassNotFoundException -> 0x007f }
        r6 = r5.convertTo(r3, r0);	 Catch:{ ClassNotFoundException -> 0x007f }
        return r6;
    L_0x007f:
        r3 = LOG;
        r2 = new java.lang.Object[r2];
        r2[r1] = r6;
        r6 = "No Class for '{}'";
        r3.warn(r6, r2);
    L_0x008a:
        return r0;
    L_0x008b:
        r6 = new java.lang.IllegalStateException;
        r6.<init>();
        goto L_0x0092;
    L_0x0091:
        throw r6;
    L_0x0092:
        goto L_0x0091;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.ajax.JSON.parseObject(org.eclipse.jetty.util.ajax.JSON$Source):java.lang.Object");
    }

    protected Object parseArray(Source source) {
        if (source.next() == '[') {
            ArrayList arrayList = null;
            Object obj = arrayList;
            Object obj2 = 1;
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
                        source = newArray(1);
                        Array.set(source, 0, obj);
                        return source;
                    } else if (Character.isWhitespace(peek)) {
                        source.next();
                    } else {
                        int i2 = i + 1;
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
                        i = i2;
                        obj2 = null;
                    }
                } else if (obj2 == null) {
                    source.next();
                    obj2 = 1;
                } else {
                    throw new IllegalStateException();
                }
            }
            throw new IllegalStateException("unexpected end of array");
        }
        throw new IllegalStateException();
    }

    protected java.lang.String parseString(org.eclipse.jetty.util.ajax.JSON.Source r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r20 = this;
        r0 = r20;
        r1 = r21.next();
        r2 = 34;
        if (r1 != r2) goto L_0x01ad;
    L_0x000a:
        r3 = r21.scratchBuffer();
        r6 = 117; // 0x75 float:1.64E-43 double:5.8E-322;
        r7 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
        r8 = 114; // 0x72 float:1.6E-43 double:5.63E-322;
        r9 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        r10 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        r11 = 98;
        r12 = 12;
        r14 = 47;
        r15 = 92;
        r1 = 0;
        r17 = 1;
        if (r3 == 0) goto L_0x00e3;
    L_0x0025:
        r5 = 0;
    L_0x0026:
        r18 = 0;
    L_0x0028:
        r19 = r21.hasNext();
        if (r19 == 0) goto L_0x00d7;
    L_0x002e:
        r4 = r3.length;
        if (r5 < r4) goto L_0x0040;
    L_0x0031:
        r4 = new java.lang.StringBuilder;
        r13 = r3.length;
        r13 = r13 * 2;
        r4.<init>(r13);
        r4.append(r3, r1, r5);
        r16 = r4;
        goto L_0x00d9;
    L_0x0040:
        r4 = r21.next();
        if (r18 == 0) goto L_0x00c3;
    L_0x0046:
        if (r4 == r2) goto L_0x00bc;
    L_0x0048:
        if (r4 == r14) goto L_0x00b7;
    L_0x004a:
        if (r4 == r15) goto L_0x00b2;
    L_0x004c:
        if (r4 == r11) goto L_0x00ab;
    L_0x004e:
        if (r4 == r10) goto L_0x00a6;
    L_0x0050:
        if (r4 == r9) goto L_0x009f;
    L_0x0052:
        if (r4 == r8) goto L_0x0098;
    L_0x0054:
        if (r4 == r7) goto L_0x0091;
    L_0x0056:
        if (r4 == r6) goto L_0x005d;
    L_0x0058:
        r13 = r5 + 1;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x005d:
        r4 = r21.next();
        r4 = (byte) r4;
        r4 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r4);
        r4 = r4 << r12;
        r13 = r21.next();
        r13 = (byte) r13;
        r13 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r13);
        r18 = 8;
        r13 = r13 << 8;
        r4 = r4 + r13;
        r13 = r21.next();
        r13 = (byte) r13;
        r13 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r13);
        r13 = r13 << 4;
        r4 = r4 + r13;
        r13 = r21.next();
        r13 = (byte) r13;
        r13 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r13);
        r4 = r4 + r13;
        r4 = (char) r4;
        r13 = r5 + 1;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x0091:
        r13 = r5 + 1;
        r4 = 9;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x0098:
        r13 = r5 + 1;
        r4 = 13;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x009f:
        r13 = r5 + 1;
        r4 = 10;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x00a6:
        r13 = r5 + 1;
        r3[r5] = r12;
        goto L_0x00c0;
    L_0x00ab:
        r13 = r5 + 1;
        r4 = 8;
        r3[r5] = r4;
        goto L_0x00c0;
    L_0x00b2:
        r13 = r5 + 1;
        r3[r5] = r15;
        goto L_0x00c0;
    L_0x00b7:
        r13 = r5 + 1;
        r3[r5] = r14;
        goto L_0x00c0;
    L_0x00bc:
        r13 = r5 + 1;
        r3[r5] = r2;
    L_0x00c0:
        r5 = r13;
        goto L_0x0026;
    L_0x00c3:
        if (r4 != r15) goto L_0x00c9;
    L_0x00c5:
        r18 = 1;
        goto L_0x0028;
    L_0x00c9:
        if (r4 != r2) goto L_0x00d0;
    L_0x00cb:
        r1 = r0.toString(r3, r1, r5);
        return r1;
    L_0x00d0:
        r13 = r5 + 1;
        r3[r5] = r4;
        r5 = r13;
        goto L_0x0028;
    L_0x00d7:
        r16 = 0;
    L_0x00d9:
        if (r16 != 0) goto L_0x00e0;
    L_0x00db:
        r1 = r0.toString(r3, r1, r5);
        return r1;
    L_0x00e0:
        r3 = r16;
        goto L_0x00ee;
    L_0x00e3:
        r3 = new java.lang.StringBuilder;
        r4 = r20.getStringBufferSize();
        r3.<init>(r4);
    L_0x00ec:
        r18 = 0;
    L_0x00ee:
        r4 = r21.hasNext();
        if (r4 == 0) goto L_0x01a8;
    L_0x00f4:
        r4 = r21.next();
        if (r18 == 0) goto L_0x0194;
    L_0x00fa:
        if (r4 == r2) goto L_0x0187;
    L_0x00fc:
        if (r4 == r14) goto L_0x017d;
    L_0x00fe:
        if (r4 == r15) goto L_0x0173;
    L_0x0100:
        if (r4 == r11) goto L_0x0169;
    L_0x0102:
        if (r4 == r10) goto L_0x015f;
    L_0x0104:
        if (r4 == r9) goto L_0x0157;
    L_0x0106:
        if (r4 == r8) goto L_0x014f;
    L_0x0108:
        if (r4 == r7) goto L_0x0149;
    L_0x010a:
        if (r4 == r6) goto L_0x0117;
    L_0x010c:
        r3.append(r4);
    L_0x010f:
        r4 = 8;
        r5 = 13;
    L_0x0113:
        r13 = 10;
        goto L_0x0190;
    L_0x0117:
        r4 = r21.next();
        r4 = (byte) r4;
        r4 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r4);
        r4 = r4 << r12;
        r5 = r21.next();
        r5 = (byte) r5;
        r5 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r5);
        r13 = 8;
        r5 = r5 << r13;
        r4 = r4 + r5;
        r5 = r21.next();
        r5 = (byte) r5;
        r5 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r5);
        r5 = r5 << 4;
        r4 = r4 + r5;
        r5 = r21.next();
        r5 = (byte) r5;
        r5 = org.eclipse.jetty.util.TypeUtil.convertHexDigit(r5);
        r4 = r4 + r5;
        r4 = (char) r4;
        r3.append(r4);
        goto L_0x010f;
    L_0x0149:
        r4 = 9;
        r3.append(r4);
        goto L_0x010f;
    L_0x014f:
        r5 = 13;
        r3.append(r5);
        r4 = 8;
        goto L_0x0113;
    L_0x0157:
        r5 = 13;
        r13 = 10;
        r3.append(r13);
        goto L_0x0166;
    L_0x015f:
        r5 = 13;
        r13 = 10;
        r3.append(r12);
    L_0x0166:
        r4 = 8;
        goto L_0x0190;
    L_0x0169:
        r4 = 8;
        r5 = 13;
        r13 = 10;
        r3.append(r4);
        goto L_0x0190;
    L_0x0173:
        r4 = 8;
        r5 = 13;
        r13 = 10;
        r3.append(r15);
        goto L_0x0190;
    L_0x017d:
        r4 = 8;
        r5 = 13;
        r13 = 10;
        r3.append(r14);
        goto L_0x0190;
    L_0x0187:
        r4 = 8;
        r5 = 13;
        r13 = 10;
        r3.append(r2);
    L_0x0190:
        r16 = 8;
        goto L_0x00ec;
    L_0x0194:
        r5 = 13;
        r13 = 10;
        r16 = 8;
        if (r4 != r15) goto L_0x01a0;
    L_0x019c:
        r18 = 1;
        goto L_0x00ee;
    L_0x01a0:
        if (r4 != r2) goto L_0x01a3;
    L_0x01a2:
        goto L_0x01a8;
    L_0x01a3:
        r3.append(r4);
        goto L_0x00ee;
    L_0x01a8:
        r1 = r3.toString();
        return r1;
    L_0x01ad:
        r1 = new java.lang.IllegalStateException;
        r1.<init>();
        goto L_0x01b4;
    L_0x01b3:
        throw r1;
    L_0x01b4:
        goto L_0x01b3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.ajax.JSON.parseString(org.eclipse.jetty.util.ajax.JSON$Source):java.lang.String");
    }

    public Number parseNumber(Source source) {
        StringBuilder stringBuilder;
        long j = 0;
        Object obj = null;
        while (source.hasNext()) {
            char peek;
            char peek2 = source.peek();
            if (peek2 != '+') {
                if (!(peek2 == 'E' || peek2 == 'e')) {
                    if (peek2 != '-') {
                        if (peek2 != '.') {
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
                                    j = (j * 10) + ((long) (peek2 - 48));
                                    source.next();
                                    continue;
                                default:
                                    break;
                            }
                            stringBuilder = null;
                            if (stringBuilder == null) {
                                if (obj != null) {
                                    j *= -1;
                                }
                                return Long.valueOf(j);
                            }
                            while (source.hasNext()) {
                                peek = source.peek();
                                if (!(peek == '+' || peek == 'E' || peek == 'e' || peek == '-' || peek == '.')) {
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
                                            break;
                                        default:
                                            break;
                                    }
                                    return new Double(stringBuilder.toString());
                                }
                                stringBuilder.append(peek);
                                source.next();
                            }
                            return new Double(stringBuilder.toString());
                        }
                    }
                }
                stringBuilder = new StringBuilder(16);
                if (obj != null) {
                    stringBuilder.append('-');
                }
                stringBuilder.append(j);
                stringBuilder.append(peek2);
                source.next();
                if (stringBuilder == null) {
                    while (source.hasNext()) {
                        peek = source.peek();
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
                                break;
                            default:
                                break;
                        }
                        return new Double(stringBuilder.toString());
                    }
                    return new Double(stringBuilder.toString());
                }
                if (obj != null) {
                    j *= -1;
                }
                return Long.valueOf(j);
            }
            if (j == 0) {
                obj = 1;
                source.next();
            } else {
                throw new IllegalStateException("bad number");
            }
        }
        stringBuilder = null;
        if (stringBuilder == null) {
            if (obj != null) {
                j *= -1;
            }
            return Long.valueOf(j);
        }
        while (source.hasNext()) {
            peek = source.peek();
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
                    break;
                default:
                    break;
            }
            return new Double(stringBuilder.toString());
        }
        return new Double(stringBuilder.toString());
    }

    protected void seekTo(char c, Source source) {
        while (true) {
            String str = "'";
            if (source.hasNext()) {
                char peek = source.peek();
                if (peek != c) {
                    if (Character.isWhitespace(peek)) {
                        source.next();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected '");
                        stringBuilder.append(peek);
                        stringBuilder.append(" while seeking '");
                        stringBuilder.append(c);
                        stringBuilder.append(str);
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Expected '");
            stringBuilder2.append(c);
            stringBuilder2.append(str);
            throw new IllegalStateException(stringBuilder2.toString());
        }
    }

    protected char seekTo(String str, Source source) {
        while (true) {
            String str2 = "'";
            if (source.hasNext()) {
                char peek = source.peek();
                if (str.indexOf(peek) >= 0) {
                    return peek;
                }
                if (Character.isWhitespace(peek)) {
                    source.next();
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected '");
                    stringBuilder.append(peek);
                    stringBuilder.append("' while seeking one of '");
                    stringBuilder.append(str);
                    stringBuilder.append(str2);
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Expected one of '");
            stringBuilder2.append(str);
            stringBuilder2.append(str2);
            throw new IllegalStateException(stringBuilder2.toString());
        }
    }

    protected static void complete(String str, Source source) {
        int i = 0;
        while (true) {
            String str2 = "\"";
            if (source.hasNext() && i < str.length()) {
                char next = source.next();
                int i2 = i + 1;
                if (next == str.charAt(i)) {
                    i = i2;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected '");
                    stringBuilder.append(next);
                    stringBuilder.append(" while seeking  \"");
                    stringBuilder.append(str);
                    stringBuilder.append(str2);
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
        }
        if (i < str.length()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Expected \"");
            stringBuilder.append(str);
            stringBuilder.append(str2);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }
}
