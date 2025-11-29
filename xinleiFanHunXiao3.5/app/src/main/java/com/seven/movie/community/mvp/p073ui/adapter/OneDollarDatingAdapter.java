package com.seven.movie.community.mvp.p073ui.adapter;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.p051ms.banner.Banner;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.CountDownManager;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.ActivityEndView;
import com.seven.movie.community.mvp.p073ui.widget.AmountInvestedView;
import com.seven.movie.community.mvp.p073ui.widget.CountDownView;
import com.seven.movie.community.mvp.p073ui.widget.OneYuanProgressView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0014J\u0006\u0010\u0017\u001a\u00020\u0014J\u001a\u0010\u0018\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\u0018\u0010\u0019\u001a\u00020\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "countDownViews", "Ljava/util/ArrayList;", "Lcom/seven/movie/community/mvp/ui/widget/CountDownView;", "Lkotlin/collections/ArrayList;", "getCountDownViews", "()Ljava/util/ArrayList;", "setCountDownViews", "(Ljava/util/ArrayList;)V", "investListener", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "getInvestListener", "()Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "setInvestListener", "(Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;)V", "convert", "", "holder", "data", "destoryCountDownTimer", "initBanner", "setNewData", "p0", "", "setStatus", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.OneDollarDatingAdapter */
/* loaded from: classes11.dex */
public final class OneDollarDatingAdapter extends HLWBaseAdapter<OneDollarResponse, HLWBaseViewHolder> {
    @NotNull
    private ArrayList<CountDownView> countDownViews = new ArrayList<>();
    @Nullable
    private AmountInvestedView.InvestListener investListener;

    public OneDollarDatingAdapter() {
        super(C4334R.C4341layout.item_onedollardating);
    }

    @NotNull
    public final ArrayList<CountDownView> getCountDownViews() {
        return this.countDownViews;
    }

    public final void setCountDownViews(@NotNull ArrayList<CountDownView> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.countDownViews = arrayList;
    }

    @Nullable
    public final AmountInvestedView.InvestListener getInvestListener() {
        return this.investListener;
    }

