package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.blankj.utilcode.util.ScreenUtils;
import p067e.slzhibo.library.ui.interfaces.OnLYDeviceCallback;
import p067e.slzhibo.library.utils.C5970b0;
import io1.reactivex.Flowable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.p507y.CompositeDisposable;
import io1.reactivex.p507y.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView */
/* loaded from: classes2.dex */
public class LYControlWindowView extends RelativeLayout {

    /* renamed from: b */
    public int f6022b;

    /* renamed from: c */
    public int f6023c;

    /* renamed from: d */
    public Context f6024d;

    /* renamed from: e */
    public TextView f6025e;

    /* renamed from: f */
    public TextView f6026f;

    /* renamed from: g */
    public TextView f6027g;

    /* renamed from: h */
    public TextView f6028h;

    /* renamed from: i */
    public TextView f6029i;

    /* renamed from: j */
    public List<LYModelDataEntity.Data> f6030j;

    /* renamed from: k */
    public String f6031k;

    /* renamed from: l */
    public Disposable f6032l;

    /* renamed from: m */
    public long f6033m;

    /* renamed from: n */
    public OnLYDeviceCallback f6034n;

    /* renamed from: o */
    public CompositeDisposable f6035o;

    /* renamed from: p */
    public float f6036p;

    /* renamed from: q */
    public float f6037q;

    /* renamed from: r */
    public float f6038r;

