package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$View;

class WorksListNewPresenter$1 implements DownloadCallBack {
    final /* synthetic */ WorksListNewPresenter this$0;

    public void workOrdersuccess(UploadTask uploadTask) {
    }

    WorksListNewPresenter$1(WorksListNewPresenter worksListNewPresenter) {
        this.this$0 = worksListNewPresenter;
    }

    public void success(String str) {
        str = this.this$0;
        str.mJumpDialog = new JumpDialog(((WorksListNewContract$View) WorksListNewPresenter.access$000(str)).getHActivity(), true, false);
        this.this$0.mJumpDialog.setContent("上传成功！请稍后刷新列表");
        this.this$0.mJumpDialog.setStatus(1);
        this.this$0.mJumpDialog.setOneBtnText("确定");
        this.this$0.mJumpDialog.setGravLeft(true);
        this.this$0.mJumpDialog.show();
        ((WorksListNewContract$View) WorksListNewPresenter.access$100(this.this$0)).setSuccess();
    }

    public void onProgress(int i) {
        ((WorksListNewContract$View) WorksListNewPresenter.access$200(this.this$0)).setBarProgress(i);
    }

    public void onFail(String str) {
        ((WorksListNewContract$View) WorksListNewPresenter.access$300(this.this$0)).setData((UploadTask) this.this$0.mUploadService.getUploadTask().get(0));
        ((WorksListNewContract$View) WorksListNewPresenter.access$400(this.this$0)).showMessage(str);
    }
}
