package org.jaxen.pattern;

import java.util.ArrayList;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.expr.FilterExpr;
import org.jaxen.util.SingletonList;

public class LocationPathPattern extends Pattern {
    private boolean absolute;
    private Pattern ancestorPattern;
    private List filters;
    private NodeTest nodeTest = AnyNodeTest.getInstance();
    private Pattern parentPattern;

    public LocationPathPattern(NodeTest nodeTest) {
        this.nodeTest = nodeTest;
    }

    public Pattern simplify() {
        Pattern pattern = this.parentPattern;
        if (pattern != null) {
            this.parentPattern = pattern.simplify();
        }
        pattern = this.ancestorPattern;
        if (pattern != null) {
            this.ancestorPattern = pattern.simplify();
        }
        if (this.filters == null) {
            if (this.parentPattern == null && this.ancestorPattern == null) {
                return this.nodeTest;
            }
            pattern = this.parentPattern;
            return (pattern != null && this.ancestorPattern == null && (this.nodeTest instanceof AnyNodeTest)) ? pattern : this;
        }
    }

    public void addFilter(FilterExpr filterExpr) {
        if (this.filters == null) {
            this.filters = new ArrayList();
        }
        this.filters.add(filterExpr);
    }

    public void setParentPattern(Pattern pattern) {
        this.parentPattern = pattern;
    }

    public void setAncestorPattern(Pattern pattern) {
        this.ancestorPattern = pattern;
    }

    public void setNodeTest(NodeTest nodeTest) throws JaxenException {
        if (this.nodeTest instanceof AnyNodeTest) {
            this.nodeTest = nodeTest;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Attempt to overwrite nodeTest: ");
        stringBuffer.append(this.nodeTest);
        stringBuffer.append(" with: ");
        stringBuffer.append(nodeTest);
        throw new JaxenException(stringBuffer.toString());
    }

    public boolean matches(Object obj, Context context) throws JaxenException {
        Navigator navigator = context.getNavigator();
        if (!this.nodeTest.matches(obj, context)) {
            return false;
        }
        Object parentNode;
        if (this.parentPattern != null) {
            parentNode = navigator.getParentNode(obj);
            if (parentNode == null || !this.parentPattern.matches(parentNode, context)) {
                return false;
            }
        }
        if (this.ancestorPattern != null) {
            parentNode = navigator.getParentNode(obj);
            while (!this.ancestorPattern.matches(parentNode, context)) {
                if (parentNode == null || navigator.isDocument(parentNode)) {
                    return false;
                }
                parentNode = navigator.getParentNode(parentNode);
            }
        }
        boolean z = true;
        if (this.filters != null) {
            List singletonList = new SingletonList(obj);
            context.setNodeSet(singletonList);
            for (FilterExpr asBoolean : this.filters) {
                if (!asBoolean.asBoolean(context)) {
                    z = false;
                    break;
                }
            }
            context.setNodeSet(singletonList);
        }
        return z;
    }

    public double getPriority() {
        if (this.filters != null) {
            return 0.5d;
        }
        return this.nodeTest.getPriority();
    }

    public short getMatchType() {
        return this.nodeTest.getMatchType();
    }

    public String getText() {
        String text;
        StringBuffer stringBuffer = new StringBuffer();
        String str = "/";
        if (this.absolute) {
            stringBuffer.append(str);
        }
        Pattern pattern = this.ancestorPattern;
        if (pattern != null) {
            text = pattern.getText();
            if (text.length() > 0) {
                stringBuffer.append(text);
                stringBuffer.append("//");
            }
        }
        pattern = this.parentPattern;
        if (pattern != null) {
            text = pattern.getText();
            if (text.length() > 0) {
                stringBuffer.append(text);
                stringBuffer.append(str);
            }
        }
        stringBuffer.append(this.nodeTest.getText());
        if (this.filters != null) {
            stringBuffer.append("[");
            for (FilterExpr text2 : this.filters) {
                stringBuffer.append(text2.getText());
            }
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("[ absolute: ");
        stringBuffer.append(this.absolute);
        stringBuffer.append(" parent: ");
        stringBuffer.append(this.parentPattern);
        stringBuffer.append(" ancestor: ");
        stringBuffer.append(this.ancestorPattern);
        stringBuffer.append(" filters: ");
        stringBuffer.append(this.filters);
        stringBuffer.append(" nodeTest: ");
        stringBuffer.append(this.nodeTest);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    public boolean isAbsolute() {
        return this.absolute;
    }

    public void setAbsolute(boolean z) {
        this.absolute = z;
    }

    public boolean hasAnyNodeTest() {
        return this.nodeTest instanceof AnyNodeTest;
    }
}
