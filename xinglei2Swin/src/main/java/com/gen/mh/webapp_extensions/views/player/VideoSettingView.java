package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.adapter.SettingViewAdapter;
import com.gen.mh.webapp_extensions.adapter.SettingViewAdapter.SettingData;
import java.util.List;

public class VideoSettingView extends BasePlayerDialogView {
    private RecyclerView recyclerView;
    private SettingViewAdapter settingViewAdapter;

    public void onClick(View view) {
    }

    public void setSettingClickCallBack(VideoSettingView$SettingClickCallBack videoSettingView$SettingClickCallBack) {
        this.settingViewAdapter.setSettingClickCallBack(videoSettingView$SettingClickCallBack);
    }

    public VideoSettingView(Context context) {
        super(context);
    }

    protected int getViewForRes() {
        return R.layout.web_sdk_video_setting;
    }

    protected void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R.id.rv_video_setting);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.settingViewAdapter = new SettingViewAdapter();
        this.recyclerView.setAdapter(this.settingViewAdapter);
    }

    protected void initData() {
        super.initData();
    }

    public void refreshData(List<SettingData> list) {
        this.settingViewAdapter.refresh(list);
    }
}
