package com.google.firebase.encoders.json;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
/* loaded from: classes2.dex */
public final class JsonDataEncoderBuilder implements EncoderConfig<JsonDataEncoderBuilder> {

    /* renamed from: a */
    public static final ObjectEncoder<Object> f27481a = JsonDataEncoderBuilder$$Lambda$1.m15638a();

    /* renamed from: b */
    public static final ValueEncoder<String> f27482b = JsonDataEncoderBuilder$$Lambda$4.m15637a();

    /* renamed from: c */
    public static final ValueEncoder<Boolean> f27483c = JsonDataEncoderBuilder$$Lambda$5.m15636a();

    /* renamed from: d */
    public static final TimestampEncoder f27484d = new TimestampEncoder();

    /* renamed from: e */
    public final Map<Class<?>, ObjectEncoder<?>> f27485e = new HashMap();

    /* renamed from: f */
    public final Map<Class<?>, ValueEncoder<?>> f27486f = new HashMap();

    /* renamed from: g */
    public ObjectEncoder<Object> f27487g = f27481a;

    /* renamed from: h */
    public boolean f27488h = false;

    /* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
    /* loaded from: classes2.dex */
    private static final class TimestampEncoder implements ValueEncoder<Date> {

        /* renamed from: a */
        public static final DateFormat f27489a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);

        static {
            f27489a.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public TimestampEncoder() {
        }

        /* renamed from: a */
        public void mo15633a(@NonNull Date date, @NonNull ValueEncoderContext valueEncoderContext) throws IOException {
            valueEncoderContext.mo15625a(f27489a.format(date));
        }
    }

    public JsonDataEncoderBuilder() {
        m15645a(String.class, f27482b);
        m15645a(Boolean.class, f27483c);
        m15645a(Date.class, f27484d);
    }

    /* renamed from: a */
    public static /* synthetic */ void m15644a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    @NonNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public <T> JsonDataEncoderBuilder mo15646a(@NonNull Class<T> cls, @NonNull ObjectEncoder<? super T> objectEncoder) {
        this.f27485e.put(cls, objectEncoder);
        this.f27486f.remove(cls);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <T> JsonDataEncoderBuilder m15645a(@NonNull Class<T> cls, @NonNull ValueEncoder<? super T> valueEncoder) {
        this.f27486f.put(cls, valueEncoder);
        this.f27485e.remove(cls);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonDataEncoderBuilder m15649a(@NonNull Configurator configurator) {
        configurator.mo15651a(this);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonDataEncoderBuilder m15642a(boolean z) {
        this.f27488h = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public DataEncoder m15650a() {
        return new DataEncoder() { // from class: com.google.firebase.encoders.json.JsonDataEncoderBuilder.1
            @Override // com.google.firebase.encoders.DataEncoder
            /* renamed from: a */
            public void mo15634a(@NonNull Object obj, @NonNull Writer writer) throws IOException {
                JsonValueObjectEncoderContext jsonValueObjectEncoderContext = new JsonValueObjectEncoderContext(writer, JsonDataEncoderBuilder.this.f27485e, JsonDataEncoderBuilder.this.f27486f, JsonDataEncoderBuilder.this.f27487g, JsonDataEncoderBuilder.this.f27488h);
                jsonValueObjectEncoderContext.m15626a(obj, false);
                jsonValueObjectEncoderContext.m15631a();
            }

            @Override // com.google.firebase.encoders.DataEncoder
            /* renamed from: a */
            public String mo15635a(@NonNull Object obj) {
                StringWriter stringWriter = new StringWriter();
                try {
                    mo15634a(obj, stringWriter);
                } catch (IOException unused) {
                }
                return stringWriter.toString();
            }
        };
    }
}
