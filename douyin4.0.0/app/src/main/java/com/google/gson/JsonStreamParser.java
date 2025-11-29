package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.gson.r */
/* loaded from: classes2.dex */
public final class JsonStreamParser implements Iterator<JsonElement> {

    /* renamed from: a */
    private final JsonReader f25588a;

    /* renamed from: b */
    private final Object f25589b;

    public JsonStreamParser(String str) {
        this(new StringReader(str));
    }

    public JsonStreamParser(Reader reader) {
        this.f25588a = new JsonReader(reader);
        this.f25588a.m16068a(true);
        this.f25589b = new Object();
    }

    /* renamed from: a */
    public JsonElement next() throws JsonParseException {
        if (hasNext()) {
            try {
                return Streams.m16138a(this.f25588a);
            } catch (JsonParseException e) {
                if (!(e.getCause() instanceof EOFException)) {
                    throw e;
                }
                throw new NoSuchElementException();
            } catch (OutOfMemoryError e2) {
                throw new JsonParseException("Failed parsing JSON source to Json", e2);
            } catch (StackOverflowError e3) {
                throw new JsonParseException("Failed parsing JSON source to Json", e3);
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z;
        synchronized (this.f25589b) {
            try {
                try {
                    try {
                        z = this.f25588a.mo16058f() != JsonToken.END_DOCUMENT;
                    } catch (IOException e) {
                        throw new JsonIOException(e);
                    }
                } catch (MalformedJsonException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
