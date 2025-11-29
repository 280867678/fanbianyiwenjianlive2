package com.example.library.banner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Message;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.app.OpenAuthTask;
import com.example.library.C4623R;
import com.example.library.banner.layoutmanager.BannerLayoutManager;
import com.example.library.banner.layoutmanager.CenterSnapHelper;

/* loaded from: classes2.dex */
public class BannerLayout extends FrameLayout {

    /* renamed from: a */
    int f13400a;

    /* renamed from: b */
    float f13401b;

    /* renamed from: c */
    float f13402c;

    /* renamed from: d */
    protected Handler f13403d;

    /* renamed from: e */
    private int f13404e;

    /* renamed from: f */
    private boolean f13405f;

    /* renamed from: g */
    private RecyclerView f13406g;

    /* renamed from: h */
    private Drawable f13407h;

    /* renamed from: i */
    private Drawable f13408i;

    /* renamed from: j */
    private IndicatorAdapter f13409j;

    /* renamed from: k */
    private int f13410k;

    /* renamed from: l */
    private RecyclerView f13411l;

    /* renamed from: m */
    private BannerLayoutManager f13412m;

    /* renamed from: n */
    private int f13413n;

    /* renamed from: o */
    private boolean f13414o;

    /* renamed from: p */
    private int f13415p;

    /* renamed from: q */
    private int f13416q;

    /* renamed from: r */
    private boolean f13417r;

    /* renamed from: s */
    private boolean f13418s;

