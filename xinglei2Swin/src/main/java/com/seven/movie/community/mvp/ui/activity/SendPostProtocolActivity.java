package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.CommonPresenter;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/SendPostProtocolActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/common/base/CommonPresenter;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SendPostProtocolActivity extends HLWBaseActivity<CommonPresenter> {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
    }

    protected int getLayoutId() {
        return R.layout.activity_send_post_protocol;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("发帖须知");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        int intExtra = getIntent().getIntExtra("type", 3);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_protocol);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_protocol");
        textView.setText(getResources().getString(intExtra == 3 ? R.string.post_protocol : R.string.apply_movie_protocol));
        ((RoundTextView) _$_findCachedViewById(R.id.rtv_post_protocol)).setOnClickListener(new SendPostProtocolActivity$initWidget$1(this));
    }
}
