package com.seven.movie.home.mvp.p080ui.adapter.content.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.model.entity.rep.PageItem;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u001a\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/provider/MultiSizeItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "type", "", "(I)V", "checkValidTime", "", "formatData", "", "", "convert", "", "holder", "data", "p2", "validTime", "", "formatTime", AopConstants.TIME_KEY, "isFullSize", TtmlNode.TAG_LAYOUT, "supportValid", "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.content.provider.MultiSizeItemProvider */
/* loaded from: classes12.dex */
public final class MultiSizeItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private final int type;

    public MultiSizeItemProvider(int i) {
        this.type = i;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        int i = this.type;
        if (i == 1) {
            return C4541R.C4548layout.item_home_content_full_size;
        }
        if (i == 2) {
            return C4541R.C4548layout.item_home_content_half_size;
        }
        if (i == 3) {
            return C4541R.C4548layout.item_home_content_big_size;
        }
        if (i == 4) {
            return C4541R.C4548layout.item_home_content_medium_size;
        }
        if (i != 5) {
            return 0;
        }
        return C4541R.C4548layout.item_home_content_small_size;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return this.type;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull MultiTypeItem data, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        view.setVisibility(data.getData() == null ? 4 : 0);
        PageItem pageItem = (PageItem) data.getData();
        if (pageItem != null) {
            String imgUrl = pageItem.getImgUrl();
            if (imgUrl != null) {
                if (isFullSize()) {
                    new HImageConfig(this.mContext).loadAutoImgSize((ImageView) holder.getView(C4541R.C4546id.item_image), imgUrl, holder.getView(C4541R.C4546id.card_view));
                } else {
                    new HImageConfig(this.mContext).loadImg((ImageView) holder.getView(C4541R.C4546id.item_image), imgUrl);
                }
            }
            if (supportValid()) {
                List<Long> formatData = formatData(pageItem.getValidTime());
                boolean checkValidTime = checkValidTime(formatData);
                holder.setGone(C4541R.C4546id.ll_item_valid, checkValidTime);
                if (checkValidTime) {
                    List<String> formatTime = formatTime(formatData);
                    if (formatTime != null) {
                        holder.setText(C4541R.C4546id.tv_item_time_start, formatTime.get(0));
                        holder.setText(C4541R.C4546id.tv_item_time_end, formatTime.get(1));
                    }
                    holder.setText(C4541R.C4546id.tv_item_title, pageItem.getName());
                }
            }
            holder.addOnClickListener(C4541R.C4546id.ll_item_container);
        }
    }

    private final List<Long> formatData(String str) {
        List split$default;
        List split$default2;
        List<Long> listOf;
        if (!(str == null || str.length() == 0)) {
            split$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{CommonUtils.COMMA_STR}, false, 0, 6, (Object) null);
            if (split$default.size() == 2) {
                split$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{CommonUtils.COMMA_STR}, false, 0, 6, (Object) null);
                long j = 1000;
                listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(Long.parseLong((String) split$default2.get(0)) * j), Long.valueOf(Long.parseLong((String) split$default2.get(1)) * j)});
                return listOf;
            }
        }
        return null;
    }

    private final boolean checkValidTime(List<Long> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        long longValue = list.get(0).longValue();
        long longValue2 = list.get(1).longValue();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        long diffServerTime = sessionManager.getDiffServerTime() * 1000;
        return longValue <= diffServerTime && longValue2 >= diffServerTime;
    }

    private final List<String> formatTime(List<Long> list) {
        List<String> listOf;
        if (list == null || list.isEmpty()) {
            return null;
        }
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{formatTime(list.get(0).longValue()), formatTime(list.get(1).longValue())});
        return listOf;
    }

    private final String formatTime(long j) {
        String format = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT_2).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(format, "simpleDateFormat.format(Date(time))");
        return format;
    }

    private final boolean isFullSize() {
        return this.type == 1;
    }

    private final boolean supportValid() {
        int i = this.type;
        return i == 2 || i == 3 || i == 4;
    }
}
