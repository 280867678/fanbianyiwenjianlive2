package com.seven.movie.community.mvp.p073ui.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.community.C4333R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, m231d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityItemTagAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "module_community_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityItemTagAdapter */
/* loaded from: classes11.dex */
public final class CommunityItemTagAdapter extends HLWBaseAdapter<TagDto, HLWBaseViewHolder> {
    public CommunityItemTagAdapter() {
        super(C4333R.C4340layout.item_community_content_tag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull final TagDto model) {
        final RoundTextView roundTextView;
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(model, "model");
        if (hLWBaseViewHolder != null && (roundTextView = (RoundTextView) hLWBaseViewHolder.getView(C4333R.C4338id.rtv_tag)) != null) {
            String tagName = model.getTagName();
            String str = null;
            if (tagName != null) {
                startsWith$default = StringsKt__StringsJVMKt.startsWith$default(tagName, "$", false, 2, null);
                if (!startsWith$default) {
                    tagName = '#' + tagName;
                }
                str = tagName;
            }
            roundTextView.setText(str);
            roundTextView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityItemTagAdapter$convert$$inlined$let$lambda$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    if (RoundTextView.this.getContext() != null) {
                        StartActivityUtils.startBlogTag(model.getTagId(), model.getTagName());
                    }
                }
            });
        }
    }
}
