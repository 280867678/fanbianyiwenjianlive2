package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: com.google.gson.n */
/* loaded from: classes2.dex */
public final class JsonParser {
    /* renamed from: a */
    public JsonElement m16105a(String str) throws JsonSyntaxException {
        return m16106a(new StringReader(str));
    }

    /* renamed from: a */
    public JsonElement m16106a(Reader reader) throws JsonIOException, JsonSyntaxException {
        try {
            JsonReader aVar = new JsonReader(reader);
            JsonElement a = m16107a(aVar);
            if (!a.m16129s() && aVar.mo16058f() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return a;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
        }
    }

    /* renamed from: a */
    public JsonElement m16107a(JsonReader aVar) throws JsonIOException, JsonSyntaxException {
        boolean q = aVar.m16047q();
        q = true;
        try {
            try {
                try {
                    return Streams.m16138a(aVar);
                } catch (StackOverflowError e) {
                    throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e);
                }
            } catch (OutOfMemoryError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e2);
            }
        } finally {
            aVar.m16068a(q);
        }
    }
}
