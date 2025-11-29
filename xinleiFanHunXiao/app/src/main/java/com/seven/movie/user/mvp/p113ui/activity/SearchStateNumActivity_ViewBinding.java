package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.SideBar;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SearchStateNumActivity_ViewBinding */
/* loaded from: classes6.dex */
public class SearchStateNumActivity_ViewBinding implements Unbinder {
    private SearchStateNumActivity target;

    @UiThread
    public SearchStateNumActivity_ViewBinding(SearchStateNumActivity searchStateNumActivity) {
        this(searchStateNumActivity, searchStateNumActivity.getWindow().getDecorView());
    }

    @UiThread
    public SearchStateNumActivity_ViewBinding(SearchStateNumActivity searchStateNumActivity, View view) {
        this.target = searchStateNumActivity;
        searchStateNumActivity.etSeatch = (EditText) Utils.findRequiredViewAsType(view, C5749R.C5754id.et_user_search, "field 'etSeatch'", EditText.class);
        searchStateNumActivity.sidrbar = (SideBar) Utils.findRequiredViewAsType(view, C5749R.C5754id.sidrbar, "field 'sidrbar'", SideBar.class);
        searchStateNumActivity.ivCancel = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.img_user_cancel, "field 'ivCancel'", ImageView.class);
        searchStateNumActivity.flSearch = (LinearLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.fl_user_search, "field 'flSearch'", LinearLayout.class);
        searchStateNumActivity.mTvCancel = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_cancel, "field 'mTvCancel'", TextView.class);
        searchStateNumActivity.mStatusBar = (StatusBar) Utils.findRequiredViewAsType(view, C5749R.C5754id.sb_title, "field 'mStatusBar'", StatusBar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchStateNumActivity searchStateNumActivity = this.target;
        if (searchStateNumActivity != null) {
            this.target = null;
            searchStateNumActivity.etSeatch = null;
            searchStateNumActivity.sidrbar = null;
            searchStateNumActivity.ivCancel = null;
            searchStateNumActivity.flSearch = null;
            searchStateNumActivity.mTvCancel = null;
            searchStateNumActivity.mStatusBar = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
