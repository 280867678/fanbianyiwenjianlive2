package org.jaxen.pattern;

import org.jaxen.Context;

/* loaded from: classes14.dex */
public class AnyChildNodeTest extends NodeTest {
    private static AnyChildNodeTest instance = new AnyChildNodeTest();

    @Override // org.jaxen.pattern.Pattern
    public short getMatchType() {
        return (short) 0;
    }

    @Override // org.jaxen.pattern.Pattern
    public double getPriority() {
        return -0.5d;
    }

    @Override // org.jaxen.pattern.Pattern
    public String getText() {
        return "*";
    }

    public static AnyChildNodeTest getInstance() {
        return instance;
    }

    @Override // org.jaxen.pattern.Pattern
    public boolean matches(Object obj, Context context) {
        short nodeType = context.getNavigator().getNodeType(obj);
        return nodeType == 1 || nodeType == 3 || nodeType == 8 || nodeType == 7;
    }
}
