package com.security.sdk.open;

import com.security.sdk.AbstractC11572d;

/* loaded from: classes3.dex */
public class JRunnable implements Runnable {
    AbstractC11572d runnable;

    public JRunnable(AbstractC11572d dVar) {
        this.runnable = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.runnable.mo33172a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
