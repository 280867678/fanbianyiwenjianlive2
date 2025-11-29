package com.seven.movie.lvideo.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;

class WorksItemAdapter$3 implements OnClickListener {
    final /* synthetic */ WorksItemAdapter this$0;
    final /* synthetic */ PublicVideoPage val$data;

    WorksItemAdapter$3(WorksItemAdapter worksItemAdapter, PublicVideoPage publicVideoPage) {
        this.this$0 = worksItemAdapter;
        this.val$data = publicVideoPage;
    }

    public void onClick(View view) {
        WorksItemAdapter.access$200(this.this$0).share(this.val$data.getId(), WorksItemAdapter.access$300(this.this$0), this.val$data.getTitleName(WorksItemAdapter.access$300(this.this$0)));
    }
}
