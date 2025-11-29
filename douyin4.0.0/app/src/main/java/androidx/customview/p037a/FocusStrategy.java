package androidx.customview.p037a;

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
    public interface AbstractC0659a<T> {
        /* renamed from: a */
        void mo38089a(T t, Rect rect);
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.a.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0660b<T, V> {
        /* renamed from: a */
        int mo38088a(T t);

        /* renamed from: a */
        V mo38087a(T t, int i);
    }

    /* renamed from: a */
    private static int m38104a(int i, int i2) {
        return (i * 13 * i) + (i2 * i2);
    }

    /* renamed from: a */
    public static <L, T> T m38100a(@NonNull L l, @NonNull AbstractC0660b<L, T> bVar, @NonNull AbstractC0659a<T> aVar, @Nullable T t, int i, boolean z, boolean z2) {
        int a = bVar.mo38088a(l);
        ArrayList arrayList = new ArrayList(a);
        for (int i2 = 0; i2 < a; i2++) {
            arrayList.add(bVar.mo38087a(l, i2));
        }
        Collections.sort(arrayList, new C0661c(z, aVar));
        switch (i) {
            case 1:
                return (T) m38095b(t, arrayList, z2);
            case 2:
                return (T) m38098a(t, arrayList, z2);
            default:
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
    }

    /* renamed from: a */
    private static <T> T m38098a(T t, ArrayList<T> arrayList, boolean z) {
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
    private static <T> T m38095b(T t, ArrayList<T> arrayList, boolean z) {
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
    private static class C0661c<T> implements Comparator<T> {

        /* renamed from: a */
        private final Rect f5741a = new Rect();

        /* renamed from: b */
        private final Rect f5742b = new Rect();

        /* renamed from: c */
        private final boolean f5743c;

        /* renamed from: d */
        private final AbstractC0659a<T> f5744d;

        C0661c(boolean z, AbstractC0659a<T> aVar) {
            this.f5743c = z;
            this.f5744d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.f5741a;
            Rect rect2 = this.f5742b;
            this.f5744d.mo38089a(t, rect);
            this.f5744d.mo38089a(t2, rect2);
            if (rect.top < rect2.top) {
                return -1;
            }
            if (rect.top > rect2.top) {
                return 1;
            }
            if (rect.left < rect2.left) {
                return this.f5743c ? 1 : -1;
            }
            if (rect.left > rect2.left) {
                return this.f5743c ? -1 : 1;
            }
            if (rect.bottom < rect2.bottom) {
                return -1;
            }
            if (rect.bottom > rect2.bottom) {
                return 1;
            }
            if (rect.right < rect2.right) {
                return this.f5743c ? 1 : -1;
            }
            if (rect.right > rect2.right) {
                return this.f5743c ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static <L, T> T m38099a(@NonNull L l, @NonNull AbstractC0660b<L, T> bVar, @NonNull AbstractC0659a<T> aVar, @Nullable T t, @NonNull Rect rect, int i) {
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
        int a = bVar.mo38088a(l);
        Rect rect3 = new Rect();
        for (int i2 = 0; i2 < a; i2++) {
            T a2 = bVar.mo38087a(l, i2);
            if (a2 != t) {
                aVar.mo38089a(a2, rect3);
                if (m38102a(i, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t2 = a2;
                }
            }
        }
        return t2;
    }

    /* renamed from: a */
    private static boolean m38102a(int i, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        if (!m38101a(rect, rect2, i)) {
            return false;
        }
        if (m38101a(rect, rect3, i) && !m38096b(i, rect, rect2, rect3)) {
            return !m38096b(i, rect, rect3, rect2) && m38104a(m38094c(i, rect, rect2), m38090g(i, rect, rect2)) < m38104a(m38094c(i, rect, rect3), m38090g(i, rect, rect3));
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m38096b(int i, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean a = m38103a(i, rect, rect2);
        if (m38103a(i, rect, rect3) || !a) {
            return false;
        }
        return !m38097b(i, rect, rect3) || i == 17 || i == 66 || m38094c(i, rect, rect2) < m38092e(i, rect, rect3);
    }

    /* renamed from: a */
    private static boolean m38101a(@NonNull Rect rect, @NonNull Rect rect2, int i) {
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
    private static boolean m38103a(int i, @NonNull Rect rect, @NonNull Rect rect2) {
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
    private static boolean m38097b(int i, @NonNull Rect rect, @NonNull Rect rect2) {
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
    private static int m38094c(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(0, m38093d(i, rect, rect2));
    }

    /* renamed from: d */
    private static int m38093d(int i, @NonNull Rect rect, @NonNull Rect rect2) {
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
    private static int m38092e(int i, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(1, m38091f(i, rect, rect2));
    }

    /* renamed from: f */
    private static int m38091f(int i, @NonNull Rect rect, @NonNull Rect rect2) {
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
    private static int m38090g(int i, @NonNull Rect rect, @NonNull Rect rect2) {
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
