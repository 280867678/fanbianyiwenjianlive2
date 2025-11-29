package com.seven.movie.commonres.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.listener.StaticListener;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.widget.RoundedRectangleImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class SystemShareAdapter extends RecyclerView.Adapter<ViewHolder> {
    private boolean isHorizontal;
    private ItemOnClick itemOnClick;
    private List<ShareItemBean> items;
    private Context mContext;

    /* loaded from: classes10.dex */
    public interface ItemOnClick {
        void onClick();
    }

    public SystemShareAdapter() {
        this.isHorizontal = false;
        this.items = new ArrayList();
    }

    public SystemShareAdapter(boolean z) {
        this.isHorizontal = false;
        this.items = new ArrayList();
        this.isHorizontal = z;
    }

    public void setShareItems(List<ShareItemBean> list) {
        this.items = list;
    }

    public void setItemOnClick(ItemOnClick itemOnClick) {
        this.itemOnClick = itemOnClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        this.mContext = viewGroup.getContext();
        if (this.isHorizontal) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.item_share_icon_horizontal, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.item_share_icon, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        ShareItemBean shareItemBean = this.items.get(i);
        viewHolder.ivShareIcon.setmRadius((int) DeviceUtils.dpToPixel(this.mContext, 10.0f));
        viewHolder.ivShareIcon.setImageBitmap(shareItemBean.getImg());
        viewHolder.tvShareName.setText(shareItemBean.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* loaded from: classes10.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        RoundedRectangleImageView ivShareIcon;
        LinearLayout llShareItem;
        TextView tvShareName;

        ViewHolder(View view) {
            super(view);
            this.ivShareIcon = (RoundedRectangleImageView) view.findViewById(C4053R.C4058id.iv_share_icon);
            this.tvShareName = (TextView) view.findViewById(C4053R.C4058id.tv_share_name);
            this.llShareItem = (LinearLayout) view.findViewById(C4053R.C4058id.ll_share_item);
            this.llShareItem.setOnClickListener(new StaticListener() { // from class: com.seven.movie.commonres.adapter.SystemShareAdapter.ViewHolder.1
                @Override // com.seven.movie.commonres.listener.StaticListener
                public void onCanClick(View view2) {
                    ShareItemBean shareItemBean = (ShareItemBean) SystemShareAdapter.this.items.get(ViewHolder.this.getAdapterPosition());
                    if ("copy.link".equals(shareItemBean.getId())) {
                        CopyUtils.copyText(SystemShareAdapter.this.mContext, shareItemBean.getContent());
                    } else {
                        SystemShareAdapter.this.mContext.startActivity(shareItemBean.getIntent());
                    }
                    if (SystemShareAdapter.this.itemOnClick != null) {
                        SystemShareAdapter.this.itemOnClick.onClick();
                    }
                }
            });
        }
    }
}
