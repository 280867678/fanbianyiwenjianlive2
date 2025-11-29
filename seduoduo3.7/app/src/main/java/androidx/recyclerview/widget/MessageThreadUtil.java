package androidx.recyclerview.widget;

import android.os.Handler;
import android.util.Log;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* renamed from: androidx.recyclerview.widget.MessageThreadUtil$1 */
    /* loaded from: classes.dex */
    public class C05541 implements ThreadUtil.MainThreadCallback<T> {

        /* renamed from: a */
        public final MessageQueue f5235a;

        /* renamed from: b */
        public final Handler f5236b;

        /* renamed from: c */
        public Runnable f5237c;

        /* renamed from: d */
        public final /* synthetic */ ThreadUtil.MainThreadCallback f5238d;

        /* renamed from: androidx.recyclerview.widget.MessageThreadUtil$1$1 */
        /* loaded from: classes.dex */
        public class RunnableC05551 implements Runnable {
            public final /* synthetic */ C05541 this$1;

            @Override // java.lang.Runnable
            public void run() {
                SyncQueueItem a = this.this$1.f5235a.m37632a();
                while (a != null) {
                    int i = a.f5248d;
                    if (i == 1) {
                        this.this$1.f5238d.mo36991b(a.f5249e, a.f5250f);
                    } else if (i == 2) {
                        this.this$1.f5238d.mo36992a(a.f5249e, (TileList.Tile) a.f5254j);
                    } else if (i != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a.f5248d);
                    } else {
                        this.this$1.f5238d.mo36993a(a.f5249e, a.f5250f);
                    }
                    a = this.this$1.f5235a.m37632a();
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: a */
        public void mo36992a(int i, TileList.Tile<T> tile) {
            m37636a(SyncQueueItem.m37625a(2, i, tile));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: b */
        public void mo36991b(int i, int i2) {
            m37636a(SyncQueueItem.m37627a(1, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* renamed from: a */
        public void mo36993a(int i, int i2) {
            m37636a(SyncQueueItem.m37627a(3, i, i2));
        }

        /* renamed from: a */
        public final void m37636a(SyncQueueItem syncQueueItem) {
            this.f5235a.m37630a(syncQueueItem);
            this.f5236b.post(this.f5237c);
        }
    }

    /* renamed from: androidx.recyclerview.widget.MessageThreadUtil$2 */
    /* loaded from: classes.dex */
    public class C05562 implements ThreadUtil.BackgroundCallback<T> {

        /* renamed from: a */
        public final MessageQueue f5239a;

        /* renamed from: b */
        public final Executor f5240b;

        /* renamed from: c */
        public AtomicBoolean f5241c;

        /* renamed from: d */
        public Runnable f5242d;

        /* renamed from: e */
        public final /* synthetic */ ThreadUtil.BackgroundCallback f5243e;

        /* renamed from: androidx.recyclerview.widget.MessageThreadUtil$2$1 */
        /* loaded from: classes.dex */
        public class RunnableC05571 implements Runnable {
            public final /* synthetic */ C05562 this$1;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    SyncQueueItem a = this.this$1.f5239a.m37632a();
                    if (a == null) {
                        this.this$1.f5241c.set(false);
                        return;
                    }
                    int i = a.f5248d;
                    if (i == 1) {
                        this.this$1.f5239a.m37631a(1);
                        this.this$1.f5243e.mo36997a(a.f5249e);
                    } else if (i == 2) {
                        this.this$1.f5239a.m37631a(2);
                        this.this$1.f5239a.m37631a(3);
                        this.this$1.f5243e.mo36995a(a.f5249e, a.f5250f, a.f5251g, a.f5252h, a.f5253i);
                    } else if (i == 3) {
                        this.this$1.f5243e.mo36996a(a.f5249e, a.f5250f);
                    } else if (i != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a.f5248d);
                    } else {
                        this.this$1.f5243e.mo36994a((TileList.Tile) a.f5254j);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36997a(int i) {
            m37633b(SyncQueueItem.m37625a(1, i, (Object) null));
        }

        /* renamed from: b */
        public final void m37633b(SyncQueueItem syncQueueItem) {
            this.f5239a.m37629b(syncQueueItem);
            m37635a();
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36995a(int i, int i2, int i3, int i4, int i5) {
            m37633b(SyncQueueItem.m37626a(2, i, i2, i3, i4, i5, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36996a(int i, int i2) {
            m37634a(SyncQueueItem.m37627a(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* renamed from: a */
        public void mo36994a(TileList.Tile<T> tile) {
            m37634a(SyncQueueItem.m37625a(4, 0, tile));
        }

        /* renamed from: a */
        public final void m37634a(SyncQueueItem syncQueueItem) {
            this.f5239a.m37630a(syncQueueItem);
            m37635a();
        }

        /* renamed from: a */
        public final void m37635a() {
            if (this.f5241c.compareAndSet(false, true)) {
                this.f5240b.execute(this.f5242d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class MessageQueue {

        /* renamed from: a */
        public SyncQueueItem f5244a;

        /* renamed from: a */
        public synchronized SyncQueueItem m37632a() {
            if (this.f5244a == null) {
                return null;
            }
            SyncQueueItem syncQueueItem = this.f5244a;
            this.f5244a = this.f5244a.f5247c;
            return syncQueueItem;
        }

        /* renamed from: b */
        public synchronized void m37629b(SyncQueueItem syncQueueItem) {
            syncQueueItem.f5247c = this.f5244a;
            this.f5244a = syncQueueItem;
        }

        /* renamed from: a */
        public synchronized void m37630a(SyncQueueItem syncQueueItem) {
            if (this.f5244a == null) {
                this.f5244a = syncQueueItem;
                return;
            }
            SyncQueueItem syncQueueItem2 = this.f5244a;
            while (syncQueueItem2.f5247c != null) {
                syncQueueItem2 = syncQueueItem2.f5247c;
            }
            syncQueueItem2.f5247c = syncQueueItem;
        }

        /* renamed from: a */
        public synchronized void m37631a(int i) {
            while (this.f5244a != null && this.f5244a.f5248d == i) {
                SyncQueueItem syncQueueItem = this.f5244a;
                this.f5244a = this.f5244a.f5247c;
                syncQueueItem.m37628a();
            }
            if (this.f5244a != null) {
                SyncQueueItem syncQueueItem2 = this.f5244a;
                SyncQueueItem syncQueueItem3 = syncQueueItem2.f5247c;
                while (syncQueueItem3 != null) {
                    SyncQueueItem syncQueueItem4 = syncQueueItem3.f5247c;
                    if (syncQueueItem3.f5248d == i) {
                        syncQueueItem2.f5247c = syncQueueItem4;
                        syncQueueItem3.m37628a();
                    } else {
                        syncQueueItem2 = syncQueueItem3;
                    }
                    syncQueueItem3 = syncQueueItem4;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SyncQueueItem {

        /* renamed from: a */
        public static SyncQueueItem f5245a;

        /* renamed from: b */
        public static final Object f5246b = new Object();

        /* renamed from: c */
        public SyncQueueItem f5247c;

        /* renamed from: d */
        public int f5248d;

        /* renamed from: e */
        public int f5249e;

        /* renamed from: f */
        public int f5250f;

        /* renamed from: g */
        public int f5251g;

        /* renamed from: h */
        public int f5252h;

        /* renamed from: i */
        public int f5253i;

        /* renamed from: j */
        public Object f5254j;

        /* renamed from: a */
        public void m37628a() {
            this.f5247c = null;
            this.f5253i = 0;
            this.f5252h = 0;
            this.f5251g = 0;
            this.f5250f = 0;
            this.f5249e = 0;
            this.f5248d = 0;
            this.f5254j = null;
            synchronized (f5246b) {
                if (f5245a != null) {
                    this.f5247c = f5245a;
                }
                f5245a = this;
            }
        }

        /* renamed from: a */
        public static SyncQueueItem m37626a(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            SyncQueueItem syncQueueItem;
            synchronized (f5246b) {
                if (f5245a == null) {
                    syncQueueItem = new SyncQueueItem();
                } else {
                    syncQueueItem = f5245a;
                    f5245a = f5245a.f5247c;
                    syncQueueItem.f5247c = null;
                }
                syncQueueItem.f5248d = i;
                syncQueueItem.f5249e = i2;
                syncQueueItem.f5250f = i3;
                syncQueueItem.f5251g = i4;
                syncQueueItem.f5252h = i5;
                syncQueueItem.f5253i = i6;
                syncQueueItem.f5254j = obj;
            }
            return syncQueueItem;
        }

        /* renamed from: a */
        public static SyncQueueItem m37627a(int i, int i2, int i3) {
            return m37626a(i, i2, i3, 0, 0, 0, null);
        }

        /* renamed from: a */
        public static SyncQueueItem m37625a(int i, int i2, Object obj) {
            return m37626a(i, i2, 0, 0, 0, 0, obj);
        }
    }
}
