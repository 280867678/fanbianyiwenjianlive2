package com.mobsandgeeks.saripaar;

import com.mobsandgeeks.saripaar.annotation.Order;
import java.lang.reflect.Field;
import java.util.Comparator;

final class SaripaarFieldsComparator implements Comparator<Field> {
    private boolean mOrderedFields = true;

    SaripaarFieldsComparator() {
    }

    public int compare(Field field, Field field2) {
        Order order = (Order) field.getAnnotation(Order.class);
        Order order2 = (Order) field2.getAnnotation(Order.class);
        if (order != null) {
            if (order2 != null) {
                field = order.value();
                field2 = order2.value();
                if (field == field2) {
                    return 0;
                }
                return field > field2 ? 1 : -1;
            }
        }
        this.mOrderedFields = false;
        return 0;
    }

    boolean areOrderedFields() {
        return this.mOrderedFields;
    }
}
