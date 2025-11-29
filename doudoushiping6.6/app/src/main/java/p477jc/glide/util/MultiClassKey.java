package p477jc.glide.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: jc.glide.util.MultiClassKey */
/* loaded from: classes.dex */
public class MultiClassKey {
    private Class<?> first;
    private Class<?> second;
    private Class<?> third;

    public MultiClassKey() {
    }

    public MultiClassKey(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
        set(cls, cls2);
    }

    public MultiClassKey(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2, @AbstractC0209ag Class<?> cls3) {
        set(cls, cls2, cls3);
    }

    public void set(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
        set(cls, cls2, null);
    }

    public void set(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2, @AbstractC0209ag Class<?> cls3) {
        this.first = cls;
        this.second = cls2;
        this.third = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.first + ", second=" + this.second + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey multiClassKey = (MultiClassKey) obj;
        return this.first.equals(multiClassKey.first) && this.second.equals(multiClassKey.second) && Util.bothNullOrEqual(this.third, multiClassKey.third);
    }

    public int hashCode() {
        int hashCode = ((this.first.hashCode() * 31) + this.second.hashCode()) * 31;
        Class<?> cls = this.third;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }
}
