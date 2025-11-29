package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;

@AbstractC4850a
/* loaded from: classes3.dex */
public class DateSerializer extends DateTimeSerializerBase<Date> {
    public static final DateSerializer instance = new DateSerializer();

    public DateSerializer() {
        this(null, null);
    }

    public DateSerializer(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    /* renamed from: withFormat */
    public DateTimeSerializerBase<Date> withFormat2(Boolean bool, DateFormat dateFormat) {
        return new DateSerializer(bool, dateFormat);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long _timestamp(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    public void serialize(Date date, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (_asTimestamp(lVar)) {
            jsonGenerator.mo52627b(_timestamp(date));
        } else {
            _serializeAsString(date, jsonGenerator, lVar);
        }
    }
}
