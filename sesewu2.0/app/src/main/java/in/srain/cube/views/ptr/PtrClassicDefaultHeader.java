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
import com.qq.ssw6.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import tencent.p485or.C4210f;
import tencent.p485or.PtrUIHandler;
import tencent.p547qr.PtrIndicator;

/* loaded from: classes.dex */
public class PtrClassicDefaultHeader extends FrameLayout implements PtrUIHandler {

    /* renamed from: l */
    public static SimpleDateFormat f4871l = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: b */
    public RotateAnimation f4873b;

    /* renamed from: c */
    public RotateAnimation f4874c;

    /* renamed from: d */
    public TextView f4875d;

    /* renamed from: e */
    public View f4876e;

    /* renamed from: f */
    public View f4877f;

    /* renamed from: h */
    public TextView f4879h;

    /* renamed from: i */
    public String f4880i;

    /* renamed from: j */
    public boolean f4881j;

    /* renamed from: a */
    public int f4872a = 150;

    /* renamed from: g */
    public long f4878g = -1;

    /* renamed from: k */
    public RunnableC0782b f4882k = new RunnableC0782b(null);

    /* renamed from: in.srain.cube.views.ptr.PtrClassicDefaultHeader$b */
    /* loaded from: classes.dex */
    public class RunnableC0782b implements Runnable {

        /* renamed from: a */
        public boolean f4883a = false;

        public RunnableC0782b(C0781a aVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            PtrClassicDefaultHeader ptrClassicDefaultHeader = PtrClassicDefaultHeader.this;
            SimpleDateFormat simpleDateFormat = PtrClassicDefaultHeader.f4871l;
            ptrClassicDefaultHeader.m9999i();
            if (this.f4883a) {
                PtrClassicDefaultHeader.this.postDelayed(this, 1000L);
            }
        }
    }

    public PtrClassicDefaultHeader(Context context) {
        super(context);
        m10000h(null);
    }

