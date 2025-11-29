package tencent.p682v7;

import android.animation.TypeEvaluator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p583s1.outline;

/* renamed from: tencent.v7.c */
/* loaded from: classes.dex */
public class ArgbEvaluatorCompat implements TypeEvaluator<Integer> {

    /* renamed from: a */
    public static final ArgbEvaluatorCompat f22485a = new ArgbEvaluatorCompat();

    /* renamed from: a */
    public Integer evaluate(float f, Integer num, Integer num2) {
        int intValue = num.intValue();
        float f2 = ((intValue >> 24) & NeuQuant.maxnetpos) / 255.0f;
        int intValue2 = num2.intValue();
        float pow = (float) Math.pow(((intValue >> 16) & NeuQuant.maxnetpos) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((intValue >> 8) & NeuQuant.maxnetpos) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((intValue & NeuQuant.maxnetpos) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((intValue2 >> 16) & NeuQuant.maxnetpos) / 255.0f, 2.2d);
        float a = outline.m3639a(((intValue2 >> 24) & NeuQuant.maxnetpos) / 255.0f, f2, f, f2);
        float a2 = outline.m3639a(pow4, pow, f, pow);
        float a3 = outline.m3639a((float) Math.pow(((intValue2 >> 8) & NeuQuant.maxnetpos) / 255.0f, 2.2d), pow2, f, pow2);
        float a4 = outline.m3639a((float) Math.pow((intValue2 & NeuQuant.maxnetpos) / 255.0f, 2.2d), pow3, f, pow3);
        int round = Math.round(((float) Math.pow(a2, 0.45454545454545453d)) * 255.0f) << 16;
        return Integer.valueOf(Math.round(((float) Math.pow(a4, 0.45454545454545453d)) * 255.0f) | round | (Math.round(a * 255.0f) << 24) | (Math.round(((float) Math.pow(a3, 0.45454545454545453d)) * 255.0f) << 8));
    }
}
