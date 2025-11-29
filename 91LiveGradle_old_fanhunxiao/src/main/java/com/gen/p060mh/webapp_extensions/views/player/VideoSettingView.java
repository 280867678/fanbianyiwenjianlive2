package com.gen.p060mh.webapp_extensions.views.player;

import android.content.Context;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.gen.p060mh.webapp_extensions.R$id;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapp_extensions.adapter.SettingViewAdapter;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.VideoSettingView */
public class VideoSettingView extends BasePlayerDialogView {
    private RecyclerView recyclerView;
    private SettingViewAdapter settingViewAdapter;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.VideoSettingView$SettingClickCallBack */
    public interface SettingClickCallBack {
        void onSettingCallBack(int i);
    }

    public void onClick(View view) {
    }

    public void setSettingClickCallBack(SettingClickCallBack settingClickCallBack) {
        this.settingViewAdapter.setSettingClickCallBack(settingClickCallBack);
    }

    public VideoSettingView(Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public int getViewForRes() {
        return R$layout.web_sdk_video_setting;
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R$id.rv_video_setting);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.settingViewAdapter = new SettingViewAdapter();
        this.recyclerView.setAdapter(this.settingViewAdapter);
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initData() {
        super.initData();
    }

    public void refreshData(List<SettingViewAdapter.SettingData> list) {
        this.settingViewAdapter.refresh(list);
    }
}
