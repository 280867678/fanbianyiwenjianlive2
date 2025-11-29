package com.seven.movie.home.mvp.ui.adapter.content.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.model.entity.rep.PageItem;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u001a\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/provider/MultiSizeItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "type", "", "(I)V", "checkValidTime", "", "formatData", "", "", "convert", "", "holder", "data", "p2", "validTime", "", "formatTime", "time", "isFullSize", "layout", "supportValid", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MultiSizeItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private final int type;

    public MultiSizeItemProvider(int i) {
        this.type = i;
    }

    public int layout() {
        int i = this.type;
        if (i == 1) {
            return R.layout.item_home_content_full_size;
        }
        if (i == 2) {
            return R.layout.item_home_content_half_size;
        }
        if (i == 3) {
            return R.layout.item_home_content_big_size;
        }
        if (i == 4) {
            return R.layout.item_home_content_medium_size;
        }
        if (i != 5) {
            return 0;
        }
        return R.layout.item_home_content_small_size;
    }

    public int viewType() {
        return this.type;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(multiTypeItem, "data");
        i = hLWBaseViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(i, "holder.itemView");
        i.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        PageItem pageItem = (PageItem) multiTypeItem.getData();
        if (pageItem != null) {
            i = pageItem.getImgUrl();
            if (i != 0) {
                if (isFullSize()) {
                    new HImageConfig(this.mContext).loadAutoImgSize((ImageView) hLWBaseViewHolder.getView(R.id.item_image), i, new View[]{hLWBaseViewHolder.getView(R.id.card_view)});
                } else {
                    new HImageConfig(this.mContext).loadImg((ImageView) hLWBaseViewHolder.getView(R.id.item_image), i);
                }
            }
            if (supportValid() != 0) {
                List formatData = formatData(pageItem.getValidTime());
                boolean checkValidTime = checkValidTime(formatData);
                hLWBaseViewHolder.setGone(R.id.ll_item_valid, checkValidTime);
                if (checkValidTime) {
                    i = formatTime(formatData);
                    if (i != 0) {
                        hLWBaseViewHolder.setText(R.id.tv_item_time_start, (CharSequence) i.get(0));
                        hLWBaseViewHolder.setText(R.id.tv_item_time_end, (CharSequence) i.get(1));
                    }
                    hLWBaseViewHolder.setText(R.id.tv_item_title, pageItem.getName());
                }
            }
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_item_container});
        }
    }

    private final List<Long> formatData(String str) {
        Object obj;
        String str2;
        if (str != null) {
            if (str.length() != 0) {
                obj = null;
                if (obj == null) {
                    str2 = ",";
                    if (StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null).size() == 2) {
                        str = StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null);
                        long j = (long) 1000;
                        long parseLong = Long.parseLong((String) str.get(0)) * j;
                        long parseLong2 = Long.parseLong((String) str.get(1)) * j;
                        return CollectionsKt.listOf(new Long[]{Long.valueOf(parseLong), Long.valueOf(parseLong2)});
                    }
                }
                return null;
            }
        }
        obj = 1;
        if (obj == null) {
            str2 = ",";
            if (StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null).size() == 2) {
                str = StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null);
                long j2 = (long) 1000;
                long parseLong3 = Long.parseLong((String) str.get(0)) * j2;
                long parseLong22 = Long.parseLong((String) str.get(1)) * j2;
                return CollectionsKt.listOf(new Long[]{Long.valueOf(parseLong3), Long.valueOf(parseLong22)});
            }
        }
        return null;
    }

    private final boolean checkValidTime(List<Long> list) {
        Object obj;
        long longValue;
        long longValue2;
        long diffServerTime;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj != null) {
                    return false;
                }
                longValue = ((Number) list.get(0)).longValue();
                longValue2 = ((Number) list.get(1)).longValue();
                list = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(list, "MMKVSessionManager.getDefault()");
                diffServerTime = list.getDiffServerTime() * ((long) 1000);
                if (longValue > diffServerTime) {
                    return false;
                }
                if (longValue2 < diffServerTime) {
                    return true;
                }
                return false;
            }
        }
        obj = 1;
        if (obj != null) {
            return false;
        }
        longValue = ((Number) list.get(0)).longValue();
        longValue2 = ((Number) list.get(1)).longValue();
        list = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(list, "MMKVSessionManager.getDefault()");
        diffServerTime = list.getDiffServerTime() * ((long) 1000);
        if (longValue > diffServerTime) {
            return false;
        }
        if (longValue2 < diffServerTime) {
            return false;
        }
        return true;
    }

    private final List<String> formatTime(List<Long> list) {
        Object obj;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj != null) {
                    return null;
                }
                return CollectionsKt.listOf(new String[]{formatTime(((Number) list.get(0)).longValue()), formatTime(((Number) list.get(1)).longValue())});
            }
        }
        obj = 1;
        if (obj != null) {
            return null;
        }
        return CollectionsKt.listOf(new String[]{formatTime(((Number) list.get(0)).longValue()), formatTime(((Number) list.get(1)).longValue())});
    }

    private final String formatTime(long j) {
        j = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT_2).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(j, "simpleDateFormat.format(Date(time))");
        return j;
    }

    private final boolean isFullSize() {
        return this.type == 1;
    }

    private final boolean supportValid() {
        int i = this.type;
        return i == 2 || i == 3 || i == 4;
    }
}
