package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.p018ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.p018ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.p018ui.view.widget.marqueenview.MarqueeTextView;
import com.slzhibo.library.p018ui.view.widget.progress.QMTaskProgressView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.QMNoticeWindow */
/* loaded from: classes2.dex */
public class QMNoticeWindow extends RelativeLayout {

    /* renamed from: b */
    public Context f8138b;

    /* renamed from: c */
    public MarqueeTextView f8139c;

    /* renamed from: d */
    public ImageView f8140d;

    /* renamed from: e */
    public QMTaskProgressView f8141e;

    /* renamed from: f */
    public QBadgeView f8142f;

    /* renamed from: g */
    public boolean f8143g;

    public QMNoticeWindow(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m14336a() {
        if (this.f8143g) {
            QBadgeView qBadgeView = this.f8142f;
            if (qBadgeView != null) {
                qBadgeView.m14228d();
            }
            this.f8143g = false;
        }
    }

    /* renamed from: b */
    public final void m14333b() {
        RelativeLayout.inflate(this.f8138b, R$layout.fq_qm_notice_window, this);
        setBackgroundResource(R$drawable.fq_hj_float_window_bg);
        this.f8139c = (MarqueeTextView) findViewById(R$id.mv_task_name);
        this.f8140d = (ImageView) findViewById(R$id.iv_gift_icon);
        this.f8141e = (QMTaskProgressView) findViewById(R$id.qm_task_progress);
    }

    /* renamed from: c */
    public void m14332c() {
        MarqueeTextView marqueeTextView = this.f8139c;
        if (marqueeTextView != null) {
            marqueeTextView.m13807d();
        }
    }

    /* renamed from: d */
    public void m14331d() {
        if (this.f8142f == null) {
            this.f8142f = new QBadgeView(this.f8138b);
            this.f8142f.m14235a(this.f8140d).mo2723a(-1).mo2724a(1.0f, true).mo2721a(true).mo2719b(8388661).mo2718c(ContextCompat.getColor(this.f8138b, R$color.fq_qm_primary)).mo2722a(-1, 1.0f, true);
        }
        this.f8142f.m14219k();
        this.f8143g = true;
    }

    public void setProgressValue(final int i) {
        this.f8141e.post(new Runnable() { // from class: e.t.a.h.f.k.i
            @Override // java.lang.Runnable
            public final void run() {
                QMNoticeWindow.this.m14335a(i);
            }
        });
    }

    public QMNoticeWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMNoticeWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8138b = context;
        m14333b();
    }

    /* renamed from: a */
    public void m14334a(QMInteractTaskEntity qMInteractTaskEntity) {
        if (TextUtils.equals("1", qMInteractTaskEntity.taskType)) {
            this.f8141e.setVisibility(0);
            this.f8139c.setVisibility(8);
            this.f8141e.setMaxProgress(NumberUtils.string2int(qMInteractTaskEntity.giftNum));
            this.f8141e.setProgressValue(NumberUtils.string2int(qMInteractTaskEntity.chargeGiftNum));
        } else {
            this.f8141e.setVisibility(8);
            this.f8139c.setVisibility(0);
            this.f8139c.m13810a(qMInteractTaskEntity.taskName);
        }
        GlideUtils.loadImage(this.f8138b, this.f8140d, qMInteractTaskEntity.giftUrl);
    }

    /* renamed from: a */
    public /* synthetic */ void m14335a(int i) {
        this.f8141e.setProgressValue(i);
    }
}
