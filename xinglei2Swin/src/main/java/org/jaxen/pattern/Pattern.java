package org.jaxen.pattern;

import org.jaxen.Context;
import org.jaxen.JaxenException;

public abstract class Pattern {
    public static final short ANY_NODE = (short) 0;
    public static final short ATTRIBUTE_NODE = (short) 2;
    public static final short CDATA_SECTION_NODE = (short) 4;
    public static final short COMMENT_NODE = (short) 8;
    public static final short DOCUMENT_NODE = (short) 9;
    public static final short DOCUMENT_TYPE_NODE = (short) 10;
    public static final short ELEMENT_NODE = (short) 1;
    public static final short ENTITY_REFERENCE_NODE = (short) 5;
    public static final short MAX_NODE_TYPE = (short) 14;
    public static final short NAMESPACE_NODE = (short) 13;
    public static final short NO_NODE = (short) 14;
    public static final short PROCESSING_INSTRUCTION_NODE = (short) 7;
    public static final short TEXT_NODE = (short) 3;
    public static final short UNKNOWN_NODE = (short) 14;

    public short getMatchType() {
        return (short) 0;
    }

    public String getMatchesNodeName() {
        return null;
    }

    public double getPriority() {
        return 0.5d;
    }

    public abstract String getText();

    public Pattern[] getUnionPatterns() {
        return null;
    }

    public abstract boolean matches(Object obj, Context context) throws JaxenException;

    public Pattern simplify() {
        return this;
    }
}
