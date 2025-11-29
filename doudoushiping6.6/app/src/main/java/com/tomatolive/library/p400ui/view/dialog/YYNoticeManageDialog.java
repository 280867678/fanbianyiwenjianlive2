package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.YYNoticeEntity;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;

/* renamed from: com.tomatolive.library.ui.view.dialog.YYNoticeManageDialog */
/* loaded from: classes5.dex */
public class YYNoticeManageDialog extends BaseDialogFragment {
    private String linkNotice;
    private String liveId;
    private String liveTitle;
    private TextView tvLiveTitle;
    private TextView tvNoticeContent;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    public static YYNoticeManageDialog newInstance(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        YYNoticeManageDialog yYNoticeManageDialog = new YYNoticeManageDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        bundle.putString(ConstantUtils.RESULT_FLAG, str3);
        yYNoticeManageDialog.setArguments(bundle);
        return yYNoticeManageDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveTitle = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.linkNotice = bundle.getString(ConstantUtils.RESULT_FLAG);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_yy_notice_manage;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        this.tvLiveTitle = (TextView) view.findViewById(C14375R.C14378id.tv_live_title);
        this.tvNoticeContent = (TextView) view.findViewById(C14375R.C14378id.tv_notice_content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(C14375R.C14378id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYNoticeManageDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYNoticeManageDialog.this.dismiss();
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        String str = "";
        this.tvLiveTitle.setText(TextUtils.isEmpty(this.liveTitle) ? str : this.liveTitle);
        TextView textView = this.tvNoticeContent;
        if (!TextUtils.isEmpty(this.linkNotice)) {
            str = this.linkNotice;
        }
        textView.setText(str);
    }

    private void sendGetNoticeRequest() {
        ApiRetrofit.getInstance().getApiService().getUserLinkNoticeService(new RequestParams().getLiveId(this.liveId)).m15073u(new ServerResultFunction<YYNoticeEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYNoticeManageDialog.3
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<YYNoticeEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYNoticeManageDialog.2
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(YYNoticeEntity yYNoticeEntity) {
                if (yYNoticeEntity != null) {
                    YYNoticeManageDialog.this.tvNoticeContent.setText(TextUtils.isEmpty(yYNoticeEntity.content) ? "" : yYNoticeEntity.content);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }
}
