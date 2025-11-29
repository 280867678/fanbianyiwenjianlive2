package com.google.android.material.p222a;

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
    private static final String f23716a = "MotionSpec";

    /* renamed from: b */
    private final SimpleArrayMap<String, MotionTiming> f23717b = new SimpleArrayMap<>();

    /* renamed from: a */
    public boolean m18094a(String str) {
        return this.f23717b.get(str) != null;
    }

    /* renamed from: b */
    public MotionTiming m18091b(String str) {
        if (m18094a(str)) {
            return this.f23717b.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m18093a(String str, @Nullable MotionTiming iVar) {
        this.f23717b.put(str, iVar);
    }

    /* renamed from: a */
    public long m18098a() {
        int size = this.f23717b.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            MotionTiming c = this.f23717b.m42199c(i);
            j = Math.max(j, c.m18090a() + c.m18087b());
        }
        return j;
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m18096a(Context context, TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m18097a(context, resourceId);
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m18097a(Context context, @AnimatorRes int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m18092a(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m18092a(arrayList);
        } catch (Exception e) {
            Log.w(f23716a, "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: a */
    private static MotionSpec m18092a(List<Animator> list) {
        MotionSpec hVar = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m18095a(hVar, list.get(i));
        }
        return hVar;
    }

    /* renamed from: a */
    private static void m18095a(MotionSpec hVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            hVar.m18093a(objectAnimator.getPropertyName(), MotionTiming.m18088a((ValueAnimator) objectAnimator));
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
        return this.f23717b.equals(((MotionSpec) obj).f23717b);
    }

    public int hashCode() {
        return this.f23717b.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f23717b + "}\n";
    }
}
