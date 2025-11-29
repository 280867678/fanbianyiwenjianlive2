package com.mobsandgeeks.saripaar;

import android.content.Context;

public abstract class Rule<VALIDATABLE> {
    private final int mSequence;

    public abstract String getMessage(Context context);

    public abstract boolean isValid(VALIDATABLE validatable);

    protected Rule(int i) {
        this.mSequence = i;
    }

    public final int getSequence() {
        return this.mSequence;
    }
}
