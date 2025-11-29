package com.seven.movie.home.mvp.p080ui.adapter.live.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4540R;
import kotlin.Metadata;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m231d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/LiveProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "viewHolder", "model", "position", "", TtmlNode.TAG_LAYOUT, "viewType", "module_home_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.live.provider.LiveProvider */
/* loaded from: classes12.dex */
public final class LiveProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4540R.C4547layout.item_home_live_content;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void convert(@org.jetbrains.annotations.NotNull com.seven.movie.commonres.recyclerview.HLWBaseViewHolder r7, @org.jetbrains.annotations.Nullable com.seven.movie.commonres.adapter.multihelper.MultiTypeItem r8, int r9) {
        /*
            r6 = this;
            java.lang.String r9 = "viewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r9)
            int r9 = com.seven.movie.home.C4540R.C4545id.iv_item_live
            android.view.View r9 = r7.getView(r9)
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0 = 1
            int[] r1 = new int[r0]
            int r2 = com.seven.movie.home.C4540R.C4545id.iv_item_live
            r3 = 0
            r1[r3] = r2
            r7.addOnClickListener(r1)
            com.seven.movie.commonres.image.HImageConfig r1 = new com.seven.movie.commonres.image.HImageConfig
            android.content.Context r2 = r6.mContext
            r1.<init>(r2)
            int r2 = com.seven.movie.home.C4540R.C4545id.ll_live
            android.view.View r2 = r7.getView(r2)
            java.lang.String r4 = "viewHolder.getView<View>(R.id.ll_live)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r4 = 0
            if (r8 == 0) goto L32
            java.lang.Object r5 = r8.getData()
            goto L33
        L32:
            r5 = r4
        L33:
            if (r5 == 0) goto L37
            r5 = 0
            goto L38
        L37:
            r5 = 4
        L38:
            r2.setVisibility(r5)
            if (r8 == 0) goto Ld7
            java.lang.Object r8 = r8.getData()
            com.seven.movie.commonservice.live.bean.LiveItem r8 = (com.seven.movie.commonservice.live.bean.LiveItem) r8
            if (r8 == 0) goto Ld7
            java.lang.String r2 = r8.liveCoverUrl
            if (r2 == 0) goto L5c
            java.lang.String r5 = "liveCoverUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            int r2 = r2.length()
            if (r2 != 0) goto L55
            goto L56
        L55:
            r0 = 0
        L56:
            if (r0 == 0) goto L59
            goto L5c
        L59:
            java.lang.String r0 = r8.liveCoverUrl
            goto L5e
        L5c:
            java.lang.String r0 = r8.avatar
        L5e:
            if (r0 == 0) goto L99
            r2 = 2
            java.lang.String r5 = "http"
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r0, r5, r3, r2, r4)
            if (r2 == 0) goto L6a
            goto L86
        L6a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            com.seven.movie.commonservice.systemsetting.bean.ChannelInfop r4 = com.seven.movie.common.data.ChannelInfoMgr.getChannelInfo()
            java.lang.String r5 = "ChannelInfoMgr.getChannelInfo()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r4 = r4.getLiveDownloadDomain()
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
        L86:
            r1.providerPlaceholderPosterVertical()
            com.seven.movie.home.mvp.ui.utils.PlayerTransform r2 = com.seven.movie.home.mvp.p080ui.utils.PlayerTransform.INSTANCE
            java.lang.String r4 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.String r0 = r2.checkLiveUrl(r0)
            android.view.View[] r2 = new android.view.View[r3]
            r1.loadAutoImgSize(r9, r0, r2)
        L99:
            java.lang.String r9 = r8.nickname
            if (r9 == 0) goto Laf
            int r9 = com.seven.movie.home.C4540R.C4545id.tv_item_name
            android.view.View r9 = r7.getView(r9)
            java.lang.String r0 = "viewHolder.getView<TextView>(R.id.tv_item_name)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            android.widget.TextView r9 = (android.widget.TextView) r9
            java.lang.String r0 = r8.nickname
            r9.setText(r0)
        Laf:
            java.lang.String r9 = r8.topic
            if (r9 == 0) goto Lc3
            int r0 = com.seven.movie.home.C4540R.C4545id.tv_item_title
            android.view.View r0 = r7.getView(r0)
            java.lang.String r1 = "viewHolder.getView<TextView>(R.id.tv_item_title)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r9)
        Lc3:
            java.lang.String r8 = r8.popularity
            if (r8 == 0) goto Ld7
            int r9 = com.seven.movie.home.C4540R.C4545id.tv_count_num
            android.view.View r7 = r7.getView(r9)
            java.lang.String r9 = "viewHolder.getView<TextView>(R.id.tv_count_num)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r9)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r7.setText(r8)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.p080ui.adapter.live.provider.LiveProvider.convert(com.seven.movie.commonres.recyclerview.HLWBaseViewHolder, com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, int):void");
    }
}
