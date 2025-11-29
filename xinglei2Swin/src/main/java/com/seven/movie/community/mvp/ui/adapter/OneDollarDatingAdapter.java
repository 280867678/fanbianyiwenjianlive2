package com.seven.movie.community.mvp.ui.adapter;

import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.ms.banner.Banner;
import com.ms.banner.holder.BannerData;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.widget.ActivityEndView;
import com.seven.movie.community.mvp.ui.widget.AmountInvestedView;
import com.seven.movie.community.mvp.ui.widget.AmountInvestedView.InvestListener;
import com.seven.movie.community.mvp.ui.widget.CountDownView;
import com.seven.movie.community.mvp.ui.widget.OneYuanProgressView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0014J\u0006\u0010\u0017\u001a\u00020\u0014J\u001a\u0010\u0018\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\u0018\u0010\u0019\u001a\u00020\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "countDownViews", "Ljava/util/ArrayList;", "Lcom/seven/movie/community/mvp/ui/widget/CountDownView;", "Lkotlin/collections/ArrayList;", "getCountDownViews", "()Ljava/util/ArrayList;", "setCountDownViews", "(Ljava/util/ArrayList;)V", "investListener", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "getInvestListener", "()Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "setInvestListener", "(Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;)V", "convert", "", "holder", "data", "destoryCountDownTimer", "initBanner", "setNewData", "p0", "", "setStatus", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingAdapter extends HLWBaseAdapter<OneDollarResponse, HLWBaseViewHolder> {
    @NotNull
    private ArrayList<CountDownView> countDownViews = new ArrayList();
    @Nullable
    private InvestListener investListener;

    public OneDollarDatingAdapter() {
        super(R.layout.item_onedollardating);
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
    public final InvestListener getInvestListener() {
        return this.investListener;
    }

    public final void setInvestListener(@Nullable InvestListener investListener) {
        this.investListener = investListener;
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull OneDollarResponse oneDollarResponse) {
        Intrinsics.checkNotNullParameter(oneDollarResponse, "data");
        CharSequence charSequence = "";
        if (hLWBaseViewHolder != null) {
            int i = R.id.tv_title;
            CharSequence actName = oneDollarResponse.getActName();
            if (actName == null) {
                actName = charSequence;
            }
            hLWBaseViewHolder.setText(i, actName);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.rv_lable, TextUtils.isEmpty(oneDollarResponse.getActAddr()) ^ true);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = R.id.rv_lable;
            String actAddr = oneDollarResponse.getActAddr();
            if (actAddr != null) {
                charSequence = actAddr;
            }
            hLWBaseViewHolder.setText(i2, charSequence);
        }
        initBanner(hLWBaseViewHolder, oneDollarResponse);
        setStatus(hLWBaseViewHolder, oneDollarResponse);
        oneDollarResponse = null;
        RoundLinearLayout roundLinearLayout = hLWBaseViewHolder != null ? (RoundLinearLayout) hLWBaseViewHolder.getView(R.id.rl_layout) : null;
        if (roundLinearLayout != null) {
            RoundViewDelegate delegate = roundLinearLayout.getDelegate();
            if (delegate != null) {
                delegate.setGradient(R.style.gradient_1yuan_bg);
            }
        }
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(R.id.tv_record) : null;
        if (textView != null) {
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                paint.setFlags(8);
            }
        }
        if (textView != null) {
            TextPaint paint2 = textView.getPaint();
            if (paint2 != null) {
                paint2.setAntiAlias(true);
            }
        }
        IntRef intRef = new IntRef();
        if (hLWBaseViewHolder != null) {
            oneDollarResponse = Integer.valueOf(hLWBaseViewHolder.getLayoutPosition());
        }
        Intrinsics.checkNotNull(oneDollarResponse);
        intRef.element = oneDollarResponse.intValue() - getHeaderLayoutCount();
        hLWBaseViewHolder.setOnClickListener(R.id.tv_record, new OneDollarDatingAdapter$convert$1(this, intRef));
        AmountInvestedView amountInvestedView = (AmountInvestedView) hLWBaseViewHolder.getView(R.id.aiv_view);
        if (amountInvestedView != null) {
            amountInvestedView.setmInvestListener(new OneDollarDatingAdapter$convert$2(this, intRef));
        }
        CountDownView countDownView = (CountDownView) hLWBaseViewHolder.getView(R.id.cdv_time);
        if (countDownView != null) {
            i2 = this.countDownViews.size() - 1;
            i = intRef.element;
            if (i2 >= i) {
                this.countDownViews.set(i, countDownView);
            } else {
                this.countDownViews.add(countDownView);
            }
        }
        countDownView = (CountDownView) hLWBaseViewHolder.getView(R.id.cdv_time);
        if (countDownView != null) {
            countDownView.setListener(new OneDollarDatingAdapter$convert$4(this, intRef, hLWBaseViewHolder));
        }
    }

    private final void initBanner(HLWBaseViewHolder hLWBaseViewHolder, OneDollarResponse oneDollarResponse) {
        Object imgsPath = oneDollarResponse.getImgsPath();
        if (imgsPath == null) {
            imgsPath = new ArrayList();
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        if (r0 != null) {
            for (String str : r0) {
                String str2 = "";
                arrayList.add(str2);
                BannerData bannerData = new BannerData();
                bannerData.setBannerUrl(str);
                bannerData.setTitle(str2);
                bannerData.setData(str2);
                if (oneDollarResponse.getAptStatus() == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
                    bannerData.setPlaceholderResId(R.mipmap.oneyuan_comingsoon_bg);
                    bannerData.setBannerUrl(str2);
                }
                arrayList2.add(bannerData);
            }
        }
        oneDollarResponse = null;
        hLWBaseViewHolder = hLWBaseViewHolder != null ? (Banner) hLWBaseViewHolder.getView(R.id.banner) : null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder = hLWBaseViewHolder.setBannerTitles(arrayList);
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder = hLWBaseViewHolder.setAutoPlay(true);
                if (hLWBaseViewHolder != null) {
                    if (r0 != null) {
                        oneDollarResponse = Integer.valueOf(r0.size());
                    }
                    hLWBaseViewHolder = hLWBaseViewHolder.setOffscreenPageLimit(oneDollarResponse.intValue());
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder = hLWBaseViewHolder.setPages(arrayList2, new BannerViewHolder());
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder = hLWBaseViewHolder.setIndicatorGravity(6);
                            if (hLWBaseViewHolder != null) {
                                hLWBaseViewHolder = hLWBaseViewHolder.setOnBannerClickListener(OneDollarDatingAdapter$initBanner$2.INSTANCE);
                                if (hLWBaseViewHolder != null) {
                                    hLWBaseViewHolder.start();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void setStatus(HLWBaseViewHolder hLWBaseViewHolder, OneDollarResponse oneDollarResponse) {
        AmountInvestedView amountInvestedView = null;
        LinearLayout linearLayout = hLWBaseViewHolder != null ? (ActivityEndView) hLWBaseViewHolder.getView(R.id.aev_view) : null;
        OneYuanProgressView oneYuanProgressView = hLWBaseViewHolder != null ? (OneYuanProgressView) hLWBaseViewHolder.getView(R.id.oyp_progress) : null;
        if (oneYuanProgressView != null) {
            oneYuanProgressView.setAmount(oneDollarResponse.getActAmount() / 100, oneDollarResponse.getBaseAmount() / 100);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (linearLayout != null) {
            linearLayout.setType(oneDollarResponse.getAptStatus());
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_record, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.aev_view, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.aiv_view, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.cdv_time, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.oyp_progress, true);
        }
        int aptStatus = oneDollarResponse.getAptStatus();
        String str = "";
        if (aptStatus == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
            if (linearLayout != null) {
                oneDollarResponse = oneDollarResponse.getStartTime();
                if (oneDollarResponse == null) {
                    oneDollarResponse = str;
                }
                linearLayout.setStartTime(oneDollarResponse);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.tv_record, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.oyp_progress, false);
            }
        } else if (aptStatus == OneDollarResponse.Companion.getACTIVITY_AWARD()) {
            if (linearLayout != null) {
                hLWBaseViewHolder = oneDollarResponse.getInvitationCode();
                if (hLWBaseViewHolder == null) {
                    hLWBaseViewHolder = str;
                }
                linearLayout.setInvacationData(hLWBaseViewHolder);
            }
        } else if (aptStatus != OneDollarResponse.Companion.getACTIVITY_REFUND()) {
            if (aptStatus == OneDollarResponse.Companion.getACTIVITY_PROCESSING()) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.aev_view, false);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.cdv_time, true);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.aiv_view, true);
                }
                CountDownView countDownView = hLWBaseViewHolder != null ? (CountDownView) hLWBaseViewHolder.getView(R.id.cdv_time) : null;
                if (countDownView != null) {
                    countDownView.startCountDownTime(oneDollarResponse.getRemainingSeconds());
                }
                if (hLWBaseViewHolder != null) {
                    amountInvestedView = (AmountInvestedView) hLWBaseViewHolder.getView(R.id.aiv_view);
                }
                if (amountInvestedView != null) {
                    amountInvestedView.setTotalInvestedMoney(oneDollarResponse.getActAmount(), oneDollarResponse.getBettingAmount());
                    return;
                }
                return;
            }
            hLWBaseViewHolder = OneDollarResponse.Companion.getACTIVITY_END();
        }
    }

    public void setNewData(@Nullable List<OneDollarResponse> list) {
        super.setNewData(list);
        list = this.countDownViews;
        if (list != null) {
            if (list.isEmpty() == null) {
                list = null;
                if (list == null) {
                    this.countDownViews = new ArrayList();
                } else {
                    this.countDownViews.clear();
                }
            }
        }
        list = true;
        if (list == null) {
            this.countDownViews.clear();
        } else {
            this.countDownViews = new ArrayList();
        }
    }

    public final void destoryCountDownTimer() {
        for (CountDownView destroyCountDownTime : this.countDownViews) {
            destroyCountDownTime.destroyCountDownTime();
        }
    }
}
