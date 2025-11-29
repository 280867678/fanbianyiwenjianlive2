package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.adapter.SystemShareAdapter;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.listener.StaticListener;
import java.util.List;

public class SystemShareDialog extends Dialog implements OnClickListener {
    private SystemShareAdapter adapter;
    private TextView cancel;
    private List<ShareItemBean> list;
    private LinearLayout llShareArea;
    private Context mContext;
    private RecyclerView rvShare;

    public void onClick(View view) {
    }

    public SystemShareDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
        this.mContext = context;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_portrait_share_layout);
        initWindow();
        this.rvShare = (RecyclerView) findViewById(R$id.rv_share);
        this.cancel = (TextView) findViewById(R$id.cancel);
        this.llShareArea = (LinearLayout) findViewById(R$id.ll_share_area);
        this.adapter = new SystemShareAdapter();
        bundle = this.list;
        if (bundle != null && bundle.size() > null) {
            setShareAreaHeight(this.list.size());
            this.adapter.setShareItems(this.list);
        }
        this.adapter.setItemOnClick(new -$$Lambda$SystemShareDialog$L-6534ohNtjS_SH6bFDKG8xKVJQ());
        this.rvShare.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.rvShare.setAdapter(this.adapter);
        this.cancel.setOnClickListener(new StaticListener() {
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
        LayoutParams attributes = window.getAttributes();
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
        layoutParams = (LinearLayout.LayoutParams) this.llShareArea.getLayoutParams();
        layoutParams.height = -2;
        this.llShareArea.setLayoutParams(layoutParams);
    }
}
