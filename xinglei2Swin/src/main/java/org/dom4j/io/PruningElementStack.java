package org.dom4j.io;

import org.dom4j.Element;
import org.dom4j.ElementHandler;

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

    public Element popElement() {
        Element popElement = super.popElement();
        int i = this.lastElementIndex;
        if (i == this.matchingElementIndex && i >= 0 && validElement(popElement, i + 1)) {
            Element element = null;
            Element element2 = null;
            for (i = 0; i <= this.lastElementIndex; i++) {
                element2 = this.stack[i];
                if (!validElement(element2, i)) {
                    break;
                }
            }
            element = element2;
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
        i = this.path[i];
        element = element.getName();
        if (i == element) {
            return true;
        }
        return (i == 0 || element == null) ? null : i.equals(element);
    }

    private void checkPath() {
        String[] strArr = this.path;
        if (strArr.length >= 2) {
            this.matchingElementIndex = strArr.length - 2;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid path of length: ");
        stringBuilder.append(this.path.length);
        stringBuilder.append(" it must be greater than 2");
        throw new RuntimeException(stringBuilder.toString());
    }
}
