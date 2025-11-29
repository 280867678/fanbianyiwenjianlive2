package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.concurrent.TimeUnit;
import p067e.blankj.utilcode.util.ConvertUtils;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView */
/* loaded from: classes2.dex */
public class NobilityOpenDanmuView extends LeftAnimView {

    /* renamed from: i */
    public View f6301i;

    /* renamed from: j */
    public RelativeLayout f6302j;

    /* renamed from: k */
    public TextView f6303k;

    /* renamed from: l */
    public TextView f6304l;

    /* renamed from: m */
    public ImageView f6305m;

    /* renamed from: n */
    public ImageView f6306n;

    /* renamed from: com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView$a */
    /* loaded from: classes2.dex */
    public class C2374a implements Observer<Long> {

        /* renamed from: b */
        public final /* synthetic */ LeftAnimEntity f6307b;

        public C2374a(LeftAnimEntity leftAnimEntity) {
            this.f6307b = leftAnimEntity;
        }

        /* renamed from: a */
        public void onNext(Long l) {
            NobilityOpenDanmuView nobilityOpenDanmuView = NobilityOpenDanmuView.this;
            nobilityOpenDanmuView.f6061d = true;
            nobilityOpenDanmuView.m16169b(nobilityOpenDanmuView.f6301i, this.f6307b.nobilityType);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView$b */
    /* loaded from: classes2.dex */
    public class C2375b implements Animator.AnimatorListener {
        public C2375b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            NobilityOpenDanmuView.this.m16459a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            NobilityOpenDanmuView.this.m16456c();
        }
    }

    public NobilityOpenDanmuView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final long m16176a(int i) {
        switch (i) {
            case 1:
                return 6000L;
            case 2:
                return 10000L;
            case 3:
                return 12000L;
            case 4:
                return 14000L;
            case 5:
                return 16000L;
            case 6:
                return 18000L;
            case 7:
                return 20000L;
            default:
                return 6000L;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: b */
    public void mo16170b(Context context) {
        this.f6060c = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.f6301i = RelativeLayout.inflate(context, R$layout.fq_layout_open_nobility_anim_view, this);
        this.f6302j = (RelativeLayout) findViewById(R$id.rl_nobility_avatar_bg);
        this.f6303k = (TextView) findViewById(R$id.tv_name);
        this.f6304l = (TextView) findViewById(R$id.tv_tips);
        this.f6305m = (ImageView) findViewById(R$id.iv_avatar);
        this.f6306n = (ImageView) findViewById(R$id.iv_badge);
        setRootViewVisibility(4);
        this.f6303k.setSelected(true);
    }

    /* renamed from: c */
    public final int m16168c(int i) {
        if (i != 6) {
            return i != 7 ? 17 : 23;
        }
        return 20;
    }

    public NobilityOpenDanmuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: a */
    public void mo16174a(LeftAnimEntity leftAnimEntity) {
        if (leftAnimEntity != null) {
            this.f6062e = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.f6060c;
            this.f6303k.setText(leftAnimEntity.userName);
            this.f6302j.setBackgroundResource(m16171b(leftAnimEntity.nobilityType));
            this.f6306n.setImageResource(AppUtils.getNobilityBadgeDrawableRes(leftAnimEntity.nobilityType));
            m16175a(this.f6302j, leftAnimEntity.nobilityType);
            this.f6303k.setTextColor(ContextCompat.getColor(this.f6059b, leftAnimEntity.nobilityType == 7 ? R$color.fq_nobility_red : R$color.fq_text_white_color));
            this.f6304l.setTextColor(ContextCompat.getColor(this.f6059b, leftAnimEntity.nobilityType == 7 ? R$color.fq_nobility_red : R$color.fq_text_white_color));
            GlideUtils.loadAvatar(this.f6059b, this.f6305m, leftAnimEntity.avatar);
            TextView textView = this.f6304l;
            Context context = this.f6059b;
            textView.setText(context.getString(R$string.fq_nobility_open_left_anim_tips, AppUtils.getNobilityBadgeName(context, leftAnimEntity.nobilityType)));
            Observable.m485c(500L, TimeUnit.MILLISECONDS, AndroidSchedulers.m453a()).mo118a(new C2374a(leftAnimEntity));
        }
    }

    /* renamed from: b */
    public final void m16169b(View view, int i) {
        float f = -view.getWidth();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.f6064g, f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.f6064g, 0.0f, f);
        ofFloat2.setStartDelay(m16176a(i) - 2000);
        this.f6063f.play(ofFloat).before(ofFloat2);
        this.f6063f.setDuration(2000L);
        this.f6063f.addListener(new C2375b());
        this.f6063f.start();
    }

    /* renamed from: a */
    public final void m16175a(View view, int i) {
        view.setPadding(0, ConvertUtils.m10356a(m16168c(i)), 0, 0);
    }

    @DrawableRes
    /* renamed from: b */
    public final int m16171b(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_open_avatar_bg_1;
            case 2:
                return R$drawable.fq_ic_nobility_open_avatar_bg_2;
            case 3:
                return R$drawable.fq_ic_nobility_open_avatar_bg_3;
            case 4:
                return R$drawable.fq_ic_nobility_open_avatar_bg_4;
            case 5:
                return R$drawable.fq_ic_nobility_open_avatar_bg_5;
            case 6:
                return R$drawable.fq_ic_nobility_open_avatar_bg_6;
            case 7:
                return R$drawable.fq_ic_nobility_open_avatar_bg_7;
            default:
                return R$drawable.fq_ic_nobility_open_avatar_bg_1;
        }
    }
}
