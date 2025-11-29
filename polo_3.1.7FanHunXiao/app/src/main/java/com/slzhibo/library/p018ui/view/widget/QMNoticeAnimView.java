package com.slzhibo.library.p018ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.concurrent.TimeUnit;
import p067e.p099b.p100a.p102b.ScreenUtils;
import p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback;
import p067e.p304t.p305a.p432i.C5970b0;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.widget.QMNoticeAnimView */
/* loaded from: classes2.dex */
public class QMNoticeAnimView extends RelativeLayout {

    /* renamed from: b */
    public Context f8123b;

    /* renamed from: c */
    public ImageView f8124c;

    /* renamed from: d */
    public ImageView f8125d;

    /* renamed from: e */
    public TextView f8126e;

    /* renamed from: f */
    public TextView f8127f;

    /* renamed from: g */
    public TextView f8128g;

    /* renamed from: h */
    public TextView f8129h;

    /* renamed from: i */
    public boolean f8130i;

    /* renamed from: j */
    public String f8131j;

    /* renamed from: k */
    public String f8132k;

    /* renamed from: l */
    public AnimatorSet f8133l;

    /* renamed from: m */
    public Disposable f8134m;

    /* renamed from: n */
    public OnQMInteractCallback f8135n;

    /* renamed from: com.slzhibo.library.ui.view.widget.QMNoticeAnimView$a */
    /* loaded from: classes2.dex */
    public class C2841a extends AnimatorListenerAdapter {
        public C2841a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (QMNoticeAnimView.this.f8130i) {
                QMNoticeAnimView.this.f8129h.setEnabled(false);
                QMNoticeAnimView.this.m14353a(4L);
                return;
            }
            QMNoticeAnimView.this.setVisibility(8);
            if (QMNoticeAnimView.this.f8135n != null) {
                QMNoticeAnimView.this.f8135n.mo4237b();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.QMNoticeAnimView$b */
    /* loaded from: classes2.dex */
    public class C2842b implements Observer<Long> {
        public C2842b() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            if (l.longValue() == 0) {
                QMNoticeAnimView.this.f8129h.setEnabled(true);
                QMNoticeAnimView.this.f8129h.setText(R$string.fq_qm_countdown_suc);
                return;
            }
            QMNoticeAnimView.this.f8129h.setText(String.format(QMNoticeAnimView.this.f8123b.getString(R$string.fq_qm_countdown), String.valueOf(l)));
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            QMNoticeAnimView.this.f8134m = bVar;
            QMNoticeAnimView.this.f8129h.setText(String.format(QMNoticeAnimView.this.f8123b.getString(R$string.fq_qm_countdown), "5"));
            QMNoticeAnimView.this.f8129h.setVisibility(0);
        }
    }

    public QMNoticeAnimView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m14338e() {
        m14340d();
        setVisibility(8);
    }

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.f8135n;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback lVar) {
        this.f8135n = lVar;
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m14346b() {
        this.f8124c.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.k.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.m14351a(view);
            }
        });
        this.f8129h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.k.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.m14345b(view);
            }
        });
        this.f8125d.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.k.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.m14342c(view);
            }
        });
    }

    /* renamed from: c */
    public final void m14343c() {
        RelativeLayout.inflate(this.f8123b, R$layout.fq_view_qm_notice_anim, this);
        this.f8125d = (ImageView) findViewById(R$id.iv_avatar);
        this.f8124c = (ImageView) findViewById(R$id.iv_close);
        this.f8126e = (TextView) findViewById(R$id.tv_nick_name);
        this.f8127f = (TextView) findViewById(R$id.tv_content);
        this.f8128g = (TextView) findViewById(R$id.tv_show_tip);
        this.f8129h = (TextView) findViewById(R$id.tv_done);
    }

    /* renamed from: d */
    public void m14340d() {
        AnimatorSet animatorSet = this.f8133l;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f8133l.cancel();
        }
        Disposable bVar = this.f8134m;
        if (bVar != null && !bVar.isDisposed()) {
            this.f8134m.dispose();
            this.f8134m = null;
        }
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8123b = context;
        m14343c();
        m14346b();
        m14354a();
    }

    /* renamed from: a */
    public final void m14354a() {
        this.f8133l = new AnimatorSet();
        this.f8133l.addListener(new C2841a());
    }

    /* renamed from: b */
    public /* synthetic */ void m14345b(View view) {
        setVisibility(8);
        OnQMInteractCallback lVar = this.f8135n;
        if (lVar != null) {
            lVar.mo4239a(this.f8131j, ConstantUtils.QM_TASK_STATUS_205);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14351a(View view) {
        m14340d();
        setVisibility(8);
        OnQMInteractCallback lVar = this.f8135n;
        if (lVar != null) {
            lVar.mo4237b();
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m14342c(View view) {
        OnQMInteractCallback lVar = this.f8135n;
        if (lVar != null) {
            lVar.mo4240a(this.f8132k);
        }
    }

    /* renamed from: a */
    public void m14347a(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f8131j = str7;
        this.f8130i = z;
        this.f8132k = str6;
        this.f8129h.setVisibility(4);
        Context context = this.f8123b;
        GlideUtils.loadAvatar(context, this.f8125d, str, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f8126e.setText(C5970b0.m1622a(str2, 5));
        this.f8127f.setText(Html.fromHtml(this.f8123b.getString(R$string.fq_qm_send_gift, str4, str3)));
        this.f8128g.setText(str5);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationX", ScreenUtils.m10230c(), 0.0f);
        ofFloat.setDuration(2000L);
        if (z) {
            this.f8133l.play(ofFloat);
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            ofFloat2.setStartDelay(5000L);
            ofFloat2.setDuration(800L);
            this.f8133l.play(ofFloat).before(ofFloat2);
        }
        this.f8133l.start();
        setVisibility(0);
        setAlpha(1.0f);
    }

    /* renamed from: a */
    public final void m14353a(final long j) {
        Observable.m480d(1L, TimeUnit.SECONDS).m484c(new Function() { // from class: e.t.a.h.f.k.f
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).m481d(j + 1).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2842b());
    }
}
