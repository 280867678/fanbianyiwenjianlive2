package com.liulishuo.okdownload.core.exception;

class InterruptException$1 extends InterruptException {
    InterruptException$1() {
        super(null);
    }

    public void printStackTrace() {
        throw new IllegalAccessError("Stack is ignored for signal");
    }
}
