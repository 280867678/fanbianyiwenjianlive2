package com.seven.movie.home.mvp.ui.adapter.live.provider;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.live.bean.LiveItem;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.ui.utils.PlayerTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/LiveProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "viewHolder", "model", "position", "", "layout", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LiveProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return 1;
    }

    public int layout() {
        return R.layout.item_home_live_content;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "viewHolder");
        ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_item_live);
        int i2 = 1;
        hLWBaseViewHolder.addOnClickListener(new int[]{R.id.iv_item_live});
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        View view = hLWBaseViewHolder.getView(R.id.ll_live);
        Intrinsics.checkNotNullExpressionValue(view, "viewHolder.getView<View>(R.id.ll_live)");
        view.setVisibility((multiTypeItem != null ? multiTypeItem.getData() : null) != null ? 0 : 4);
        if (multiTypeItem != null) {
            LiveItem liveItem = (LiveItem) multiTypeItem.getData();
            if (liveItem != null) {
                String str;
                StringBuilder stringBuilder;
                ChannelInfop channelInfo;
                PlayerTransform playerTransform;
                View view2;
                CharSequence charSequence = liveItem.liveCoverUrl;
                if (charSequence != null) {
                    Intrinsics.checkNotNullExpressionValue(charSequence, "liveCoverUrl");
                    if (charSequence.length() != 0) {
                        i2 = 0;
                    }
                    if (i2 == 0) {
                        str = liveItem.liveCoverUrl;
                        if (str != null) {
                            if (StringsKt.startsWith$default(str, "http", false, 2, null)) {
                                stringBuilder = new StringBuilder();
                                channelInfo = ChannelInfoMgr.getChannelInfo();
                                Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
                                stringBuilder.append(channelInfo.getLiveDownloadDomain());
                                stringBuilder.append(str);
                                str = stringBuilder.toString();
                            }
                            hImageConfig.providerPlaceholderPosterVertical();
                            playerTransform = PlayerTransform.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(str, "url");
                            hImageConfig.loadAutoImgSize(imageView, playerTransform.checkLiveUrl(str), new View[0]);
                        }
                        if (liveItem.nickname != 0) {
                            i = hLWBaseViewHolder.getView(R.id.tv_item_name);
                            Intrinsics.checkNotNullExpressionValue(i, "viewHolder.getView<TextView>(R.id.tv_item_name)");
                            ((TextView) i).setText(liveItem.nickname);
                        }
                        i = liveItem.topic;
                        if (i != 0) {
                            view2 = hLWBaseViewHolder.getView(R.id.tv_item_title);
                            Intrinsics.checkNotNullExpressionValue(view2, "viewHolder.getView<TextView>(R.id.tv_item_title)");
                            ((TextView) view2).setText(i);
                        }
                        multiTypeItem = liveItem.popularity;
                        if (multiTypeItem != null) {
                            hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.tv_count_num);
                            Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "viewHolder.getView<TextView>(R.id.tv_count_num)");
                            ((TextView) hLWBaseViewHolder).setText(multiTypeItem);
                        }
                    }
                }
                str = liveItem.avatar;
                if (str != null) {
                    if (StringsKt.startsWith$default(str, "http", false, 2, null)) {
                        stringBuilder = new StringBuilder();
                        channelInfo = ChannelInfoMgr.getChannelInfo();
                        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
                        stringBuilder.append(channelInfo.getLiveDownloadDomain());
                        stringBuilder.append(str);
                        str = stringBuilder.toString();
                    }
                    hImageConfig.providerPlaceholderPosterVertical();
                    playerTransform = PlayerTransform.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(str, "url");
                    hImageConfig.loadAutoImgSize(imageView, playerTransform.checkLiveUrl(str), new View[0]);
                }
                if (liveItem.nickname != 0) {
                    i = hLWBaseViewHolder.getView(R.id.tv_item_name);
                    Intrinsics.checkNotNullExpressionValue(i, "viewHolder.getView<TextView>(R.id.tv_item_name)");
                    ((TextView) i).setText(liveItem.nickname);
                }
                i = liveItem.topic;
                if (i != 0) {
                    view2 = hLWBaseViewHolder.getView(R.id.tv_item_title);
                    Intrinsics.checkNotNullExpressionValue(view2, "viewHolder.getView<TextView>(R.id.tv_item_title)");
                    ((TextView) view2).setText(i);
                }
                multiTypeItem = liveItem.popularity;
                if (multiTypeItem != null) {
                    hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.tv_count_num);
                    Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "viewHolder.getView<TextView>(R.id.tv_count_num)");
                    ((TextView) hLWBaseViewHolder).setText(multiTypeItem);
                }
            }
        }
    }
}
