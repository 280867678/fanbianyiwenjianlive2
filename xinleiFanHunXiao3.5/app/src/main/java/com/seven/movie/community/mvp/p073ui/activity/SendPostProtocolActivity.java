package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.CommonPresenter;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.community.C4334R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/SendPostProtocolActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/common/base/CommonPresenter;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.SendPostProtocolActivity */
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_send_post_protocol;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("发帖须知");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        int intExtra = getIntent().getIntExtra("type", 3);
        TextView tv_protocol = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_protocol);
        Intrinsics.checkNotNullExpressionValue(tv_protocol, "tv_protocol");
        tv_protocol.setText(getResources().getString(intExtra == 3 ? C4334R.string.post_protocol : C4334R.string.apply_movie_protocol));
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_post_protocol)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.SendPostProtocolActivity$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                Intent intent = new Intent();
                intent.putExtra(PostCommunityActivity.RESULT_PROTOCOL_AGREE, true);
                SendPostProtocolActivity.this.setResult(-1, intent);
                SendPostProtocolActivity.this.finish();
            }
        });
    }
}
