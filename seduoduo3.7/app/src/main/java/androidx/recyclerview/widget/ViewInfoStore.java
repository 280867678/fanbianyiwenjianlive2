package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class ViewInfoStore {
    @VisibleForTesting

    /* renamed from: a */
    public final SimpleArrayMap<RecyclerView.ViewHolder, InfoRecord> f5512a = new SimpleArrayMap<>();
    @VisibleForTesting

    /* renamed from: b */
    public final LongSparseArray<RecyclerView.ViewHolder> f5513b = new LongSparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface ProcessCallback {
        /* renamed from: a */
        void mo36953a(RecyclerView.ViewHolder viewHolder);

        /* renamed from: a */
        void mo36952a(RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* renamed from: b */
        void mo36951b(RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* renamed from: c */
        void mo36950c(RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);
    }

    /* renamed from: a */
    public void m36973a() {
        this.f5512a.clear();
        this.f5513b.m41470a();
    }

    /* renamed from: b */
    public boolean m36965b(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        return (infoRecord == null || (infoRecord.f5515b & 1) == 0) ? false : true;
    }

    /* renamed from: c */
    public void m36962c(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        if (infoRecord == null) {
            infoRecord = InfoRecord.m36954b();
            this.f5512a.put(viewHolder, infoRecord);
        }
        infoRecord.f5516c = itemHolderInfo;
        infoRecord.f5515b |= 4;
    }

    /* renamed from: d */
    public void m36961d(RecyclerView.ViewHolder viewHolder) {
        m36958g(viewHolder);
    }

    @Nullable
    /* renamed from: e */
    public RecyclerView.ItemAnimator.ItemHolderInfo m36960e(RecyclerView.ViewHolder viewHolder) {
        return m36969a(viewHolder, 8);
    }

    @Nullable
    /* renamed from: f */
    public RecyclerView.ItemAnimator.ItemHolderInfo m36959f(RecyclerView.ViewHolder viewHolder) {
        return m36969a(viewHolder, 4);
    }

    /* renamed from: g */
    public void m36958g(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        if (infoRecord != null) {
            infoRecord.f5515b &= -2;
        }
    }

    /* renamed from: h */
    public void m36957h(RecyclerView.ViewHolder viewHolder) {
        int e = this.f5513b.m41457e() - 1;
        while (true) {
            if (e < 0) {
                break;
            } else if (viewHolder == this.f5513b.m41462c(e)) {
                this.f5513b.m41466b(e);
                break;
            } else {
                e--;
            }
        }
        InfoRecord remove = this.f5512a.remove(viewHolder);
        if (remove != null) {
            InfoRecord.m36955a(remove);
        }
    }

    /* renamed from: a */
    public final RecyclerView.ItemAnimator.ItemHolderInfo m36969a(RecyclerView.ViewHolder viewHolder, int i) {
        InfoRecord e;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int a = this.f5512a.m41428a(viewHolder);
        if (a >= 0 && (e = this.f5512a.m41421e(a)) != null) {
            int i2 = e.f5515b;
            if ((i2 & i) != 0) {
                e.f5515b = (~i) & i2;
                if (i == 4) {
                    itemHolderInfo = e.f5516c;
                } else if (i == 8) {
                    itemHolderInfo = e.f5517d;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((e.f5515b & 12) == 0) {
                    this.f5512a.mo32105d(a);
                    InfoRecord.m36955a(e);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m36964b(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        if (infoRecord == null) {
            infoRecord = InfoRecord.m36954b();
            this.f5512a.put(viewHolder, infoRecord);
        }
        infoRecord.f5517d = itemHolderInfo;
        infoRecord.f5515b |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class InfoRecord {

        /* renamed from: a */
        public static Pools.Pool<InfoRecord> f5514a = new Pools.SimplePool(20);

        /* renamed from: b */
        public int f5515b;
        @Nullable

        /* renamed from: c */
        public RecyclerView.ItemAnimator.ItemHolderInfo f5516c;
        @Nullable

        /* renamed from: d */
        public RecyclerView.ItemAnimator.ItemHolderInfo f5517d;

        /* renamed from: a */
        public static void m36955a(InfoRecord infoRecord) {
            infoRecord.f5515b = 0;
            infoRecord.f5516c = null;
            infoRecord.f5517d = null;
            f5514a.mo32038a(infoRecord);
        }

        /* renamed from: b */
        public static InfoRecord m36954b() {
            InfoRecord a = f5514a.mo32039a();
            return a == null ? new InfoRecord() : a;
        }

        /* renamed from: a */
        public static void m36956a() {
            do {
            } while (f5514a.mo32039a() != null);
        }
    }

    /* renamed from: c */
    public boolean m36963c(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        return (infoRecord == null || (infoRecord.f5515b & 4) == 0) ? false : true;
    }

    /* renamed from: b */
    public void m36966b() {
        InfoRecord.m36956a();
    }

    /* renamed from: a */
    public void m36971a(long j, RecyclerView.ViewHolder viewHolder) {
        this.f5513b.m41460c(j, viewHolder);
    }

    /* renamed from: a */
    public void m36968a(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        if (infoRecord == null) {
            infoRecord = InfoRecord.m36954b();
            this.f5512a.put(viewHolder, infoRecord);
        }
        infoRecord.f5515b |= 2;
        infoRecord.f5516c = itemHolderInfo;
    }

    /* renamed from: a */
    public RecyclerView.ViewHolder m36972a(long j) {
        return this.f5513b.m41465b(j);
    }

    /* renamed from: a */
    public void m36970a(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = this.f5512a.get(viewHolder);
        if (infoRecord == null) {
            infoRecord = InfoRecord.m36954b();
            this.f5512a.put(viewHolder, infoRecord);
        }
        infoRecord.f5515b |= 1;
    }

    /* renamed from: a */
    public void m36967a(ProcessCallback processCallback) {
        for (int size = this.f5512a.size() - 1; size >= 0; size--) {
            RecyclerView.ViewHolder c = this.f5512a.m41422c(size);
            InfoRecord d = this.f5512a.mo32105d(size);
            int i = d.f5515b;
            if ((i & 3) == 3) {
                processCallback.mo36953a(c);
            } else if ((i & 1) != 0) {
                RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo = d.f5516c;
                if (itemHolderInfo == null) {
                    processCallback.mo36953a(c);
                } else {
                    processCallback.mo36951b(c, itemHolderInfo, d.f5517d);
                }
            } else if ((i & 14) == 14) {
                processCallback.mo36952a(c, d.f5516c, d.f5517d);
            } else if ((i & 12) == 12) {
                processCallback.mo36950c(c, d.f5516c, d.f5517d);
            } else if ((i & 4) != 0) {
                processCallback.mo36951b(c, d.f5516c, null);
            } else if ((i & 8) != 0) {
                processCallback.mo36952a(c, d.f5516c, d.f5517d);
            }
            InfoRecord.m36955a(d);
        }
    }
}
