package org.jaxen;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SimpleVariableContext implements VariableContext, Serializable {
    private static final long serialVersionUID = 961322093794516518L;
    private Map variables = new HashMap();

    public void setVariableValue(String str, String str2, Object obj) {
        this.variables.put(new QualifiedName(str, str2), obj);
    }

    public void setVariableValue(String str, Object obj) {
        this.variables.put(new QualifiedName(null, str), obj);
    }

    public Object getVariableValue(String str, String str2, String str3) throws UnresolvableException {
        str2 = new QualifiedName(str, str3);
        if (this.variables.containsKey(str2) != null) {
            return this.variables.get(str2);
        }
        str3 = new StringBuffer();
        str3.append("Variable ");
        str3.append(str2.getClarkForm());
        throw new UnresolvableException(str3.toString());
    }
}