    public final void setInvestListener(@Nullable AmountInvestedView.InvestListener investListener) {
        this.investListener = investListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable final HLWBaseViewHolder hLWBaseViewHolder, @NotNull OneDollarResponse data) {
        TextPaint paint;
        TextPaint paint2;
        RoundViewDelegate delegate;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = "";
        if (hLWBaseViewHolder != null) {
            int i = C4334R.C4339id.tv_title;
            String actName = data.getActName();
            if (actName == null) {
                actName = str;
            }
            hLWBaseViewHolder.setText(i, actName);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.rv_lable, !TextUtils.isEmpty(data.getActAddr()));
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C4334R.C4339id.rv_lable;
            String actAddr = data.getActAddr();
            if (actAddr != null) {
                str = actAddr;
            }
            hLWBaseViewHolder.setText(i2, str);
        }
        initBanner(hLWBaseViewHolder, data);
        setStatus(hLWBaseViewHolder, data);
        Integer num = null;
        RoundLinearLayout roundLinearLayout = hLWBaseViewHolder != null ? (RoundLinearLayout) hLWBaseViewHolder.getView(C4334R.C4339id.rl_layout) : null;
        if (!(roundLinearLayout == null || (delegate = roundLinearLayout.getDelegate()) == null)) {
            delegate.setGradient(C4334R.C4342style.gradient_1yuan_bg);
        }
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C4334R.C4339id.tv_record) : null;
        if (!(textView == null || (paint2 = textView.getPaint()) == null)) {
            paint2.setFlags(8);
        }
        if (!(textView == null || (paint = textView.getPaint()) == null)) {
            paint.setAntiAlias(true);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        if (hLWBaseViewHolder != null) {
            num = Integer.valueOf(hLWBaseViewHolder.getLayoutPosition());
        }
        Intrinsics.checkNotNull(num);
        intRef.element = num.intValue() - getHeaderLayoutCount();
        hLWBaseViewHolder.setOnClickListener(C4334R.C4339id.tv_record, new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.OneDollarDatingAdapter$convert$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                StartActivityUtils.startInvestRecord(OneDollarDatingAdapter.this.getData().get(intRef.element));
            }
        });
        AmountInvestedView amountInvestedView = (AmountInvestedView) hLWBaseViewHolder.getView(C4334R.C4339id.aiv_view);
        if (amountInvestedView != null) {
            amountInvestedView.setmInvestListener(new AmountInvestedView.InvestListener() { // from class: com.seven.movie.community.mvp.ui.adapter.OneDollarDatingAdapter$convert$2
                @Override // com.seven.movie.community.mvp.p073ui.widget.AmountInvestedView.InvestListener
                public void investMoney(int i3, int i4) {
                    AmountInvestedView.InvestListener investListener = OneDollarDatingAdapter.this.getInvestListener();
                    if (investListener != null) {
                        investListener.investMoney(i3, intRef.element);
                    }
                }
            });
        }
        CountDownView countDownView = (CountDownView) hLWBaseViewHolder.getView(C4334R.C4339id.cdv_time);
        if (countDownView != null) {
            int size = this.countDownViews.size() - 1;
            int i3 = intRef.element;
            if (size >= i3) {
                this.countDownViews.set(i3, countDownView);
            } else {
                this.countDownViews.add(countDownView);
            }
        }
        CountDownView countDownView2 = (CountDownView) hLWBaseViewHolder.getView(C4334R.C4339id.cdv_time);
        if (countDownView2 != null) {
            countDownView2.setListener(new CountDownManager.TimeClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.OneDollarDatingAdapter$convert$4
                @Override // com.seven.movie.commonres.utils.CountDownManager.TimeClickListener
                public void countDownCompelete() {
                    OneDollarDatingAdapter.this.getData().get(intRef.element).setAptStatus(OneDollarResponse.Companion.getACTIVITY_END());
                    OneDollarDatingAdapter oneDollarDatingAdapter = OneDollarDatingAdapter.this;
                    HLWBaseViewHolder hLWBaseViewHolder2 = hLWBaseViewHolder;
                    Integer valueOf = hLWBaseViewHolder2 != null ? Integer.valueOf(hLWBaseViewHolder2.getLayoutPosition()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    oneDollarDatingAdapter.notifyItemChanged(valueOf.intValue() + OneDollarDatingAdapter.this.getHeaderLayoutCount());
                }

                @Override // com.seven.movie.commonres.utils.CountDownManager.TimeClickListener
                public void getTime(long j) {
                    OneDollarDatingAdapter.this.getData().get(intRef.element).setRemainingSeconds(j);
                }
            });
        }
    }

    private final void initBanner(HLWBaseViewHolder hLWBaseViewHolder, OneDollarResponse oneDollarResponse) {
        Banner bannerTitles;
        Banner autoPlay;
        Banner pages;
        Banner indicatorGravity;
        Banner onBannerClickListener;
        ArrayList<String> imgsPath = oneDollarResponse.getImgsPath();
        if (imgsPath == null) {
            imgsPath = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (imgsPath != null) {
            for (String str : imgsPath) {
                arrayList.add("");
                BannerData bannerData = new BannerData();
                bannerData.setBannerUrl(str);
                bannerData.setTitle("");
                bannerData.setData("");
                if (oneDollarResponse.getAptStatus() == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
                    bannerData.setPlaceholderResId(C4334R.mipmap.oneyuan_comingsoon_bg);
                    bannerData.setBannerUrl("");
                }
                arrayList2.add(bannerData);
            }
        }
        Integer num = null;
        Banner banner = hLWBaseViewHolder != null ? (Banner) hLWBaseViewHolder.getView(C4334R.C4339id.banner) : null;
        if (!(banner == null || (bannerTitles = banner.setBannerTitles(arrayList)) == null || (autoPlay = bannerTitles.setAutoPlay(true)) == null)) {
            if (imgsPath != null) {
                num = Integer.valueOf(imgsPath.size());
            }
            Banner offscreenPageLimit = autoPlay.setOffscreenPageLimit(num.intValue());
            if (!(offscreenPageLimit == null || (pages = offscreenPageLimit.setPages(arrayList2, new BannerViewHolder())) == null || (indicatorGravity = pages.setIndicatorGravity(6)) == null || (onBannerClickListener = indicatorGravity.setOnBannerClickListener(OneDollarDatingAdapter$initBanner$2.INSTANCE)) == null)) {
                onBannerClickListener.start();
            }
        }
    }

    private final void setStatus(HLWBaseViewHolder hLWBaseViewHolder, OneDollarResponse oneDollarResponse) {
        OneYuanProgressView oneYuanProgressView;
        CountDownView countDownView;
        AmountInvestedView amountInvestedView = null;
        ActivityEndView activityEndView = hLWBaseViewHolder != null ? (ActivityEndView) hLWBaseViewHolder.getView(C4334R.C4339id.aev_view) : null;
        if (hLWBaseViewHolder != null) {
            oneYuanProgressView = (OneYuanProgressView) hLWBaseViewHolder.getView(C4334R.C4339id.oyp_progress);
        } else {
            oneYuanProgressView = null;
        }
        if (oneYuanProgressView != null) {
            oneYuanProgressView.setAmount(oneDollarResponse.getActAmount() / 100, oneDollarResponse.getBaseAmount() / 100);
        }
        if (activityEndView != null) {
            activityEndView.setVisibility(0);
        }
        if (activityEndView != null) {
            activityEndView.setType(oneDollarResponse.getAptStatus());
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.tv_record, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.aev_view, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.aiv_view, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.cdv_time, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.oyp_progress, true);
        }
        int aptStatus = oneDollarResponse.getAptStatus();
        if (aptStatus == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
            if (activityEndView != null) {
                String startTime = oneDollarResponse.getStartTime();
                if (startTime == null) {
                    startTime = "";
                }
                activityEndView.setStartTime(startTime);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.tv_record, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.oyp_progress, false);
            }
        } else if (aptStatus == OneDollarResponse.Companion.getACTIVITY_AWARD()) {
            if (activityEndView != null) {
                String invitationCode = oneDollarResponse.getInvitationCode();
                if (invitationCode == null) {
                    invitationCode = "";
                }
                activityEndView.setInvacationData(invitationCode);
            }
        } else if (aptStatus != OneDollarResponse.Companion.getACTIVITY_REFUND()) {
            if (aptStatus == OneDollarResponse.Companion.getACTIVITY_PROCESSING()) {
                if (activityEndView != null) {
                    activityEndView.setVisibility(8);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4334R.C4339id.aev_view, false);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4334R.C4339id.cdv_time, true);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4334R.C4339id.aiv_view, true);
                }
                if (hLWBaseViewHolder != null) {
                    countDownView = (CountDownView) hLWBaseViewHolder.getView(C4334R.C4339id.cdv_time);
                } else {
                    countDownView = null;
                }
                if (countDownView != null) {
                    countDownView.startCountDownTime(oneDollarResponse.getRemainingSeconds());
                }
                if (hLWBaseViewHolder != null) {
                    amountInvestedView = (AmountInvestedView) hLWBaseViewHolder.getView(C4334R.C4339id.aiv_view);
                }
                if (amountInvestedView != null) {
                    amountInvestedView.setTotalInvestedMoney(oneDollarResponse.getActAmount(), oneDollarResponse.getBettingAmount());
                    return;
                }
                return;
            }
            OneDollarResponse.Companion.getACTIVITY_END();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setNewData(@Nullable List<OneDollarResponse> list) {
        super.setNewData(list);
        ArrayList<CountDownView> arrayList = this.countDownViews;
        if (arrayList == null || arrayList.isEmpty()) {
            this.countDownViews = new ArrayList<>();
        } else {
            this.countDownViews.clear();
        }
    }

    public final void destoryCountDownTimer() {
        for (CountDownView countDownView : this.countDownViews) {
            countDownView.destroyCountDownTime();
        }
    }
}
