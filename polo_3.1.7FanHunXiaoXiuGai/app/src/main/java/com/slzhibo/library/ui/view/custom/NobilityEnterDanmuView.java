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
import com.slzhibo.library.ui.view.widget.drawabletext.DrawableTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.concurrent.TimeUnit;
import p067e.blankj.utilcode.util.ConvertUtils;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView */
/* loaded from: classes2.dex */
public class NobilityEnterDanmuView extends LeftAnimView {

    /* renamed from: i */
    public View f6292i;

    /* renamed from: j */
    public RelativeLayout f6293j;

    /* renamed from: k */
    public TextView f6294k;

    /* renamed from: l */
    public DrawableTextView f6295l;

    /* renamed from: m */
    public ImageView f6296m;

    /* renamed from: n */
    public ImageView f6297n;

    /* renamed from: com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView$a */
    /* loaded from: classes2.dex */
    public class C2372a implements Observer<Long> {

        /* renamed from: b */
        public final /* synthetic */ LeftAnimEntity f6298b;

        public C2372a(LeftAnimEntity leftAnimEntity) {
            this.f6298b = leftAnimEntity;
        }

        /* renamed from: a */
        public void onNext(Long l) {
            NobilityEnterDanmuView nobilityEnterDanmuView = NobilityEnterDanmuView.this;
            nobilityEnterDanmuView.f6061d = true;
            nobilityEnterDanmuView.m16179b(nobilityEnterDanmuView.f6292i, this.f6298b.nobilityType);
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

    /* renamed from: com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView$b */
    /* loaded from: classes2.dex */
    public class C2373b implements Animator.AnimatorListener {
        public C2373b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            NobilityEnterDanmuView.this.m16459a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            NobilityEnterDanmuView.this.m16456c();
        }
    }

    public NobilityEnterDanmuView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final int m16184a(int i) {
        if (i == 5 || i == 6 || i != 7) {
        }
        return 6000;
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: b */
    public void mo16170b(Context context) {
        this.f6060c = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.f6292i = RelativeLayout.inflate(context, R$layout.fq_layout_nobility_enter_anim_view, this);
        this.f6293j = (RelativeLayout) findViewById(R$id.rl_nobility_avatar_bg);
        this.f6294k = (TextView) findViewById(R$id.tv_name);
        this.f6295l = (DrawableTextView) findViewById(R$id.tv_tips);
        this.f6296m = (ImageView) findViewById(R$id.iv_avatar);
        this.f6297n = (ImageView) findViewById(R$id.iv_badge);
        setRootViewVisibility(4);
        this.f6294k.setSelected(true);
    }

    /* renamed from: c */
    public final int m16178c(int i) {
        if (i != 6) {
            return i != 7 ? 17 : 23;
        }
        return 20;
    }

    public NobilityEnterDanmuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: a */
    public void mo16174a(LeftAnimEntity leftAnimEntity) {
        int i;
        if (leftAnimEntity != null) {
            this.f6062e = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.f6060c;
            this.f6294k.setText(leftAnimEntity.userName);
            this.f6293j.setBackgroundResource(m16180b(leftAnimEntity.nobilityType));
            this.f6297n.setImageResource(AppUtils.getNobilityEnterBadgeDrawableRes(leftAnimEntity.nobilityType));
            m16183a(this.f6293j, leftAnimEntity.nobilityType);
            this.f6294k.setTextColor(ContextCompat.getColor(this.f6059b, leftAnimEntity.nobilityType == 7 ? R$color.fq_nobility_red : R$color.fq_text_white_color));
            GlideUtils.loadAvatar(this.f6059b, this.f6296m, leftAnimEntity.avatar);
            DrawableTextView drawableTextView = this.f6295l;
            Context context = this.f6059b;
            drawableTextView.setText(context.getString(R$string.fq_nobility_open_left_anim_enter_tips, AppUtils.getNobilityBadgeName(context, leftAnimEntity.nobilityType)));
            int i2 = leftAnimEntity.nobilityType;
            if (i2 == 5) {
                i = R$drawable.fq_gradient_gj_shape;
            } else if (i2 != 6) {
                i = i2 != 7 ? -1 : R$drawable.fq_gradient_hd_shape;
            } else {
                i = R$drawable.fq_gradient_gw_shape;
            }
            if (i != -1) {
                this.f6295l.setTextDrawable(ContextCompat.getDrawable(this.f6059b, i));
            }
            Observable.m485c(500L, TimeUnit.MILLISECONDS, AndroidSchedulers.m453a()).mo118a(new C2372a(leftAnimEntity));
        }
    }

    /* renamed from: b */
    public final void m16179b(View view, int i) {
        float f = -view.getWidth();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.f6064g, f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.f6064g, 0.0f, f);
        ofFloat2.setStartDelay(m16184a(i) - 2000);
        this.f6063f.play(ofFloat).before(ofFloat2);
        this.f6063f.setDuration(2000L);
        this.f6063f.addListener(new C2373b());
        this.f6063f.start();
    }

    /* renamed from: a */
    public final void m16183a(View view, int i) {
        view.setPadding(0, ConvertUtils.m10356a(m16178c(i)), 0, 0);
    }

    @DrawableRes
    /* renamed from: b */
    public final int m16180b(int i) {
        if (i == 5) {
            return R$drawable.fq_ic_nobility_open_avatar_bg_5;
        }
        if (i == 6) {
            return R$drawable.fq_ic_nobility_open_avatar_bg_6;
        }
        if (i != 7) {
            return R$drawable.fq_ic_nobility_open_avatar_bg_1;
        }
        return R$drawable.fq_ic_nobility_open_avatar_bg_7;
    }
}
