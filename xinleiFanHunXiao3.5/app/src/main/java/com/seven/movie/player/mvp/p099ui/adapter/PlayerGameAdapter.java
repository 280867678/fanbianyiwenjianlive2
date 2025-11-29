package com.seven.movie.player.mvp.p099ui.adapter;

import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.chad.library.adapter.base.util.ProviderDelegate;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.player.bean.MultiTypeBaseData;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.mvp.p099ui.adapter.provider.PlayerGameNoMoreProvider;
import com.seven.movie.player.mvp.p099ui.adapter.provider.PlayerGameProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0013\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonservice/player/bean/MultiTypeBaseData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "gameListener", "Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;", "(Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;)V", "data", "", "(Ljava/util/List;)V", "getViewType", "", "registerItemProvider", "", "GameListener", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.adapter.PlayerGameAdapter */
/* loaded from: classes3.dex */
public final class PlayerGameAdapter extends MultipleItemRvAdapter<MultiTypeBaseData, HLWBaseViewHolder> {
    private GameListener gameListener;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;", "", "getGameData", "", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "position", "", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.adapter.PlayerGameAdapter$GameListener */
    /* loaded from: classes3.dex */
    public interface GameListener {
        void getGameData(@NotNull Gamep gamep, int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerGameAdapter(@NotNull List<MultiTypeBaseData> data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerGameAdapter(@NotNull GameListener gameListener) {
        this(new ArrayList());
        Intrinsics.checkNotNullParameter(gameListener, "gameListener");
        this.gameListener = gameListener;
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        ProviderDelegate providerDelegate = this.mProviderDelegate;
        GameListener gameListener = this.gameListener;
        if (gameListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameListener");
        }
        providerDelegate.registerProvider(new PlayerGameProvider(gameListener));
        this.mProviderDelegate.registerProvider(new PlayerGameNoMoreProvider());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@Nullable MultiTypeBaseData multiTypeBaseData) {
        Intrinsics.checkNotNull(multiTypeBaseData);
        return multiTypeBaseData.getPosterType();
    }
}
