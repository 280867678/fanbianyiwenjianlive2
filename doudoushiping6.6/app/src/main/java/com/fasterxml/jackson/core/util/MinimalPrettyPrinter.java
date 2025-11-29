package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.AbstractC4812h;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.IOException;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class MinimalPrettyPrinter implements AbstractC4812h, Serializable {
    private static final long serialVersionUID = 1;
    protected String _rootValueSeparator;
    protected Separators _separators;

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void beforeArrayValues(JsonGenerator jsonGenerator) throws IOException {
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void beforeObjectEntries(JsonGenerator jsonGenerator) throws IOException {
    }

    public MinimalPrettyPrinter() {
        this(f14358b.toString());
    }

    public MinimalPrettyPrinter(String str) {
        this._rootValueSeparator = str;
        this._separators = f14357a;
    }

    public void setRootValueSeparator(String str) {
        this._rootValueSeparator = str;
    }

    public MinimalPrettyPrinter setSeparators(Separators separators) {
        this._separators = separators;
        return this;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeRootValueSeparator(JsonGenerator jsonGenerator) throws IOException {
        String str = this._rootValueSeparator;
        if (str != null) {
            jsonGenerator.mo52610c(str);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeStartObject(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52654a('{');
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeObjectFieldValueSeparator(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52654a(this._separators.getObjectFieldValueSeparator());
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeObjectEntrySeparator(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52654a(this._separators.getObjectEntrySeparator());
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeEndObject(JsonGenerator jsonGenerator, int i) throws IOException {
        jsonGenerator.mo52654a('}');
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeStartArray(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52654a('[');
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeArrayValueSeparator(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52654a(this._separators.getArrayValueSeparator());
    }

    @Override // com.fasterxml.jackson.core.AbstractC4812h
    public void writeEndArray(JsonGenerator jsonGenerator, int i) throws IOException {
        jsonGenerator.mo52654a(']');
    }
}
