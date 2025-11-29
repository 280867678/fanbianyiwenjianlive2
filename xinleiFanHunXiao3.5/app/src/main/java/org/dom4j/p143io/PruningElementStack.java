package org.dom4j.p143io;

import org.dom4j.Element;
import org.dom4j.ElementHandler;

/* renamed from: org.dom4j.io.PruningElementStack */
/* loaded from: classes12.dex */
class PruningElementStack extends ElementStack {
    private ElementHandler elementHandler;
    private int matchingElementIndex;
    private String[] path;

    public PruningElementStack(String[] strArr, ElementHandler elementHandler) {
        this.path = strArr;
        this.elementHandler = elementHandler;
        checkPath();
    }

    public PruningElementStack(String[] strArr, ElementHandler elementHandler, int i) {
        super(i);
        this.path = strArr;
        this.elementHandler = elementHandler;
        checkPath();
    }

    @Override // org.dom4j.p143io.ElementStack
    public Element popElement() {
        Element popElement = super.popElement();
        int i = this.lastElementIndex;
        if (i == this.matchingElementIndex && i >= 0 && validElement(popElement, i + 1)) {
            Element element = null;
            element = null;
            for (int i2 = 0; i2 <= this.lastElementIndex; i2++) {
                element = this.stack[i2];
                if (!validElement(element, i2)) {
                    break;
                }
            }
            if (element != null) {
                pathMatches(element, popElement);
            }
        }
        return popElement;
    }

    protected void pathMatches(Element element, Element element2) {
        this.elementHandler.onEnd(this);
        element.remove(element2);
    }

    protected boolean validElement(Element element, int i) {
        String str = this.path[i];
        String name = element.getName();
        if (str == name) {
            return true;
        }
        if (str == null || name == null) {
            return false;
        }
        return str.equals(name);
    }

    private void checkPath() {
        String[] strArr = this.path;
        if (strArr.length >= 2) {
            this.matchingElementIndex = strArr.length - 2;
            return;
        }
        throw new RuntimeException("Invalid path of length: " + this.path.length + " it must be greater than 2");
    }
}
