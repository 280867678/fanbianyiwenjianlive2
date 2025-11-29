package com.seven.movie.player.mvp.p099ui.widget.dialog;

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
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.C5252R;
import com.seven.movie.player.mvp.p099ui.adapter.ResolutionAdapter;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.DownLoadDialog */
/* loaded from: classes2.dex */
public class DownLoadDialog extends Dialog {
    List<ResourceEntity> mList;
    private ResolutionAdapter resolutionAdapter;
    private int resolutionType = 0;
    private RecyclerView rvResolution;
    private int selectId;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvDownCount;
    private TextView tvTitle;

    public DownLoadDialog(@NonNull Context context) {
        super(context, C4054R.C4062style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5252R.C5259layout.dialog_player_download);
        initView();
        setupView();
        getWindow().setWindowAnimations(C4054R.C4062style.dialogWindowAnim);
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(C5252R.C5257id.tv_title);
        this.rvResolution = (RecyclerView) findViewById(C5252R.C5257id.rv_resolution);
        this.tvCancel = (TextView) findViewById(C5252R.C5257id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(C5252R.C5257id.tv_confirm);
        this.tvDownCount = (TextView) findViewById(C5252R.C5257id.tv_down_count);
    }

    private void setupView() {
        setDownloadCount();
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.-$$Lambda$DownLoadDialog$nXh_kq0TUyyNHbBjyfS1EJAlohs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownLoadDialog.this.lambda$setupView$0$DownLoadDialog(view);
            }
        });
        this.tvConfirm.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.DownLoadDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                DownLoadDialog.this.dismiss();
                EventBus eventBus = EventBus.getDefault();
                DownLoadDialog downLoadDialog = DownLoadDialog.this;
                eventBus.post(downLoadDialog.mList.get(downLoadDialog.resolutionAdapter.getPosition()), EventBusHub.DOWNLOAD_VIDEO);
            }
        });
        this.rvResolution.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.resolutionAdapter = new ResolutionAdapter(C5252R.C5259layout.item_player_download_resolution, true);
        this.rvResolution.setAdapter(this.resolutionAdapter);
        List<ResourceEntity> list = this.mList;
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
        String str;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser.isViewNoLimit()) {
            str = "当前剩余缓存次数：无限";
        } else if (sessionUser.getViewEveryday() > 0) {
            str = "当前剩余缓存次数：" + sessionUser.getViewElse() + "/" + sessionUser.getViewEveryday();
        } else {
            str = "";
        }
        if (StringUtils.isNotEmpty(str)) {
            this.tvDownCount.setVisibility(0);
            this.tvDownCount.setText(str);
            return;
        }
        this.tvDownCount.setVisibility(8);
    }

    public int getResolutionType() {
        int i = this.resolutionType;
        return i == 0 ? this.mList.get(0).getResolution() : i;
    }

    public void setResolutionType(int i) {
        this.resolutionType = i;
    }
}
