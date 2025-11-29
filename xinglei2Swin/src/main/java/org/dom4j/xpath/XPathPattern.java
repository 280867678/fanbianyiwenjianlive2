package org.dom4j.xpath;

import java.util.Collections;
import org.dom4j.Node;
import org.dom4j.XPathException;
import org.dom4j.rule.Pattern;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.SimpleVariableContext;
import org.jaxen.VariableContext;
import org.jaxen.XPathFunctionContext;
import org.jaxen.dom4j.DocumentNavigator;

public class XPathPattern implements Pattern {
    private Context context = new Context(getContextSupport());
    private org.jaxen.pattern.Pattern pattern;
    private String text;

    public XPathPattern(org.jaxen.pattern.Pattern pattern) {
        this.pattern = pattern;
        this.text = pattern.getText();
    }

    public XPathPattern(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r2.<init>();
        r2.text = r3;
        r0 = new org.jaxen.Context;
        r1 = r2.getContextSupport();
        r0.<init>(r1);
        r2.context = r0;
        r0 = org.jaxen.pattern.PatternParser.parse(r3);	 Catch:{ SAXPathException -> 0x001d, RuntimeException -> 0x0017 }
        r2.pattern = r0;	 Catch:{ SAXPathException -> 0x001d, RuntimeException -> 0x0017 }
        return;
    L_0x0017:
        r0 = new org.dom4j.InvalidXPathException;
        r0.<init>(r3);
        throw r0;
    L_0x001d:
        r0 = move-exception;
        r1 = new org.dom4j.InvalidXPathException;
        r0 = r0.getMessage();
        r1.<init>(r3, r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.xpath.XPathPattern.<init>(java.lang.String):void");
    }

    public boolean matches(Node node) {
        try {
            this.context.setNodeSet(Collections.singletonList(node));
            return this.pattern.matches(node, this.context);
        } catch (Node node2) {
            handleJaxenException(node2);
            return null;
        }
    }

    public String getText() {
        return this.text;
    }

    public double getPriority() {
        return this.pattern.getPriority();
    }

    public Pattern[] getUnionPatterns() {
        org.jaxen.pattern.Pattern[] unionPatterns = this.pattern.getUnionPatterns();
        if (unionPatterns == null) {
            return null;
        }
        int length = unionPatterns.length;
        Pattern[] patternArr = new XPathPattern[length];
        for (int i = 0; i < length; i++) {
            patternArr[i] = new XPathPattern(unionPatterns[i]);
        }
        return patternArr;
    }

    public short getMatchType() {
        return this.pattern.getMatchType();
    }

    public String getMatchesNodeName() {
        return this.pattern.getMatchesNodeName();
    }

    public void setVariableContext(VariableContext variableContext) {
        this.context.getContextSupport().setVariableContext(variableContext);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[XPathPattern: text: ");
        stringBuilder.append(this.text);
        stringBuilder.append(" Pattern: ");
        stringBuilder.append(this.pattern);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected ContextSupport getContextSupport() {
        return new ContextSupport(new SimpleNamespaceContext(), XPathFunctionContext.getInstance(), new SimpleVariableContext(), DocumentNavigator.getInstance());
    }

    protected void handleJaxenException(JaxenException jaxenException) throws XPathException {
        throw new XPathException(this.text, jaxenException);
    }
}
