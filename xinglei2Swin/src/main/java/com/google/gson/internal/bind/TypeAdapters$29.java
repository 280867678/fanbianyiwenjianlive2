package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.TypeAdapters.AnonymousClass36;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map.Entry;

class TypeAdapters$29 extends TypeAdapter<JsonElement> {
    TypeAdapters$29() {
    }

    public JsonElement read(JsonReader jsonReader) throws IOException {
        JsonElement jsonArray;
        switch (AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[jsonReader.peek().ordinal()]) {
            case 1:
                return new JsonPrimitive(new LazilyParsedNumber(jsonReader.nextString()));
            case 2:
                return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
            case 3:
                return new JsonPrimitive(jsonReader.nextString());
            case 4:
                jsonReader.nextNull();
                return JsonNull.INSTANCE;
            case 5:
                jsonArray = new JsonArray();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonArray.add(read(jsonReader));
                }
                jsonReader.endArray();
                return jsonArray;
            case 6:
                jsonArray = new JsonObject();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    jsonArray.add(jsonReader.nextName(), read(jsonReader));
                }
                jsonReader.endObject();
                return jsonArray;
            default:
                throw new IllegalArgumentException();
        }
    }

    public void write(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
        if (jsonElement != null) {
            if (!jsonElement.isJsonNull()) {
                if (jsonElement.isJsonPrimitive()) {
                    jsonElement = jsonElement.getAsJsonPrimitive();
                    if (jsonElement.isNumber()) {
                        jsonWriter.value(jsonElement.getAsNumber());
                        return;
                    } else if (jsonElement.isBoolean()) {
                        jsonWriter.value(jsonElement.getAsBoolean());
                        return;
                    } else {
                        jsonWriter.value(jsonElement.getAsString());
                        return;
                    }
                } else if (jsonElement.isJsonArray()) {
                    jsonWriter.beginArray();
                    jsonElement = jsonElement.getAsJsonArray().iterator();
                    while (jsonElement.hasNext()) {
                        write(jsonWriter, (JsonElement) jsonElement.next());
                    }
                    jsonWriter.endArray();
                    return;
                } else if (jsonElement.isJsonObject()) {
                    jsonWriter.beginObject();
                    for (Entry entry : jsonElement.getAsJsonObject().entrySet()) {
                        jsonWriter.name((String) entry.getKey());
                        write(jsonWriter, (JsonElement) entry.getValue());
                    }
                    jsonWriter.endObject();
                    return;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't write ");
                    stringBuilder.append(jsonElement.getClass());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
        }
        jsonWriter.nullValue();
    }
}
