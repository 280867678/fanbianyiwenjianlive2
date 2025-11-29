package com.wasai.apk.view.banner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BannerPager extends RecyclerView {

    /* renamed from: a */
    private Handler f23316a = new Handler() { // from class: com.wasai.apk.view.banner.BannerPager.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    if (BannerPager.this.f23321f != null && BannerPager.this.f23319d && BannerPager.this.f23322g) {
                        if (BannerPager.this.f23321f.mo3488a() > 1) {
                            BannerPager bannerPager = BannerPager.this;
                            bannerPager.smoothScrollToPosition(bannerPager.f23318c + 1);
                        }
                        BannerPager.this.f23316a.sendEmptyMessageDelayed(1, 3000L);
                        return;
                    }
                    return;
                case 2:
                    int i = BannerPager.this.f23317b + 5;
                    BannerPager.this.scrollToPosition(i);
                    BannerPager.this.f23318c = i;
                    return;
                default:
                    return;
            }
        }
    };

    /* renamed from: b */
    private int f23317b = -1;

    /* renamed from: c */
    private int f23318c = -1;

    /* renamed from: d */
    private boolean f23319d;

    /* renamed from: e */
    private C6113d f23320e;

    /* renamed from: f */
    private AbstractC6110a f23321f;

    /* renamed from: g */
    private boolean f23322g;

    /* renamed from: h */
    private List<AbstractC6112c> f23323h;

    /* renamed from: com.wasai.apk.view.banner.BannerPager$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6112c {
        /* renamed from: a */
        void mo3489a(int i);
    }

    @Override // android.support.p036v7.widget.RecyclerView
    public void setAdapter(RecyclerView.AbstractC0647a aVar) {
    }

    public BannerPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3616b();
    }

    /* renamed from: b */
    private void m3616b() {
        setHasFixedSize(true);
        setOnFlingListener(new BannerSnap(this) { // from class: com.wasai.apk.view.banner.BannerPager.2
            @Override // com.wasai.apk.view.banner.BannerSnap
            /* renamed from: a */
            protected void mo3548a(View view) {
                int a;
                BannerPager.this.f23316a.removeMessages(2);
                if (BannerPager.this.f23321f != null && (a = BannerPager.this.f23321f.mo3488a()) >= 2) {
                    BannerPager bannerPager = BannerPager.this;
                    bannerPager.f23318c = bannerPager.getChildAdapterPosition(view);
                    BannerPager bannerPager2 = BannerPager.this;
                    bannerPager2.f23317b = bannerPager2.f23321f.m3604b(BannerPager.this.f23318c);
                    if (BannerPager.this.f23318c <= 5 || BannerPager.this.f23318c >= a + 5) {
                        BannerPager.this.f23316a.sendEmptyMessageDelayed(2, 1000L);
                    }
                    if (BannerPager.this.f23323h != null) {
                        for (AbstractC6112c cVar : BannerPager.this.f23323h) {
                            cVar.mo3489a(BannerPager.this.f23317b);
                        }
                    }
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 3) {
            switch (action) {
                case 0:
                    setAutoRun(false);
                    break;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        setAutoRun(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setAutoRun(boolean z) {
        this.f23322g = z;
        this.f23316a.removeMessages(2);
        this.f23316a.removeMessages(1);
        if (z && this.f23321f != null) {
            this.f23316a.sendEmptyMessageDelayed(1, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f23319d = true;
        setAutoRun(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f23319d = false;
        setAutoRun(false);
        scrollToPosition(this.f23318c);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAutoRun(i == 0);
    }

    public void setBannerAdapter(AbstractC6110a aVar) {
        if (aVar != null) {
            this.f23321f = aVar;
            this.f23320e = new C6113d(aVar);
            super.setAdapter(this.f23320e);
            if (aVar.mo3488a() > 1) {
                this.f23318c = 5;
                scrollToPosition(5);
            }
            setAutoRun(true);
            return;
        }
        setAutoRun(false);
        super.setAdapter(null);
        this.f23321f = null;
        this.f23320e = null;
    }

    public AbstractC6110a getBannerAdapter() {
        return this.f23321f;
    }

    public int getCurrentItem() {
        return this.f23317b;
    }

    public void setCurrentItem(int i) {
        AbstractC6110a aVar = this.f23321f;
        if (aVar != null && this.f23317b != i && i <= aVar.mo3488a()) {
            this.f23318c = i + 5;
            scrollToPosition(this.f23318c);
        }
    }

    /* renamed from: a */
    public void m3620a() {
        C6113d dVar = this.f23320e;
        if (dVar != null && this.f23321f != null) {
            dVar.notifyDataSetChanged();
            if (this.f23321f.mo3488a() > 1) {
                scrollToPosition(5);
                this.f23318c = 5;
            }
        }
    }

    /* renamed from: com.wasai.apk.view.banner.BannerPager$b */
    /* loaded from: classes2.dex */
    public static class C6111b extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        int f23326a = -1;

        /* renamed from: b */
        private final SparseArray<View> f23327b = new SparseArray<>();

        public C6111b(View view) {
            super(view);
        }
    }

    /* renamed from: com.wasai.apk.view.banner.BannerPager$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6110a<VH extends C6111b> {
        /* renamed from: a */
        public abstract int mo3488a();

        /* renamed from: a */
        public int m3608a(int i) {
            return 0;
        }

        /* renamed from: a */
        public abstract VH mo3487a(ViewGroup viewGroup, int i);

        /* renamed from: a */
        public void m3607a(RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public abstract void mo3486a(VH vh, int i);

        /* renamed from: a */
        public void m3605a(boolean z) {
        }

        /* renamed from: b */
        public void m3603b(RecyclerView recyclerView) {
        }

        /* renamed from: b */
        public void m3602b(VH vh) {
        }

        /* renamed from: c */
        public long m3601c(int i) {
            return -1L;
        }

        /* renamed from: c */
        public void m3600c(VH vh) {
        }

        /* renamed from: b */
        public final int m3604b(int i) {
            int a = mo3488a();
            if (a < 2) {
                return i;
            }
            int i2 = 5 % a;
            if (i2 == 0) {
                return i % a;
            }
            return i < i2 ? (a - i2) + i : (i - i2) % a;
        }

        /* renamed from: a */
        public void m3606a(VH vh) {
            vh.f23326a = -1;
        }
    }

    /* renamed from: com.wasai.apk.view.banner.BannerPager$d */
    /* loaded from: classes2.dex */
    static class C6113d extends RecyclerView.AbstractC0647a<C6111b> {

        /* renamed from: a */
        final AbstractC6110a<C6111b> f23328a;

        C6113d(AbstractC6110a<C6111b> aVar) {
            this.f23328a = aVar;
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public int getItemCount() {
            int a = this.f23328a.mo3488a();
            return a < 2 ? a : a + 10;
        }

        /* renamed from: a */
        public C6111b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return this.f23328a.mo3487a(viewGroup, i);
        }

        /* renamed from: a */
        public void onBindViewHolder(C6111b bVar, int i) {
            int b = this.f23328a.m3604b(i);
            bVar.f23326a = b;
            this.f23328a.mo3486a((AbstractC6110a<C6111b>) bVar, b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C6111b bVar, int i, List<Object> list) {
            super.onBindViewHolder(bVar, i, list);
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public int getItemViewType(int i) {
            AbstractC6110a<C6111b> aVar = this.f23328a;
            return aVar.m3608a(aVar.m3604b(i));
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public void setHasStableIds(boolean z) {
            this.f23328a.m3605a(z);
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public long getItemId(int i) {
            return this.f23328a.m3601c(i);
        }

        /* renamed from: a */
        public void onViewRecycled(C6111b bVar) {
            this.f23328a.m3606a((AbstractC6110a<C6111b>) bVar);
        }

        /* renamed from: b */
        public void onViewAttachedToWindow(C6111b bVar) {
            this.f23328a.m3602b((AbstractC6110a<C6111b>) bVar);
        }

        /* renamed from: c */
        public void onViewDetachedFromWindow(C6111b bVar) {
            this.f23328a.m3600c((AbstractC6110a<C6111b>) bVar);
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
            this.f23328a.m3607a(recyclerView);
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
            this.f23328a.m3603b(recyclerView);
        }
    }

    /* renamed from: a */
    public void m3619a(AbstractC6112c cVar) {
        if (this.f23323h == null) {
            this.f23323h = new ArrayList();
        }
        this.f23323h.add(cVar);
    }
}
