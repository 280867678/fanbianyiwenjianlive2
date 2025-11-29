package in.srain.cube.views.ptr;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import in.srain.cube.views.ptr.indicator.PtrIndicator;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes2.dex */
public class PtrClassicDefaultHeader extends FrameLayout implements PtrUIHandler {

    /* renamed from: a */
    public static SimpleDateFormat f35340a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: c */
    public RotateAnimation f35342c;

    /* renamed from: d */
    public RotateAnimation f35343d;

    /* renamed from: e */
    public TextView f35344e;

    /* renamed from: f */
    public View f35345f;

    /* renamed from: g */
    public View f35346g;

    /* renamed from: i */
    public TextView f35348i;

    /* renamed from: j */
    public String f35349j;

    /* renamed from: k */
    public boolean f35350k;

    /* renamed from: b */
    public int f35341b = 150;

    /* renamed from: h */
    public long f35347h = -1;

    /* renamed from: l */
    public LastUpdateTimeUpdater f35351l = new LastUpdateTimeUpdater();

    /* loaded from: classes2.dex */
    private class LastUpdateTimeUpdater implements Runnable {

        /* renamed from: a */
        public boolean f35352a;

        public LastUpdateTimeUpdater() {
            this.f35352a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            PtrClassicDefaultHeader.this.m5935d();
            if (this.f35352a) {
                PtrClassicDefaultHeader.this.postDelayed(this, 1000L);
            }
        }

        /* renamed from: a */
        public final void m5932a() {
            if (!TextUtils.isEmpty(PtrClassicDefaultHeader.this.f35349j)) {
                this.f35352a = true;
                run();
            }
        }

        /* renamed from: b */
        public final void m5930b() {
            this.f35352a = false;
            PtrClassicDefaultHeader.this.removeCallbacks(this);
        }
    }

    public PtrClassicDefaultHeader(Context context) {
        super(context);
        m5940a((AttributeSet) null);
    }

