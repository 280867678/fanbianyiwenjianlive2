package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class DiffUtil {

    /* renamed from: a */
    public static final Comparator<Snake> f5033a = new Comparator<Snake>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        /* renamed from: a */
        public int compare(Snake snake, Snake snake2) {
            int i = snake.f5048a - snake2.f5048a;
            return i == 0 ? snake.f5049b - snake2.f5049b : i;
        }
    };

    /* loaded from: classes.dex */
    public static abstract class Callback {
        /* renamed from: a */
        public abstract int mo31897a();

        /* renamed from: a */
        public abstract boolean mo31896a(int i, int i2);

        /* renamed from: b */
        public abstract int mo31895b();

        /* renamed from: b */
        public abstract boolean mo31894b(int i, int i2);

        @Nullable
        /* renamed from: c */
        public Object mo31893c(int i, int i2) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ItemCallback<T> {
        /* renamed from: a */
        public abstract boolean mo32019a(@NonNull T t, @NonNull T t2);

        /* renamed from: b */
        public abstract boolean mo32018b(@NonNull T t, @NonNull T t2);

        @Nullable
        /* renamed from: c */
        public Object mo32017c(@NonNull T t, @NonNull T t2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PostponedUpdate {

        /* renamed from: a */
        public int f5041a;

        /* renamed from: b */
        public int f5042b;

        /* renamed from: c */
        public boolean f5043c;

        public PostponedUpdate(int i, int i2, boolean z) {
            this.f5041a = i;
            this.f5042b = i2;
            this.f5043c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Range {

        /* renamed from: a */
        public int f5044a;

        /* renamed from: b */
        public int f5045b;

        /* renamed from: c */
        public int f5046c;

        /* renamed from: d */
        public int f5047d;

        public Range() {
        }

        public Range(int i, int i2, int i3, int i4) {
            this.f5044a = i;
            this.f5045b = i2;
            this.f5046c = i3;
            this.f5047d = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Snake {

        /* renamed from: a */
        public int f5048a;

        /* renamed from: b */
        public int f5049b;

        /* renamed from: c */
        public int f5050c;

        /* renamed from: d */
        public boolean f5051d;

        /* renamed from: e */
        public boolean f5052e;
    }

    @NonNull
    /* renamed from: a */
    public static DiffResult m37863a(@NonNull Callback callback) {
        return m37861a(callback, true);
    }

    @NonNull
    /* renamed from: a */
    public static DiffResult m37861a(@NonNull Callback callback, boolean z) {
        int b = callback.mo31895b();
        int a = callback.mo31897a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, b, 0, a));
        int abs = Math.abs(b - a) + b + a;
        int i = abs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake a2 = m37862a(callback, range.f5044a, range.f5045b, range.f5046c, range.f5047d, iArr, iArr2, abs);
            if (a2 != null) {
                if (a2.f5050c > 0) {
                    arrayList.add(a2);
                }
                a2.f5048a += range.f5044a;
                a2.f5049b += range.f5046c;
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.f5044a = range.f5044a;
                range2.f5046c = range.f5046c;
                if (a2.f5052e) {
                    range2.f5045b = a2.f5048a;
                    range2.f5047d = a2.f5049b;
                } else if (a2.f5051d) {
                    range2.f5045b = a2.f5048a - 1;
                    range2.f5047d = a2.f5049b;
                } else {
                    range2.f5045b = a2.f5048a;
                    range2.f5047d = a2.f5049b - 1;
                }
                arrayList2.add(range2);
                if (!a2.f5052e) {
                    int i2 = a2.f5048a;
                    int i3 = a2.f5050c;
                    range.f5044a = i2 + i3;
                    range.f5046c = a2.f5049b + i3;
                } else if (a2.f5051d) {
                    int i4 = a2.f5048a;
                    int i5 = a2.f5050c;
                    range.f5044a = i4 + i5 + 1;
                    range.f5046c = a2.f5049b + i5;
                } else {
                    int i6 = a2.f5048a;
                    int i7 = a2.f5050c;
                    range.f5044a = i6 + i7;
                    range.f5046c = a2.f5049b + i7 + 1;
                }
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, f5033a);
        return new DiffResult(callback, arrayList, iArr, iArr2, z);
    }

    /* loaded from: classes.dex */
    public static class DiffResult {

        /* renamed from: a */
        public final List<Snake> f5034a;

        /* renamed from: b */
        public final int[] f5035b;

        /* renamed from: c */
        public final int[] f5036c;

        /* renamed from: d */
        public final Callback f5037d;

        /* renamed from: e */
        public final int f5038e;

        /* renamed from: f */
        public final int f5039f;

        /* renamed from: g */
        public final boolean f5040g;

        public DiffResult(Callback callback, List<Snake> list, int[] iArr, int[] iArr2, boolean z) {
            this.f5034a = list;
            this.f5035b = iArr;
            this.f5036c = iArr2;
            Arrays.fill(this.f5035b, 0);
            Arrays.fill(this.f5036c, 0);
            this.f5037d = callback;
            this.f5038e = callback.mo31895b();
            this.f5039f = callback.mo31897a();
            this.f5040g = z;
            m37859a();
            m37853b();
        }

        /* renamed from: a */
        public final void m37859a() {
            Snake snake = this.f5034a.isEmpty() ? null : this.f5034a.get(0);
            if (snake == null || snake.f5048a != 0 || snake.f5049b != 0) {
                Snake snake2 = new Snake();
                snake2.f5048a = 0;
                snake2.f5049b = 0;
                snake2.f5051d = false;
                snake2.f5050c = 0;
                snake2.f5052e = false;
                this.f5034a.add(0, snake2);
            }
        }

        /* renamed from: b */
        public final void m37853b() {
            int i = this.f5038e;
            int i2 = this.f5039f;
            for (int size = this.f5034a.size() - 1; size >= 0; size--) {
                Snake snake = this.f5034a.get(size);
                int i3 = snake.f5048a;
                int i4 = snake.f5050c;
                int i5 = i3 + i4;
                int i6 = snake.f5049b + i4;
                if (this.f5040g) {
                    while (i > i5) {
                        m37858a(i, i2, size);
                        i--;
                    }
                    while (i2 > i6) {
                        m37852b(i, i2, size);
                        i2--;
                    }
                }
                for (int i7 = 0; i7 < snake.f5050c; i7++) {
                    int i8 = snake.f5048a + i7;
                    int i9 = snake.f5049b + i7;
                    int i10 = this.f5037d.mo31896a(i8, i9) ? 1 : 2;
                    this.f5035b[i8] = (i9 << 5) | i10;
                    this.f5036c[i9] = (i8 << 5) | i10;
                }
                i = snake.f5048a;
                i2 = snake.f5049b;
            }
        }

        /* renamed from: a */
        public final void m37858a(int i, int i2, int i3) {
            if (this.f5035b[i - 1] == 0) {
                m37857a(i, i2, i3, false);
            }
        }

        /* renamed from: a */
        public final boolean m37857a(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i5 = i - 1;
                i4 = i5;
            }
            while (i3 >= 0) {
                Snake snake = this.f5034a.get(i3);
                int i6 = snake.f5048a;
                int i7 = snake.f5050c;
                int i8 = i6 + i7;
                int i9 = snake.f5049b + i7;
                int i10 = 8;
                if (z) {
                    for (int i11 = i5 - 1; i11 >= i8; i11--) {
                        if (this.f5037d.mo31894b(i11, i4)) {
                            if (!this.f5037d.mo31896a(i11, i4)) {
                                i10 = 4;
                            }
                            this.f5036c[i4] = (i11 << 5) | 16;
                            this.f5035b[i11] = (i4 << 5) | i10;
                            return true;
                        }
                    }
                    continue;
                } else {
                    for (int i12 = i2 - 1; i12 >= i9; i12--) {
                        if (this.f5037d.mo31894b(i4, i12)) {
                            if (!this.f5037d.mo31896a(i4, i12)) {
                                i10 = 4;
                            }
                            int i13 = i - 1;
                            this.f5035b[i13] = (i12 << 5) | 16;
                            this.f5036c[i12] = (i13 << 5) | i10;
                            return true;
                        }
                    }
                    continue;
                }
                i5 = snake.f5048a;
                i2 = snake.f5049b;
                i3--;
            }
            return false;
        }

        /* renamed from: b */
        public final void m37852b(int i, int i2, int i3) {
            if (this.f5036c[i2 - 1] == 0) {
                m37857a(i, i2, i3, true);
            }
        }

        /* renamed from: b */
        public final void m37851b(List<PostponedUpdate> list, ListUpdateCallback listUpdateCallback, int i, int i2, int i3) {
            if (!this.f5040g) {
                listUpdateCallback.mo31887b(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.f5035b[i5] & 31;
                if (i6 == 0) {
                    listUpdateCallback.mo31887b(i + i4, 1);
                    for (PostponedUpdate postponedUpdate : list) {
                        postponedUpdate.f5042b--;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.f5035b[i5] >> 5;
                    PostponedUpdate a = m37855a(list, i7, false);
                    listUpdateCallback.mo31886c(i + i4, a.f5042b - 1);
                    if (i6 == 4) {
                        listUpdateCallback.mo31888a(a.f5042b - 1, 1, this.f5037d.mo31893c(i5, i7));
                    }
                } else if (i6 == 16) {
                    list.add(new PostponedUpdate(i5, i + i4, true));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }

        /* renamed from: a */
        public void m37856a(@NonNull ListUpdateCallback listUpdateCallback) {
            BatchingListUpdateCallback batchingListUpdateCallback;
            if (listUpdateCallback instanceof BatchingListUpdateCallback) {
                batchingListUpdateCallback = (BatchingListUpdateCallback) listUpdateCallback;
            } else {
                batchingListUpdateCallback = new BatchingListUpdateCallback(listUpdateCallback);
            }
            ArrayList arrayList = new ArrayList();
            int i = this.f5038e;
            int i2 = this.f5039f;
            int i3 = i2;
            for (int size = this.f5034a.size() - 1; size >= 0; size--) {
                Snake snake = this.f5034a.get(size);
                int i4 = snake.f5050c;
                int i5 = snake.f5048a + i4;
                int i6 = snake.f5049b + i4;
                if (i5 < i) {
                    m37851b(arrayList, batchingListUpdateCallback, i5, i - i5, i5);
                }
                if (i6 < i3) {
                    m37854a(arrayList, batchingListUpdateCallback, i5, i3 - i6, i6);
                }
                for (int i7 = i4 - 1; i7 >= 0; i7--) {
                    int[] iArr = this.f5035b;
                    int i8 = snake.f5048a;
                    if ((iArr[i8 + i7] & 31) == 2) {
                        batchingListUpdateCallback.mo31888a(i8 + i7, 1, this.f5037d.mo31893c(i8 + i7, snake.f5049b + i7));
                    }
                }
                i = snake.f5048a;
                i3 = snake.f5049b;
            }
            batchingListUpdateCallback.m37902a();
        }

        /* renamed from: a */
        public static PostponedUpdate m37855a(List<PostponedUpdate> list, int i, boolean z) {
            int size = list.size() - 1;
            while (size >= 0) {
                PostponedUpdate postponedUpdate = list.get(size);
                if (postponedUpdate.f5041a == i && postponedUpdate.f5043c == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).f5042b += z ? 1 : -1;
                        size++;
                    }
                    return postponedUpdate;
                }
                size--;
            }
            return null;
        }

        /* renamed from: a */
        public final void m37854a(List<PostponedUpdate> list, ListUpdateCallback listUpdateCallback, int i, int i2, int i3) {
            if (!this.f5040g) {
                listUpdateCallback.mo31889a(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.f5036c[i5] & 31;
                if (i6 == 0) {
                    listUpdateCallback.mo31889a(i, 1);
                    for (PostponedUpdate postponedUpdate : list) {
                        postponedUpdate.f5042b++;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.f5036c[i5] >> 5;
                    listUpdateCallback.mo31886c(m37855a(list, i7, true).f5042b, i);
                    if (i6 == 4) {
                        listUpdateCallback.mo31888a(i, 1, this.f5037d.mo31893c(i7, i5));
                    }
                } else if (i6 == 16) {
                    list.add(new PostponedUpdate(i5, i, false));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (r24[r13 - 1] < r24[r13 + r5]) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
        if (r25[r13 - 1] < r25[r13 + 1]) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3 A[LOOP:4: B:49:0x00cf->B:53:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee A[EDGE_INSN: B:84:0x00ee->B:55:0x00ee ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.recyclerview.widget.DiffUtil.Snake m37862a(androidx.recyclerview.widget.DiffUtil.Callback r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.m37862a(androidx.recyclerview.widget.DiffUtil$Callback, int, int, int, int, int[], int[], int):androidx.recyclerview.widget.DiffUtil$Snake");
    }
}
