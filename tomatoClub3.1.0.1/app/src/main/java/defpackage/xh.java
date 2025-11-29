package defpackage;

/* compiled from: IntEvaluator.java */
/* renamed from: xh  reason: default package */
/* loaded from: classes.dex */
public class xh implements bi<Integer> {
    /* renamed from: a */
    public Integer evaluate(float f, Integer num, Integer num2) {
        int intValue = num.intValue();
        return Integer.valueOf((int) (intValue + (f * (num2.intValue() - intValue))));
    }
}
