package com.wj.rebound;

/* loaded from: classes2.dex */
public abstract class SpringLooper {
    public BaseSpringSystem mSpringSystem;

    public void setSpringSystem(BaseSpringSystem baseSpringSystem) {
        this.mSpringSystem = baseSpringSystem;
    }

    public abstract void start();

    public abstract void stop();
}
