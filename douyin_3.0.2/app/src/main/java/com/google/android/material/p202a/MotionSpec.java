package com.google.android.material.p202a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import androidx.annotation.AnimatorRes;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.p013b.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.material.a.h */
/* loaded from: classes.dex */
public class MotionSpec {

    /* renamed from: a */
    private static final String f21690a = "MotionSpec";

    /* renamed from: b */
    private final SimpleArrayMap<String, MotionTiming> f21691b = new SimpleArrayMap<>();

    /* renamed from: a */
    public boolean m15509a(String str) {
        return this.f21691b.get(str) != null;
    }

    /* renamed from: b */
    public MotionTiming m15506b(String str) {
        if (m15509a(str)) {
            return this.f21691b.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m15508a(String str, @Nullable MotionTiming iVar) {
        this.f21691b.put(str, iVar);
    }

    /* renamed from: a */
    public long m15513a() {
        int size = this.f21691b.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            MotionTiming c = this.f21691b.m37277c(i);
            j = Math.max(j, c.m15505a() + c.m15502b());
        }
        return j;
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m15511a(Context context, TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m15512a(context, resourceId);
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m15512a(Context context, @AnimatorRes int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m15507a(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m15507a(arrayList);
        } catch (Exception e) {
            Log.w(f21690a, "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: a */
    private static MotionSpec m15507a(List<Animator> list) {
        MotionSpec hVar = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m15510a(hVar, list.get(i));
        }
        return hVar;
    }

    /* renamed from: a */
    private static void m15510a(MotionSpec hVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            hVar.m15508a(objectAnimator.getPropertyName(), MotionTiming.m15503a((ValueAnimator) objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f21691b.equals(((MotionSpec) obj).f21691b);
    }

    public int hashCode() {
        return this.f21691b.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f21691b + "}\n";
    }
}
