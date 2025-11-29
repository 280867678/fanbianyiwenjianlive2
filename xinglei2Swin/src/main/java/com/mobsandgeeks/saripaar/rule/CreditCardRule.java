package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.CreditCard;
import com.mobsandgeeks.saripaar.annotation.CreditCard.Type;
import commons.validator.routines.CreditCardValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class CreditCardRule extends AnnotationRule<CreditCard, String> {
    private static final Map<Type, Long> CARD_TYPE_REGISTRY = new HashMap<Type, Long>() {
        {
            put(Type.AMEX, Long.valueOf(1));
            put(Type.DINERS, Long.valueOf(16));
            put(Type.DISCOVER, Long.valueOf(8));
            put(Type.MASTERCARD, Long.valueOf(4));
            put(Type.VISA, Long.valueOf(2));
        }
    };

    protected CreditCardRule(CreditCard creditCard) {
        super(creditCard);
    }

    public boolean isValid(String str) {
        HashSet hashSet = new HashSet(Arrays.asList(((CreditCard) this.mRuleAnnotation).cardTypes()));
        long j = 0;
        if (!hashSet.contains(Type.NONE)) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                j += ((Long) CARD_TYPE_REGISTRY.get((Type) it.next())).longValue();
            }
        }
        return new CreditCardValidator(j).isValid(str.replaceAll("\\s", ""));
    }
}
