package p067e.p068a.p097w.p098t;

import com.amazonaws.util.json.AwsJsonToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

/* renamed from: e.a.w.t.d */
/* loaded from: classes.dex */
public final class GsonFactory implements AwsJsonFactory {

    /* compiled from: GsonFactory.java */
    /* renamed from: e.a.w.t.d$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3954a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12104a = new int[JsonToken.values().length];

        static {
            try {
                f12104a[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12104a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12104a[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12104a[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12104a[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12104a[JsonToken.BOOLEAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12104a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12104a[JsonToken.NULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12104a[JsonToken.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12104a[JsonToken.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: GsonFactory.java */
    /* renamed from: e.a.w.t.d$b */
    /* loaded from: classes.dex */
    public static final class C3955b implements AwsJsonReader {

        /* renamed from: a */
        public final JsonReader f12105a;

        public C3955b(Reader reader) {
            this.f12105a = new JsonReader(reader);
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: a */
        public void mo10429a() throws IOException {
            this.f12105a.endObject();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: b */
        public void mo10428b() throws IOException {
            this.f12105a.beginObject();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: c */
        public String mo10427c() throws IOException {
            JsonToken peek = this.f12105a.peek();
            if (JsonToken.NULL.equals(peek)) {
                this.f12105a.nextNull();
                return null;
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                return this.f12105a.nextBoolean() ? "true" : "false";
            } else {
                return this.f12105a.nextString();
            }
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        public void close() throws IOException {
            this.f12105a.close();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: d */
        public void mo10426d() throws IOException {
            this.f12105a.skipValue();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: e */
        public boolean mo10425e() throws IOException {
            JsonToken peek = this.f12105a.peek();
            return JsonToken.BEGIN_ARRAY.equals(peek) || JsonToken.BEGIN_OBJECT.equals(peek);
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: f */
        public String mo10424f() throws IOException {
            return this.f12105a.nextName();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        /* renamed from: g */
        public AwsJsonToken mo10423g() throws IOException {
            try {
                return GsonFactory.m10430b(this.f12105a.peek());
            } catch (EOFException unused) {
                return null;
            }
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonReader
        public boolean hasNext() throws IOException {
            return this.f12105a.hasNext();
        }
    }

    /* compiled from: GsonFactory.java */
    /* renamed from: e.a.w.t.d$c */
    /* loaded from: classes.dex */
    public static final class C3956c implements AwsJsonWriter {

        /* renamed from: a */
        public final JsonWriter f12106a;

        public C3956c(Writer writer) {
            this.f12106a = new JsonWriter(writer);
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo10422a() throws IOException {
            this.f12106a.endObject();
            return this;
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo10420b() throws IOException {
            this.f12106a.beginObject();
            return this;
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonWriter
        public void close() throws IOException {
            this.f12106a.close();
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo10421a(String str) throws IOException {
            this.f12106a.value(str);
            return this;
        }

        @Override // p067e.p068a.p097w.p098t.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo10419b(String str) throws IOException {
            this.f12106a.name(str);
            return this;
        }
    }

    /* renamed from: b */
    public static AwsJsonToken m10430b(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        switch (C3954a.f12104a[jsonToken.ordinal()]) {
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

    @Override // p067e.p068a.p097w.p098t.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonReader mo10432a(Reader reader) {
        return new C3955b(reader);
    }

    @Override // p067e.p068a.p097w.p098t.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonWriter mo10431a(Writer writer) {
        return new C3956c(writer);
    }
}
