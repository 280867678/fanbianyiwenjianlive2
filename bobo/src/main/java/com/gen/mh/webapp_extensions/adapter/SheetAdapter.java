package com.gen.mh.webapp_extensions.adapter;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.dialog.SheetCallBack;
import java.util.ArrayList;
import java.util.List;

public class SheetAdapter extends RecyclerView.Adapter<ViewHolder> {
    public List<String> mList = new ArrayList();
    SheetCallBack sheetCallBack;

    public void setSheetCallBack(SheetCallBack sheetCallBack2) {
        this.sheetCallBack = sheetCallBack2;
    }

    public void refreshData(List<String> list) {
        this.mList = list;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_web_sdk_sheet, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        viewHolder.tvItemSheet.setText(this.mList.get(i));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemSheet;

        public ViewHolder(View view) {
            super(view);
            this.tvItemSheet = (TextView) view.findViewById(R.id.tv_item_sheet);
            this.tvItemSheet.setOnClickListener(new View.OnClickListener(SheetAdapter.this) {
                /* class com.gen.mh.webapp_extensions.adapter.SheetAdapter.ViewHolder.AnonymousClass1 */

                public void onClick(View view) {
                    if (SheetAdapter.this.sheetCallBack != null) {
                        SheetAdapter.this.sheetCallBack.onSelect(ViewHolder.this.getAdapterPosition(), SheetAdapter.this.mList.get(ViewHolder.this.getAdapterPosition()));
                    }
                }
            });
        }
    }
}
