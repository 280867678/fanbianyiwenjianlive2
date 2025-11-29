package com.tomatolive.library.p400ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3640as;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.interfaces.OnQMInteractCallback;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.widget.QMNoticeAnimView */
/* loaded from: classes5.dex */
public class QMNoticeAnimView extends RelativeLayout {
    private AbstractC17789b cdDisposable;
    private AnimatorSet giftAnimatorSet;
    private boolean isAnchor;
    private ImageView ivAvatar;
    private ImageView ivClose;
    private Context mContext;
    private OnQMInteractCallback onQMInteractCallback;
    private String putUserId;
    private String taskId;
    private TextView tvDone;
    private TextView tvGiftInfo;
    private TextView tvNickName;
    private TextView tvWorkContent;

    public QMNoticeAnimView(Context context) {
        this(context, null);
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        initView();
        initListener();
        initAnim();
    }

    private void initView() {
        inflate(this.mContext, C14375R.C14379layout.fq_view_qm_notice_anim, this);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.ivClose = (ImageView) findViewById(C14375R.C14378id.iv_close);
        this.tvNickName = (TextView) findViewById(C14375R.C14378id.tv_nick_name);
        this.tvGiftInfo = (TextView) findViewById(C14375R.C14378id.tv_content);
        this.tvWorkContent = (TextView) findViewById(C14375R.C14378id.tv_show_tip);
        this.tvDone = (TextView) findViewById(C14375R.C14378id.tv_done);
    }

    private void initAnim() {
        this.giftAnimatorSet = new AnimatorSet();
        this.giftAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tomatolive.library.ui.view.widget.QMNoticeAnimView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (QMNoticeAnimView.this.isAnchor) {
                    QMNoticeAnimView.this.tvDone.setEnabled(false);
                    QMNoticeAnimView.this.startCountDown(4L);
                    return;
                }
                QMNoticeAnimView.this.setVisibility(8);
                if (QMNoticeAnimView.this.onQMInteractCallback != null) {
                    QMNoticeAnimView.this.onQMInteractCallback.onNoticeAnimViewDismissListener();
                }
            }
        });
    }

    private void initListener() {
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.widget.-$$Lambda$QMNoticeAnimView$IiixOBFCso0kSAdHyUb-_qjD7zc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.lambda$initListener$0$QMNoticeAnimView(view);
            }
        });
        this.tvDone.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.widget.-$$Lambda$QMNoticeAnimView$TlqX5-1mS2vtY1HrmJJ4zIqqes4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.lambda$initListener$1$QMNoticeAnimView(view);
            }
        });
        this.ivAvatar.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.widget.-$$Lambda$QMNoticeAnimView$jLysls7C5Kcj7RuwDNRs_acvr0I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.lambda$initListener$2$QMNoticeAnimView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$QMNoticeAnimView(View view) {
        onCancelAnim();
        setVisibility(8);
        OnQMInteractCallback onQMInteractCallback = this.onQMInteractCallback;
        if (onQMInteractCallback != null) {
            onQMInteractCallback.onNoticeAnimViewDismissListener();
        }
    }

    public /* synthetic */ void lambda$initListener$1$QMNoticeAnimView(View view) {
        setVisibility(8);
        OnQMInteractCallback onQMInteractCallback = this.onQMInteractCallback;
        if (onQMInteractCallback != null) {
            onQMInteractCallback.onTaskStatusUpdateListener(this.taskId, ConstantUtils.QM_TASK_STATUS_205);
        }
    }

    public /* synthetic */ void lambda$initListener$2$QMNoticeAnimView(View view) {
        OnQMInteractCallback onQMInteractCallback = this.onQMInteractCallback;
        if (onQMInteractCallback != null) {
            onQMInteractCallback.onUserCardListener(this.putUserId);
        }
    }

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.onQMInteractCallback;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback) {
        this.onQMInteractCallback = onQMInteractCallback;
    }

    public void showNoticeAnimView(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.taskId = str7;
        this.isAnchor = z;
        this.putUserId = str6;
        this.tvDone.setVisibility(4);
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.ivAvatar, str, 6, ContextCompat.getColor(context, C14375R.color.fq_colorWhite));
        this.tvNickName.setText(StringUtils.formatStrLen(str2, 5));
        this.tvGiftInfo.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_qm_send_gift, str4, str3)));
        this.tvWorkContent.setText(str5);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationX", C3640as.m59061a(), 0.0f);
        ofFloat.setDuration(C6676a.f21793f);
        if (z) {
            this.giftAnimatorSet.play(ofFloat);
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            ofFloat2.setStartDelay(C6240h.f19327a);
            ofFloat2.setDuration(800L);
            this.giftAnimatorSet.play(ofFloat).before(ofFloat2);
        }
        this.giftAnimatorSet.start();
        setVisibility(0);
        setAlpha(1.0f);
    }

    public void onCancelAnim() {
        AnimatorSet animatorSet = this.giftAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.giftAnimatorSet.cancel();
        }
        AbstractC17789b bVar = this.cdDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.cdDisposable.dispose();
            this.cdDisposable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCountDown(final long j) {
        AbstractC18590z.m15479a(1L, TimeUnit.SECONDS).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.widget.-$$Lambda$QMNoticeAnimView$I0mlnXVQYPaaRzTBdP1ik5AUC_Q
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).m15181f(j + 1).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.view.widget.QMNoticeAnimView.2
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                QMNoticeAnimView.this.cdDisposable = bVar;
                QMNoticeAnimView.this.tvDone.setText(String.format(QMNoticeAnimView.this.mContext.getString(C14375R.string.fq_qm_countdown), "5"));
                QMNoticeAnimView.this.tvDone.setVisibility(0);
            }

            public void onNext(Long l) {
                if (l.longValue() == 0) {
                    QMNoticeAnimView.this.tvDone.setEnabled(true);
                    QMNoticeAnimView.this.tvDone.setText(C14375R.string.fq_qm_countdown_suc);
                    return;
                }
                QMNoticeAnimView.this.tvDone.setText(String.format(QMNoticeAnimView.this.mContext.getString(C14375R.string.fq_qm_countdown), String.valueOf(l)));
            }
        });
    }

    public void onRelease() {
        onCancelAnim();
        setVisibility(8);
    }
}
