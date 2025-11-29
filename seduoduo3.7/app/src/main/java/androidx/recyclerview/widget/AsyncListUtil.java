package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;

/* loaded from: classes.dex */
public class AsyncListUtil<T> {

    /* renamed from: a */
    public final Class<T> f4958a;

    /* renamed from: b */
    public final int f4959b;

    /* renamed from: c */
    public final DataCallback<T> f4960c;

    /* renamed from: d */
    public final ViewCallback f4961d;

    /* renamed from: e */
    public final TileList<T> f4962e;

    /* renamed from: f */
    public final ThreadUtil.MainThreadCallback<T> f4963f;

    /* renamed from: g */
    public final ThreadUtil.BackgroundCallback<T> f4964g;

    /* renamed from: h */
    public final int[] f4965h;

    /* renamed from: i */
    public final int[] f4966i;

    /* renamed from: j */
    public final int[] f4967j;

    /* renamed from: k */
    public boolean f4968k;

    /* renamed from: l */
    public int f4969l;

    /* renamed from: m */
    public int f4970m;

    /* renamed from: n */
    public int f4971n;

    /* renamed from: o */
    public int f4972o;

    /* renamed from: p */
    public final SparseIntArray f4973p;

    /* loaded from: classes.dex */
    public static abstract class DataCallback<T> {
        @WorkerThread
        /* renamed from: a */
        public int m37910a() {
            return 10;
        }

