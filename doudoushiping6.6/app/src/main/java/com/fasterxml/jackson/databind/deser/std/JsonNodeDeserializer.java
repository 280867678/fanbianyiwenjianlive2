package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.node.C5021a;
import com.fasterxml.jackson.databind.node.C5038o;
import com.fasterxml.jackson.databind.node.C5040q;
import java.io.IOException;

/* loaded from: classes3.dex */
public class JsonNodeDeserializer extends BaseNodeDeserializer<AbstractC4920e> {

    /* renamed from: a */
    private static final JsonNodeDeserializer f14666a = new JsonNodeDeserializer();

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public /* bridge */ /* synthetic */ Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return super.deserializeWithType(jsonParser, deserializationContext, bVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public /* bridge */ /* synthetic */ boolean isCachable() {
        return super.isCachable();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public /* bridge */ /* synthetic */ Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return super.supportsUpdate(deserializationConfig);
    }

    protected JsonNodeDeserializer() {
        super(AbstractC4920e.class, null);
    }

    public static AbstractC4869d<? extends AbstractC4920e> getDeserializer(Class<?> cls) {
        if (cls == C5040q.class) {
            return ObjectDeserializer.getInstance();
        }
        if (cls == C5021a.class) {
            return ArrayDeserializer.getInstance();
        }
        return f14666a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d, com.fasterxml.jackson.databind.deser.AbstractC4905j
    public AbstractC4920e getNullValue(DeserializationContext deserializationContext) {
        return C5038o.m53111V();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public AbstractC4920e deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int x = jsonParser.mo53939x();
        if (x == 1) {
            return deserializeObject(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
        }
        if (x != 3) {
            return deserializeAny(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
        }
        return deserializeArray(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
    }

    /* loaded from: classes4.dex */
    static final class ObjectDeserializer extends BaseNodeDeserializer<C5040q> {
        protected static final ObjectDeserializer _instance = new ObjectDeserializer();
        private static final long serialVersionUID = 1;

        protected ObjectDeserializer() {
            super(C5040q.class, true);
        }

        public static ObjectDeserializer getInstance() {
            return _instance;
        }

        @Override // com.fasterxml.jackson.databind.AbstractC4869d
        public C5040q deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.mo53977A()) {
                return deserializeObject(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
            }
            if (jsonParser.mo53965a(JsonToken.FIELD_NAME)) {
                return deserializeObjectAtName(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
            }
            if (jsonParser.mo53965a(JsonToken.END_OBJECT)) {
                return deserializationContext.getNodeFactory().objectNode();
            }
            return (C5040q) deserializationContext.handleUnexpectedToken(C5040q.class, jsonParser);
        }

        public C5040q deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, C5040q qVar) throws IOException {
            if (jsonParser.mo53977A() || jsonParser.mo53965a(JsonToken.FIELD_NAME)) {
                return (C5040q) updateObject(jsonParser, deserializationContext, qVar);
            }
            return (C5040q) deserializationContext.handleUnexpectedToken(C5040q.class, jsonParser);
        }
    }

    /* loaded from: classes4.dex */
    static final class ArrayDeserializer extends BaseNodeDeserializer<C5021a> {
        protected static final ArrayDeserializer _instance = new ArrayDeserializer();
        private static final long serialVersionUID = 1;

        protected ArrayDeserializer() {
            super(C5021a.class, true);
        }

        public static ArrayDeserializer getInstance() {
            return _instance;
        }

        @Override // com.fasterxml.jackson.databind.AbstractC4869d
        public C5021a deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.mo53937z()) {
                return deserializeArray(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
            }
            return (C5021a) deserializationContext.handleUnexpectedToken(C5021a.class, jsonParser);
        }

        public C5021a deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, C5021a aVar) throws IOException {
            if (jsonParser.mo53937z()) {
                return (C5021a) updateArray(jsonParser, deserializationContext, aVar);
            }
            return (C5021a) deserializationContext.handleUnexpectedToken(C5021a.class, jsonParser);
        }
    }
}
