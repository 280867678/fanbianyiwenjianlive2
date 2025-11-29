package com.seven.movie.lvideo.mvp.ui.adapter;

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
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;

public class HotRankAdapter extends HLWBaseAdapter<HotRankBean, HLWBaseViewHolder> {
    int[] imgRank = new int[]{R.mipmap.iv_tag_user_top_1, R.mipmap.iv_tag_user_top_2, R.mipmap.iv_tag_user_top_3};
    Context mContext;
    int type;

    public HotRankAdapter(Context context, int i) {
        super(R.layout.adapter_hot_rank);
        this.mContext = context;
        this.type = i;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, HotRankBean hotRankBean) {
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(R.id.civ_hot_head);
        avatarView.setAvatarUrl(StringUtils.emptyString(hotRankBean.getUpAvatar()));
        avatarView.setUserType(hotRankBean.getUserType());
        hLWBaseViewHolder.setGone(R.id.iv_sign, hotRankBean.isCreateFlag());
        hLWBaseViewHolder.setText(R.id.text_name, hotRankBean.getUpName());
        int i = R.id.text_count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.type == 1 ? "上传视频数：" : "被赞数：");
        stringBuilder.append(NumberUtils.formatThreeNumStr((long) hotRankBean.getTotal()));
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        Object obj = "";
        if (hotRankBean.getRank() < 4) {
            hLWBaseViewHolder.setText(R.id.text_rank, obj);
            hLWBaseViewHolder.setVisible(R.id.img_rank, true);
            hLWBaseViewHolder.setImageResource(R.id.img_rank, this.imgRank[hotRankBean.getRank() - 1]);
        } else {
            hLWBaseViewHolder.setVisible(R.id.img_rank, false);
            i = R.id.text_rank;
            stringBuilder = new StringBuilder();
            stringBuilder.append(hotRankBean.getRank());
            stringBuilder.append(obj);
            hLWBaseViewHolder.setText(i, stringBuilder.toString());
        }
        hLWBaseViewHolder.setOnClickListener(R.id.layout_main, new -$$Lambda$HotRankAdapter$7gwI1t5OF8EtIssmNHhOL8LD5kw(hotRankBean));
    }

    static /* synthetic */ void lambda$convert$0(HotRankBean hotRankBean, View view) {
        view = new Bundle();
        view.putParcelable(ApiConstant.DATA, new ShortAuthorRep(hotRankBean.getUpAvatar(), hotRankBean.getUpUid(), hotRankBean.getUpName()));
        view.putInt("type", 1);
        StartActivityUtils.upInfo(view);
    }
}
