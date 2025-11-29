package org.jaxen;

import java.io.Serializable;
import java.util.List;
import org.jaxen.expr.Expr;
import org.jaxen.expr.XPathExpr;
import org.jaxen.function.BooleanFunction;
import org.jaxen.function.NumberFunction;
import org.jaxen.function.StringFunction;
import org.jaxen.saxpath.helpers.XPathReaderFactory;
import org.jaxen.util.SingletonList;

public class BaseXPath implements XPath, Serializable {
    private final String exprText;
    private Navigator navigator;
    private ContextSupport support;
    private final XPathExpr xpath;

    protected BaseXPath(String str) throws JaxenException {
        try {
            Object createReader = XPathReaderFactory.createReader();
            Object jaxenHandler = new JaxenHandler();
            createReader.setXPathHandler(jaxenHandler);
            createReader.parse(str);
            this.xpath = jaxenHandler.getXPathExpr();
            this.exprText = str;
        } catch (String str2) {
            throw new XPathSyntaxException(str2);
        } catch (Throwable e) {
            throw new JaxenException(e);
        }
    }

    public BaseXPath(String str, Navigator navigator) throws JaxenException {
        this(str);
        this.navigator = navigator;
    }

    public Object evaluate(Object obj) throws JaxenException {
        obj = selectNodes(obj);
        if (obj != null && obj.size() == 1) {
            Object obj2 = obj.get(0);
            if ((obj2 instanceof String) || (obj2 instanceof Number) || (obj2 instanceof Boolean)) {
                return obj2;
            }
        }
        return obj;
    }

    public List selectNodes(Object obj) throws JaxenException {
        return selectNodesForContext(getContext(obj));
    }

    public Object selectSingleNode(Object obj) throws JaxenException {
        obj = selectNodes(obj);
        if (obj.isEmpty()) {
            return null;
        }
        return obj.get(0);
    }

    public String valueOf(Object obj) throws JaxenException {
        return stringValueOf(obj);
    }

    public String stringValueOf(Object obj) throws JaxenException {
        obj = getContext(obj);
        Object selectSingleNodeForContext = selectSingleNodeForContext(obj);
        if (selectSingleNodeForContext == null) {
            return "";
        }
        return StringFunction.evaluate(selectSingleNodeForContext, obj.getNavigator());
    }

    public boolean booleanValueOf(Object obj) throws JaxenException {
        obj = getContext(obj);
        List selectNodesForContext = selectNodesForContext(obj);
        if (selectNodesForContext == null) {
            return null;
        }
        return BooleanFunction.evaluate(selectNodesForContext, obj.getNavigator()).booleanValue();
    }

    public Number numberValueOf(Object obj) throws JaxenException {
        obj = getContext(obj);
        return NumberFunction.evaluate(selectSingleNodeForContext(obj), obj.getNavigator());
    }

    public void addNamespace(String str, String str2) throws JaxenException {
        NamespaceContext namespaceContext = getNamespaceContext();
        if (namespaceContext instanceof SimpleNamespaceContext) {
            ((SimpleNamespaceContext) namespaceContext).addNamespace(str, str2);
            return;
        }
        throw new JaxenException("Operation not permitted while using a non-simple namespace context.");
    }

    public void setNamespaceContext(NamespaceContext namespaceContext) {
        getContextSupport().setNamespaceContext(namespaceContext);
    }

    public void setFunctionContext(FunctionContext functionContext) {
        getContextSupport().setFunctionContext(functionContext);
    }

    public void setVariableContext(VariableContext variableContext) {
        getContextSupport().setVariableContext(variableContext);
    }

    public NamespaceContext getNamespaceContext() {
        return getContextSupport().getNamespaceContext();
    }

    public FunctionContext getFunctionContext() {
        return getContextSupport().getFunctionContext();
    }

    public VariableContext getVariableContext() {
        return getContextSupport().getVariableContext();
    }

    public Expr getRootExpr() {
        return this.xpath.getRootExpr();
    }

    public String toString() {
        return this.exprText;
    }

    public String debug() {
        return this.xpath.toString();
    }

    protected Context getContext(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        Context context = new Context(getContextSupport());
        if (obj instanceof List) {
            context.setNodeSet((List) obj);
        } else {
            context.setNodeSet(new SingletonList(obj));
        }
        return context;
    }

    protected ContextSupport getContextSupport() {
        if (this.support == null) {
            this.support = new ContextSupport(createNamespaceContext(), createFunctionContext(), createVariableContext(), getNavigator());
        }
        return this.support;
    }

    public Navigator getNavigator() {
        return this.navigator;
    }

    protected FunctionContext createFunctionContext() {
        return XPathFunctionContext.getInstance();
    }

    protected NamespaceContext createNamespaceContext() {
        return new SimpleNamespaceContext();
    }

    protected VariableContext createVariableContext() {
        return new SimpleVariableContext();
    }

    protected List selectNodesForContext(Context context) throws JaxenException {
        return this.xpath.asList(context);
    }

    protected Object selectSingleNodeForContext(Context context) throws JaxenException {
        context = selectNodesForContext(context);
        if (context.isEmpty()) {
            return null;
        }
        return context.get(0);
    }
}
