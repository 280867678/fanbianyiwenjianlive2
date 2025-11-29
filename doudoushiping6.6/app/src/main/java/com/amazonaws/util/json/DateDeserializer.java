package com.amazonaws.util.json;

import com.amazonaws.util.DateUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class DateDeserializer implements JsonDeserializer<Date>, JsonSerializer<Date> {

    /* renamed from: a */
    private SimpleDateFormat f9225a;

    /* renamed from: b */
    private final List<String> f9226b;

    /* renamed from: c */
    private final SimpleDateFormat f9227c = new SimpleDateFormat(DateUtils.f9162a);

    public DateDeserializer(String[] strArr) {
        this.f9226b = Arrays.asList(strArr);
    }

    /* renamed from: a */
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString = jsonElement.getAsString();
        for (String str : this.f9226b) {
            try {
                Date date = new Date();
                this.f9225a = new SimpleDateFormat(str);
                date.setTime(this.f9225a.parse(asString).getTime());
                return date;
            } catch (ParseException unused) {
            }
        }
        try {
            return DateFormat.getDateInstance(2).parse(asString);
        } catch (ParseException e) {
            throw new JsonParseException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public JsonElement serialize(Date date, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonPrimitive jsonPrimitive;
        synchronized (this.f9227c) {
            jsonPrimitive = new JsonPrimitive(this.f9227c.format(date));
        }
        return jsonPrimitive;
    }
}
