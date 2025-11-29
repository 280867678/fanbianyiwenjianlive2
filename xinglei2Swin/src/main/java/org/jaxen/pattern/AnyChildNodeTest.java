package org.jaxen.pattern;

import org.jaxen.Context;

public class AnyChildNodeTest extends NodeTest {
    private static AnyChildNodeTest instance = new AnyChildNodeTest();

    public short getMatchType() {
        return (short) 0;
    }

    public double getPriority() {
        return -0.5d;
    }

    public String getText() {
        return "*";
    }

    public static AnyChildNodeTest getInstance() {
        return instance;
    }

    public boolean matches(Object obj, Context context) {
        obj = context.getNavigator().getNodeType(obj);
        if (obj == 1 || obj == 3 || obj == 8) {
            return true;
        }
        return obj == 7 ? true : null;
    }
}
