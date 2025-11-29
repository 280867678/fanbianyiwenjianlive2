package org.fourthline.cling.registry.event;

import javax.enterprise.util.AnnotationLiteral;

public interface Phase {
    public static final AnnotationLiteral<Phase$Alive> ALIVE = new AnnotationLiteral<Phase$Alive>() {
    };
    public static final AnnotationLiteral<Phase$Byebye> BYEBYE = new AnnotationLiteral<Phase$Byebye>() {
    };
    public static final AnnotationLiteral<Phase$Complete> COMPLETE = new AnnotationLiteral<Phase$Complete>() {
    };
    public static final AnnotationLiteral<Phase$Updated> UPDATED = new AnnotationLiteral<Phase$Updated>() {
    };
}
