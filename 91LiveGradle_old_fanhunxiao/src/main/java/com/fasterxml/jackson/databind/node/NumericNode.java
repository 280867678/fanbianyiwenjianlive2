package com.fasterxml.jackson.databind.node;

public abstract class NumericNode extends ValueNode {
    public boolean isNaN() {
        return false;
    }

    protected NumericNode() {
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    public final JsonNodeType getNodeType() {
        return JsonNodeType.NUMBER;
    }
}
