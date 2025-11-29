package com.security.sdk.open;

import com.security.sdk.AbstractC2750d;

public class JRunnable implements Runnable {
    AbstractC2750d runnable;

    public JRunnable(AbstractC2750d dVar) {
        this.runnable = dVar;
    }

    public void run() {
        try {
            this.runnable.mo39960a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
