package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LotteryBoomDetailEntity;
import com.tomatolive.library.p400ui.interfaces.OnLotteryBoomCallback;
import com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimationListener;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.LotteryBoomView */
/* loaded from: classes5.dex */
public class LotteryBoomView extends RelativeLayout {
    private ImageView ivBoomIcon;
    private AbstractC17789b mDisposable;
    private OnLotteryBoomCallback onLotteryBoomCallback;
    private TextView tvBoomName;
    private TextView tvBoomNum;
    private TextView tvCountDown;
    private long maxSeconds = 10;
    private boolean isFirstShowAnim = true;

    public LotteryBoomView(Context context) {
        super(context);
        initView(context);
    }

    public LotteryBoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_lottery_boom_view, this);
        this.ivBoomIcon = (ImageView) findViewById(C14375R.C14378id.iv_boom_icon);
        this.tvBoomName = (TextView) findViewById(C14375R.C14378id.tv_boom_name);
        this.tvCountDown = (TextView) findViewById(C14375R.C14378id.tv_countdown);
        this.tvBoomNum = (TextView) findViewById(C14375R.C14378id.tv_boom_num);
    }

    public void initData(LotteryBoomDetailEntity lotteryBoomDetailEntity) {
        if (lotteryBoomDetailEntity != null) {
            this.maxSeconds = NumberUtils.string2long(String.valueOf(lotteryBoomDetailEntity.boomRemainTime), 180L) + 1;
            GlideUtils.loadImage(getContext(), this.ivBoomIcon, lotteryBoomDetailEntity.boomPropUrl);
            this.tvBoomNum.setText(lotteryBoomDetailEntity.getBoomMultipleStr());
        }
    }

    public void showBoomCountDown() {
        onRelease();
        setCountDownText(this.maxSeconds);
        this.mDisposable = AbstractC18536j.m16470a(0L, this.maxSeconds + 1, 0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.custom.LotteryBoomView.2
            public void accept(Long l) throws Exception {
                LotteryBoomView lotteryBoomView = LotteryBoomView.this;
                lotteryBoomView.setCountDownText(lotteryBoomView.maxSeconds - l.longValue());
            }
        }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.custom.LotteryBoomView.1
            @Override // io.reactivex.p468c.AbstractC17767a
            public void run() throws Exception {
                LotteryBoomView.this.isFirstShowAnim = true;
                if (LotteryBoomView.this.getVisibility() == 0) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(LotteryBoomView.this.getContext(), C14375R.C14376anim.anim_jump_boom_out);
                    LotteryBoomView.this.startAnimation(loadAnimation);
                    loadAnimation.setAnimationListener(new SimpleAnimationListener() { // from class: com.tomatolive.library.ui.view.custom.LotteryBoomView.1.1
                        @Override // com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimationListener, android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            LotteryBoomView.this.setVisibility(4);
                        }
                    });
                }
                if (LotteryBoomView.this.onLotteryBoomCallback != null) {
                    LotteryBoomView.this.onLotteryBoomCallback.onBoomCountDownEnd();
                }
            }
        }).m16494M();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0 && this.isFirstShowAnim) {
            this.isFirstShowAnim = false;
            startAnimation(AnimationUtils.loadAnimation(getContext(), C14375R.C14376anim.anim_jump_boom_in));
        }
        super.setVisibility(i);
    }

    public void onRelease() {
        AbstractC17789b bVar = this.mDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.mDisposable.dispose();
        }
    }

    public OnLotteryBoomCallback getOnLotteryBoomCallback() {
        return this.onLotteryBoomCallback;
    }

    public void setOnLotteryBoomCallback(OnLotteryBoomCallback onLotteryBoomCallback) {
        this.onLotteryBoomCallback = onLotteryBoomCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownText(long j) {
        this.tvCountDown.setText(DateUtils.secondToString(j));
    }
}
