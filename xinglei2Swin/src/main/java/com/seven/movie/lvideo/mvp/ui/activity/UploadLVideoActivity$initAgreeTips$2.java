package com.seven.movie.lvideo.mvp.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoActivity$initAgreeTips$2 implements OnClickListener {
    final /* synthetic */ UploadLVideoActivity this$0;

    UploadLVideoActivity$initAgreeTips$2(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public final void onClick(View view) {
        view = new Bundle();
        UploadLVideoPresenter access$getMPresenter$p = UploadLVideoActivity.access$getMPresenter$p(this.this$0);
        view.putInt("type", access$getMPresenter$p != null ? access$getMPresenter$p.getType() : 2);
        StartActivityUtils.uploadExplanation(view);
    }
}
