package com.seven.movie.search.mvp.ui.adapter;

import android.widget.TextView;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.search.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mContent", "getMContent", "()Ljava/lang/String;", "setMContent", "(Ljava/lang/String;)V", "convert", "", "holder", "data", "setContent", "content", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchContentAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    @Nullable
    private String mContent;

    public SearchContentAdapter() {
        super(R.layout.item_content);
    }

    @Nullable
    public final String getMContent() {
        return this.mContent;
    }

    public final void setMContent(@Nullable String str) {
        this.mContent = str;
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_text, str);
        }
        hLWBaseViewHolder = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(R.id.tv_text) : null;
        CharSequence charSequence = "";
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(charSequence);
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            CharSequence charSequence2 = this.mContent;
            if (charSequence2 == null) {
                charSequence2 = charSequence;
            }
            if (StringsKt.contains$default(charSequence2, str.charAt(i), false, 2, null)) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.append(TextStyleUtils.specifyColorStyle(this.mContext, String.valueOf(str.charAt(i)), R.color.color_theme1));
                }
            } else if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.append(String.valueOf(str.charAt(i)));
            }
        }
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        this.mContent = str;
    }
}
