package com.seven.movie.home.mvp.p080ui.adapter.live.provider;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.live.bean.LiveItem;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.p080ui.utils.PlayerTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/LiveProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "viewHolder", "model", "position", "", TtmlNode.TAG_LAYOUT, "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.live.provider.LiveProvider */
/* loaded from: classes12.dex */
public final class LiveProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_live_content;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(@NotNull HLWBaseViewHolder viewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        LiveItem liveItem;
        String url;
        String str;
        String str2;
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ImageView imageView = (ImageView) viewHolder.getView(C4541R.C4546id.iv_item_live);
        boolean z = true;
        viewHolder.addOnClickListener(C4541R.C4546id.iv_item_live);
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        View view = viewHolder.getView(C4541R.C4546id.ll_live);
        Intrinsics.checkNotNullExpressionValue(view, "viewHolder.getView<View>(R.id.ll_live)");
        view.setVisibility((multiTypeItem != null ? multiTypeItem.getData() : null) != null ? 0 : 4);
        if (multiTypeItem != null && (liveItem = (LiveItem) multiTypeItem.getData()) != null) {
            String liveCoverUrl = liveItem.liveCoverUrl;
            if (liveCoverUrl != null) {
                Intrinsics.checkNotNullExpressionValue(liveCoverUrl, "liveCoverUrl");
                if (liveCoverUrl.length() != 0) {
                    z = false;
                }
                if (!z) {
                    url = liveItem.liveCoverUrl;
                    if (url != null) {
                        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null);
                        if (!startsWith$default) {
                            StringBuilder sb = new StringBuilder();
                            ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
                            Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
                            sb.append(channelInfo.getLiveDownloadDomain());
                            sb.append(url);
                            url = sb.toString();
                        }
                        hImageConfig.providerPlaceholderPosterVertical();
                        PlayerTransform playerTransform = PlayerTransform.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(url, "url");
                        hImageConfig.loadAutoImgSize(imageView, playerTransform.checkLiveUrl(url), new View[0]);
                    }
                    if (liveItem.nickname != null) {
                        View view2 = viewHolder.getView(C4541R.C4546id.tv_item_name);
                        Intrinsics.checkNotNullExpressionValue(view2, "viewHolder.getView<TextView>(R.id.tv_item_name)");
                        ((TextView) view2).setText(liveItem.nickname);
                    }
                    str = liveItem.topic;
                    if (str != null) {
                        View view3 = viewHolder.getView(C4541R.C4546id.tv_item_title);
                        Intrinsics.checkNotNullExpressionValue(view3, "viewHolder.getView<TextView>(R.id.tv_item_title)");
                        ((TextView) view3).setText(str);
                    }
                    str2 = liveItem.popularity;
                    if (str2 == null) {
                        View view4 = viewHolder.getView(C4541R.C4546id.tv_count_num);
                        Intrinsics.checkNotNullExpressionValue(view4, "viewHolder.getView<TextView>(R.id.tv_count_num)");
                        ((TextView) view4).setText(str2);
                        return;
                    }
                    return;
                }
            }
            url = liveItem.avatar;
            if (url != null) {
            }
            if (liveItem.nickname != null) {
            }
            str = liveItem.topic;
            if (str != null) {
            }
            str2 = liveItem.popularity;
            if (str2 == null) {
            }
        }
    }
}
