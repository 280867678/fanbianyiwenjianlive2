package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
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
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.concurrent.TimeUnit;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.GuardOpenDanmuView */
/* loaded from: classes2.dex */
public class GuardOpenDanmuView extends LeftAnimView {

    /* renamed from: i */
    public View f5993i;

    /* renamed from: j */
    public ImageView f5994j;

    /* renamed from: k */
    public TextView f5995k;

    /* renamed from: l */
    public TextView f5996l;

    /* renamed from: m */
    public View f5997m;

    /* renamed from: n */
    public long f5998n;

    /* renamed from: com.slzhibo.library.ui.view.custom.GuardOpenDanmuView$a */
    /* loaded from: classes2.dex */
    public class C2298a implements Observer<Long> {
        public C2298a() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            GuardOpenDanmuView guardOpenDanmuView = GuardOpenDanmuView.this;
            guardOpenDanmuView.f6061d = false;
            guardOpenDanmuView.m16520a(guardOpenDanmuView.f5993i);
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

    /* renamed from: com.slzhibo.library.ui.view.custom.GuardOpenDanmuView$b */
    /* loaded from: classes2.dex */
    public class C2299b implements Animator.AnimatorListener {
        public C2299b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GuardOpenDanmuView.this.m16459a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            GuardOpenDanmuView.this.m16456c();
        }
    }

    public GuardOpenDanmuView(Context context) {
        this(context, null);
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: b */
    public void mo16170b(Context context) {
        this.f6060c = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.f5993i = RelativeLayout.inflate(context, R$layout.fq_layout_open_guard_anim_view, this);
        this.f5997m = findViewById(R$id.fq_rl_name_bg);
        this.f5994j = (ImageView) findViewById(R$id.iv_avatar);
        this.f5995k = (TextView) findViewById(R$id.fq_name);
        this.f5996l = (TextView) findViewById(R$id.fq_tv_open_guard_tip);
        setRootViewVisibility(4);
        this.f5995k.setSelected(true);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5998n = 6000L;
    }

    @Override // com.slzhibo.library.p018ui.view.custom.LeftAnimView
    /* renamed from: a */
    public void mo16174a(LeftAnimEntity leftAnimEntity) {
        String str;
        if (leftAnimEntity != null) {
            this.f6062e = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.f6060c;
            this.f5995k.setText(leftAnimEntity.userName);
            int i = R$color.fq_guard_mouth_text_bg;
            int i2 = R$drawable.fq_ic_guard_mouth_open_tip;
            String str2 = leftAnimEntity.guardType;
            char c = 65535;
            switch (str2.hashCode()) {
                case 49:
                    if (str2.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str2.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str2.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                str = this.f6059b.getString(R$string.fq_guard_week);
            } else if (c == 1) {
                str = this.f6059b.getString(R$string.fq_guard_month);
            } else if (c == 2) {
                str = this.f6059b.getString(R$string.fq_guard_year);
                this.f5998n = 10000L;
                i = R$color.fq_guard_year_text_bg;
                i2 = R$drawable.fq_ic_guard_year_open_tip;
            } else {
                return;
            }
            String string = this.f6059b.getString(R$string.fq_open_guard_tip);
            SpannableString spannableString = new SpannableString(string + str);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.f6059b, i)), string.length(), spannableString.length(), 33);
            this.f5996l.setText(spannableString);
            this.f5997m.setBackgroundResource(i2);
            GlideUtils.loadAvatar(this.f6059b, this.f5994j, leftAnimEntity.avatar, R$drawable.fq_ic_placeholder_avatar);
            Observable.m485c(500L, TimeUnit.MILLISECONDS, AndroidSchedulers.m453a()).mo118a(new C2298a());
        }
    }

    /* renamed from: a */
    public final void m16520a(View view) {
        float f = -view.getWidth();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.f6064g, f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.f6064g, 0.0f, f);
        ofFloat2.setStartDelay(this.f5998n - 2000);
        this.f6063f.play(ofFloat).before(ofFloat2);
        this.f6063f.setDuration(2000L);
        this.f6063f.addListener(new C2299b());
        this.f6063f.start();
    }
}
