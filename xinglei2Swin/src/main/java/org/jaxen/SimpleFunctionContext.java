package org.jaxen;

import java.util.HashMap;

public class SimpleFunctionContext implements FunctionContext {
    private HashMap functions = new HashMap();

    public void registerFunction(String str, String str2, Function function) {
        this.functions.put(new QualifiedName(str, str2), function);
    }

    public Function getFunction(String str, String str2, String str3) throws UnresolvableException {
        str2 = new QualifiedName(str, str3);
        if (this.functions.containsKey(str2) != null) {
            return (Function) this.functions.get(str2);
        }
        str3 = new StringBuffer();
        str3.append("No Such Function ");
        str3.append(str2.getClarkForm());
        throw new UnresolvableException(str3.toString());
    }
}
