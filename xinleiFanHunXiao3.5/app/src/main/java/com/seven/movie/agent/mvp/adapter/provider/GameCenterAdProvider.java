package com.seven.movie.agent.mvp.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/agent/mvp/adapter/provider/GameCenterAdProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/agent/mvp/model/req/MultiTypeData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "position", "", TtmlNode.TAG_LAYOUT, "viewType", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class GameCenterAdProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 6;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_game_center;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeData multiTypeData, int i) {
        if ((multiTypeData != null ? multiTypeData.getData() : null) instanceof PBootADs) {
            multiTypeData.getData();
        }
    }
}
