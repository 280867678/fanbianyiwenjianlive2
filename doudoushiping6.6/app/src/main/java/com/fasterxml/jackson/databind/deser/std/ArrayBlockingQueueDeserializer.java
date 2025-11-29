package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes3.dex */
public class ArrayBlockingQueueDeserializer extends CollectionDeserializer {
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.deser.std.CollectionDeserializer
    protected Collection<Object> createDefaultInstance(DeserializationContext deserializationContext) throws IOException {
        return null;
    }

    public ArrayBlockingQueueDeserializer(JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4908m mVar) {
        super(javaType, dVar, bVar, mVar);
    }

    protected ArrayBlockingQueueDeserializer(JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4908m mVar, AbstractC4869d<Object> dVar2, AbstractC4905j jVar, Boolean bool) {
        super(javaType, dVar, bVar, mVar, dVar2, jVar, bool);
    }

    protected ArrayBlockingQueueDeserializer(ArrayBlockingQueueDeserializer arrayBlockingQueueDeserializer) {
        super(arrayBlockingQueueDeserializer);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.CollectionDeserializer
    protected ArrayBlockingQueueDeserializer withResolved(AbstractC4869d<?> dVar, AbstractC4869d<?> dVar2, AbstractC5000b bVar, AbstractC4905j jVar, Boolean bool) {
        return new ArrayBlockingQueueDeserializer(this._containerType, dVar2, bVar, this._valueInstantiator, dVar, jVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.CollectionDeserializer
    public Collection<Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        if (collection != null) {
            return super.deserialize(jsonParser, deserializationContext, collection);
        }
        if (!jsonParser.mo53937z()) {
            return handleNonArray(jsonParser, deserializationContext, new ArrayBlockingQueue(1));
        }
        Collection<Object> deserialize = super.deserialize(jsonParser, deserializationContext, (Collection<Object>) new ArrayList());
        return new ArrayBlockingQueue(deserialize.size(), false, deserialize);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.CollectionDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromArray(jsonParser, deserializationContext);
    }
}
