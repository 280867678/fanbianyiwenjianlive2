package com.example.library.banner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.view.GravityCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.PagerSnapHelper;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.RecyclerView.Adapter;
import android.support.p022v7.widget.RecyclerView.LayoutManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.app.OpenAuthTask;
import com.example.library.C4623R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class RecyclerViewBannerBase<L extends RecyclerView.LayoutManager, A extends RecyclerView.Adapter> extends FrameLayout {

    /* renamed from: a */
    protected int f13424a;

    /* renamed from: b */
    protected boolean f13425b;

    /* renamed from: c */
    protected RecyclerView f13426c;

    /* renamed from: d */
    protected Drawable f13427d;

    /* renamed from: e */
    protected Drawable f13428e;

    /* renamed from: f */
    protected RecyclerViewBannerBase<L, A>.IndicatorAdapter f13429f;

    /* renamed from: g */
    protected int f13430g;

    /* renamed from: h */
    protected RecyclerView f13431h;

    /* renamed from: i */
    protected A f13432i;

    /* renamed from: j */
    protected L f13433j;

    /* renamed from: k */
    protected int f13434k;

    /* renamed from: l */
    protected boolean f13435l;

    /* renamed from: m */
    protected int f13436m;

    /* renamed from: n */
    protected int f13437n;

    /* renamed from: o */
    protected boolean f13438o;

    /* renamed from: p */
    protected boolean f13439p;

    /* renamed from: q */
    protected List<String> f13440q;

    /* renamed from: r */
    protected Handler f13441r;

    /* renamed from: com.example.library.banner.RecyclerViewBannerBase$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4636a {
        /* renamed from: a */
        void m55309a(int i);
    }

    /* renamed from: a */
    protected abstract A m55318a(Context context, List<String> list, AbstractC4636a aVar);

    /* renamed from: a */
    protected abstract L m55320a(Context context, int i);

    /* renamed from: a */
    protected void m55317a(RecyclerView recyclerView, int i) {
    }

    /* renamed from: a */
    protected void m55316a(RecyclerView recyclerView, int i, int i2) {
    }

    public RecyclerViewBannerBase(Context context) {
        this(context, null);
    }

    public RecyclerViewBannerBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerViewBannerBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13424a = OpenAuthTask.f5402d;
        this.f13434k = 1000;
        this.f13436m = 1;
        this.f13440q = new ArrayList();
        this.f13441r = new Handler(new Handler.Callback() { // from class: com.example.library.banner.RecyclerViewBannerBase.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != RecyclerViewBannerBase.this.f13434k) {
                    return false;
                }
                RecyclerView recyclerView = RecyclerViewBannerBase.this.f13431h;
                RecyclerViewBannerBase recyclerViewBannerBase = RecyclerViewBannerBase.this;
                int i2 = recyclerViewBannerBase.f13437n + 1;
                recyclerViewBannerBase.f13437n = i2;
                recyclerView.smoothScrollToPosition(i2);
                RecyclerViewBannerBase.this.m55312b();
                RecyclerViewBannerBase.this.f13441r.sendEmptyMessageDelayed(RecyclerViewBannerBase.this.f13434k, RecyclerViewBannerBase.this.f13424a);
                return false;
            }
        });
        m55319a(context, attributeSet);
    }

    /* renamed from: a */
    protected void m55319a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4623R.styleable.RecyclerViewBannerBase);
        int i = 1;
        this.f13425b = obtainStyledAttributes.getBoolean(C4623R.styleable.RecyclerViewBannerBase_showIndicator, true);
        this.f13424a = obtainStyledAttributes.getInt(C4623R.styleable.RecyclerViewBannerBase_interval, OpenAuthTask.f5402d);
        this.f13439p = obtainStyledAttributes.getBoolean(C4623R.styleable.RecyclerViewBannerBase_autoPlaying, true);
        this.f13427d = obtainStyledAttributes.getDrawable(C4623R.styleable.RecyclerViewBannerBase_indicatorSelectedSrc);
        this.f13428e = obtainStyledAttributes.getDrawable(C4623R.styleable.RecyclerViewBannerBase_indicatorUnselectedSrc);
        if (this.f13427d == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(SupportMenu.CATEGORY_MASK);
            gradientDrawable.setSize(m55321a(5), m55321a(5));
            gradientDrawable.setCornerRadius(m55321a(5) / 2);
            this.f13427d = new LayerDrawable(new Drawable[]{gradientDrawable});
        }
        if (this.f13428e == null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-7829368);
            gradientDrawable2.setSize(m55321a(5), m55321a(5));
            gradientDrawable2.setCornerRadius(m55321a(5) / 2);
            this.f13428e = new LayerDrawable(new Drawable[]{gradientDrawable2});
        }
        this.f13430g = obtainStyledAttributes.getDimensionPixelSize(C4623R.styleable.RecyclerViewBannerBase_indicatorSpace, m55321a(4));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C4623R.styleable.RecyclerViewBannerBase_indicatorMarginLeft, m55321a(16));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C4623R.styleable.RecyclerViewBannerBase_indicatorMarginRight, m55321a(0));
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(C4623R.styleable.RecyclerViewBannerBase_indicatorMarginBottom, m55321a(11));
        int i2 = obtainStyledAttributes.getInt(C4623R.styleable.RecyclerViewBannerBase_indicatorGravity, 0);
        int i3 = i2 == 0 ? GravityCompat.START : i2 == 2 ? GravityCompat.END : 17;
        int i4 = obtainStyledAttributes.getInt(C4623R.styleable.RecyclerViewBannerBase_orientation, 0);
        if (i4 == 0 || i4 != 1) {
            i = 0;
        }
        obtainStyledAttributes.recycle();
        this.f13431h = new RecyclerView(context);
        new PagerSnapHelper().attachToRecyclerView(this.f13431h);
        this.f13433j = m55320a(context, i);
        this.f13431h.setLayoutManager(this.f13433j);
        this.f13431h.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.example.library.banner.RecyclerViewBannerBase.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i5, int i6) {
                RecyclerViewBannerBase.this.m55316a(recyclerView, i5, i6);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i5) {
                RecyclerViewBannerBase.this.m55317a(recyclerView, i5);
            }
        });
        addView(this.f13431h, new FrameLayout.LayoutParams(-1, -1));
        this.f13426c = new RecyclerView(context);
        this.f13426c.setLayoutManager(new LinearLayoutManager(context, i, false));
        this.f13429f = new IndicatorAdapter();
        this.f13426c.setAdapter(this.f13429f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = i3 | 80;
        layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize2, dimensionPixelSize3);
        addView(this.f13426c, layoutParams);
        if (!this.f13425b) {
            this.f13426c.setVisibility(8);
        }
    }

    public void setIndicatorInterval(int i) {
        this.f13424a = i;
    }

    protected synchronized void setPlaying(boolean z) {
        if (this.f13439p && this.f13435l) {
            if (!this.f13438o && z) {
                this.f13441r.sendEmptyMessageDelayed(this.f13434k, this.f13424a);
                this.f13438o = true;
            } else if (this.f13438o && !z) {
                this.f13441r.removeMessages(this.f13434k);
                this.f13438o = false;
            }
        }
    }

    public void setAutoPlaying(boolean z) {
        this.f13439p = z;
        setPlaying(this.f13439p);
    }

    /* renamed from: a */
    public boolean m55322a() {
        return this.f13438o;
    }

    public void setShowIndicator(boolean z) {
        this.f13425b = z;
        this.f13426c.setVisibility(z ? 0 : 8);
    }

    /* renamed from: a */
    public void m55314a(@AbstractC0208af List<String> list, AbstractC4636a aVar) {
        if (m55313a(list, this.f13440q)) {
            this.f13435l = false;
            setVisibility(0);
            setPlaying(false);
            this.f13432i = m55318a(getContext(), list, aVar);
            this.f13431h.setAdapter(this.f13432i);
            this.f13440q = list;
            this.f13436m = this.f13440q.size();
            if (this.f13436m > 1) {
                this.f13426c.setVisibility(0);
                this.f13437n = this.f13436m * 10000;
                this.f13431h.scrollToPosition(this.f13437n);
                this.f13429f.notifyDataSetChanged();
                setPlaying(true);
            } else {
                this.f13426c.setVisibility(8);
                this.f13437n = 0;
            }
            this.f13435l = true;
        }
        if (!this.f13425b) {
            this.f13426c.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m55315a(@AbstractC0208af List<String> list) {
        m55314a(list, (AbstractC4636a) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setPlaying(false);
        } else if (action == 1 || action == 3) {
            setPlaying(true);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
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
        int f13444a = 0;

        protected IndicatorAdapter() {
        }

        /* renamed from: a */
        public void m55310a(int i) {
            this.f13444a = i;
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ImageView imageView = new ImageView(RecyclerViewBannerBase.this.getContext());
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
            layoutParams.setMargins(RecyclerViewBannerBase.this.f13430g, RecyclerViewBannerBase.this.f13430g, RecyclerViewBannerBase.this.f13430g, RecyclerViewBannerBase.this.f13430g);
            imageView.setLayoutParams(layoutParams);
            return new RecyclerView.ViewHolder(imageView) { // from class: com.example.library.banner.RecyclerViewBannerBase.IndicatorAdapter.1
            };
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ((ImageView) viewHolder.itemView).setImageDrawable(this.f13444a == i ? RecyclerViewBannerBase.this.f13427d : RecyclerViewBannerBase.this.f13428e);
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return RecyclerViewBannerBase.this.f13436m;
        }
    }

    /* renamed from: b */
    protected synchronized void m55312b() {
        if (this.f13425b && this.f13436m > 1) {
            this.f13429f.m55310a(this.f13437n % this.f13436m);
            this.f13429f.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    protected int m55321a(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: b */
    protected int m55311b(@AbstractC0239m int i) {
        return ContextCompat.getColor(getContext(), i);
    }

    /* renamed from: a */
    protected boolean m55313a(List<String> list, List<String> list2) {
        if (list2 == null || list2.isEmpty() || list.size() != list2.size()) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            if (TextUtils.isEmpty(list.get(i)) || !list.get(i).equals(list2.get(i))) {
                return true;
            }
        }
        return false;
    }
}
