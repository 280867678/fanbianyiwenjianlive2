package com.seven.movie.lvideo.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;

class WorksItemAdapter$4 implements OnClickListener {
    final /* synthetic */ WorksItemAdapter this$0;
    final /* synthetic */ PublicVideoPage val$data;
    final /* synthetic */ HLWBaseViewHolder val$hlwBaseViewHolder;

    WorksItemAdapter$4(WorksItemAdapter worksItemAdapter, PublicVideoPage publicVideoPage, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$0 = worksItemAdapter;
        this.val$data = publicVideoPage;
        this.val$hlwBaseViewHolder = hLWBaseViewHolder;
    }

    public void onClick(View view) {
        WorksItemAdapter.access$200(this.this$0).setTop(this.val$data.getId(), this.val$data.isTop(), this.val$hlwBaseViewHolder.getLayoutPosition());
    }
}
