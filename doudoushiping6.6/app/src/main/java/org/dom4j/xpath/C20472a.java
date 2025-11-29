package org.dom4j.xpath;

import java.util.Collections;
import org.dom4j.AbstractC20441m;
import org.dom4j.InvalidXPathException;
import org.dom4j.XPathException;
import org.dom4j.p553b.AbstractC20374d;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.SimpleVariableContext;
import org.jaxen.VariableContext;
import org.jaxen.XPathFunctionContext;
import org.jaxen.dom4j.DocumentNavigator;
import org.jaxen.pattern.Pattern;
import org.jaxen.pattern.PatternParser;
import org.jaxen.saxpath.SAXPathException;

/* renamed from: org.dom4j.xpath.a */
/* loaded from: classes.dex */
public class C20472a implements AbstractC20374d {

    /* renamed from: e */
    private String f63041e;

    /* renamed from: f */
    private Pattern f63042f;

    /* renamed from: g */
    private Context f63043g = new Context(m6003f());

    public C20472a(Pattern pattern) {
        this.f63042f = pattern;
        this.f63041e = pattern.getText();
    }

    public C20472a(String str) {
        this.f63041e = str;
        try {
            this.f63042f = PatternParser.parse(str);
        } catch (RuntimeException unused) {
            throw new InvalidXPathException(str);
        } catch (SAXPathException e) {
            throw new InvalidXPathException(str, e.getMessage());
        }
    }

    @Override // org.dom4j.p553b.AbstractC20374d, org.dom4j.AbstractC20442n
    public boolean matches(AbstractC20441m mVar) {
        try {
            this.f63043g.setNodeSet(Collections.singletonList(mVar));
            return this.f63042f.matches(mVar, this.f63043g);
        } catch (JaxenException e) {
            m6009a(e);
            return false;
        }
    }

    /* renamed from: e */
    public String m6004e() {
        return this.f63041e;
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: a */
    public double mo6010a() {
        return this.f63042f.getPriority();
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: b */
    public AbstractC20374d[] mo6007b() {
        Pattern[] unionPatterns = this.f63042f.getUnionPatterns();
        if (unionPatterns == null) {
            return null;
        }
        int length = unionPatterns.length;
        C20472a[] aVarArr = new C20472a[length];
        for (int i = 0; i < length; i++) {
            aVarArr[i] = new C20472a(unionPatterns[i]);
        }
        return aVarArr;
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: c */
    public short mo6006c() {
        return this.f63042f.getMatchType();
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: d */
    public String mo6005d() {
        return this.f63042f.getMatchesNodeName();
    }

    /* renamed from: a */
    public void m6008a(VariableContext variableContext) {
        this.f63043g.getContextSupport().setVariableContext(variableContext);
    }

    public String toString() {
        return "[XPathPattern: text: " + this.f63041e + " Pattern: " + this.f63042f + "]";
    }

    /* renamed from: f */
    protected ContextSupport m6003f() {
        return new ContextSupport(new SimpleNamespaceContext(), XPathFunctionContext.getInstance(), new SimpleVariableContext(), DocumentNavigator.getInstance());
    }

    /* renamed from: a */
    protected void m6009a(JaxenException jaxenException) throws XPathException {
        throw new XPathException(this.f63041e, (Exception) jaxenException);
    }
}
