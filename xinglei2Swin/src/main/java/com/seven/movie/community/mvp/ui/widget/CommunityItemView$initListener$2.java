package com.seven.movie.community.mvp.ui.widget;

import android.os.Bundle;
import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/widget/CommunityItemView$initListener$2", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemView$initListener$2 extends HOnClickListener {
    final /* synthetic */ CommunityItemView this$0;

    CommunityItemView$initListener$2(CommunityItemView communityItemView) {
        this.this$0 = communityItemView;
    }

    public void onMultiClick(@Nullable View view) {
        view = new Bundle();
        PageResponse model = this.this$0.getModel();
        if (model != null) {
            UserInfo userVo = model.getUserVo();
            if (userVo != null) {
                String avatarUrl = userVo.getAvatarUrl();
                String str = "";
                if (avatarUrl == null) {
                    avatarUrl = str;
                }
                Integer upUid = userVo.getUpUid();
                int intValue = upUid != null ? upUid.intValue() : 0;
                String nickName = userVo.getNickName();
                if (nickName == null) {
                    nickName = str;
                }
                view.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, intValue, nickName));
                view.putInt("type", 1);
                StartActivityUtils.upInfo(view);
            }
        }
    }
}
