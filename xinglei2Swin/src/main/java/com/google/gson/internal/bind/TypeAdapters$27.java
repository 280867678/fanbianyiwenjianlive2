package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

class TypeAdapters$27 extends TypeAdapter<Calendar> {
    private static final String DAY_OF_MONTH = "dayOfMonth";
    private static final String HOUR_OF_DAY = "hourOfDay";
    private static final String MINUTE = "minute";
    private static final String MONTH = "month";
    private static final String SECOND = "second";
    private static final String YEAR = "year";

    TypeAdapters$27() {
    }

    public Calendar read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            int nextInt = jsonReader.nextInt();
            if (YEAR.equals(nextName)) {
                i = nextInt;
            } else if ("month".equals(nextName)) {
                i2 = nextInt;
            } else if (DAY_OF_MONTH.equals(nextName)) {
                i3 = nextInt;
            } else if (HOUR_OF_DAY.equals(nextName)) {
                i4 = nextInt;
            } else if (MINUTE.equals(nextName)) {
                i5 = nextInt;
            } else if ("second".equals(nextName)) {
                i6 = nextInt;
            }
        }
        jsonReader.endObject();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    public void write(JsonWriter jsonWriter, Calendar calendar) throws IOException {
        if (calendar == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name(YEAR);
        jsonWriter.value((long) calendar.get(1));
        jsonWriter.name("month");
        jsonWriter.value((long) calendar.get(2));
        jsonWriter.name(DAY_OF_MONTH);
        jsonWriter.value((long) calendar.get(5));
        jsonWriter.name(HOUR_OF_DAY);
        jsonWriter.value((long) calendar.get(11));
        jsonWriter.name(MINUTE);
        jsonWriter.value((long) calendar.get(12));
        jsonWriter.name("second");
        jsonWriter.value((long) calendar.get(13));
        jsonWriter.endObject();
    }
}
