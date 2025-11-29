package com.seven.movie.home.mvp.p080ui.adapter.live.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.p080ui.utils.PlayerTransform;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J$\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002J\u001e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0016¨\u0006\u0016"}, m231d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/RankProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "p2", "", TtmlNode.TAG_LAYOUT, "loadImage", "urlList", "", "", "viewList", "Landroid/widget/ImageView;", "setCharmAvatarList", "it", "setStrengthAvatarList", "viewType", "module_home_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.live.provider.RankProvider */
/* loaded from: classes12.dex */
public final class RankProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 0;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4540R.C4547layout.item_home_live_rank;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void convert(@org.jetbrains.annotations.NotNull com.seven.movie.commonres.recyclerview.HLWBaseViewHolder r4, @org.jetbrains.annotations.Nullable com.seven.movie.commonres.adapter.multihelper.MultiTypeItem r5, int r6) {
        /*
            r3 = this;
            java.lang.String r6 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
            if (r5 == 0) goto L89
            java.lang.Object r5 = r5.getData()
            com.seven.movie.commonservice.live.bean.ActorRanking r5 = (com.seven.movie.commonservice.live.bean.ActorRanking) r5
            if (r5 == 0) goto L89
            int r6 = com.seven.movie.home.C4540R.C4545id.ll_rank
            android.view.View r6 = r4.getView(r6)
            java.lang.String r0 = "holder.getView<View>(R.id.ll_rank)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.util.List<java.lang.String> r0 = r5.charmAvatarList
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L29
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 == 0) goto L3f
            java.util.List<java.lang.String> r0 = r5.strengthAvatarList
            if (r0 == 0) goto L39
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L37
            goto L39
        L37:
            r0 = 0
            goto L3a
        L39:
            r0 = 1
        L3a:
            if (r0 == 0) goto L3f
            r0 = 8
            goto L40
        L3f:
            r0 = 0
        L40:
            r6.setVisibility(r0)
            java.util.List<java.lang.String> r6 = r5.charmAvatarList
            if (r6 == 0) goto L50
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L4e
            goto L50
        L4e:
            r6 = 0
            goto L51
        L50:
            r6 = 1
        L51:
            if (r6 != 0) goto L66
            java.util.List<java.lang.String> r6 = r5.charmAvatarList
            java.lang.String r0 = "it.charmAvatarList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r3.setCharmAvatarList(r4, r6)
            int[] r6 = new int[r1]
            int r0 = com.seven.movie.home.C4540R.C4545id.ll_charm
            r6[r2] = r0
            r4.addOnClickListener(r6)
        L66:
            java.util.List<java.lang.String> r6 = r5.strengthAvatarList
            if (r6 == 0) goto L73
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L71
            goto L73
        L71:
            r6 = 0
            goto L74
        L73:
            r6 = 1
        L74:
            if (r6 != 0) goto L89
            java.util.List<java.lang.String> r5 = r5.strengthAvatarList
            java.lang.String r6 = "it.strengthAvatarList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r3.setStrengthAvatarList(r4, r5)
            int[] r5 = new int[r1]
            int r6 = com.seven.movie.home.C4540R.C4545id.ll_strength
            r5[r2] = r6
            r4.addOnClickListener(r5)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.p080ui.adapter.live.provider.RankProvider.convert(com.seven.movie.commonres.recyclerview.HLWBaseViewHolder, com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, int):void");
    }

    private final void setCharmAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        List<? extends ImageView> listOf;
        View view = hLWBaseViewHolder.getView(C4540R.C4545id.rl_top_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_top_1)");
        view.setVisibility(0);
        View view2 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_top_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_top_1)");
        View view3 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_top_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_top_2)");
        View view4 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_top_3);
        Intrinsics.checkNotNullExpressionValue(view4, "holder.getView(R.id.iv_top_3)");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{(ImageView) view2, (ImageView) view3, (ImageView) view4});
        loadImage(list, listOf);
    }

    private final void setStrengthAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        List<? extends ImageView> listOf;
        View view = hLWBaseViewHolder.getView(C4540R.C4545id.rl_strength_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_strength_1)");
        view.setVisibility(0);
        View view2 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_strength_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_strength_1)");
        View view3 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_strength_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_strength_2)");
        View view4 = hLWBaseViewHolder.getView(C4540R.C4545id.iv_strength_3);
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
                ImageView imageView = list2.get(i);
                imageView.setVisibility(0);
                hImageConfig.loadImg(imageView, PlayerTransform.INSTANCE.checkLiveUrl(str), true);
            } else {
                return;
            }
        }
    }
}
