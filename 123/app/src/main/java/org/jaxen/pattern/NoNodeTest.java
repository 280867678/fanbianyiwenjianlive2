package org.jaxen.pattern;

import org.jaxen.Context;

/* loaded from: classes12.dex */
public class NoNodeTest extends NodeTest {
    private static NoNodeTest instance = new NoNodeTest();

    @Override // org.jaxen.pattern.Pattern
    public short getMatchType() {
        return (short) 14;
    }

    @Override // org.jaxen.pattern.Pattern
    public double getPriority() {
        return -0.5d;
    }

    @Override // org.jaxen.pattern.Pattern
    public String getText() {
        return "";
    }

    @Override // org.jaxen.pattern.Pattern
    public boolean matches(Object obj, Context context) {
        return false;
    }

    public static NoNodeTest getInstance() {
        return instance;
    }
}