    /* renamed from: s */
    public float f6039s;

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$a */
    /* loaded from: classes2.dex */
    public class C2306a implements Action {
        public C2306a() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            LYControlWindowView.this.f6028h.setEnabled(true);
            LYControlWindowView.this.f6028h.setText(R$string.fq_ly_free_mode_send_start);
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.mo4247c();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$b */
    /* loaded from: classes2.dex */
    public class C2307b implements Consumer<Long> {
        public C2307b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            LYControlWindowView.this.f6028h.setText(LYControlWindowView.this.f6024d.getString(R$string.fq_ly_free_mode_send, String.valueOf(LYControlWindowView.this.f6033m - l.longValue())));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$c */
    /* loaded from: classes2.dex */
    public class C2308c implements Consumer<AbstractC6273c> {
        public C2308c() {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
            LYControlWindowView.this.f6028h.setEnabled(false);
            LYControlWindowView.this.f6028h.setText(LYControlWindowView.this.f6024d.getString(R$string.fq_ly_free_mode_send, String.valueOf(LYControlWindowView.this.f6033m)));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2309d implements View.OnClickListener {
        public View$OnClickListenerC2309d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.mo4249a(0, LYControlWindowView.this.m16491a(0));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2310e implements View.OnClickListener {
        public View$OnClickListenerC2310e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.mo4249a(1, LYControlWindowView.this.m16491a(1));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2311f implements View.OnClickListener {
        public View$OnClickListenerC2311f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.mo4249a(2, LYControlWindowView.this.m16491a(2));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2312g implements View.OnClickListener {
        public View$OnClickListenerC2312g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.mo4249a(5, null);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2313h implements View.OnClickListener {
        public View$OnClickListenerC2313h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.setVisibility(4);
                LYControlWindowView.this.f6034n.mo4249a(-2, null);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2314i implements View.OnClickListener {
        public View$OnClickListenerC2314i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.setVisibility(4);
                LYControlWindowView.this.f6034n.mo4248b();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2315j implements View.OnClickListener {
        public View$OnClickListenerC2315j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYControlWindowView.this.setVisibility(4);
            if (LYControlWindowView.this.f6034n != null) {
                LYControlWindowView.this.f6034n.onClose();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$k */
    /* loaded from: classes2.dex */
    public class C2316k extends SimpleRxObserver<LYModelDataEntity> {
        public C2316k(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LYModelDataEntity lYModelDataEntity) {
            LYControlWindowView.this.f6030j = lYModelDataEntity.modelData;
            LYControlWindowView.this.f6025e.setText(LYControlWindowView.this.m16482b(0));
            LYControlWindowView.this.f6026f.setText(LYControlWindowView.this.m16482b(1));
            LYControlWindowView.this.f6027g.setText(LYControlWindowView.this.m16482b(2));
            if (LYControlWindowView.this.f6030j == null) {
                LYControlWindowView.this.f6025e.setVisibility(8);
                LYControlWindowView.this.f6026f.setVisibility(8);
                LYControlWindowView.this.f6027g.setVisibility(8);
            } else if (LYControlWindowView.this.f6030j.size() >= 3) {
                LYControlWindowView.this.f6025e.setVisibility(0);
                LYControlWindowView.this.f6026f.setVisibility(0);
                LYControlWindowView.this.f6027g.setVisibility(0);
            } else if (LYControlWindowView.this.f6030j.size() >= 2) {
                LYControlWindowView.this.f6025e.setVisibility(0);
                LYControlWindowView.this.f6026f.setVisibility(0);
                LYControlWindowView.this.f6027g.setVisibility(8);
            } else if (LYControlWindowView.this.f6030j.size() >= 1) {
                LYControlWindowView.this.f6025e.setVisibility(0);
                LYControlWindowView.this.f6026f.setVisibility(8);
                LYControlWindowView.this.f6027g.setVisibility(8);
            } else {
                LYControlWindowView.this.f6025e.setVisibility(8);
                LYControlWindowView.this.f6026f.setVisibility(8);
                LYControlWindowView.this.f6027g.setVisibility(8);
            }
            LYControlWindowView.this.f6029i.setVisibility(0);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            LYControlWindowView.this.m16485a(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYControlWindowView$l */
    /* loaded from: classes2.dex */
    public class C2317l extends ServerResultFunction<LYModelDataEntity> {
        public C2317l(LYControlWindowView lYControlWindowView) {
        }
    }

    public LYControlWindowView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = false;
        if (!(action == 0 || action == 1 || action != 2)) {
            int i = y - this.f6023c;
            if (Math.abs(x - this.f6022b) > 5 || Math.abs(i) > 5) {
                z = true;
            }
        }
        this.f6022b = x;
        this.f6023c = y;
        return z;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f6036p = ScreenUtils.m10231b() - i2;
        this.f6037q = 0.0f;
        this.f6039s = 0.0f;
        this.f6038r = ScreenUtils.m10232a() - i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r5 != 3) goto L_0x0087;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int i = x - this.f6022b;
                    int i2 = y - this.f6023c;
                    float y2 = getY();
                    float f = this.f6036p;
                    if (y2 < f || i2 <= 0) {
                        float y3 = getY();
                        float f2 = this.f6037q;
                        if (y3 > f2 || i2 >= 0) {
                            setY(getY() + i2);
                        } else {
                            setY(f2);
                        }
                    } else {
                        setY(f);
                    }
                    float x2 = getX();
                    float f3 = this.f6038r;
                    if (x2 < f3 || i <= 0) {
                        float x3 = getX();
                        float f4 = this.f6039s;
                        if (x3 > f4 || i >= 0) {
                            setX(getX() + i);
                        } else {
                            setX(f4);
                        }
                    } else {
                        setX(f3);
                    }
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f6022b = x;
            this.f6023c = y;
        }
        return true;
    }

    public void setCallback(OnLYDeviceCallback fVar) {
        this.f6034n = fVar;
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m16479c() {
        setVisibility(4);
        m16492a();
        List<LYModelDataEntity.Data> list = this.f6030j;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: d */
    public final void m16477d() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.f6031k)).m484c(new C2317l(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2316k(this.f6024d));
    }

    /* renamed from: e */
    public void m16475e() {
        if (this.f6033m > 0) {
            m16483b();
            this.f6032l = Flowable.m577a(0L, this.f6033m + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2308c()).m570a(new C2307b()).m571a(new C2306a()).m553d();
            m16485a(this.f6032l);
        }
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6033m = 300L;
        m16490a(context);
    }

    /* renamed from: b */
    public final String m16482b(int i) {
        LYModelDataEntity.Data a = m16491a(i);
        if (a != null) {
            return C5970b0.m1622a(a.name, 4);
        }
        if (i == 0) {
            return this.f6024d.getString(R$string.fq_ly_mode_1);
        }
        if (i == 1) {
            return this.f6024d.getString(R$string.fq_ly_mode_2);
        }
        if (i != 2) {
            return this.f6024d.getString(R$string.fq_ly_mode_1);
        }
        return this.f6024d.getString(R$string.fq_ly_mode_3);
    }

    /* renamed from: a */
    public final void m16490a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_ly_telecontrol_window_view, this);
        this.f6024d = context;
        this.f6025e = (TextView) findViewById(R$id.tv_window_model_1);
        this.f6026f = (TextView) findViewById(R$id.tv_window_model_2);
        this.f6027g = (TextView) findViewById(R$id.tv_window_model_3);
        this.f6029i = (TextView) findViewById(R$id.tv_window_model_custom);
        this.f6028h = (TextView) findViewById(R$id.tv_free_model_send);
        this.f6035o = new CompositeDisposable();
        this.f6025e.setOnClickListener(new View$OnClickListenerC2309d());
        this.f6026f.setOnClickListener(new View$OnClickListenerC2310e());
        this.f6027g.setOnClickListener(new View$OnClickListenerC2311f());
        this.f6028h.setOnClickListener(new View$OnClickListenerC2312g());
        this.f6029i.setOnClickListener(new View$OnClickListenerC2313h());
        findViewById(R$id.iv_show_model_dialog).setOnClickListener(new View$OnClickListenerC2314i());
        findViewById(R$id.iv_close).setOnClickListener(new View$OnClickListenerC2315j());
    }

    /* renamed from: b */
    public final void m16483b() {
        Disposable bVar = this.f6032l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6032l.dispose();
        }
    }

    /* renamed from: a */
    public void m16484a(String str) {
        this.f6031k = str;
        m16477d();
    }

    /* renamed from: a */
    public final LYModelDataEntity.Data m16491a(int i) {
        List<LYModelDataEntity.Data> list = this.f6030j;
        if (list != null && !list.isEmpty()) {
            try {
                return this.f6030j.get(i);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m16492a() {
        CompositeDisposable aVar = this.f6035o;
        if (aVar != null) {
            aVar.m449a();
        }
    }

    /* renamed from: a */
    public final void m16485a(Disposable bVar) {
        CompositeDisposable aVar = this.f6035o;
        if (aVar != null) {
            aVar.mo446b(bVar);
        }
    }
}
