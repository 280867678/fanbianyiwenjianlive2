package com.seven.movie.community.mvp.ui.adapter;

import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityItemTagAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemTagAdapter extends HLWBaseAdapter<TagDto, HLWBaseViewHolder> {
    public CommunityItemTagAdapter() {
        super(R.layout.item_community_content_tag);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull TagDto tagDto) {
        Intrinsics.checkNotNullParameter(tagDto, "model");
        if (hLWBaseViewHolder != null) {
            RoundTextView roundTextView = (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_tag);
            if (roundTextView != null) {
                String tagName = tagDto.getTagName();
                CharSequence charSequence = null;
                if (tagName != null) {
                    if (!StringsKt.startsWith$default(tagName, "$", false, 2, null)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append('#');
                        stringBuilder.append(tagName);
                        tagName = stringBuilder.toString();
                    }
                    charSequence = tagName;
                }
                roundTextView.setText(charSequence);
                roundTextView.setOnClickListener(new CommunityItemTagAdapter$convert$$inlined$let$lambda$1(roundTextView, tagDto));
            }
        }
    }
}
