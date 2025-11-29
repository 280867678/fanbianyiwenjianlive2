package p006b.p042i.p044b;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: b.i.b.b */
/* loaded from: classes.dex */
class C1178b {

    /* renamed from: b.i.b.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1179a<T> {
        /* renamed from: a */
        void mo21393a(T t, Rect rect);
    }

    /* renamed from: b.i.b.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1180b<T, V> {
        /* renamed from: a */
        V mo21392a(T t, int i);

        /* renamed from: b */
        int mo21391b(T t);
    }

    /* renamed from: b.i.b.b$c */
    /* loaded from: classes.dex */
    private static class C1181c<T> implements Comparator<T> {

        /* renamed from: a */
        private final Rect f5834a = new Rect();

        /* renamed from: b */
        private final Rect f5835b = new Rect();

        /* renamed from: c */
        private final boolean f5836c;

        /* renamed from: d */
        private final AbstractC1179a<T> f5837d;

        C1181c(boolean z, AbstractC1179a<T> abstractC1179a) {
            this.f5836c = z;
            this.f5837d = abstractC1179a;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.f5834a;
            Rect rect2 = this.f5835b;
            this.f5837d.mo21393a(t, rect);
            this.f5837d.mo21393a(t2, rect2);
            int i = rect.top;
            int i2 = rect2.top;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            int i3 = rect.left;
            int i4 = rect2.left;
            if (i3 < i4) {
                return this.f5836c ? 1 : -1;
            } else if (i3 > i4) {
                return this.f5836c ? -1 : 1;
            } else {
                int i5 = rect.bottom;
                int i6 = rect2.bottom;
                if (i5 < i6) {
                    return -1;
                }
                if (i5 > i6) {
                    return 1;
                }
                int i7 = rect.right;
                int i8 = rect2.right;
                if (i7 < i8) {
                    return this.f5836c ? 1 : -1;
                } else if (i7 <= i8) {
                    return 0;
                } else {
                    return this.f5836c ? -1 : 1;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m21408a(int i, Rect rect, Rect rect2, Rect rect3) {
        boolean m21407b = m21407b(i, rect, rect2);
        if (m21407b(i, rect, rect3) || !m21407b) {
            return false;
        }
        return !m21399j(i, rect, rect3) || i == 17 || i == 66 || m21398k(i, rect, rect2) < m21396m(i, rect, rect3);
    }

    /* renamed from: b */
    private static boolean m21407b(int i, Rect rect, Rect rect2) {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <L, T> T m21406c(L l, AbstractC1180b<L, T> abstractC1180b, AbstractC1179a<T> abstractC1179a, T t, Rect rect, int i) {
        int width;
        int mo21391b;
        int height;
        Rect rect2 = new Rect(rect);
        if (i != 17) {
            if (i == 33) {
                height = rect.height() + 1;
            } else if (i == 66) {
                width = -(rect.width() + 1);
            } else if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            } else {
                height = -(rect.height() + 1);
            }
            rect2.offset(0, height);
            T t2 = null;
            mo21391b = abstractC1180b.mo21391b(l);
            Rect rect3 = new Rect();
            for (int i2 = 0; i2 < mo21391b; i2++) {
                T mo21392a = abstractC1180b.mo21392a(l, i2);
                if (mo21392a != t) {
                    abstractC1179a.mo21393a(mo21392a, rect3);
                    if (m21401h(i, rect, rect3, rect2)) {
                        rect2.set(rect3);
                        t2 = mo21392a;
                    }
                }
            }
            return t2;
        }
        width = rect.width() + 1;
        rect2.offset(width, 0);
        T t22 = null;
        mo21391b = abstractC1180b.mo21391b(l);
        Rect rect32 = new Rect();
        while (i2 < mo21391b) {
        }
        return t22;
    }

    /* renamed from: d */
    public static <L, T> T m21405d(L l, AbstractC1180b<L, T> abstractC1180b, AbstractC1179a<T> abstractC1179a, T t, int i, boolean z, boolean z2) {
        int mo21391b = abstractC1180b.mo21391b(l);
        ArrayList arrayList = new ArrayList(mo21391b);
        for (int i2 = 0; i2 < mo21391b; i2++) {
            arrayList.add(abstractC1180b.mo21392a(l, i2));
        }
        Collections.sort(arrayList, new C1181c(z, abstractC1179a));
        if (i != 1) {
            if (i != 2) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
            }
            return (T) m21404e(t, arrayList, z2);
        }
        return (T) m21403f(t, arrayList, z2);
    }

    /* renamed from: e */
    private static <T> T m21404e(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int lastIndexOf = (t == null ? -1 : arrayList.lastIndexOf(t)) + 1;
        if (lastIndexOf < size) {
            return arrayList.get(lastIndexOf);
        }
        if (z && size > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    /* renamed from: f */
    private static <T> T m21403f(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int indexOf = (t == null ? size : arrayList.indexOf(t)) - 1;
        if (indexOf >= 0) {
            return arrayList.get(indexOf);
        }
        if (z && size > 0) {
            return arrayList.get(size - 1);
        }
        return null;
    }

    /* renamed from: g */
    private static int m21402g(int i, int i2) {
        return (i * 13 * i) + (i2 * i2);
    }

    /* renamed from: h */
    private static boolean m21401h(int i, Rect rect, Rect rect2, Rect rect3) {
        if (!m21400i(rect, rect2, i)) {
            return false;
        }
        if (!m21400i(rect, rect3, i) || m21408a(i, rect, rect2, rect3)) {
            return true;
        }
        return !m21408a(i, rect, rect3, rect2) && m21402g(m21398k(i, rect, rect2), m21394o(i, rect, rect2)) < m21402g(m21398k(i, rect, rect3), m21394o(i, rect, rect3));
    }

    /* renamed from: i */
    private static boolean m21400i(Rect rect, Rect rect2, int i) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            return (i2 > i3 || rect.left >= i3) && rect.left > rect2.left;
        } else if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            return (i4 > i5 || rect.top >= i5) && rect.top > rect2.top;
        } else if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            return (i6 < i7 || rect.right <= i7) && rect.right < rect2.right;
        } else if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            int i8 = rect.top;
            int i9 = rect2.top;
            return (i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom;
        }
    }

    /* renamed from: j */
    private static boolean m21399j(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            return rect.left >= rect2.right;
        } else if (i == 33) {
            return rect.top >= rect2.bottom;
        } else if (i == 66) {
            return rect.right <= rect2.left;
        } else if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            return rect.bottom <= rect2.top;
        }
    }

    /* renamed from: k */
    private static int m21398k(int i, Rect rect, Rect rect2) {
        return Math.max(0, m21397l(i, rect, rect2));
    }

    /* renamed from: l */
    private static int m21397l(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    /* renamed from: m */
    private static int m21396m(int i, Rect rect, Rect rect2) {
        return Math.max(1, m21395n(i, rect, rect2));
    }

    /* renamed from: n */
    private static int m21395n(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.left;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.top;
        } else if (i == 66) {
            i2 = rect2.right;
            i3 = rect.right;
        } else if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            i2 = rect2.bottom;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    /* renamed from: o */
    private static int m21394o(int i, Rect rect, Rect rect2) {
        int height;
        int i2;
        int height2;
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            height = rect.left + (rect.width() / 2);
            i2 = rect2.left;
            height2 = rect2.width();
            return Math.abs(height - (i2 + (height2 / 2)));
        }
        height = rect.top + (rect.height() / 2);
        i2 = rect2.top;
        height2 = rect2.height();
        return Math.abs(height - (i2 + (height2 / 2)));
    }
}