    private String getLastUpdateTime() {
        if (this.f35347h == -1 && !TextUtils.isEmpty(this.f35349j)) {
            this.f35347h = getContext().getSharedPreferences("cube_ptr_classic_last_update", 0).getLong(this.f35349j, -1L);
        }
        if (this.f35347h == -1) {
            return null;
        }
        long time = new Date().getTime() - this.f35347h;
        int i = (int) (time / 1000);
        if (time < 0 || i <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getContext().getString(C5142R.string.cube_ptr_last_update));
        if (i < 60) {
            sb.append(i + getContext().getString(C5142R.string.cube_ptr_seconds_ago));
        } else {
            int i2 = i / 60;
            if (i2 > 60) {
                int i3 = i2 / 60;
                if (i3 > 24) {
                    sb.append(f35340a.format(new Date(this.f35347h)));
                } else {
                    sb.append(i3 + getContext().getString(C5142R.string.cube_ptr_hours_ago));
                }
            } else {
                sb.append(i2 + getContext().getString(C5142R.string.cube_ptr_minutes_ago));
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public final void m5936c() {
        m5938b();
        this.f35346g.setVisibility(4);
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: d */
    public void mo5812d(PtrFrameLayout ptrFrameLayout) {
        m5936c();
        this.f35350k = true;
        m5935d();
    }

    /* renamed from: e */
    public final void m5934e(PtrFrameLayout ptrFrameLayout) {
        this.f35344e.setVisibility(0);
        if (ptrFrameLayout.m5909e()) {
            this.f35344e.setText(getResources().getString(C5142R.string.cube_ptr_pull_down_to_refresh));
        } else {
            this.f35344e.setText(getResources().getString(C5142R.string.cube_ptr_pull_down));
        }
    }

    /* renamed from: f */
    public final void m5933f(PtrFrameLayout ptrFrameLayout) {
        if (!ptrFrameLayout.m5909e()) {
            this.f35344e.setVisibility(0);
            this.f35344e.setText(C5142R.string.cube_ptr_release_to_refresh);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LastUpdateTimeUpdater lastUpdateTimeUpdater = this.f35351l;
        if (lastUpdateTimeUpdater != null) {
            lastUpdateTimeUpdater.m5930b();
        }
    }

    public void setLastUpdateTimeKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f35349j = str;
        }
    }

    public void setLastUpdateTimeRelateObject(Object obj) {
        setLastUpdateTimeKey(obj.getClass().getName());
    }

    public void setRotateAniTime(int i) {
        if (i != this.f35341b && i != 0) {
            this.f35341b = i;
            m5941a();
        }
    }

    /* renamed from: a */
    public void m5940a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5142R.styleable.PtrClassicHeader, 0, 0);
        if (obtainStyledAttributes != null) {
            this.f35341b = obtainStyledAttributes.getInt(C5142R.styleable.PtrClassicHeader_ptr_rotate_ani_time, this.f35341b);
        }
        m5941a();
        View inflate = LayoutInflater.from(getContext()).inflate(C5142R.C5145layout.cube_ptr_classic_default_header, this);
        this.f35345f = inflate.findViewById(C5142R.C5144id.ptr_classic_header_rotate_view);
        this.f35344e = (TextView) inflate.findViewById(C5142R.C5144id.ptr_classic_header_rotate_view_header_title);
        this.f35348i = (TextView) inflate.findViewById(C5142R.C5144id.ptr_classic_header_rotate_view_header_last_update);
        this.f35346g = inflate.findViewById(C5142R.C5144id.ptr_classic_header_rotate_view_progressbar);
        m5936c();
    }

    /* renamed from: b */
    public final void m5938b() {
        this.f35345f.clearAnimation();
        this.f35345f.setVisibility(4);
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: c */
    public void mo5814c(PtrFrameLayout ptrFrameLayout) {
        this.f35350k = false;
        m5938b();
        this.f35346g.setVisibility(0);
        this.f35344e.setVisibility(0);
        this.f35344e.setText(C5142R.string.cube_ptr_refreshing);
        m5935d();
        this.f35351l.m5930b();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: b */
    public void mo5817b(PtrFrameLayout ptrFrameLayout) {
        this.f35350k = true;
        m5935d();
        this.f35351l.m5932a();
        this.f35346g.setVisibility(4);
        this.f35345f.setVisibility(0);
        this.f35344e.setVisibility(0);
        if (ptrFrameLayout.m5909e()) {
            this.f35344e.setText(getResources().getString(C5142R.string.cube_ptr_pull_down_to_refresh));
        } else {
            this.f35344e.setText(getResources().getString(C5142R.string.cube_ptr_pull_down));
        }
    }

    /* renamed from: d */
    public final void m5935d() {
        if (TextUtils.isEmpty(this.f35349j) || !this.f35350k) {
            this.f35348i.setVisibility(8);
            return;
        }
        String lastUpdateTime = getLastUpdateTime();
        if (TextUtils.isEmpty(lastUpdateTime)) {
            this.f35348i.setVisibility(8);
            return;
        }
        this.f35348i.setVisibility(0);
        this.f35348i.setText(lastUpdateTime);
    }

    public PtrClassicDefaultHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5940a(attributeSet);
    }

    public PtrClassicDefaultHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5940a(attributeSet);
    }

    /* renamed from: a */
    public final void m5941a() {
        this.f35342c = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f35342c.setInterpolator(new LinearInterpolator());
        this.f35342c.setDuration(this.f35341b);
        this.f35342c.setFillAfter(true);
        this.f35343d = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f35343d.setInterpolator(new LinearInterpolator());
        this.f35343d.setDuration(this.f35341b);
        this.f35343d.setFillAfter(true);
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5821a(PtrFrameLayout ptrFrameLayout) {
        m5938b();
        this.f35346g.setVisibility(4);
        this.f35344e.setVisibility(0);
        this.f35344e.setText(getResources().getString(C5142R.string.cube_ptr_refresh_complete));
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("cube_ptr_classic_last_update", 0);
        if (!TextUtils.isEmpty(this.f35349j)) {
            this.f35347h = new Date().getTime();
            sharedPreferences.edit().putLong(this.f35349j, this.f35347h).commit();
        }
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5820a(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator ptrIndicator) {
        int offsetToRefresh = ptrFrameLayout.getOffsetToRefresh();
        int c = ptrIndicator.m5795c();
        int d = ptrIndicator.m5793d();
        if (c >= offsetToRefresh || d < offsetToRefresh) {
            if (c > offsetToRefresh && d <= offsetToRefresh && z && b == 2) {
                m5933f(ptrFrameLayout);
                View view = this.f35345f;
                if (view != null) {
                    view.clearAnimation();
                    this.f35345f.startAnimation(this.f35342c);
                }
            }
        } else if (z && b == 2) {
            m5934e(ptrFrameLayout);
            View view2 = this.f35345f;
            if (view2 != null) {
                view2.clearAnimation();
                this.f35345f.startAnimation(this.f35343d);
            }
        }
    }
}
