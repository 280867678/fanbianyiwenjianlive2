package com.slzhibo.library.ui.view.widget.svga.wire;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface WireField {

    public enum Label {
        REQUIRED,
        OPTIONAL,
        REPEATED,
        ONE_OF,
        PACKED;

        boolean isRepeated() {
            if (this != REPEATED) {
                if (this != PACKED) {
                    return false;
                }
            }
            return true;
        }

        boolean isPacked() {
            return this == PACKED;
        }

        boolean isOneOf() {
            return this == ONE_OF;
        }
    }

    String adapter();

    String keyAdapter() default "";

    Label label() default Label.OPTIONAL;

    boolean redacted() default false;

    int tag();
}
