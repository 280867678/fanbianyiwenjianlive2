package com.p060wj.rebound;

/* renamed from: com.wj.rebound.SpringSystem */
/* loaded from: classes2.dex */
public class SpringSystem extends BaseSpringSystem {
    public SpringSystem(SpringLooper springLooper) {
        super(springLooper);
    }

    public static SpringSystem create() {
        return new SpringSystem(AndroidSpringLooperFactory.createSpringLooper());
    }
}
