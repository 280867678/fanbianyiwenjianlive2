package org.jaxen.pattern;

import org.jaxen.Context;

/* loaded from: classes14.dex */
public class TextNodeTest extends NodeTest {
    public static final TextNodeTest SINGLETON = new TextNodeTest();

    @Override // org.jaxen.pattern.Pattern
    public short getMatchType() {
        return (short) 3;
    }

    @Override // org.jaxen.pattern.Pattern
    public double getPriority() {
        return -0.5d;
    }

    @Override // org.jaxen.pattern.Pattern
    public String getText() {
        return "text()";
    }

    @Override // org.jaxen.pattern.Pattern
    public boolean matches(Object obj, Context context) {
        return context.getNavigator().isText(obj);
    }
}
