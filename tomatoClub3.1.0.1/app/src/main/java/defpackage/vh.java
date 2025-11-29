package defpackage;

/* compiled from: FloatEvaluator.java */
/* renamed from: vh  reason: default package */
/* loaded from: classes.dex */
public class vh implements bi<Number> {
    /* renamed from: a */
    public Float evaluate(float f, Number number, Number number2) {
        float floatValue = number.floatValue();
        return Float.valueOf(floatValue + (f * (number2.floatValue() - floatValue)));
    }
}
