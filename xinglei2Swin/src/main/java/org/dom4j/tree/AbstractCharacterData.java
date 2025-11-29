package org.dom4j.tree;

import org.dom4j.CharacterData;
import org.dom4j.Element;

public abstract class AbstractCharacterData extends AbstractNode implements CharacterData {
    public String getPath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getPath(element));
        stringBuilder.append("/text()");
        return stringBuilder.toString();
    }

    public String getUniquePath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getUniquePath(element));
        stringBuilder.append("/text()");
        return stringBuilder.toString();
    }

    public void appendText(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getText());
        stringBuilder.append(str);
        setText(stringBuilder.toString());
    }
}
