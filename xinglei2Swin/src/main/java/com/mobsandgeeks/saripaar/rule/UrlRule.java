package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Url;
import commons.validator.routines.UrlValidator;

public class UrlRule extends AnnotationRule<Url, String> {
    protected UrlRule(Url url) {
        super(url);
    }

    public boolean isValid(String str) {
        UrlValidator instance;
        String[] schemes = ((Url) this.mRuleAnnotation).schemes();
        long j = ((Url) this.mRuleAnnotation).allowFragments() ? 0 : 4;
        if (schemes == null || schemes.length <= 0) {
            instance = UrlValidator.getInstance();
        } else {
            instance = new UrlValidator(schemes, j);
        }
        return instance.isValid(str);
    }
}