    /* renamed from: com.example.library.banner.BannerLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4632a {
        /* renamed from: a */
        void m55323a(int i);
    }

    /* renamed from: d */
    static /* synthetic */ int m55331d(BannerLayout bannerLayout) {
        int i = bannerLayout.f13416q + 1;
        bannerLayout.f13416q = i;
        return i;
    }

    public BannerLayout(Context context) {
        this(context, null);
    }

    public BannerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BannerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13413n = 1000;
        this.f13415p = 1;
        this.f13417r = false;
        this.f13418s = true;
        this.f13403d = new Handler(new Handler.Callback() { // from class: com.example.library.banner.BannerLayout.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != BannerLayout.this.f13413n || BannerLayout.this.f13416q != BannerLayout.this.f13412m.m55270n()) {
                    return false;
                }
                BannerLayout.m55331d(BannerLayout.this);
                BannerLayout.this.f13411l.smoothScrollToPosition(BannerLayout.this.f13416q);
                BannerLayout.this.f13403d.sendEmptyMessageDelayed(BannerLayout.this.f13413n, BannerLayout.this.f13404e);
                BannerLayout.this.m55334b();
                return false;
            }
        });
        m55337a(context, attributeSet);
    }

    /* renamed from: a */
    protected void m55337a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4623R.styleable.BannerLayout);
        int i = 1;
        this.f13405f = obtainStyledAttributes.getBoolean(C4623R.styleable.BannerLayout_showIndicator, true);
        this.f13404e = obtainStyledAttributes.getInt(C4623R.styleable.BannerLayout_interval, OpenAuthTask.f5402d);
        this.f13418s = obtainStyledAttributes.getBoolean(C4623R.styleable.BannerLayout_autoPlaying, true);
        this.f13400a = obtainStyledAttributes.getInt(C4623R.styleable.BannerLayout_itemSpace, 20);
        this.f13401b = obtainStyledAttributes.getFloat(C4623R.styleable.BannerLayout_centerScale, 1.2f);
        this.f13402c = obtainStyledAttributes.getFloat(C4623R.styleable.BannerLayout_moveSpeed, 1.0f);
        if (this.f13407h == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(SupportMenu.CATEGORY_MASK);
            gradientDrawable.setSize(m55338a(5), m55338a(5));
            gradientDrawable.setCornerRadius(m55338a(5) / 2);
            this.f13407h = new LayerDrawable(new Drawable[]{gradientDrawable});
        }
        if (this.f13408i == null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-7829368);
            gradientDrawable2.setSize(m55338a(5), m55338a(5));
            gradientDrawable2.setCornerRadius(m55338a(5) / 2);
            this.f13408i = new LayerDrawable(new Drawable[]{gradientDrawable2});
        }
        this.f13410k = m55338a(4);
        int a = m55338a(0);
        int a2 = m55338a(0);
        int a3 = m55338a(0);
        int a4 = m55338a(40);
        int i2 = obtainStyledAttributes.getInt(C4623R.styleable.BannerLayout_orientation, 0);
        if (i2 == 0 || i2 != 1) {
            i = 0;
        }
        obtainStyledAttributes.recycle();
        this.f13411l = new RecyclerView(context);
        addView(this.f13411l, new FrameLayout.LayoutParams(-1, -1));
        this.f13412m = new BannerLayoutManager(getContext(), i);
        this.f13412m.m55306a(this.f13400a);
        this.f13412m.m55307a(this.f13401b);
        this.f13412m.m55298b(this.f13402c);
        this.f13411l.setLayoutManager(this.f13412m);
        new CenterSnapHelper().m55252a(this.f13411l);
        this.f13406g = new RecyclerView(context);
        this.f13406g.setLayoutManager(new LinearLayoutManager(context, i, false));
        this.f13409j = new IndicatorAdapter();
        this.f13406g.setAdapter(this.f13409j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(a, a4, a2, a3);
        addView(this.f13406g, layoutParams);
        if (!this.f13405f) {
            this.f13406g.setVisibility(8);
        }
    }

    public void setAutoPlaying(boolean z) {
        this.f13418s = z;
        setPlaying(this.f13418s);
    }

    /* renamed from: a */
    public boolean m55339a() {
        return this.f13417r;
    }

    public void setShowIndicator(boolean z) {
        this.f13405f = z;
        this.f13406g.setVisibility(z ? 0 : 8);
    }

    public void setCenterScale(float f) {
        this.f13401b = f;
        this.f13412m.m55307a(f);
    }

    public void setMoveSpeed(float f) {
        this.f13402c = f;
        this.f13412m.m55298b(f);
    }

    public void setItemSpace(int i) {
        this.f13400a = i;
        this.f13412m.m55306a(i);
    }

    public void setAutoPlayDuration(int i) {
        this.f13404e = i;
    }

    public void setOrientation(int i) {
        this.f13412m.m55297b(i);
    }

    protected synchronized void setPlaying(boolean z) {
        if (this.f13418s && this.f13414o) {
            if (!this.f13417r && z) {
                this.f13403d.sendEmptyMessageDelayed(this.f13413n, this.f13404e);
                this.f13417r = true;
            } else if (this.f13417r && !z) {
                this.f13403d.removeMessages(this.f13413n);
                this.f13417r = false;
            }
        }
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        boolean z = false;
        this.f13414o = false;
        this.f13411l.setAdapter(adapter);
        this.f13415p = adapter.getItemCount();
        BannerLayoutManager bannerLayoutManager = this.f13412m;
        if (this.f13415p >= 3) {
            z = true;
        }
        bannerLayoutManager.m55290c(z);
        setPlaying(true);
        this.f13411l.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.example.library.banner.BannerLayout.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (i != 0) {
                    BannerLayout.this.setPlaying(false);
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                int n = BannerLayout.this.f13412m.m55270n();
                Log.d("xxx", "onScrollStateChanged");
                if (BannerLayout.this.f13416q != n) {
                    BannerLayout.this.f13416q = n;
                }
                if (i == 0) {
                    BannerLayout.this.setPlaying(true);
                }
                BannerLayout.this.m55334b();
            }
        });
        this.f13414o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setPlaying(false);
        } else if (action == 1 || action == 3) {
            setPlaying(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPlaying(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setPlaying(false);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            setPlaying(true);
        } else {
            setPlaying(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class IndicatorAdapter extends RecyclerView.Adapter {

        /* renamed from: a */
        int f13421a = 0;

        protected IndicatorAdapter() {
        }

        /* renamed from: a */
        public void m55324a(int i) {
            this.f13421a = i;
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ImageView imageView = new ImageView(BannerLayout.this.getContext());
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
            layoutParams.setMargins(BannerLayout.this.f13410k, BannerLayout.this.f13410k, BannerLayout.this.f13410k, BannerLayout.this.f13410k);
            imageView.setLayoutParams(layoutParams);
            return new RecyclerView.ViewHolder(imageView) { // from class: com.example.library.banner.BannerLayout.IndicatorAdapter.1
            };
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ((ImageView) viewHolder.itemView).setImageDrawable(this.f13421a == i ? BannerLayout.this.f13407h : BannerLayout.this.f13408i);
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return BannerLayout.this.f13415p;
        }
    }

    /* renamed from: a */
    protected int m55338a(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: b */
    protected synchronized void m55334b() {
        if (this.f13405f && this.f13415p > 1) {
            this.f13409j.m55324a(this.f13416q % this.f13415p);
            this.f13409j.notifyDataSetChanged();
        }
    }
}
