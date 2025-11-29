package com.seven.movie.lvideo.mvp.ui.activity;

import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.seven.movie.lvideo.mvp.ui.widget.VideoTagView.SelectTagsListener;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "selectTags", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "kotlin.jvm.PlatformType", "", "selectTagsData"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoActivity$initView$4 implements SelectTagsListener {
    final /* synthetic */ UploadLVideoActivity this$0;

    UploadLVideoActivity$initView$4(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public final void selectTagsData(List<TagBean> list) {
        this.this$0.hasTag = list.size() > null ? true : null;
        this.this$0.setSubmitInfo();
    }
}
