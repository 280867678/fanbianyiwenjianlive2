package com.amazonaws.util.json;

import com.amazonaws.util.BinaryUtils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.tencent.bugly.Bugly;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.util.Date;

/* loaded from: classes2.dex */
final class GsonFactory implements AwsJsonFactory {
    @Override // com.amazonaws.util.json.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonReader mo61807a(Reader reader) {
        return new GsonReader(reader);
    }

    @Override // com.amazonaws.util.json.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonWriter mo61806a(Writer writer) {
        return new GsonWriter(writer);
    }

    /* loaded from: classes2.dex */
    private static final class GsonReader implements AwsJsonReader {

        /* renamed from: a */
        private final JsonReader f9229a;

        public GsonReader(Reader reader) {
            this.f9229a = new JsonReader(reader);
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: a */
        public void mo61804a() throws IOException {
            this.f9229a.beginArray();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: b */
        public void mo61802b() throws IOException {
            this.f9229a.endArray();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: c */
        public void mo61801c() throws IOException {
            this.f9229a.beginObject();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: d */
        public void mo61800d() throws IOException {
            this.f9229a.endObject();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: e */
        public boolean mo61799e() throws IOException {
            JsonToken peek = this.f9229a.peek();
            return JsonToken.BEGIN_ARRAY.equals(peek) || JsonToken.BEGIN_OBJECT.equals(peek);
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: f */
        public boolean mo61798f() throws IOException {
            return this.f9229a.hasNext();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: g */
        public String mo61797g() throws IOException {
            return this.f9229a.nextName();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: h */
        public String mo61796h() throws IOException {
            JsonToken peek = this.f9229a.peek();
            if (JsonToken.NULL.equals(peek)) {
                this.f9229a.nextNull();
                return null;
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                return this.f9229a.nextBoolean() ? "true" : Bugly.SDK_IS_DEV;
            } else {
                return this.f9229a.nextString();
            }
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: j */
        public void mo61794j() throws IOException {
            this.f9229a.skipValue();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: i */
        public AwsJsonToken mo61795i() throws IOException {
            try {
                return GsonFactory.m61809b(this.f9229a.peek());
            } catch (EOFException unused) {
                return null;
            }
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: k */
        public void mo61793k() throws IOException {
            this.f9229a.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AwsJsonToken m61809b(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        switch (jsonToken) {
            case BEGIN_ARRAY:
                return AwsJsonToken.BEGIN_ARRAY;
            case END_ARRAY:
                return AwsJsonToken.END_ARRAY;
            case BEGIN_OBJECT:
                return AwsJsonToken.BEGIN_OBJECT;
            case END_OBJECT:
                return AwsJsonToken.END_OBJECT;
            case NAME:
                return AwsJsonToken.FIELD_NAME;
            case BOOLEAN:
                return AwsJsonToken.VALUE_BOOLEAN;
            case NUMBER:
                return AwsJsonToken.VALUE_NUMBER;
            case NULL:
                return AwsJsonToken.VALUE_NULL;
            case STRING:
                return AwsJsonToken.VALUE_STRING;
            case END_DOCUMENT:
                return null;
            default:
                return AwsJsonToken.UNKNOWN;
        }
    }

    /* loaded from: classes2.dex */
    private static final class GsonWriter implements AwsJsonWriter {

        /* renamed from: b */
        private static final int f9230b = -3;

        /* renamed from: a */
        private final JsonWriter f9231a;

        public GsonWriter(Writer writer) {
            this.f9231a = new JsonWriter(writer);
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61790a() throws IOException {
            this.f9231a.beginArray();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo61782b() throws IOException {
            this.f9231a.endArray();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: c */
        public AwsJsonWriter mo61780c() throws IOException {
            this.f9231a.beginObject();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: d */
        public AwsJsonWriter mo61779d() throws IOException {
            this.f9231a.endObject();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61786a(String str) throws IOException {
            this.f9231a.name(str);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo61781b(String str) throws IOException {
            this.f9231a.value(str);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61783a(boolean z) throws IOException {
            this.f9231a.value(z);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61789a(double d) throws IOException {
            this.f9231a.value(d);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61788a(long j) throws IOException {
            this.f9231a.value(j);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61787a(Number number) throws IOException {
            this.f9231a.value(number);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61784a(Date date) throws IOException {
            this.f9231a.value(BigDecimal.valueOf(date.getTime()).scaleByPowerOfTen(-3));
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61785a(ByteBuffer byteBuffer) throws IOException {
            byteBuffer.mark();
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr, 0, bArr.length);
            byteBuffer.reset();
            this.f9231a.value(BinaryUtils.m61967b(bArr));
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: e */
        public AwsJsonWriter mo61778e() throws IOException {
            this.f9231a.nullValue();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: f */
        public void mo61777f() throws IOException {
            this.f9231a.flush();
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: g */
        public void mo61776g() throws IOException {
            this.f9231a.close();
        }
    }
}
