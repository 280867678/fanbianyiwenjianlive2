package com.slzhibo.library.ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.utils.ConstantUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

public class QMNoticeAnimView extends RelativeLayout {
    private Disposable cdDisposable;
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
        RelativeLayout.inflate(this.mContext, R.layout.fq_view_qm_notice_anim, this);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.ivClose = (ImageView) findViewById(R.id.iv_close);
        this.tvNickName = (TextView) findViewById(R.id.tv_nick_name);
        this.tvGiftInfo = (TextView) findViewById(R.id.tv_content);
        this.tvWorkContent = (TextView) findViewById(R.id.tv_show_tip);
        this.tvDone = (TextView) findViewById(R.id.tv_done);
    }

    private void initAnim() {
        this.giftAnimatorSet = new AnimatorSet();
        this.giftAnimatorSet.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                if (QMNoticeAnimView.this.isAnchor != null) {
                    QMNoticeAnimView.this.tvDone.setEnabled(false);
                    QMNoticeAnimView.this.startCountDown(4);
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
        this.ivClose.setOnClickListener(new -$$Lambda$QMNoticeAnimView$2Q1k15liCfY1Z4AjjVaSvnyTyUk());
        this.tvDone.setOnClickListener(new -$$Lambda$QMNoticeAnimView$_EMKdV9I8uu57tyHHKFEx5GZ8-A());
        this.ivAvatar.setOnClickListener(new -$$Lambda$QMNoticeAnimView$heKd7QnOt63HnqCqfk2oVCS-esk());
    }

    public /* synthetic */ void lambda$initListener$0$QMNoticeAnimView(View view) {
        onCancelAnim();
        setVisibility(8);
        view = this.onQMInteractCallback;
        if (view != null) {
            view.onNoticeAnimViewDismissListener();
        }
    }

    public /* synthetic */ void lambda$initListener$1$QMNoticeAnimView(View view) {
        setVisibility(8);
        view = this.onQMInteractCallback;
        if (view != null) {
            view.onTaskStatusUpdateListener(this.taskId, ConstantUtils.QM_TASK_STATUS_205);
        }
    }

    public /* synthetic */ void lambda$initListener$2$QMNoticeAnimView(View view) {
        view = this.onQMInteractCallback;
        if (view != null) {
            view.onUserCardListener(this.putUserId);
        }
    }

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.onQMInteractCallback;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback) {
        this.onQMInteractCallback = onQMInteractCallback;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void showNoticeAnimView(boolean r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
        r2 = this;
        r2.taskId = r10;
        r2.isAnchor = r3;
        r2.putUserId = r9;
        r9 = r2.tvDone;
        r10 = 4;
        r9.setVisibility(r10);
        r9 = r2.mContext;
        r10 = r2.ivAvatar;
        r0 = com.slzhibo.library.R.color.fq_colorWhite;
        r0 = androidx.core.content.ContextCompat.getColor(r9, r0);
        r1 = 6;
        com.slzhibo.library.utils.GlideUtils.loadAvatar(r9, r10, r4, r1, r0);
        r4 = r2.tvNickName;
        r9 = 5;
        r5 = com.slzhibo.library.utils.StringUtils.formatStrLen(r5, r9);
        r4.setText(r5);
        r4 = r2.tvGiftInfo;
        r5 = r2.mContext;
        r9 = com.slzhibo.library.R.string.fq_qm_send_gift;
        r10 = 2;
        r0 = new java.lang.Object[r10];
        r1 = 0;
        r0[r1] = r7;
        r7 = 1;
        r0[r7] = r6;
        r5 = r5.getString(r9, r0);
        r5 = android.text.Html.fromHtml(r5);
        r4.setText(r5);
        r4 = r2.tvWorkContent;
        r4.setText(r8);
        r4 = com.blankj.utilcode.util.ScreenUtils.getScreenWidth();
        r5 = new float[r10];
        r4 = (float) r4;
        r5[r1] = r4;
        r4 = 0;
        r5[r7] = r4;
        r4 = "translationX";
        r4 = android.animation.ObjectAnimator.ofFloat(r2, r4, r5);
        r5 = 2000; // 0x7d0 float:2.803E-42 double:9.88E-321;
        r4.setDuration(r5);
        if (r3 == 0) goto L_0x0062;
    L_0x005c:
        r3 = r2.giftAnimatorSet;
        r3.play(r4);
        goto L_0x0080;
    L_0x0062:
        r3 = new float[r10];
        r3 = {1065353216, 0};
        r5 = "alpha";
        r3 = android.animation.ObjectAnimator.ofFloat(r2, r5, r3);
        r5 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
        r3.setStartDelay(r5);
        r5 = 800; // 0x320 float:1.121E-42 double:3.953E-321;
        r3.setDuration(r5);
        r5 = r2.giftAnimatorSet;
        r4 = r5.play(r4);
        r4.before(r3);
    L_0x0080:
        r3 = r2.giftAnimatorSet;
        r3.start();
        r2.setVisibility(r1);
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r2.setAlpha(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.QMNoticeAnimView.showNoticeAnimView(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public void onCancelAnim() {
        AnimatorSet animatorSet = this.giftAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.giftAnimatorSet.cancel();
        }
        Disposable disposable = this.cdDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.cdDisposable.dispose();
            this.cdDisposable = null;
        }
    }

    private void startCountDown(long j) {
        Observable.interval(1, TimeUnit.SECONDS).map(new -$$Lambda$QMNoticeAnimView$LQ0wh9hhMsb0pHSYL0c-8XxcpjY(j)).take(j + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                QMNoticeAnimView.this.cdDisposable = disposable;
                QMNoticeAnimView.this.tvDone.setText(String.format(QMNoticeAnimView.this.mContext.getString(R.string.fq_qm_countdown), new Object[]{"5"}));
                QMNoticeAnimView.this.tvDone.setVisibility(0);
            }

            public void onNext(Long l) {
                if (l.longValue() == 0) {
                    QMNoticeAnimView.this.tvDone.setEnabled(true);
                    QMNoticeAnimView.this.tvDone.setText(R.string.fq_qm_countdown_suc);
                    return;
                }
                QMNoticeAnimView.this.tvDone.setText(String.format(QMNoticeAnimView.this.mContext.getString(R.string.fq_qm_countdown), new Object[]{String.valueOf(l)}));
            }
        });
    }

    public void onRelease() {
        onCancelAnim();
        setVisibility(8);
    }
}
