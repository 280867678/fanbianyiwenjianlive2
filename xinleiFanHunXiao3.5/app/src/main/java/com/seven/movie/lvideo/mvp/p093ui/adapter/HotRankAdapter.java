package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.StringUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.HotRankAdapter */
/* loaded from: classes14.dex */
public class HotRankAdapter extends HLWBaseAdapter<HotRankBean, HLWBaseViewHolder> {
    int[] imgRank = {C4717R.mipmap.iv_tag_user_top_1, C4717R.mipmap.iv_tag_user_top_2, C4717R.mipmap.iv_tag_user_top_3};
    Context mContext;
    int type;

    public HotRankAdapter(Context context, int i) {
        super(C4717R.C4724layout.adapter_hot_rank);
        this.mContext = context;
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HotRankBean hotRankBean) {
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(C4717R.C4722id.civ_hot_head);
        avatarView.setAvatarUrl(StringUtils.emptyString(hotRankBean.getUpAvatar()));
        avatarView.setUserType(hotRankBean.getUserType());
        hLWBaseViewHolder.setGone(C4717R.C4722id.iv_sign, hotRankBean.isCreateFlag());
        hLWBaseViewHolder.setText(C4717R.C4722id.text_name, hotRankBean.getUpName());
        int i = C4717R.C4722id.text_count;
        StringBuilder sb = new StringBuilder();
        sb.append(this.type == 1 ? "上传视频数：" : "被赞数：");
        sb.append(NumberUtils.formatThreeNumStr(hotRankBean.getTotal()));
        hLWBaseViewHolder.setText(i, sb.toString());
        if (hotRankBean.getRank() < 4) {
            hLWBaseViewHolder.setText(C4717R.C4722id.text_rank, "");
            hLWBaseViewHolder.setVisible(C4717R.C4722id.img_rank, true);
            hLWBaseViewHolder.setImageResource(C4717R.C4722id.img_rank, this.imgRank[hotRankBean.getRank() - 1]);
        } else {
            hLWBaseViewHolder.setVisible(C4717R.C4722id.img_rank, false);
            int i2 = C4717R.C4722id.text_rank;
            hLWBaseViewHolder.setText(i2, hotRankBean.getRank() + "");
        }
        hLWBaseViewHolder.setOnClickListener(C4717R.C4722id.layout_main, new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.-$$Lambda$HotRankAdapter$7gwI1t5OF8EtIssmNHhOL8LD5kw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotRankAdapter.lambda$convert$0(HotRankBean.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$convert$0(HotRankBean hotRankBean, View view) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(hotRankBean.getUpAvatar(), hotRankBean.getUpUid(), hotRankBean.getUpName()));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }
}
