package com.p131wj.rebound;

/* renamed from: com.wj.rebound.SpringSystem */
/* loaded from: classes13.dex */
public class SpringSystem extends BaseSpringSystem {
    public static SpringSystem create() {
        return new SpringSystem(AndroidSpringLooperFactory.createSpringLooper());
    }

    private SpringSystem(SpringLooper springLooper) {
        super(springLooper);
    }
}
