package com.seven.movie.search.mvp.p101ui.adapter;

import android.widget.TextView;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.search.C5441R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mContent", "getMContent", "()Ljava/lang/String;", "setMContent", "(Ljava/lang/String;)V", "convert", "", "holder", "data", "setContent", UriUtil.LOCAL_CONTENT_SCHEME, "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchContentAdapter */
/* loaded from: classes3.dex */
public final class SearchContentAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    @Nullable
    private String mContent;

    public SearchContentAdapter() {
        super(C5441R.C5448layout.item_content);
    }

    @Nullable
    public final String getMContent() {
        return this.mContent;
    }

    public final void setMContent(@Nullable String str) {
        this.mContent = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull String data) {
        boolean contains$default;
        Intrinsics.checkNotNullParameter(data, "data");
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5441R.C5446id.tv_text, data);
        }
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C5441R.C5446id.tv_text) : null;
        if (textView != null) {
            textView.setText("");
        }
        int length = data.length();
        for (int i = 0; i < length; i++) {
            String str = this.mContent;
            if (str == null) {
                str = "";
            }
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, data.charAt(i), false, 2, (Object) null);
            if (contains$default) {
                if (textView != null) {
                    textView.append(TextStyleUtils.specifyColorStyle(this.mContext, String.valueOf(data.charAt(i)), C5441R.C5444color.color_theme1));
                }
            } else if (textView != null) {
                textView.append(String.valueOf(data.charAt(i)));
            }
        }
    }

    public final void setContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.mContent = content;
    }
}
