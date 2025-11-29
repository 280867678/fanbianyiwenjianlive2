package com.amazonaws.util.json;

import com.amazonaws.AmazonClientException;
import com.amazonaws.util.BinaryUtils;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.util.Date;

/* loaded from: classes2.dex */
final class JacksonFactory implements AwsJsonFactory {

    /* renamed from: a */
    private final JsonFactory f9232a = new JsonFactory();

    @Override // com.amazonaws.util.json.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonReader mo61807a(Reader reader) {
        return new JacksonReader(this.f9232a, reader);
    }

    @Override // com.amazonaws.util.json.AwsJsonFactory
    /* renamed from: a */
    public AwsJsonWriter mo61806a(Writer writer) {
        return new JacksonWriter(this.f9232a, writer);
    }

    /* loaded from: classes2.dex */
    private static final class JacksonReader implements AwsJsonReader {

        /* renamed from: a */
        private JsonParser f9234a;

        /* renamed from: b */
        private JsonToken f9235b = null;

        public JacksonReader(JsonFactory jsonFactory, Reader reader) {
            try {
                this.f9234a = jsonFactory.createJsonParser(reader);
            } catch (IOException e) {
                throw new AmazonClientException("Failed to create JSON reader", e);
            }
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: a */
        public void mo61804a() throws IOException {
            m61792l();
            m61803a(JsonToken.START_ARRAY);
            m61791m();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: b */
        public void mo61802b() throws IOException {
            m61792l();
            m61803a(JsonToken.END_ARRAY);
            m61791m();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: c */
        public void mo61801c() throws IOException {
            m61792l();
            m61803a(JsonToken.START_OBJECT);
            m61791m();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: d */
        public void mo61800d() throws IOException {
            m61792l();
            m61803a(JsonToken.END_OBJECT);
            m61791m();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: e */
        public boolean mo61799e() throws IOException {
            m61792l();
            return JsonToken.START_ARRAY == this.f9235b || JsonToken.START_OBJECT == this.f9235b;
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: f */
        public boolean mo61798f() throws IOException {
            m61792l();
            return (JsonToken.END_OBJECT == this.f9235b || JsonToken.END_ARRAY == this.f9235b) ? false : true;
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: g */
        public String mo61797g() throws IOException {
            m61792l();
            m61803a(JsonToken.FIELD_NAME);
            m61791m();
            return this.f9234a.mo52584G();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: h */
        public String mo61796h() throws IOException {
            m61792l();
            String G = JsonToken.VALUE_NULL == this.f9235b ? null : this.f9234a.mo52584G();
            m61791m();
            return G;
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: i */
        public AwsJsonToken mo61795i() throws IOException {
            m61792l();
            return JacksonFactory.m61805b(this.f9235b);
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: j */
        public void mo61794j() throws IOException {
            m61792l();
            this.f9234a.mo53025s();
            m61791m();
        }

        @Override // com.amazonaws.util.json.AwsJsonReader
        /* renamed from: k */
        public void mo61793k() throws IOException {
            this.f9234a.close();
        }

        /* renamed from: l */
        private void m61792l() throws IOException {
            if (this.f9235b == null) {
                this.f9235b = this.f9234a.mo52548n();
            }
        }

        /* renamed from: m */
        private void m61791m() throws IOException {
            this.f9235b = null;
        }

        /* renamed from: a */
        private void m61803a(JsonToken jsonToken) throws IOException {
            if (this.f9235b != jsonToken) {
                throw new IOException("Expected " + jsonToken + " but was " + jsonToken);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AwsJsonToken m61805b(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        switch (jsonToken) {
            case START_ARRAY:
                return AwsJsonToken.BEGIN_ARRAY;
            case END_ARRAY:
                return AwsJsonToken.END_ARRAY;
            case START_OBJECT:
                return AwsJsonToken.BEGIN_OBJECT;
            case END_OBJECT:
                return AwsJsonToken.END_OBJECT;
            case FIELD_NAME:
                return AwsJsonToken.FIELD_NAME;
            case VALUE_TRUE:
            case VALUE_FALSE:
                return AwsJsonToken.VALUE_BOOLEAN;
            case VALUE_NUMBER_INT:
            case VALUE_NUMBER_FLOAT:
                return AwsJsonToken.VALUE_NUMBER;
            case VALUE_NULL:
                return AwsJsonToken.VALUE_NULL;
            case VALUE_STRING:
                return AwsJsonToken.VALUE_STRING;
            default:
                return AwsJsonToken.UNKNOWN;
        }
    }

    /* loaded from: classes2.dex */
    private static final class JacksonWriter implements AwsJsonWriter {

        /* renamed from: b */
        private static final int f9236b = -3;

        /* renamed from: a */
        private JsonGenerator f9237a;

        public JacksonWriter(JsonFactory jsonFactory, Writer writer) {
            try {
                this.f9237a = jsonFactory.createGenerator(writer);
            } catch (IOException e) {
                throw new AmazonClientException("Failed to create json writer", e);
            }
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61790a() throws IOException {
            this.f9237a.mo52595q();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo61782b() throws IOException {
            this.f9237a.mo52594r();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: c */
        public AwsJsonWriter mo61780c() throws IOException {
            this.f9237a.mo52593s();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: d */
        public AwsJsonWriter mo61779d() throws IOException {
            this.f9237a.mo52592t();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61786a(String str) throws IOException {
            this.f9237a.mo52637a(str);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: b */
        public AwsJsonWriter mo61781b(String str) throws IOException {
            this.f9237a.mo52619b(str);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61783a(boolean z) throws IOException {
            this.f9237a.mo52631a(z);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61789a(double d) throws IOException {
            this.f9237a.mo52653a(d);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61788a(long j) throws IOException {
            this.f9237a.mo52627b(j);
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61787a(Number number) throws IOException {
            this.f9237a.mo52602e(number.toString());
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61784a(Date date) throws IOException {
            this.f9237a.mo52602e(BigDecimal.valueOf(date.getTime()).scaleByPowerOfTen(-3).toPlainString());
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: a */
        public AwsJsonWriter mo61785a(ByteBuffer byteBuffer) throws IOException {
            byteBuffer.mark();
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr, 0, bArr.length);
            byteBuffer.reset();
            this.f9237a.mo52619b(BinaryUtils.m61967b(bArr));
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: e */
        public AwsJsonWriter mo61778e() throws IOException {
            this.f9237a.mo52591u();
            return this;
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: f */
        public void mo61777f() throws IOException {
            this.f9237a.flush();
        }

        @Override // com.amazonaws.util.json.AwsJsonWriter
        /* renamed from: g */
        public void mo61776g() throws IOException {
            this.f9237a.close();
        }
    }
}
