package androidx.recyclerview.widget;

import java.util.Comparator;

/* loaded from: classes.dex */
public class SortedList<T> {

    /* loaded from: classes.dex */
    public static class BatchedCallback<T2> extends Callback<T2> {

        /* renamed from: a */
        public final Callback<T2> f5443a;

        /* renamed from: b */
        public final BatchingListUpdateCallback f5444b;

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo31889a(int i, int i2) {
            this.f5444b.mo31889a(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: b */
        public void mo31887b(int i, int i2) {
            this.f5444b.mo31887b(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: c */
        public void mo31886c(int i, int i2) {
            this.f5444b.mo31886c(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.f5443a.compare(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        /* renamed from: d */
        public void mo37143d(int i, int i2) {
            this.f5444b.mo31888a(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        /* renamed from: a */
        public void mo31888a(int i, int i2, Object obj) {
            this.f5444b.mo31888a(i, i2, obj);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        /* renamed from: a */
        public void mo31888a(int i, int i2, Object obj) {
            mo37143d(i, i2);
        }

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t22);

        /* renamed from: d */
        public abstract void mo37143d(int i, int i2);
    }
}
