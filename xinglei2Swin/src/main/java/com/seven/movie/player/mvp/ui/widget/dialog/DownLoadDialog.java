package com.seven.movie.player.mvp.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter;
import java.util.List;
import org.simple.eventbus.EventBus;

public class DownLoadDialog extends Dialog {
    List<ResourceEntity> mList;
    private ResolutionAdapter resolutionAdapter;
    private int resolutionType = null;
    private RecyclerView rvResolution;
    private int selectId;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvDownCount;
    private TextView tvTitle;

    public DownLoadDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_player_download);
        initView();
        setupView();
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.rvResolution = (RecyclerView) findViewById(R.id.rv_resolution);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(R.id.tv_confirm);
        this.tvDownCount = (TextView) findViewById(R.id.tv_down_count);
    }

    private void setupView() {
        setDownloadCount();
        this.tvCancel.setOnClickListener(new -$$Lambda$DownLoadDialog$nXh_kq0TUyyNHbBjyfS1EJAlohs());
        this.tvConfirm.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                DownLoadDialog.this.dismiss();
                view = EventBus.getDefault();
                DownLoadDialog downLoadDialog = DownLoadDialog.this;
                view.post(downLoadDialog.mList.get(downLoadDialog.resolutionAdapter.getPosition()), EventBusHub.DOWNLOAD_VIDEO);
            }
        });
        this.rvResolution.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.resolutionAdapter = new ResolutionAdapter(R.layout.item_player_download_resolution, true);
        this.rvResolution.setAdapter(this.resolutionAdapter);
        List list = this.mList;
        if (list != null) {
            this.resolutionAdapter.refreshData(list, getResolutionType());
        }
    }

    public /* synthetic */ void lambda$setupView$0$DownLoadDialog(View view) {
        dismiss();
    }

    public void refreshData(List<ResourceEntity> list) {
        this.mList = list;
        if (this.resolutionAdapter != null) {
            setDownloadCount();
            this.resolutionAdapter.refreshData(list, getResolutionType());
        }
    }

    public void setDownloadCount() {
        CharSequence charSequence;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser.isViewNoLimit()) {
            charSequence = "当前剩余缓存次数：无限";
        } else if (sessionUser.getViewEveryday() > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("当前剩余缓存次数：");
            stringBuilder.append(sessionUser.getViewElse());
            stringBuilder.append("/");
            stringBuilder.append(sessionUser.getViewEveryday());
            charSequence = stringBuilder.toString();
        } else {
            charSequence = "";
        }
        if (StringUtils.isNotEmpty(charSequence)) {
            this.tvDownCount.setVisibility(0);
            this.tvDownCount.setText(charSequence);
            return;
        }
        this.tvDownCount.setVisibility(8);
    }

    public int getResolutionType() {
        int i = this.resolutionType;
        return i == 0 ? ((ResourceEntity) this.mList.get(0)).getResolution() : i;
    }

    public void setResolutionType(int i) {
        this.resolutionType = i;
    }
}
