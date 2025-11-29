package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: com.google.gson.n */
/* loaded from: classes.dex */
public final class JsonParser {
    /* renamed from: a */
    public JsonElement m13520a(String str) throws JsonSyntaxException {
        return m13521a(new StringReader(str));
    }

    /* renamed from: a */
    public JsonElement m13521a(Reader reader) throws JsonIOException, JsonSyntaxException {
        try {
            JsonReader aVar = new JsonReader(reader);
            JsonElement a = m13522a(aVar);
            if (!a.m13544s() && aVar.mo13473f() != JsonToken.END_DOCUMENT) {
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
    public JsonElement m13522a(JsonReader aVar) throws JsonIOException, JsonSyntaxException {
        boolean q = aVar.m13462q();
        q = true;
        try {
            try {
                try {
                    return Streams.m13553a(aVar);
                } catch (StackOverflowError e) {
                    throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e);
                }
            } catch (OutOfMemoryError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e2);
            }
        } finally {
            aVar.m13483a(q);
        }
    }
}
