package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;

@AbstractC4850a
/* loaded from: classes3.dex */
public class CalendarSerializer extends DateTimeSerializerBase<Calendar> {
    public static final CalendarSerializer instance = new CalendarSerializer();

    public CalendarSerializer() {
        this(null, null);
    }

    public CalendarSerializer(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    /* renamed from: withFormat */
    public DateTimeSerializerBase<Calendar> withFormat2(Boolean bool, DateFormat dateFormat) {
        return new CalendarSerializer(bool, dateFormat);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long _timestamp(Calendar calendar) {
        if (calendar == null) {
            return 0L;
        }
        return calendar.getTimeInMillis();
    }

    public void serialize(Calendar calendar, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (_asTimestamp(lVar)) {
            jsonGenerator.mo52627b(_timestamp(calendar));
        } else {
            _serializeAsString(calendar.getTime(), jsonGenerator, lVar);
        }
    }
}
