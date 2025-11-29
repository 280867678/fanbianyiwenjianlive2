package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.TypeAdapters.AnonymousClass36;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$14 extends TypeAdapter<Number> {
    TypeAdapters$14() {
    }

    public Number read(JsonReader jsonReader) throws IOException {
        Enum peek = jsonReader.peek();
        int i = AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[peek.ordinal()];
        if (i == 1 || i == 3) {
            return new LazilyParsedNumber(jsonReader.nextString());
        }
        if (i == 4) {
            jsonReader.nextNull();
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expecting number, got: ");
        stringBuilder.append(peek);
        throw new JsonSyntaxException(stringBuilder.toString());
    }

    public void write(JsonWriter jsonWriter, Number number) throws IOException {
        jsonWriter.value(number);
    }
}
