package e.a.w.t;

import com.amazonaws.util.json.AwsJsonToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

/* compiled from: GsonFactory.java */
/* loaded from: classes.dex */
public final class d implements e.a.w.t.a {

    /* compiled from: GsonFactory.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7862a = new int[JsonToken.values().length];

        static {
            try {
                f7862a[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7862a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7862a[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7862a[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7862a[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7862a[JsonToken.BOOLEAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7862a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7862a[JsonToken.NULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7862a[JsonToken.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7862a[JsonToken.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: GsonFactory.java */
    /* loaded from: classes.dex */
    public static final class b implements e.a.w.t.b {

        /* renamed from: a  reason: collision with root package name */
        public final JsonReader f7863a;

        public b(Reader reader) {
            this.f7863a = new JsonReader(reader);
        }

        @Override // e.a.w.t.b
        public void a() throws IOException {
            this.f7863a.endObject();
        }

        @Override // e.a.w.t.b
        public void b() throws IOException {
            this.f7863a.beginObject();
        }

        @Override // e.a.w.t.b
        public String c() throws IOException {
            JsonToken peek = this.f7863a.peek();
            if (JsonToken.NULL.equals(peek)) {
                this.f7863a.nextNull();
                return null;
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                return this.f7863a.nextBoolean() ? "true" : "false";
            } else {
                return this.f7863a.nextString();
            }
        }

        @Override // e.a.w.t.b
        public void close() throws IOException {
            this.f7863a.close();
        }

        @Override // e.a.w.t.b
        public void d() throws IOException {
            this.f7863a.skipValue();
        }

        @Override // e.a.w.t.b
        public boolean e() throws IOException {
            JsonToken peek = this.f7863a.peek();
            return JsonToken.BEGIN_ARRAY.equals(peek) || JsonToken.BEGIN_OBJECT.equals(peek);
        }

        @Override // e.a.w.t.b
        public String f() throws IOException {
            return this.f7863a.nextName();
        }

        @Override // e.a.w.t.b
        public AwsJsonToken g() throws IOException {
            try {
                return d.b(this.f7863a.peek());
            } catch (EOFException unused) {
                return null;
            }
        }

        @Override // e.a.w.t.b
        public boolean hasNext() throws IOException {
            return this.f7863a.hasNext();
        }
    }

    /* compiled from: GsonFactory.java */
    /* loaded from: classes.dex */
    public static final class c implements e.a.w.t.c {

        /* renamed from: a  reason: collision with root package name */
        public final JsonWriter f7864a;

        public c(Writer writer) {
            this.f7864a = new JsonWriter(writer);
        }

        @Override // e.a.w.t.c
        public e.a.w.t.c a() throws IOException {
            this.f7864a.endObject();
            return this;
        }

        @Override // e.a.w.t.c
        public e.a.w.t.c b() throws IOException {
            this.f7864a.beginObject();
            return this;
        }

        @Override // e.a.w.t.c
        public void close() throws IOException {
            this.f7864a.close();
        }

        @Override // e.a.w.t.c
        public e.a.w.t.c a(String str) throws IOException {
            this.f7864a.value(str);
            return this;
        }

        @Override // e.a.w.t.c
        public e.a.w.t.c b(String str) throws IOException {
            this.f7864a.name(str);
            return this;
        }
    }

    public static AwsJsonToken b(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        switch (a.f7862a[jsonToken.ordinal()]) {
            case 1:
                return AwsJsonToken.BEGIN_ARRAY;
            case 2:
                return AwsJsonToken.END_ARRAY;
            case 3:
                return AwsJsonToken.BEGIN_OBJECT;
            case 4:
                return AwsJsonToken.END_OBJECT;
            case 5:
                return AwsJsonToken.FIELD_NAME;
            case 6:
                return AwsJsonToken.VALUE_BOOLEAN;
            case 7:
                return AwsJsonToken.VALUE_NUMBER;
            case 8:
                return AwsJsonToken.VALUE_NULL;
            case 9:
                return AwsJsonToken.VALUE_STRING;
            case 10:
                return null;
            default:
                return AwsJsonToken.UNKNOWN;
        }
    }

    @Override // e.a.w.t.a
    public e.a.w.t.b a(Reader reader) {
        return new b(reader);
    }

    @Override // e.a.w.t.a
    public e.a.w.t.c a(Writer writer) {
        return new c(writer);
    }
}
