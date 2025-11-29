package androidx.customview.p034a;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: androidx.customview.a.b */
/* loaded from: classes.dex */
class FocusStrategy {

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.a.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0525a<T> {
        /* renamed from: a */
        void mo34385a(T t, Rect rect);
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.a.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0526b<T, V> {
        /* renamed from: a */
        int mo34384a(T t);

        /* renamed from: a */
        V mo34383a(T t, int i);
    }

    /* renamed from: a */
    private static int m34400a(int i, int i2) {
        return (i * 13 * i) + (i2 * i2);
    }

    /* renamed from: a */
    public static <L, T> T m34396a(@NonNull L l, @NonNull AbstractC0526b<L, T> bVar, @NonNull AbstractC0525a<T> aVar, @Nullable T t, int i, boolean z, boolean z2) {
        int a = bVar.mo34384a(l);
        ArrayList arrayList = new ArrayList(a);
        for (int i2 = 0; i2 < a; i2++) {
            arrayList.add(bVar.mo34383a(l, i2));
        }
        Collections.sort(arrayList, new C0527c(z, aVar));
        switch (i) {
            case 1:
                return (T) m34391b(t, arrayList, z2);
            case 2:
                return (T) m34394a(t, arrayList, z2);
            default:
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
    }

    /* renamed from: a */
    private static <T> T m34394a(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int lastIndexOf = (t == null ? -1 : arrayList.lastIndexOf(t)) + 1;
        if (lastIndexOf < size) {
            return arrayList.get(lastIndexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* renamed from: b */
    private static <T> T m34391b(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int indexOf = (t == null ? size : arrayList.indexOf(t)) - 1;
        if (indexOf >= 0) {
            return arrayList.get(indexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.a.b$c */
    /* loaded from: classes.dex */
    private static class C0527c<T> implements Comparator<T> {

        /* renamed from: a */
        private final Rect f4336a = new Rect();

        /* renamed from: b */
        private final Rect f4337b = new Rect();

        /* renamed from: c */
        private final boolean f4338c;

        /* renamed from: d */
        private final AbstractC0525a<T> f4339d;

        C0527c(boolean z, AbstractC0525a<T> aVar) {
            this.f4338c = z;
            this.f4339d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.f4336a;
            Rect rect2 = this.f4337b;
            this.f4339d.mo34385a(t, rect);
            this.f4339d.mo34385a(t2, rect2);
            if (rect.top < rect2.top) {
                return -1;
            }
            if (rect.top > rect2.top) {
                return 1;
            }
            if (rect.left < rect2.left) {
                return this.f4338c ? 1 : -1;
            }
            if (rect.left > rect2.left) {
                return this.f4338c ? -1 : 1;
            }
            if (rect.bottom < rect2.bottom) {
                return -1;
            }
            if (rect.bottom > rect2.bottom) {
                return 1;
            }
            if (rect.right < rect2.right) {
                return this.f4338c ? 1 : -1;
            }
            if (rect.right > rect2.right) {
                return this.f4338c ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static <L, T> T m34395a(@NonNull L l, @NonNull AbstractC0526b<L, T> bVar, @NonNull AbstractC0525a<T> aVar, @Nullable T t, @NonNull Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        if (i == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else if (i == 130) {
            rect2.offset(0, -(rect.height() + 1));
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        T t2 = null;
        int a = bVar.mo34384a(l);
        Rect rect3 = new Rect();
        for (int i2 = 0; i2 < a; i2++) {
            T a2 = bVar.mo34383a(l, i2);
            if (a2 != t) {
                aVar.mo34385a(a2, rect3);
                if (m34398a(i, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t2 = a2;
                }
            }
        }
        return t2;
    }

    /* renamed from: a */
    private static boolean m34398a(int i, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        if (!m34397a(rect, rect2, i)) {
            return false;
        }
        if (m34397a(rect, rect3, i) && !m34392b(i, rect, rect2, rect3)) {
            return !m34392b(i, rect, rect3, rect2) && m34400a(m34390c(i, rect, rect2), m34386g(i, rect, rect2)) < m34400a(m34390c(i, rect, rect3), m34386g(i, rect, rect3));
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m34392b(int i, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean a = m34399a(i, rect, rect2);
        if (m34399a(i, rect, rect3) || !a) {
            return false;
        }
        return !m34393b(i, rect, rect3) || i == 17 || i == 66 || m34390c(i, rect, rect2) < m34388e(i, rect, rect3);
    }

    /* renamed from: a */
    private static boolean m34397a(@NonNull Rect rect, @NonNull Rect rect2, int i) {
        if (i == 17) {
            return (rect.right > rect2.right || rect.left >= rect2.right) && rect.left > rect2.left;
        }
        if (i == 33) {
            return (rect.bottom > rect2.bottom || rect.top >= rect2.bottom) && rect.top > rect2.top;
        }
        if (i == 66) {
            return (rect.left < rect2.left || rect.right <= rect2.left) && rect.right < rect2.right;
        }
        if (i == 130) {
            return (rect.top < rect2.top || rect.bottom <= rect2.top) && rect.bottom < rect2.bottom;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: a */
    private static boolean m34399a(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: b */
    private static boolean m34393b(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i == 17) {
            return rect.left >= rect2.right;
        }
        if (i == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i == 66) {
            return rect.right <= rect2.left;
        }
        if (i == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: c */
    private static int m34390c(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(0, m34389d(i, rect, rect2));
    }

    /* renamed from: d */
    private static int m34389d(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i == 17) {
            return rect.left - rect2.right;
        }
        if (i == 33) {
            return rect.top - rect2.bottom;
        }
        if (i == 66) {
            return rect2.left - rect.right;
        }
        if (i == 130) {
            return rect2.top - rect.bottom;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: e */
    private static int m34388e(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(1, m34387f(i, rect, rect2));
    }

    /* renamed from: f */
    private static int m34387f(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i == 17) {
            return rect.left - rect2.left;
        }
        if (i == 33) {
            return rect.top - rect2.top;
        }
        if (i == 66) {
            return rect2.right - rect.right;
        }
        if (i == 130) {
            return rect2.bottom - rect.bottom;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: g */
    private static int m34386g(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }

    private FocusStrategy() {
    }
}
