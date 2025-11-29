package com.seven.movie.community.mvp.ui.activity;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.widget.flowlayout.FlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagAdapter;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.community.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/seven/movie/community/mvp/ui/activity/PostCommunityActivity$showTag$1", "Lcom/seven/movie/commonres/widget/flowlayout/TagAdapter;", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "getView", "Landroid/view/View;", "parent", "Lcom/seven/movie/commonres/widget/flowlayout/FlowLayout;", "position", "", "data", "setSelected", "", "t", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityActivity$showTag$1 extends TagAdapter<TagRep> {
    final /* synthetic */ int[] $selectTagIds;
    final /* synthetic */ List $tags;
    final /* synthetic */ PostCommunityActivity this$0;

    PostCommunityActivity$showTag$1(PostCommunityActivity postCommunityActivity, int[] iArr, List list, List list2) {
        this.this$0 = postCommunityActivity;
        this.$selectTagIds = iArr;
        this.$tags = list;
        super(list2);
    }

    @NotNull
    public View getView(@Nullable FlowLayout flowLayout, int i, @Nullable TagRep tagRep) {
        flowLayout = LayoutInflater.from(this.this$0.getBaseContext()).inflate(R.layout.item_tag, flowLayout, false);
        if (flowLayout != null) {
            TextView textView = (TextView) flowLayout;
            i = new StringBuilder();
            i.append("# ");
            i.append(tagRep != null ? tagRep.getTagName() : null);
            textView.setText(i.toString());
            return textView;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    public boolean setSelected(int i, @Nullable TagRep tagRep) {
        i = 0;
        tagRep = tagRep != null ? Integer.valueOf(tagRep.getId()) : null;
        if (tagRep != null) {
            tagRep = tagRep.intValue();
            int[] iArr = this.$selectTagIds;
            if (iArr != null) {
                i = Boolean.valueOf(ArraysKt.contains(iArr, tagRep));
            }
        }
        return i != 0 ? i.booleanValue() : false;
    }
}
