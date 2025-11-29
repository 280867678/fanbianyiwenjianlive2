package com.tencent.cos.xml.model.tag;

/* loaded from: classes2.dex */
public class IntelligentTieringConfiguration {
    public String status;
    public Transition transition;

    /* loaded from: classes2.dex */
    public static class Transition {
        public int days;
        public int requestFrequent;
    }

    public IntelligentTieringConfiguration(String str, int i2) {
        this.status = str;
        this.transition = new Transition();
        Transition transition = this.transition;
        transition.days = i2;
        transition.requestFrequent = 1;
    }

    public IntelligentTieringConfiguration() {
    }
}
