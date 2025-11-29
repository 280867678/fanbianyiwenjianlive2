package android.support.design.p015a;

import android.animation.TypeEvaluator;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: android.support.design.a.c */
/* loaded from: classes.dex */
public class ArgbEvaluatorCompat implements TypeEvaluator<Integer> {

    /* renamed from: a */
    private static final ArgbEvaluatorCompat f827a = new ArgbEvaluatorCompat();

    /* renamed from: a */
    public static ArgbEvaluatorCompat m25649a() {
        return f827a;
    }

    /* renamed from: a */
    public Integer evaluate(float f, Integer num, Integer num2) {
        int intValue = num.intValue();
        float f2 = ((intValue >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f;
        int intValue2 = num2.intValue();
        float pow = (float) Math.pow(((intValue >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((intValue >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((intValue & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((intValue2 >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d);
        float pow5 = pow3 + (f * (((float) Math.pow((intValue2 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d)) - pow3));
        return Integer.valueOf((Math.round(((float) Math.pow(pow + ((pow4 - pow) * f), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round((f2 + (((((intValue2 >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f) - f2) * f)) * 255.0f) << 24) | (Math.round(((float) Math.pow(pow2 + ((((float) Math.pow(((intValue2 >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) / 255.0f, 2.2d)) - pow2) * f), 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(pow5, 0.45454545454545453d)) * 255.0f));
    }
}
