package org.aspectj.internal.lang.reflect;

import java.util.StringTokenizer;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.DeclarePrecedence;
import org.aspectj.lang.reflect.TypePattern;

public class DeclarePrecedenceImpl implements DeclarePrecedence {
    private AjType<?> declaringType;
    private TypePattern[] precedenceList;
    private String precedenceString;

    public DeclarePrecedenceImpl(String str, AjType ajType) {
        this.declaringType = ajType;
        this.precedenceString = str;
        if (str.startsWith("(") != null) {
            str = str.substring(1, str.length() - 1);
        }
        ajType = new StringTokenizer(str, ",");
        this.precedenceList = new TypePattern[ajType.countTokens()];
        str = null;
        while (true) {
            TypePattern[] typePatternArr = this.precedenceList;
            if (str < typePatternArr.length) {
                typePatternArr[str] = new TypePatternImpl(ajType.nextToken().trim());
                str++;
            } else {
                return;
            }
        }
    }

    public AjType getDeclaringType() {
        return this.declaringType;
    }

    public TypePattern[] getPrecedenceOrder() {
        return this.precedenceList;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("declare precedence : ");
        stringBuilder.append(this.precedenceString);
        return stringBuilder.toString();
    }
}