    private String getLastUpdateTime() {
        if (this.f4878g == -1 && !TextUtils.isEmpty(this.f4880i)) {
            this.f4878g = getContext().getSharedPreferences("cube_ptr_classic_last_update", 0).getLong(this.f4880i, -1L);
        }
        if (this.f4878g == -1) {
            return null;
        }
        long time = new Date().getTime() - this.f4878g;
        int i = (int) (time / 1000);
        if (time < 0 || i <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getContext().getString(R.string.cube_ptr_last_update));
        if (i < 60) {
            sb.append(i + getContext().getString(R.string.cube_ptr_seconds_ago));
        } else {
            int i2 = i / 60;
            if (i2 > 60) {
                int i3 = i2 / 60;
                if (i3 > 24) {
                    sb.append(f4871l.format(new Date(this.f4878g)));
                } else {
                    sb.append(i3 + getContext().getString(R.string.cube_ptr_hours_ago));
                }
            } else {
                sb.append(i2 + getContext().getString(R.string.cube_ptr_minutes_ago));
            }
        }
        return sb.toString();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: a */
    public void mo5284a(PtrFrameLayout ptrFrameLayout) {
        m10001g();
        this.f4877f.setVisibility(4);
        this.f4875d.setVisibility(0);
        this.f4875d.setText(getResources().getString(R.string.cube_ptr_refresh_complete));
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("cube_ptr_classic_last_update", 0);
        if (!TextUtils.isEmpty(this.f4880i)) {
            this.f4878g = new Date().getTime();
            sharedPreferences.edit().putLong(this.f4880i, this.f4878g).commit();
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: b */
    public void mo5283b(PtrFrameLayout ptrFrameLayout) {
        m10001g();
        this.f4877f.setVisibility(4);
        this.f4881j = true;
        m9999i();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: c */
    public void mo5282c(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator aVar) {
        int offsetToRefresh = ptrFrameLayout.getOffsetToRefresh();
        int i = aVar.f18419e;
        int i2 = aVar.f18420f;
        if (i >= offsetToRefresh || i2 < offsetToRefresh) {
            if (i > offsetToRefresh && i2 <= offsetToRefresh && z && b == 2) {
                if (!ptrFrameLayout.f4894i) {
                    this.f4875d.setVisibility(0);
                    this.f4875d.setText(R.string.cube_ptr_release_to_refresh);
                }
                View view = this.f4876e;
                if (view != null) {
                    view.clearAnimation();
                    this.f4876e.startAnimation(this.f4873b);
                }
            }
        } else if (z && b == 2) {
            this.f4875d.setVisibility(0);
            if (ptrFrameLayout.f4894i) {
                this.f4875d.setText(getResources().getString(R.string.cube_ptr_pull_down_to_refresh));
            } else {
                this.f4875d.setText(getResources().getString(R.string.cube_ptr_pull_down));
            }
            View view2 = this.f4876e;
            if (view2 != null) {
                view2.clearAnimation();
                this.f4876e.startAnimation(this.f4874c);
            }
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: d */
    public void mo5281d(PtrFrameLayout ptrFrameLayout) {
        this.f4881j = true;
        m9999i();
        RunnableC0782b bVar = this.f4882k;
        if (!TextUtils.isEmpty(PtrClassicDefaultHeader.this.f4880i)) {
            bVar.f4883a = true;
            bVar.run();
        }
        this.f4877f.setVisibility(4);
        this.f4876e.setVisibility(0);
        this.f4875d.setVisibility(0);
        if (ptrFrameLayout.f4894i) {
            this.f4875d.setText(getResources().getString(R.string.cube_ptr_pull_down_to_refresh));
        } else {
            this.f4875d.setText(getResources().getString(R.string.cube_ptr_pull_down));
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: e */
    public void mo5280e(PtrFrameLayout ptrFrameLayout) {
        this.f4881j = false;
        m10001g();
        this.f4877f.setVisibility(0);
        this.f4875d.setVisibility(0);
        this.f4875d.setText(R.string.cube_ptr_refreshing);
        m9999i();
        RunnableC0782b bVar = this.f4882k;
        bVar.f4883a = false;
        PtrClassicDefaultHeader.this.removeCallbacks(bVar);
    }

    /* renamed from: f */
    public final void m10002f() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f4873b = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f4873b.setDuration(this.f4872a);
        this.f4873b.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f4874c = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f4874c.setDuration(this.f4872a);
        this.f4874c.setFillAfter(true);
    }

    /* renamed from: g */
    public final void m10001g() {
        this.f4876e.clearAnimation();
        this.f4876e.setVisibility(4);
    }

    /* renamed from: h */
    public void m10000h(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4210f.f16596a, 0, 0);
        if (obtainStyledAttributes != null) {
            this.f4872a = obtainStyledAttributes.getInt(0, this.f4872a);
        }
        m10002f();
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.cube_ptr_classic_default_header, this);
        this.f4876e = inflate.findViewById(R.id.ptr_classic_header_rotate_view);
        this.f4875d = (TextView) inflate.findViewById(R.id.ptr_classic_header_rotate_view_header_title);
        this.f4879h = (TextView) inflate.findViewById(R.id.ptr_classic_header_rotate_view_header_last_update);
        this.f4877f = inflate.findViewById(R.id.ptr_classic_header_rotate_view_progressbar);
        m10001g();
        this.f4877f.setVisibility(4);
    }

    /* renamed from: i */
    public final void m9999i() {
        if (TextUtils.isEmpty(this.f4880i) || !this.f4881j) {
            this.f4879h.setVisibility(8);
            return;
        }
        String lastUpdateTime = getLastUpdateTime();
        if (TextUtils.isEmpty(lastUpdateTime)) {
            this.f4879h.setVisibility(8);
            return;
        }
        this.f4879h.setVisibility(0);
        this.f4879h.setText(lastUpdateTime);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC0782b bVar = this.f4882k;
        if (bVar != null) {
            bVar.f4883a = false;
            PtrClassicDefaultHeader.this.removeCallbacks(bVar);
        }
    }

    public void setLastUpdateTimeKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4880i = str;
        }
    }

    public void setLastUpdateTimeRelateObject(Object obj) {
        setLastUpdateTimeKey(obj.getClass().getName());
    }

    public void setRotateAniTime(int i) {
        if (i != this.f4872a && i != 0) {
            this.f4872a = i;
            m10002f();
        }
    }

    public PtrClassicDefaultHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m10000h(attributeSet);
    }

    public PtrClassicDefaultHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m10000h(attributeSet);
    }
}
