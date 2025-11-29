package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.DrawableRes;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.custom.luckpan.ArcProgress;
import com.slzhibo.library.utils.GlideUtils;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.p325d.OnLotteryBoomCallback;
import io1.reactivex.Flowable;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.custom.ComponentsView */
/* loaded from: classes2.dex */
public class ComponentsView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f5931b;

    /* renamed from: c */
    public ImageView f5932c;

    /* renamed from: d */
    public TextView f5933d;

    /* renamed from: e */
    public ArcProgress f5934e;

    /* renamed from: f */
    public RelativeLayout f5935f;

    /* renamed from: g */
    public Disposable f5936g;

    /* renamed from: h */
    public OnLotteryBoomCallback f5937h;

    /* renamed from: i */
    public int f5938i;

    /* renamed from: j */
    public boolean f5939j;

    /* renamed from: com.slzhibo.library.ui.view.custom.ComponentsView$a */
    /* loaded from: classes2.dex */
    public class C2289a implements Action {
        public C2289a() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            ComponentsView.this.f5939j = false;
            ComponentsView.this.f5938i = -1;
            ComponentsView.this.f5935f.setVisibility(4);
            ComponentsView.this.f5931b.setVisibility(0);
            if (ComponentsView.this.f5937h != null) {
                ComponentsView.this.f5937h.mo4275a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.ComponentsView$b */
    /* loaded from: classes2.dex */
    public class C2290b implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ int f5941b;

        public C2290b(int i) {
            this.f5941b = i;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            ComponentsView.this.f5934e.setProgress((float) (this.f5941b - l.longValue()));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.ComponentsView$c */
    /* loaded from: classes2.dex */
    public class C2291c implements Consumer<AbstractC6273c> {
        public C2291c() {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
            ComponentsView.this.f5939j = true;
        }
    }

    public ComponentsView(Context context) {
        this(context, null);
    }

    public OnLotteryBoomCallback getOnLotteryBoomCallback() {
        return this.f5937h;
    }

    public void setOnLotteryBoomEndCallback(OnLotteryBoomCallback iVar) {
        this.f5937h = iVar;
    }

    public ComponentsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public boolean m16596b() {
        return this.f5938i == 20;
    }

    /* renamed from: c */
    public void m16593c() {
        this.f5935f.setVisibility(4);
        this.f5931b.setVisibility(0);
        m16591d();
    }

    /* renamed from: d */
    public void m16591d() {
        Disposable bVar = this.f5936g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f5939j = false;
            this.f5938i = -1;
            this.f5936g.dispose();
        }
    }

    public ComponentsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5938i = -1;
        m16602a(context);
    }

    /* renamed from: b */
    public final void m16595b(int i) {
        this.f5936g = Flowable.m577a(0L, i + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2291c()).m570a(new C2290b(i)).m571a(new C2289a()).m553d();
    }

    /* renamed from: a */
    public final void m16602a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_components_view, this);
        this.f5932c = (ImageView) findViewById(R$id.fq_gift_icon);
        this.f5931b = (ImageView) findViewById(R$id.iv_cover);
        this.f5934e = (ArcProgress) findViewById(R$id.fq_arc_downcount);
        this.f5933d = (TextView) findViewById(R$id.tv_gift_boomMultiple);
        this.f5935f = (RelativeLayout) findViewById(R$id.rl_boom_bg);
    }

    /* renamed from: a */
    public void m16603a(@DrawableRes int i) {
        this.f5931b.setImageResource(i);
    }

    /* renamed from: a */
    public void m16598a(String str) {
        GlideUtils.loadAvatar(getContext(), this.f5931b, GlideUtils.formatDownUrl(str), R$drawable.fq_ic_live_game_placeholder);
    }

    /* renamed from: a */
    public void m16597a(String str, int i, int i2, int i3, int i4) {
        this.f5935f.setVisibility(0);
        this.f5931b.setVisibility(4);
        m16591d();
        GlideUtils.loadImage(getContext(), this.f5932c, str);
        TextView textView = this.f5933d;
        textView.setText("x" + i);
        this.f5938i = i4;
        this.f5934e.setMax(i3);
        this.f5934e.setProgress((float) i2);
        m16595b(i2);
    }

    /* renamed from: a */
    public boolean m16604a() {
        return this.f5939j;
    }
}
