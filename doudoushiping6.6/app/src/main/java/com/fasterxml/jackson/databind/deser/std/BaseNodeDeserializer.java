package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.node.C5021a;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.util.C5119q;
import java.io.IOException;

/* loaded from: classes3.dex */
abstract class BaseNodeDeserializer<T extends AbstractC4920e> extends StdDeserializer<T> {
    protected final Boolean _supportsUpdates;

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return true;
    }

    public BaseNodeDeserializer(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this._supportsUpdates = bool;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this._supportsUpdates;
    }

    protected void _handleDuplicateField(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, String str, C5040q qVar, AbstractC4920e eVar, AbstractC4920e eVar2) throws JsonProcessingException {
        if (deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)) {
            deserializationContext.reportInputMismatch(AbstractC4920e.class, "Duplicate field '%s' for ObjectNode: not allowed when FAIL_ON_READING_DUP_TREE_KEY enabled", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final C5040q deserializeObject(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        AbstractC4920e deserializeObject;
        C5040q objectNode = jsonNodeFactory.objectNode();
        String p = jsonParser.mo52547p();
        while (p != null) {
            JsonToken n = jsonParser.mo52548n();
            if (n == null) {
                n = JsonToken.NOT_AVAILABLE;
            }
            int id = n.m54793id();
            if (id == 1) {
                deserializeObject = deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id == 3) {
                deserializeObject = deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id == 6) {
                deserializeObject = jsonNodeFactory.textNode(jsonParser.mo52584G());
            } else if (id != 7) {
                switch (id) {
                    case 9:
                        deserializeObject = jsonNodeFactory.booleanNode(true);
                        break;
                    case 10:
                        deserializeObject = jsonNodeFactory.booleanNode(false);
                        break;
                    case 11:
                        deserializeObject = jsonNodeFactory.nullNode();
                        break;
                    case 12:
                        deserializeObject = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                    default:
                        deserializeObject = deserializeAny(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                }
            } else {
                deserializeObject = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            }
            AbstractC4920e eVar = deserializeObject;
            AbstractC4920e b = objectNode.m53075b(p, eVar);
            if (b != null) {
                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, p, objectNode, b, eVar);
            }
            p = jsonParser.mo52547p();
        }
        return objectNode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final C5040q deserializeObjectAtName(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        AbstractC4920e deserializeObject;
        C5040q objectNode = jsonNodeFactory.objectNode();
        String E = jsonParser.mo52585E();
        while (E != null) {
            JsonToken n = jsonParser.mo52548n();
            if (n == null) {
                n = JsonToken.NOT_AVAILABLE;
            }
            int id = n.m54793id();
            if (id == 1) {
                deserializeObject = deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id == 3) {
                deserializeObject = deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id == 6) {
                deserializeObject = jsonNodeFactory.textNode(jsonParser.mo52584G());
            } else if (id != 7) {
                switch (id) {
                    case 9:
                        deserializeObject = jsonNodeFactory.booleanNode(true);
                        break;
                    case 10:
                        deserializeObject = jsonNodeFactory.booleanNode(false);
                        break;
                    case 11:
                        deserializeObject = jsonNodeFactory.nullNode();
                        break;
                    case 12:
                        deserializeObject = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                    default:
                        deserializeObject = deserializeAny(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                }
            } else {
                deserializeObject = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            }
            AbstractC4920e eVar = deserializeObject;
            AbstractC4920e b = objectNode.m53075b(E, eVar);
            if (b != null) {
                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, E, objectNode, b, eVar);
            }
            E = jsonParser.mo52547p();
        }
        return objectNode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4920e updateObject(JsonParser jsonParser, DeserializationContext deserializationContext, C5040q qVar) throws IOException {
        String str;
        AbstractC4920e deserializeObject;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else if (!jsonParser.mo53965a(JsonToken.FIELD_NAME)) {
            return (AbstractC4920e) deserialize(jsonParser, deserializationContext);
        } else {
            str = jsonParser.mo52585E();
        }
        while (str != null) {
            JsonToken n = jsonParser.mo52548n();
            AbstractC4920e d = qVar.mo53022a(str);
            if (d != null) {
                if (d instanceof C5040q) {
                    AbstractC4920e updateObject = updateObject(jsonParser, deserializationContext, (C5040q) d);
                    if (updateObject != d) {
                        qVar.m53096a(str, updateObject);
                    }
                } else if (d instanceof C5021a) {
                    AbstractC4920e updateArray = updateArray(jsonParser, deserializationContext, (C5021a) d);
                    if (updateArray != d) {
                        qVar.m53096a(str, updateArray);
                    }
                }
                str = jsonParser.mo52547p();
            }
            if (n == null) {
                n = JsonToken.NOT_AVAILABLE;
            }
            JsonNodeFactory nodeFactory = deserializationContext.getNodeFactory();
            int id = n.m54793id();
            if (id == 1) {
                deserializeObject = deserializeObject(jsonParser, deserializationContext, nodeFactory);
            } else if (id == 3) {
                deserializeObject = deserializeArray(jsonParser, deserializationContext, nodeFactory);
            } else if (id == 6) {
                deserializeObject = nodeFactory.textNode(jsonParser.mo52584G());
            } else if (id != 7) {
                switch (id) {
                    case 9:
                        deserializeObject = nodeFactory.booleanNode(true);
                        break;
                    case 10:
                        deserializeObject = nodeFactory.booleanNode(false);
                        break;
                    case 11:
                        deserializeObject = nodeFactory.nullNode();
                        break;
                    case 12:
                        deserializeObject = _fromEmbedded(jsonParser, deserializationContext, nodeFactory);
                        break;
                    default:
                        deserializeObject = deserializeAny(jsonParser, deserializationContext, nodeFactory);
                        break;
                }
            } else {
                deserializeObject = _fromInt(jsonParser, deserializationContext, nodeFactory);
            }
            AbstractC4920e eVar = deserializeObject;
            if (d != null) {
                _handleDuplicateField(jsonParser, deserializationContext, nodeFactory, str, qVar, d, eVar);
            }
            qVar.m53096a(str, eVar);
            str = jsonParser.mo52547p();
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final C5021a deserializeArray(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        C5021a arrayNode = jsonNodeFactory.arrayNode();
        while (true) {
            switch (jsonParser.mo52548n().m54793id()) {
                case 1:
                    arrayNode.m53183a((AbstractC4920e) deserializeObject(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 2:
                case 5:
                case 8:
                default:
                    arrayNode.m53183a(deserializeAny(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 3:
                    arrayNode.m53183a((AbstractC4920e) deserializeArray(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 4:
                    return arrayNode;
                case 6:
                    arrayNode.m53183a((AbstractC4920e) jsonNodeFactory.textNode(jsonParser.mo52584G()));
                    break;
                case 7:
                    arrayNode.m53183a(_fromInt(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 9:
                    arrayNode.m53183a((AbstractC4920e) jsonNodeFactory.booleanNode(true));
                    break;
                case 10:
                    arrayNode.m53183a((AbstractC4920e) jsonNodeFactory.booleanNode(false));
                    break;
                case 11:
                    arrayNode.m53183a((AbstractC4920e) jsonNodeFactory.nullNode());
                    break;
                case 12:
                    arrayNode.m53183a(_fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4920e updateArray(JsonParser jsonParser, DeserializationContext deserializationContext, C5021a aVar) throws IOException {
        JsonNodeFactory nodeFactory = deserializationContext.getNodeFactory();
        while (true) {
            switch (jsonParser.mo52548n().m54793id()) {
                case 1:
                    aVar.m53183a((AbstractC4920e) deserializeObject(jsonParser, deserializationContext, nodeFactory));
                    break;
                case 2:
                case 5:
                case 8:
                default:
                    aVar.m53183a(deserializeAny(jsonParser, deserializationContext, nodeFactory));
                    break;
                case 3:
                    aVar.m53183a((AbstractC4920e) deserializeArray(jsonParser, deserializationContext, nodeFactory));
                    break;
                case 4:
                    return aVar;
                case 6:
                    aVar.m53183a((AbstractC4920e) nodeFactory.textNode(jsonParser.mo52584G()));
                    break;
                case 7:
                    aVar.m53183a(_fromInt(jsonParser, deserializationContext, nodeFactory));
                    break;
                case 9:
                    aVar.m53183a((AbstractC4920e) nodeFactory.booleanNode(true));
                    break;
                case 10:
                    aVar.m53183a((AbstractC4920e) nodeFactory.booleanNode(false));
                    break;
                case 11:
                    aVar.m53183a((AbstractC4920e) nodeFactory.nullNode());
                    break;
                case 12:
                    aVar.m53183a(_fromEmbedded(jsonParser, deserializationContext, nodeFactory));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4920e deserializeAny(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        int x = jsonParser.mo53939x();
        if (x == 2) {
            return jsonNodeFactory.objectNode();
        }
        switch (x) {
            case 5:
                return deserializeObjectAtName(jsonParser, deserializationContext, jsonNodeFactory);
            case 6:
                return jsonNodeFactory.textNode(jsonParser.mo52584G());
            case 7:
                return _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            case 8:
                return _fromFloat(jsonParser, deserializationContext, jsonNodeFactory);
            case 9:
                return jsonNodeFactory.booleanNode(true);
            case 10:
                return jsonNodeFactory.booleanNode(false);
            case 11:
                return jsonNodeFactory.nullNode();
            case 12:
                return _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
            default:
                return (AbstractC4920e) deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
        }
    }

    protected final AbstractC4920e _fromInt(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.NumberType numberType;
        int deserializationFeatures = deserializationContext.getDeserializationFeatures();
        if ((F_MASK_INT_COERCIONS & deserializationFeatures) == 0) {
            numberType = jsonParser.mo52578M();
        } else if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(deserializationFeatures)) {
            numberType = JsonParser.NumberType.BIG_INTEGER;
        } else if (DeserializationFeature.USE_LONG_FOR_INTS.enabledIn(deserializationFeatures)) {
            numberType = JsonParser.NumberType.LONG;
        } else {
            numberType = jsonParser.mo52578M();
        }
        if (numberType == JsonParser.NumberType.INT) {
            return jsonNodeFactory.numberNode(jsonParser.mo52577P());
        }
        if (numberType == JsonParser.NumberType.LONG) {
            return jsonNodeFactory.numberNode(jsonParser.mo52576Q());
        }
        return jsonNodeFactory.numberNode(jsonParser.mo52575R());
    }

    protected final AbstractC4920e _fromFloat(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.NumberType M = jsonParser.mo52578M();
        if (M == JsonParser.NumberType.BIG_DECIMAL) {
            return jsonNodeFactory.numberNode(jsonParser.mo52572U());
        }
        if (deserializationContext.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            if (jsonParser.mo52586B()) {
                return jsonNodeFactory.numberNode(jsonParser.mo52573T());
            }
            return jsonNodeFactory.numberNode(jsonParser.mo52572U());
        } else if (M == JsonParser.NumberType.FLOAT) {
            return jsonNodeFactory.numberNode(jsonParser.mo52574S());
        } else {
            return jsonNodeFactory.numberNode(jsonParser.mo52573T());
        }
    }

    protected final AbstractC4920e _fromEmbedded(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        Object W = jsonParser.mo52571W();
        if (W == null) {
            return jsonNodeFactory.nullNode();
        }
        if (W.getClass() == byte[].class) {
            return jsonNodeFactory.binaryNode((byte[]) W);
        }
        if (W instanceof C5119q) {
            return jsonNodeFactory.rawValueNode((C5119q) W);
        }
        if (W instanceof AbstractC4920e) {
            return (AbstractC4920e) W;
        }
        return jsonNodeFactory.pojoNode(W);
    }
}
