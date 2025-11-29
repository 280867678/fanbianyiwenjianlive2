package org.w3c.dom.css;

import org.w3c.dom.DOMException;

/* loaded from: classes.dex */
public interface CSSStyleRule extends CSSRule {
    String getSelectorText();

    CSSStyleDeclaration getStyle();

    void setSelectorText(String str) throws DOMException;
}
