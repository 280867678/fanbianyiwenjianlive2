package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Password;
import com.mobsandgeeks.saripaar.annotation.Password.Scheme;
import java.util.HashMap;
import java.util.Map;

public class PasswordRule extends AnnotationRule<Password, String> {
    private final Map<Scheme, String> SCHEME_PATTERNS = new HashMap<Scheme, String>() {
        {
            put(Scheme.ANY, ".+");
            put(Scheme.ALPHA, "\\w+");
            put(Scheme.ALPHA_MIXED_CASE, "(?=.*[a-z])(?=.*[A-Z]).+");
            put(Scheme.NUMERIC, "\\d+");
            put(Scheme.ALPHA_NUMERIC, "(?=.*[a-zA-Z])(?=.*[\\d]).+");
            put(Scheme.ALPHA_NUMERIC_MIXED_CASE, "(?=.*[a-z])(?=.*[A-Z])(?=.*[\\d]).+");
            put(Scheme.ALPHA_NUMERIC_SYMBOLS, "(?=.*[a-zA-Z])(?=.*[\\d])(?=.*([^\\w]|_)).+");
            put(Scheme.ALPHA_NUMERIC_MIXED_CASE_SYMBOLS, "(?=.*[a-z])(?=.*[A-Z])(?=.*[\\d])(?=.*([^\\w]|_)).+");
        }
    };

    protected PasswordRule(Password password) {
        super(password);
    }

    public boolean isValid(String str) {
        Object obj = str.length() >= ((Password) this.mRuleAnnotation).min() ? 1 : null;
        str = str.matches((String) this.SCHEME_PATTERNS.get(((Password) this.mRuleAnnotation).scheme()));
        if (obj == null || str == null) {
            return false;
        }
        return true;
    }
}
