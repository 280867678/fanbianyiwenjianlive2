package com.andrognito.patternlockview;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface PatternLockView$PatternViewMode {
    public static final int AUTO_DRAW = 1;
    public static final int CORRECT = 0;
    public static final int WRONG = 2;
}
