package com.slzhibo.library.ui.activity.live;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.db.LightImpressionDBEntity;
import com.slzhibo.library.ui.adapter.AnchorImpressionAdapter;
import com.slzhibo.library.ui.presenter.AnchorImpressionPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerGridItem3;
import com.slzhibo.library.ui.view.iview.IAnchorImpressionView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

public class AnchorImpressionActivity extends BaseActivity<AnchorImpressionPresenter> implements IAnchorImpressionView {
    private String anchorAppId;
    private String anchorId;
    private AnchorImpressionAdapter anchorImpressionAdapter;
    private String anchorOpenId;
    private ImpressionEntity impressionEntity;
    private List<ImpressionEntity> impressionEntityList = new ArrayList();
    private List<String> localIdList;
    private RecyclerView recyclerView;
    private TextView tvAnchorNameTips;

    public void onImpressionListFail() {
    }

    public void onResultError(int i) {
    }

    protected AnchorImpressionPresenter createPresenter() {
        return new AnchorImpressionPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_achieve_activity_anchor_impression;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.tvAnchorNameTips = (TextView) findViewById(R.id.tv_anchor_name);
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        setActivityRightTitle(R.string.fq_achieve_add_anchor_impression, R.string.fq_btn_save, new -$$Lambda$AnchorImpressionActivity$EyEOs_WN-tpyroo1nMsnlTfXwaM());
        initAdapter();
    }

    public /* synthetic */ void lambda$initView$0$AnchorImpressionActivity(View view) {
        view = this.impressionEntityList;
        if (view == null) {
            return;
        }
        if (view.isEmpty() == null) {
            view = this.anchorImpressionAdapter.getDesList();
            String commaSpliceStrByList = StringUtils.getCommaSpliceStrByList(view);
            this.localIdList = ((AnchorImpressionPresenter) this.mPresenter).getLocalLightImpressionList(this.anchorId, this.anchorAppId);
            List list = this.localIdList;
            String str = "";
            if (list != null) {
                if (!list.isEmpty()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (String str2 : this.localIdList) {
                        if (!view.contains(str2)) {
                            stringBuffer.append(str2);
                            stringBuffer.append(",");
                        }
                    }
                    if (stringBuffer.length() != null) {
                        str = stringBuffer.substring(null, stringBuffer.length() - 1);
                    }
                }
            }
            ((AnchorImpressionPresenter) this.mPresenter).updateImpressionList(this.anchorAppId, this.anchorOpenId, commaSpliceStrByList, str);
        }
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.anchorImpressionAdapter = new AnchorImpressionAdapter(R.layout.fq_achieve_item_impression_label, this.impressionEntityList);
        this.recyclerView.addItemDecoration(new RVDividerGridItem3(this.mContext, 17170445));
        this.recyclerView.setAdapter(this.anchorImpressionAdapter);
    }

    public void initData() {
        this.impressionEntity = (ImpressionEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        if (this.impressionEntity != null) {
            this.tvAnchorNameTips.setText(Html.fromHtml(getString(R.string.fq_achieve_add_anchor_impression_tips, new Object[]{r0.anchorName})));
            ImpressionEntity impressionEntity = this.impressionEntity;
            this.anchorId = impressionEntity.anchorId;
            this.anchorOpenId = impressionEntity.anchorOpenId;
            this.anchorAppId = impressionEntity.anchorAppId;
            this.localIdList = ((AnchorImpressionPresenter) this.mPresenter).getLocalLightImpressionList(this.anchorId, this.anchorAppId);
            ((AnchorImpressionPresenter) this.mPresenter).getImpressionList(this.anchorAppId, this.anchorOpenId, this.mStateView);
        }
    }

    public void initListener() {
        super.initListener();
        this.anchorImpressionAdapter.setOnItemClickListener(new -$$Lambda$AnchorImpressionActivity$t5DvYNbzdmI57lYjWYWZujoWtmw());
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                if (AnchorImpressionActivity.this.impressionEntity != null) {
                    ((AnchorImpressionPresenter) AnchorImpressionActivity.this.mPresenter).getImpressionList(AnchorImpressionActivity.this.anchorAppId, AnchorImpressionActivity.this.anchorOpenId, AnchorImpressionActivity.this.mStateView);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AnchorImpressionActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.anchorImpressionAdapter.addCheckPos(String.valueOf(i), (ImpressionEntity) this.impressionEntityList.get(i));
    }

    public void onImpressionListSuccess(List<ImpressionEntity> list) {
        this.impressionEntityList.clear();
        this.impressionEntityList.addAll(list);
        List list2 = this.localIdList;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (int i = 0; i < list.size(); i++) {
                    ImpressionEntity impressionEntity = (ImpressionEntity) list.get(i);
                    if (this.localIdList.contains(impressionEntity.impressionId)) {
                        this.anchorImpressionAdapter.addLocalCheckPos(String.valueOf(i), impressionEntity.impressionId);
                    }
                }
                this.anchorImpressionAdapter.notifyDataSetChanged();
                return;
            }
        }
        this.anchorImpressionAdapter.notifyDataSetChanged();
    }

    public void onImpressionListUpdateSuccess(List<ImpressionEntity> list, String str) {
        saveLightImpressionDBEntity(this.anchorId, this.anchorAppId, str);
        showToast(R.string.fq_achieve_save_success);
        finish();
    }

    private void saveLightImpressionDBEntity(String str, String str2, String str3) {
        LightImpressionDBEntity lightImpressionDBEntity = new LightImpressionDBEntity();
        lightImpressionDBEntity.appId = UserInfoManager.getInstance().getAppId();
        lightImpressionDBEntity.userId = UserInfoManager.getInstance().getUserId();
        lightImpressionDBEntity.anchorId = str;
        lightImpressionDBEntity.anchorAppId = str2;
        lightImpressionDBEntity.impressionIds = str3;
        DBUtils.updateLightImpression(lightImpressionDBEntity);
    }
}
