package android.support.design.p015a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.support.p025v4.p033f.SimpleArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* renamed from: android.support.design.a.h */
/* loaded from: classes.dex */
public class MotionSpec {

    /* renamed from: a */
    private final SimpleArrayMap<String, MotionTiming> f835a = new SimpleArrayMap<>();

    /* renamed from: a */
    public boolean m25637a(String str) {
        return this.f835a.get(str) != null;
    }

    /* renamed from: b */
    public MotionTiming m25634b(String str) {
        if (m25637a(str)) {
            return this.f835a.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m25636a(String str, MotionTiming iVar) {
        this.f835a.put(str, iVar);
    }

    /* renamed from: a */
    public long m25640a() {
        int size = this.f835a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            MotionTiming c = this.f835a.m24255c(i);
            j = Math.max(j, c.m25633a() + c.m25630b());
        }
        return j;
    }

    /* renamed from: a */
    public static MotionSpec m25639a(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m25635a(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m25635a(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: a */
    private static MotionSpec m25635a(List<Animator> list) {
        MotionSpec hVar = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m25638a(hVar, list.get(i));
        }
        return hVar;
    }

    /* renamed from: a */
    private static void m25638a(MotionSpec hVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            hVar.m25636a(objectAnimator.getPropertyName(), MotionTiming.m25631a((ValueAnimator) objectAnimator));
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
        return this.f835a.equals(((MotionSpec) obj).f835a);
    }

    public int hashCode() {
        return this.f835a.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f835a + "}\n";
    }
}
