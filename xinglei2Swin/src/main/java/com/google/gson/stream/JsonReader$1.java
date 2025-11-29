package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import java.io.IOException;

class JsonReader$1 extends JsonReaderInternalAccess {
    JsonReader$1() {
    }

    public void promoteNameToValue(JsonReader jsonReader) throws IOException {
        if (jsonReader instanceof JsonTreeReader) {
            ((JsonTreeReader) jsonReader).promoteNameToValue();
            return;
        }
        int i = jsonReader.peeked;
        if (i == 0) {
            i = jsonReader.doPeek();
        }
        if (i == 13) {
            jsonReader.peeked = 9;
        } else if (i == 12) {
            jsonReader.peeked = 8;
        } else if (i == 14) {
            jsonReader.peeked = 10;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expected a name but was ");
            stringBuilder.append(jsonReader.peek());
            stringBuilder.append(jsonReader.locationString());
            throw new IllegalStateException(stringBuilder.toString());
        }
    }
}
