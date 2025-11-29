package com.seven.movie.lvideo.mvp.p093ui.adapter;

import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001d\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\tj\b\u0012\u0004\u0012\u00020\u0002`\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/adapter/BaseLVideoNewAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "lVideoItemOnClick", "Lcom/seven/movie/lvideo/mvp/mgr/LVideoItemOnClick;", "(Lcom/seven/movie/lvideo/mvp/mgr/LVideoItemOnClick;)V", "data", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "baseLVideoProvider", "Lcom/seven/movie/lvideo/mvp/ui/adapter/BaseLVideoProvider;", "getViewType", "", "model", "registerItemProvider", "", "setHideOperate", "hide", "", "setSearchKey", "searchKey", "", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.BaseLVideoNewAdapter */
/* loaded from: classes14.dex */
public class BaseLVideoNewAdapter extends MultipleItemRvAdapter<MultiTypeData, HLWBaseViewHolder> {
    private BaseLVideoProvider baseLVideoProvider;
    private LVideoItemOnClick lVideoItemOnClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLVideoNewAdapter(@NotNull ArrayList<MultiTypeData> data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public BaseLVideoNewAdapter() {
        this(new ArrayList());
        finishInitialize();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseLVideoNewAdapter(@NotNull LVideoItemOnClick lVideoItemOnClick) {
        this(new ArrayList());
        Intrinsics.checkNotNullParameter(lVideoItemOnClick, "lVideoItemOnClick");
        this.lVideoItemOnClick = lVideoItemOnClick;
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.baseLVideoProvider = new BaseLVideoProvider(this.lVideoItemOnClick);
        this.mProviderDelegate.registerProvider(this.baseLVideoProvider);
        this.mProviderDelegate.registerProvider(new LVideoAdProvider(this.lVideoItemOnClick));
        this.mProviderDelegate.registerProvider(new LVideoTextAdProvider(this.lVideoItemOnClick));
    }

    public final void setHideOperate(boolean z) {
        BaseLVideoProvider baseLVideoProvider = this.baseLVideoProvider;
        if (baseLVideoProvider != null) {
            baseLVideoProvider.hideOperate = z;
        }
    }

    public final void setSearchKey(@Nullable String str) {
        BaseLVideoProvider baseLVideoProvider = this.baseLVideoProvider;
        if (baseLVideoProvider != null) {
            baseLVideoProvider.setSearchKey(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@NotNull MultiTypeData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model.getPosterType();
    }
}
