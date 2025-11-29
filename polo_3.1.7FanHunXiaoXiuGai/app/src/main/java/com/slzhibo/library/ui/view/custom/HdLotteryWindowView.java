package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView */
/* loaded from: classes2.dex */
public class HdLotteryWindowView extends RelativeLayout {

    /* renamed from: b */
    public Context f6005b;

    /* renamed from: c */
    public TextView f6006c;

    /* renamed from: d */
    public TextView f6007d;

    /* renamed from: e */
    public Disposable f6008e;

    /* renamed from: f */
    public Disposable f6009f;

    /* renamed from: g */
    public long f6010g;

    /* renamed from: h */
    public TopBannerUtils.AbstractC2878d f6011h;

    /* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView$a */
    /* loaded from: classes2.dex */
    public class C2300a implements Action {
        public C2300a(HdLotteryWindowView hdLotteryWindowView) {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView$b */
    /* loaded from: classes2.dex */
    public class C2301b implements Consumer<Long> {
        public C2301b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            HdLotteryWindowView.this.f6006c.setText(C5991i.m1478d(HdLotteryWindowView.this.f6010g - l.longValue()));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView$c */
    /* loaded from: classes2.dex */
    public class C2302c implements Consumer<AbstractC6273c> {
        public C2302c(HdLotteryWindowView hdLotteryWindowView) {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.HdLotteryWindowView$d */
    /* loaded from: classes2.dex */
    public class C2303d implements Consumer<Long> {
        public C2303d() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (HdLotteryWindowView.this.f6009f != null && HdLotteryWindowView.this.f6011h != null) {
                HdLotteryWindowView.this.f6011h.mo14168a(HdLotteryWindowView.this);
            }
        }
    }

    public HdLotteryWindowView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m16505e() {
        if (this.f6010g > 0) {
            m16514a();
            this.f6008e = Flowable.m577a(0L, this.f6010g + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2302c(this)).m570a(new C2301b()).m571a(new C2300a(this)).m553d();
        }
    }

    /* renamed from: f */
    public final void m16504f() {
        this.f6009f = Observable.m477e(30L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2303d());
    }

    /* renamed from: g */
    public final void m16503g() {
        Disposable bVar = this.f6009f;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6009f.dispose();
            this.f6009f = null;
        }
    }

    public void setOnHdLotteryCallback(TopBannerUtils.AbstractC2878d dVar) {
        this.f6011h = dVar;
    }

    public HdLotteryWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6010g = 0L;
        this.f6005b = context;
        m16511b();
    }

    /* renamed from: a */
    public void m16512a(boolean z, long j) {
        m16503g();
        setVisibility(0);
        this.f6010g = j;
        this.f6007d.setText(z ? R$string.fq_hd_gift_lottery : R$string.fq_hd_gift_password);
        m16505e();
    }

    /* renamed from: b */
    public final void m16511b() {
        RelativeLayout.inflate(this.f6005b, R$layout.fq_layout_hd_window_view, this);
        this.f6006c = (TextView) findViewById(R$id.tv_lottery_time);
        this.f6007d = (TextView) findViewById(R$id.tv_lottery_type);
    }

    /* renamed from: c */
    public void m16509c() {
        m16514a();
        this.f6010g = 0L;
        this.f6006c.setText(R$string.fq_hd_gift_lottery_open_tips);
        this.f6007d.setText(R$string.fq_hd_gift_lottery_result);
        m16504f();
    }

    /* renamed from: d */
    public void m16507d() {
        setVisibility(4);
        m16514a();
        m16503g();
        this.f6010g = 0L;
        this.f6006c.setText("");
    }

    /* renamed from: a */
    public void m16514a() {
        Disposable bVar = this.f6008e;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6008e.dispose();
        }
    }
}
