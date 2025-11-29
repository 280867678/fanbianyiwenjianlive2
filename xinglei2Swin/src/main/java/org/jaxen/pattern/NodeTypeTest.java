package org.jaxen.pattern;

import org.jaxen.Context;

public class NodeTypeTest extends NodeTest {
    public static final NodeTypeTest ATTRIBUTE_TEST = new NodeTypeTest((short) 2);
    public static final NodeTypeTest COMMENT_TEST = new NodeTypeTest((short) 8);
    public static final NodeTypeTest DOCUMENT_TEST = new NodeTypeTest((short) 9);
    public static final NodeTypeTest ELEMENT_TEST = new NodeTypeTest((short) 1);
    public static final NodeTypeTest NAMESPACE_TEST = new NodeTypeTest((short) 13);
    public static final NodeTypeTest PROCESSING_INSTRUCTION_TEST = new NodeTypeTest((short) 7);
    public static final NodeTypeTest TEXT_TEST = new NodeTypeTest((short) 3);
    private short nodeType;

    public double getPriority() {
        return -0.5d;
    }

    public NodeTypeTest(short s) {
        this.nodeType = s;
    }

    public boolean matches(Object obj, Context context) {
        return this.nodeType == context.getNavigator().getNodeType(obj) ? true : null;
    }

    public short getMatchType() {
        return this.nodeType;
    }

    public String getText() {
        short s = this.nodeType;
        if (s == (short) 1) {
            return "child()";
        }
        if (s == (short) 2) {
            return "@*";
        }
        if (s == (short) 3) {
            return "text()";
        }
        if (s == (short) 7) {
            return "processing-instruction()";
        }
        if (s == (short) 8) {
            return "comment()";
        }
        if (s != (short) 9) {
            return s != (short) 13 ? "" : "namespace()";
        } else {
            return "/";
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("[ type: ");
        stringBuffer.append(this.nodeType);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
