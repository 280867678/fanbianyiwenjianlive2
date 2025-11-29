package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.annotation.AbstractC0242p;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.interfaces.OnLotteryBoomCallback;
import com.tomatolive.library.p400ui.view.custom.luckpan.ArcProgress;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20361d;

/* renamed from: com.tomatolive.library.ui.view.custom.ComponentsView */
/* loaded from: classes5.dex */
public class ComponentsView extends RelativeLayout {
    private int boomType;
    private boolean isStart;
    private ImageView ivCover;
    private ImageView ivGiftIcon;
    private AbstractC17789b mDisposable;
    private OnLotteryBoomCallback onLotteryBoomCallback;
    private ArcProgress progressView;
    private RelativeLayout rlBoomBg;
    private TextView tvBoom;

    public ComponentsView(Context context) {
        this(context, null);
    }

    public ComponentsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ComponentsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.boomType = -1;
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_components_view, this);
        this.ivGiftIcon = (ImageView) findViewById(C14375R.C14378id.fq_gift_icon);
        this.ivCover = (ImageView) findViewById(C14375R.C14378id.iv_cover);
        this.progressView = (ArcProgress) findViewById(C14375R.C14378id.fq_arc_downcount);
        this.tvBoom = (TextView) findViewById(C14375R.C14378id.tv_gift_boomMultiple);
        this.rlBoomBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_boom_bg);
    }

    public void initCoverDrawableRes(@AbstractC0242p int i) {
        this.ivCover.setImageResource(i);
    }

    public void initCoverImgUrl(String str) {
        GlideUtils.loadAvatar(getContext(), this.ivCover, GlideUtils.formatDownUrl(str), C14375R.C14377drawable.fq_ic_live_game_placeholder);
    }

    public void onLotteryBoomOpen(String str, int i, int i2, int i3, int i4) {
        this.rlBoomBg.setVisibility(0);
        this.ivCover.setVisibility(4);
        onRelease();
        GlideUtils.loadImage(getContext(), this.ivGiftIcon, str);
        TextView textView = this.tvBoom;
        textView.setText("x" + i);
        this.boomType = i4;
        this.progressView.setMax(i3);
        this.progressView.setProgress((float) i2);
        showBoomCountDown(i2);
    }

    public void onLotteryBoomClosed() {
        this.rlBoomBg.setVisibility(4);
        this.ivCover.setVisibility(0);
        onRelease();
    }

    public boolean isBoomStatus() {
        return this.isStart;
    }

    public boolean isLuxuryBoomType() {
        return this.boomType == 20;
    }

    private void showBoomCountDown(final int i) {
        this.mDisposable = AbstractC18536j.m16470a(0L, i + 1, 0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16113h(new AbstractC17773g<AbstractC20361d>() { // from class: com.tomatolive.library.ui.view.custom.ComponentsView.3
            public void accept(AbstractC20361d dVar) throws Exception {
                ComponentsView.this.isStart = true;
            }
        }).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.custom.ComponentsView.2
            public void accept(Long l) throws Exception {
                ComponentsView.this.progressView.setProgress((float) (i - l.longValue()));
            }
        }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.custom.ComponentsView.1
            @Override // io.reactivex.p468c.AbstractC17767a
            public void run() throws Exception {
                ComponentsView.this.isStart = false;
                ComponentsView.this.boomType = -1;
                ComponentsView.this.rlBoomBg.setVisibility(4);
                ComponentsView.this.ivCover.setVisibility(0);
                if (ComponentsView.this.onLotteryBoomCallback != null) {
                    ComponentsView.this.onLotteryBoomCallback.onBoomCountDownEnd();
                }
            }
        }).m16494M();
    }

    public OnLotteryBoomCallback getOnLotteryBoomCallback() {
        return this.onLotteryBoomCallback;
    }

    public void setOnLotteryBoomEndCallback(OnLotteryBoomCallback onLotteryBoomCallback) {
        this.onLotteryBoomCallback = onLotteryBoomCallback;
    }

    public void onRelease() {
        AbstractC17789b bVar = this.mDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.isStart = false;
            this.boomType = -1;
            this.mDisposable.dispose();
        }
    }
}
