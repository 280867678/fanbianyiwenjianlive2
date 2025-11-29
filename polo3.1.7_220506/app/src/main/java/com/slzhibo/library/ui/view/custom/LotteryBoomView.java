package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$anim;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.interfaces.OnLotteryBoomCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleAnimationListener;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.Flowable;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.LotteryBoomView */
/* loaded from: classes2.dex */
public class LotteryBoomView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f6278b;

    /* renamed from: c */
    public TextView f6279c;

    /* renamed from: d */
    public TextView f6280d;

    /* renamed from: e */
    public Disposable f6281e;

    /* renamed from: f */
    public long f6282f = 10;

    /* renamed from: g */
    public boolean f6283g = true;

    /* renamed from: h */
    public OnLotteryBoomCallback f6284h;

    /* renamed from: com.slzhibo.library.ui.view.custom.LotteryBoomView$a */
    /* loaded from: classes2.dex */
    public class C2369a implements Action {

        /* renamed from: com.slzhibo.library.ui.view.custom.LotteryBoomView$a$a */
        /* loaded from: classes2.dex */
        public class C2370a extends SimpleAnimationListener {
            public C2370a() {
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimationListener, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                LotteryBoomView.this.setVisibility(4);
            }
        }

        public C2369a() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            LotteryBoomView.this.f6283g = true;
            if (LotteryBoomView.this.getVisibility() == 0) {
                Animation loadAnimation = AnimationUtils.loadAnimation(LotteryBoomView.this.getContext(), R$anim.anim_jump_boom_out);
                LotteryBoomView.this.startAnimation(loadAnimation);
                loadAnimation.setAnimationListener(new C2370a());
            }
            if (LotteryBoomView.this.f6284h != null) {
                LotteryBoomView.this.f6284h.mo4275a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LotteryBoomView$b */
    /* loaded from: classes2.dex */
    public class C2371b implements Consumer<Long> {
        public C2371b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            LotteryBoomView lotteryBoomView = LotteryBoomView.this;
            lotteryBoomView.setCountDownText(lotteryBoomView.f6282f - l.longValue());
        }
    }

    public LotteryBoomView(Context context) {
        super(context);
        m16194a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownText(long j) {
        this.f6279c.setText(C5991i.m1475e(j));
    }

    public OnLotteryBoomCallback getOnLotteryBoomCallback() {
        return this.f6284h;
    }

    public void setOnLotteryBoomCallback(OnLotteryBoomCallback iVar) {
        this.f6284h = iVar;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0 && this.f6283g) {
            this.f6283g = false;
            startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.anim_jump_boom_in));
        }
        super.setVisibility(i);
    }

    /* renamed from: b */
    public void m16189b() {
        m16195a();
        setCountDownText(this.f6282f);
        this.f6281e = Flowable.m577a(0L, this.f6282f + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m570a(new C2371b()).m571a(new C2369a()).m553d();
    }

    /* renamed from: a */
    public final void m16194a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_lottery_boom_view, this);
        this.f6278b = (ImageView) findViewById(R$id.iv_boom_icon);
        TextView textView = (TextView) findViewById(R$id.tv_boom_name);
        this.f6279c = (TextView) findViewById(R$id.tv_countdown);
        this.f6280d = (TextView) findViewById(R$id.tv_boom_num);
    }

    public LotteryBoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16194a(context);
    }

    /* renamed from: a */
    public void m16193a(LotteryBoomDetailEntity lotteryBoomDetailEntity) {
        if (lotteryBoomDetailEntity != null) {
            this.f6282f = NumberUtils.string2long(String.valueOf(lotteryBoomDetailEntity.boomRemainTime), 180L) + 1;
            GlideUtils.loadImage(getContext(), this.f6278b, lotteryBoomDetailEntity.boomPropUrl);
            this.f6280d.setText(lotteryBoomDetailEntity.getBoomMultipleStr());
        }
    }

    /* renamed from: a */
    public void m16195a() {
        Disposable bVar = this.f6281e;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6281e.dispose();
        }
    }
}
