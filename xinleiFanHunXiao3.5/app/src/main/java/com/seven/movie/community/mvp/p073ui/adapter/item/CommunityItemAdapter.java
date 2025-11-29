package com.seven.movie.community.mvp.p073ui.adapter.item;

import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "communityItemAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider;", "getCommunityItemAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider;", "setCommunityItemAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider;)V", "getViewType", "", "model", "registerItemProvider", "", "setPageId", "pageId", "showUserInfo", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter */
/* loaded from: classes11.dex */
public final class CommunityItemAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    @Nullable
    private CommunityItemProvider communityItemAdapter;

    public CommunityItemAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    @Nullable
    public final CommunityItemProvider getCommunityItemAdapter() {
        return this.communityItemAdapter;
    }

    public final void setCommunityItemAdapter(@Nullable CommunityItemProvider communityItemProvider) {
        this.communityItemAdapter = communityItemProvider;
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.communityItemAdapter = new CommunityItemProvider();
        this.mProviderDelegate.registerProvider(this.communityItemAdapter);
        this.mProviderDelegate.registerProvider(new CommunityAdsItemProvider());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@NotNull MultiTypeItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model.getItemType();
    }

    public final void showUserInfo(boolean z) {
        CommunityItemProvider communityItemProvider = this.communityItemAdapter;
        if (communityItemProvider != null) {
            communityItemProvider.showUserInfo(z);
        }
    }

    public final void setPageId(int i) {
        CommunityItemProvider communityItemProvider = this.communityItemAdapter;
        if (communityItemProvider != null) {
            communityItemProvider.setPageId(i);
        }
    }
}
