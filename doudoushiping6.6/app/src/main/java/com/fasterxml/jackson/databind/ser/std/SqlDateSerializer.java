package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;

@AbstractC4850a
/* loaded from: classes3.dex */
public class SqlDateSerializer extends DateTimeSerializerBase<Date> {
    public SqlDateSerializer() {
        this(null, null);
    }

    protected SqlDateSerializer(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    public DateTimeSerializerBase<Date> withFormat(Boolean bool, DateFormat dateFormat) {
        return new SqlDateSerializer(bool, dateFormat);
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
        } else if (this._customFormat == null) {
            jsonGenerator.mo52619b(date.toString());
        } else {
            _serializeAsString(date, jsonGenerator, lVar);
        }
    }
}
