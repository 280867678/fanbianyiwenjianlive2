package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.util.Log;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView;
import com.zzz.ipfssdk.CodeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0005¢\u0006\u0002\u0010\u0007J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0004J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/adapter/LVideoAdProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "lVideoItemOnClick", "Lcom/seven/movie/lvideo/mvp/mgr/LVideoItemOnClick;", "(Lcom/seven/movie/lvideo/mvp/mgr/LVideoItemOnClick;)V", "()V", "hideOperate", "", "getHideOperate", "()Z", "setHideOperate", "(Z)V", "mLVideoItemOnClick", "getMLVideoItemOnClick", "()Lcom/seven/movie/lvideo/mvp/mgr/LVideoItemOnClick;", "setMLVideoItemOnClick", "convert", "", "holder", "multiTypeData", "p2", "", "getLayoutId", TtmlNode.TAG_LAYOUT, "viewType", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.LVideoAdProvider */
/* loaded from: classes14.dex */
public class LVideoAdProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    private boolean hideOperate;
    @Nullable
    private LVideoItemOnClick mLVideoItemOnClick;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 3;
    }

    public LVideoAdProvider() {
    }

    public final boolean getHideOperate() {
        return this.hideOperate;
    }

    public final void setHideOperate(boolean z) {
        this.hideOperate = z;
    }

    @Nullable
    public final LVideoItemOnClick getMLVideoItemOnClick() {
        return this.mLVideoItemOnClick;
    }

    public final void setMLVideoItemOnClick(@Nullable LVideoItemOnClick lVideoItemOnClick) {
        this.mLVideoItemOnClick = lVideoItemOnClick;
    }

    public LVideoAdProvider(@Nullable LVideoItemOnClick lVideoItemOnClick) {
        this();
        this.mLVideoItemOnClick = lVideoItemOnClick;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return getLayoutId();
    }

    protected final int getLayoutId() {
        return C4717R.C4724layout.adapter_little_video;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeData multiTypeData, int i) {
        if ((multiTypeData != null ? multiTypeData.getData() : null) instanceof PBootADs) {
            Object data = multiTypeData.getData();
            if (data != null) {
                PBootADs pBootADs = (PBootADs) data;
                Log.i("VVV", "id: " + pBootADs.getId());
                Intrinsics.checkNotNull(hLWBaseViewHolder);
                View view = hLWBaseViewHolder.getView(C4717R.C4722id.lv_dv_detail);
                Intrinsics.checkNotNullExpressionValue(view, "holder!!.getView(R.id.lv_dv_detail)");
                LVideoPageView lVideoPageView = (LVideoPageView) view;
                if (pBootADs != null) {
                    lVideoPageView.showVideoAd(true);
                    lVideoPageView.setVideoAd(pBootADs);
                    lVideoPageView.setImgThumb(pBootADs.getVideoCover());
                    lVideoPageView.setShareText(NumberUtils.formatNumberToW(CodeState.IPFSSDKCodeTimeout));
                    lVideoPageView.setCommetText(NumberUtils.formatNumberToW(11000));
                    lVideoPageView.setLikeText(NumberUtils.formatNumberToW(18000));
                    lVideoPageView.setUpName(pBootADs.getUpName());
                    lVideoPageView.setImageIcon(pBootADs.getUpPhoto());
                    lVideoPageView.setDescText(pBootADs.getContent(), "广告");
                    lVideoPageView.setAdTitle(pBootADs.getJumpButtonName());
                    lVideoPageView.showFull(false, false);
                    lVideoPageView.showTag(false);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.ad.bean.PBootADs");
        }
    }
}
