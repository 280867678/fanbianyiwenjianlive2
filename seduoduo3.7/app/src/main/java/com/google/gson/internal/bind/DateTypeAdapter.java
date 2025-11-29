package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    public static final TypeAdapterFactory f27772a = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    public final List<DateFormat> f27773b = new ArrayList();

    public DateTypeAdapter() {
        this.f27773b.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f27773b.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.m15348c()) {
            this.f27773b.add(PreJava9DateFormatProvider.m15308a(2, 2));
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Date mo15235a(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo15209aa() != JsonToken.NULL) {
            return m15296a(jsonReader.mo15216Y());
        }
        jsonReader.mo15217X();
        return null;
    }

    /* renamed from: a */
    public final synchronized Date m15296a(String str) {
        for (DateFormat dateFormat : this.f27773b) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return ISO8601Utils.m15229a(str, new ParsePosition(0));
        } catch (ParseException e) {
            throw new JsonSyntaxException(str, e);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo15233a(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.mo15187S();
        } else {
            jsonWriter.mo15163g(this.f27773b.get(0).format(date));
        }
    }
}