        @WorkerThread
        /* renamed from: a */
        public void m37909a(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        /* renamed from: a */
        public abstract void m37908a(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        /* renamed from: b */
        public abstract int m37907b();
    }

    /* loaded from: classes.dex */
    public static abstract class ViewCallback {
        @UiThread
        /* renamed from: a */
        public abstract void m37906a();

        @UiThread
        /* renamed from: a */
        public abstract void m37905a(int i);

        @UiThread
        /* renamed from: a */
        public abstract void m37904a(@NonNull int[] iArr);

        @UiThread
        /* renamed from: a */
        public void m37903a(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
            int i2 = (iArr[1] - iArr[0]) + 1;
            int i3 = i2 / 2;
            iArr2[0] = iArr[0] - (i == 1 ? i2 : i3);
            int i4 = iArr[1];
            if (i != 2) {
                i2 = i3;
            }
            iArr2[1] = i4 + i2;
        }
    }

    /* renamed from: a */
    public void m37920a() {
        this.f4961d.m37904a(this.f4965h);
        int[] iArr = this.f4965h;
        if (iArr[0] <= iArr[1] && iArr[0] >= 0 && iArr[1] < this.f4970m) {
            if (!this.f4968k) {
                this.f4969l = 0;
            } else {
                int i = iArr[0];
                int[] iArr2 = this.f4966i;
                if (i > iArr2[1] || iArr2[0] > iArr[1]) {
                    this.f4969l = 0;
                } else if (iArr[0] < iArr2[0]) {
                    this.f4969l = 1;
                } else if (iArr[0] > iArr2[0]) {
                    this.f4969l = 2;
                }
            }
            int[] iArr3 = this.f4966i;
            int[] iArr4 = this.f4965h;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
            this.f4961d.m37903a(iArr4, this.f4967j, this.f4969l);
            int[] iArr5 = this.f4967j;
            iArr5[0] = Math.min(this.f4965h[0], Math.max(iArr5[0], 0));
            int[] iArr6 = this.f4967j;
            iArr6[1] = Math.max(this.f4965h[1], Math.min(iArr6[1], this.f4970m - 1));
            ThreadUtil.BackgroundCallback<T> backgroundCallback = this.f4964g;
            int[] iArr7 = this.f4965h;
            int i2 = iArr7[0];
            int i3 = iArr7[1];
            int[] iArr8 = this.f4967j;
            backgroundCallback.mo36995a(i2, i3, iArr8[0], iArr8[1], this.f4969l);
        }
    }

    /* renamed from: androidx.recyclerview.widget.AsyncListUtil$2 */
    /* loaded from: classes.dex */
    public class C05312 implements ThreadUtil.BackgroundCallback<T> {

        /* renamed from: a */
        public TileList.Tile<T> f4974a;

        /* renamed from: b */
        public final SparseBooleanArray f4975b;

        /* renamed from: c */
        public int f4976c;

        /* renamed from: d */
        public int f4977d;

        /* renamed from: e */
        public int f4978e;

        /* renamed from: f */
        public int f4979f;
        public final /* synthetic */ AsyncListUtil this$0;

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36997a(int i) {
            this.f4976c = i;
            this.f4975b.clear();
            this.f4977d = this.this$0.f4960c.m37907b();
            this.this$0.f4963f.mo36991b(this.f4976c, this.f4977d);
        }

        /* renamed from: b */
        public final void m37914b(TileList.Tile<T> tile) {
            this.f4975b.put(tile.f5502b, true);
            this.this$0.f4963f.mo36992a(this.f4976c, tile);
        }

        /* renamed from: c */
        public final int m37913c(int i) {
            return i - (i % this.this$0.f4959b);
        }

        /* renamed from: d */
        public final boolean m37912d(int i) {
            return this.f4975b.get(i);
        }

        /* renamed from: e */
        public final void m37911e(int i) {
            this.f4975b.delete(i);
            this.this$0.f4963f.mo36993a(this.f4976c, i);
        }

        /* renamed from: b */
        public final void m37915b(int i) {
            int a = this.this$0.f4960c.m37910a();
            while (this.f4975b.size() >= a) {
                int keyAt = this.f4975b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f4975b;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.f4978e - keyAt;
                int i3 = keyAt2 - this.f4979f;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    m37911e(keyAt);
                } else if (i3 <= 0) {
                    return;
                } else {
                    if (i2 < i3 || i == 1) {
                        m37911e(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36995a(int i, int i2, int i3, int i4, int i5) {
            if (i <= i2) {
                int c = m37913c(i);
                int c2 = m37913c(i2);
                this.f4978e = m37913c(i3);
                this.f4979f = m37913c(i4);
                if (i5 == 1) {
                    m37916a(this.f4978e, c2, i5, true);
                    m37916a(c2 + this.this$0.f4959b, this.f4979f, i5, false);
                    return;
                }
                m37916a(c, this.f4979f, i5, false);
                m37916a(this.f4978e, c - this.this$0.f4959b, i5, true);
            }
        }

        /* renamed from: a */
        public final void m37916a(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                this.this$0.f4964g.mo36996a(z ? (i2 + i) - i4 : i4, i3);
                i4 += this.this$0.f4959b;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36996a(int i, int i2) {
            if (!m37912d(i)) {
                TileList.Tile<T> a = m37917a();
                a.f5502b = i;
                a.f5503c = Math.min(this.this$0.f4959b, this.f4977d - a.f5502b);
                this.this$0.f4960c.m37908a(a.f5501a, a.f5502b, a.f5503c);
                m37915b(i2);
                m37914b(a);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36994a(TileList.Tile<T> tile) {
            this.this$0.f4960c.m37909a(tile.f5501a, tile.f5503c);
            tile.f5504d = this.f4974a;
            this.f4974a = tile;
        }

        /* renamed from: a */
        public final TileList.Tile<T> m37917a() {
            TileList.Tile<T> tile = this.f4974a;
            if (tile != null) {
                this.f4974a = tile.f5504d;
                return tile;
            }
            AsyncListUtil asyncListUtil = this.this$0;
            return new TileList.Tile<>(asyncListUtil.f4958a, asyncListUtil.f4959b);
        }
    }

    /* renamed from: androidx.recyclerview.widget.AsyncListUtil$1 */
    /* loaded from: classes.dex */
    public class C05301 implements ThreadUtil.MainThreadCallback<T> {
        public final /* synthetic */ AsyncListUtil this$0;

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: a */
        public void mo36992a(int i, TileList.Tile<T> tile) {
            if (!m37918a(i)) {
                this.this$0.f4964g.mo36994a(tile);
                return;
            }
            TileList.Tile<T> a = this.this$0.f4962e.m36988a(tile);
            if (a != null) {
                Log.e("AsyncListUtil", "duplicate tile @" + a.f5502b);
                this.this$0.f4964g.mo36994a(a);
            }
            int i2 = tile.f5502b + tile.f5503c;
            int i3 = 0;
            while (i3 < this.this$0.f4973p.size()) {
                int keyAt = this.this$0.f4973p.keyAt(i3);
                if (tile.f5502b > keyAt || keyAt >= i2) {
                    i3++;
                } else {
                    this.this$0.f4973p.removeAt(i3);
                    this.this$0.f4961d.m37905a(keyAt);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: b */
        public void mo36991b(int i, int i2) {
            if (m37918a(i)) {
                AsyncListUtil asyncListUtil = this.this$0;
                asyncListUtil.f4970m = i2;
                asyncListUtil.f4961d.m37906a();
                AsyncListUtil asyncListUtil2 = this.this$0;
                asyncListUtil2.f4971n = asyncListUtil2.f4972o;
                m37919a();
                AsyncListUtil asyncListUtil3 = this.this$0;
                asyncListUtil3.f4968k = false;
                asyncListUtil3.m37920a();
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: a */
        public void mo36993a(int i, int i2) {
            if (m37918a(i)) {
                TileList.Tile<T> b = this.this$0.f4962e.m36986b(i2);
                if (b == null) {
                    Log.e("AsyncListUtil", "tile not found @" + i2);
                    return;
                }
                this.this$0.f4964g.mo36994a(b);
            }
        }

        /* renamed from: a */
        public final void m37919a() {
            for (int i = 0; i < this.this$0.f4962e.m36987b(); i++) {
                AsyncListUtil asyncListUtil = this.this$0;
                asyncListUtil.f4964g.mo36994a(asyncListUtil.f4962e.m36989a(i));
            }
            this.this$0.f4962e.m36990a();
        }

        /* renamed from: a */
        public final boolean m37918a(int i) {
            return i == this.this$0.f4972o;
        }
    }
}
