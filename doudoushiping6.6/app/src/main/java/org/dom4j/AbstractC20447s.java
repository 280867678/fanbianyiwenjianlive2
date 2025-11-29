package org.dom4j;

import java.util.List;
import java.util.Map;
import org.jaxen.FunctionContext;
import org.jaxen.NamespaceContext;
import org.jaxen.VariableContext;

/* renamed from: org.dom4j.s */
/* loaded from: classes.dex */
public interface AbstractC20447s extends AbstractC20442n {
    boolean booleanValueOf(Object obj);

    Object evaluate(Object obj);

    FunctionContext getFunctionContext();

    NamespaceContext getNamespaceContext();

    String getText();

    VariableContext getVariableContext();

    @Override // org.dom4j.AbstractC20442n
    boolean matches(AbstractC20441m mVar);

    Number numberValueOf(Object obj);

    List<AbstractC20441m> selectNodes(Object obj);

    List<AbstractC20441m> selectNodes(Object obj, AbstractC20447s sVar);

    List<AbstractC20441m> selectNodes(Object obj, AbstractC20447s sVar, boolean z);

    Object selectObject(Object obj);

    AbstractC20441m selectSingleNode(Object obj);

    void setFunctionContext(FunctionContext functionContext);

    void setNamespaceContext(NamespaceContext namespaceContext);

    void setNamespaceURIs(Map<String, String> map);

    void setVariableContext(VariableContext variableContext);

    void sort(List<AbstractC20441m> list);

    void sort(List<AbstractC20441m> list, boolean z);

    String valueOf(Object obj);
}
