package com.seven.movie.home.mvp.p080ui.adapter.live.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.p080ui.utils.PlayerTransform;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J$\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002J\u001e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0016¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/RankProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "p2", "", TtmlNode.TAG_LAYOUT, "loadImage", "urlList", "", "", "viewList", "Landroid/widget/ImageView;", "setCharmAvatarList", "it", "setStrengthAvatarList", "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.live.provider.RankProvider */
/* loaded from: classes12.dex */
public final class RankProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 0;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_live_rank;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable MultiTypeItem multiTypeItem, int i) {
        ActorRanking actorRanking;
        int i2;
        List<String> list;
        List<String> list2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (multiTypeItem != null && (actorRanking = (ActorRanking) multiTypeItem.getData()) != null) {
            View view = holder.getView(C4541R.C4546id.ll_rank);
            Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.ll_rank)");
            List<String> list3 = actorRanking.charmAvatarList;
            if (list3 == null || list3.isEmpty()) {
                List<String> list4 = actorRanking.strengthAvatarList;
                if (list4 == null || list4.isEmpty()) {
                    i2 = 8;
                    view.setVisibility(i2);
                    list = actorRanking.charmAvatarList;
                    if (!(list != null || list.isEmpty())) {
                        List<String> list5 = actorRanking.charmAvatarList;
                        Intrinsics.checkNotNullExpressionValue(list5, "it.charmAvatarList");
                        setCharmAvatarList(holder, list5);
                        holder.addOnClickListener(C4541R.C4546id.ll_charm);
                    }
                    list2 = actorRanking.strengthAvatarList;
                    if (list2 != null || list2.isEmpty()) {
                        List<String> list6 = actorRanking.strengthAvatarList;
                        Intrinsics.checkNotNullExpressionValue(list6, "it.strengthAvatarList");
                        setStrengthAvatarList(holder, list6);
                        holder.addOnClickListener(C4541R.C4546id.ll_strength);
                        return;
                    }
                    return;
                }
            }
            i2 = 0;
            view.setVisibility(i2);
            list = actorRanking.charmAvatarList;
            if (!(list != null || list.isEmpty())) {
            }
            list2 = actorRanking.strengthAvatarList;
            if (list2 != null || list2.isEmpty()) {
            }
        }
    }

    private final void setCharmAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        List<? extends ImageView> listOf;
        View view = hLWBaseViewHolder.getView(C4541R.C4546id.rl_top_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_top_1)");
        view.setVisibility(0);
        View view2 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_top_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_top_1)");
        View view3 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_top_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_top_2)");
        View view4 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_top_3);
        Intrinsics.checkNotNullExpressionValue(view4, "holder.getView(R.id.iv_top_3)");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{(ImageView) view2, (ImageView) view3, (ImageView) view4});
        loadImage(list, listOf);
    }

    private final void setStrengthAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        List<? extends ImageView> listOf;
        View view = hLWBaseViewHolder.getView(C4541R.C4546id.rl_strength_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_strength_1)");
        view.setVisibility(0);
        View view2 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_strength_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_strength_1)");
        View view3 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_strength_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_strength_2)");
        View view4 = hLWBaseViewHolder.getView(C4541R.C4546id.iv_strength_3);
        Intrinsics.checkNotNullExpressionValue(view4, "holder.getView(R.id.iv_strength_3)");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{(ImageView) view2, (ImageView) view3, (ImageView) view4});
        loadImage(list, listOf);
    }

    private final void loadImage(List<String> list, List<? extends ImageView> list2) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerSmallAvatar();
        int i = 0;
        for (Object obj : list) {
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i < list2.size()) {
                ImageView imageView = (ImageView) list2.get(i);
                imageView.setVisibility(0);
                hImageConfig.loadImg(imageView, PlayerTransform.INSTANCE.checkLiveUrl(str), true);
            } else {
                return;
            }
        }
    }
}
