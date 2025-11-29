package org.dom4j;

import java.util.Iterator;
import java.util.List;

/* renamed from: org.dom4j.b */
/* loaded from: classes.dex */
public interface AbstractC20368b extends AbstractC20441m {
    void add(AbstractC20391e eVar);

    void add(AbstractC20395i iVar);

    void add(AbstractC20441m mVar);

    void add(AbstractC20443o oVar);

    AbstractC20395i addElement(String str);

    AbstractC20395i addElement(String str, String str2);

    AbstractC20395i addElement(QName qName);

    void appendContent(AbstractC20368b bVar);

    void clearContent();

    List<AbstractC20441m> content();

    AbstractC20395i elementByID(String str);

    int indexOf(AbstractC20441m mVar);

    AbstractC20441m node(int i) throws IndexOutOfBoundsException;

    int nodeCount();

    Iterator<AbstractC20441m> nodeIterator();

    void normalize();

    AbstractC20443o processingInstruction(String str);

    List<AbstractC20443o> processingInstructions();

    List<AbstractC20443o> processingInstructions(String str);

    boolean remove(AbstractC20391e eVar);

    boolean remove(AbstractC20395i iVar);

    boolean remove(AbstractC20441m mVar);

    boolean remove(AbstractC20443o oVar);

    boolean removeProcessingInstruction(String str);

    void setContent(List<AbstractC20441m> list);

    void setProcessingInstructions(List<AbstractC20443o> list);
}
