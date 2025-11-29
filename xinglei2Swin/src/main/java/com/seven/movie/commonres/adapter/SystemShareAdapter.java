package com.seven.movie.commonres.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.listener.StaticListener;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.widget.RoundedRectangleImageView;
import java.util.ArrayList;
import java.util.List;

public class SystemShareAdapter extends Adapter<ViewHolder> {
    private boolean isHorizontal = false;
    private ItemOnClick itemOnClick;
    private List<ShareItemBean> items = new ArrayList();
    private Context mContext;

    public interface ItemOnClick {
        void onClick();
    }

    public class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        RoundedRectangleImageView ivShareIcon;
        LinearLayout llShareItem;
        TextView tvShareName;

        ViewHolder(View view) {
            super(view);
            this.ivShareIcon = (RoundedRectangleImageView) view.findViewById(R$id.iv_share_icon);
            this.tvShareName = (TextView) view.findViewById(R$id.tv_share_name);
            this.llShareItem = (LinearLayout) view.findViewById(R$id.ll_share_item);
            this.llShareItem.setOnClickListener(new StaticListener(SystemShareAdapter.this) {
                public void onCanClick(View view) {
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

    public SystemShareAdapter(boolean z) {
        this.isHorizontal = z;
    }

    public void setShareItems(List<ShareItemBean> list) {
        this.items = list;
    }

    public void setItemOnClick(ItemOnClick itemOnClick) {
        this.itemOnClick = itemOnClick;
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        this.mContext = viewGroup.getContext();
        if (this.isHorizontal != 0) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_share_icon_horizontal, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_share_icon, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        ShareItemBean shareItemBean = (ShareItemBean) this.items.get(i);
        viewHolder.ivShareIcon.setmRadius((int) DeviceUtils.dpToPixel(this.mContext, 10.0f));
        viewHolder.ivShareIcon.setImageBitmap(shareItemBean.getImg());
        viewHolder.tvShareName.setText(shareItemBean.getName());
    }

    public int getItemCount() {
        return this.items.size();
    }
}
