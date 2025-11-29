package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MotionSpec {

    /* renamed from: a */
    public final SimpleArrayMap<String, MotionTiming> f22145a = new SimpleArrayMap<>();

    /* renamed from: b */
    public final SimpleArrayMap<String, PropertyValuesHolder[]> f22146b = new SimpleArrayMap<>();

    /* renamed from: a */
    public void m21813a(String str, @Nullable MotionTiming motionTiming) {
        this.f22145a.put(str, motionTiming);
    }

    /* renamed from: b */
    public MotionTiming m21808b(String str) {
        if (m21806d(str)) {
            return this.f22145a.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public boolean m21807c(String str) {
        return this.f22146b.get(str) != null;
    }

    /* renamed from: d */
    public boolean m21806d(String str) {
        return this.f22145a.get(str) != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionSpec)) {
            return false;
        }
        return this.f22145a.equals(((MotionSpec) obj).f22145a);
    }

    public int hashCode() {
        return this.f22145a.hashCode();
    }

    @NonNull
    public String toString() {
        return '\n' + MotionSpec.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f22145a + "}\n";
    }

    @NonNull
    /* renamed from: a */
    public PropertyValuesHolder[] m21814a(String str) {
        if (m21807c(str)) {
            return m21809a(this.f22146b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m21811a(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f22146b.put(str, propertyValuesHolderArr);
    }

    @NonNull
    /* renamed from: a */
    public final PropertyValuesHolder[] m21809a(@NonNull PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    @NonNull
    /* renamed from: a */
    public <T> ObjectAnimator m21812a(@NonNull String str, @NonNull T t, @NonNull Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, m21814a(str));
        ofPropertyValuesHolder.setProperty(property);
        m21808b(str).m21804a((Animator) ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    public long m21818a() {
        int size = this.f22145a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            MotionTiming e = this.f22145a.m41421e(i);
            j = Math.max(j, e.m21805a() + e.m21802b());
        }
        return j;
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m21816a(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m21817a(context, resourceId);
    }

    @Nullable
    /* renamed from: a */
    public static MotionSpec m21817a(@NonNull Context context, @AnimatorRes int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m21810a(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m21810a(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    @NonNull
    /* renamed from: a */
    public static MotionSpec m21810a(@NonNull List<Animator> list) {
        MotionSpec motionSpec = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m21815a(motionSpec, list.get(i));
        }
        return motionSpec;
    }

    /* renamed from: a */
    public static void m21815a(@NonNull MotionSpec motionSpec, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            motionSpec.m21811a(objectAnimator.getPropertyName(), objectAnimator.getValues());
            motionSpec.m21813a(objectAnimator.getPropertyName(), MotionTiming.m21803a((ValueAnimator) objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }
}
