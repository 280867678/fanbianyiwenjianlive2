package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.SystemShareAdapter;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.listener.StaticListener;
import java.util.List;

/* loaded from: classes10.dex */
public class SystemShareDialog extends Dialog implements View.OnClickListener {
    private SystemShareAdapter adapter;
    private TextView cancel;
    private List<ShareItemBean> list;
    private LinearLayout llShareArea;
    private Context mContext;
    private RecyclerView rvShare;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public SystemShareDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_portrait_share_layout);
        initWindow();
        this.rvShare = (RecyclerView) findViewById(C4053R.C4058id.rv_share);
        this.cancel = (TextView) findViewById(C4053R.C4058id.cancel);
        this.llShareArea = (LinearLayout) findViewById(C4053R.C4058id.ll_share_area);
        this.adapter = new SystemShareAdapter();
        List<ShareItemBean> list = this.list;
        if (list != null && list.size() > 0) {
            setShareAreaHeight(this.list.size());
            this.adapter.setShareItems(this.list);
        }
        this.adapter.setItemOnClick(new SystemShareAdapter.ItemOnClick() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$SystemShareDialog$L-6534ohNtjS_SH6bFDKG8xKVJQ
            @Override // com.seven.movie.commonres.adapter.SystemShareAdapter.ItemOnClick
            public final void onClick() {
                SystemShareDialog.this.lambda$onCreate$0$SystemShareDialog();
            }
        });
        this.rvShare.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.rvShare.setAdapter(this.adapter);
        this.cancel.setOnClickListener(new StaticListener() { // from class: com.seven.movie.commonres.widget.dialog.SystemShareDialog.1
            @Override // com.seven.movie.commonres.listener.StaticListener
            public void onCanClick(View view) {
                SystemShareDialog.this.dismiss();
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$SystemShareDialog() {
        dismiss();
    }

    public void initWindow() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    public void setShareItems(List<ShareItemBean> list) {
        this.list = list;
        if (this.adapter != null) {
            setShareAreaHeight(list.size());
            this.adapter.setShareItems(list);
        }
    }

    public void setShareAreaHeight(int i) {
        if (i > 12) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.llShareArea.getLayoutParams();
            layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 280.0f);
            this.llShareArea.setLayoutParams(layoutParams);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.llShareArea.getLayoutParams();
        layoutParams2.height = -2;
        this.llShareArea.setLayoutParams(layoutParams2);
    }
}
