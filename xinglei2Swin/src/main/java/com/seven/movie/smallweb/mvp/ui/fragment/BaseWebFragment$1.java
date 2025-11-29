package com.seven.movie.smallweb.mvp.ui.fragment;

import com.bumptech.glide.Glide;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import java.util.List;

class BaseWebFragment$1 implements RequestPermission {
    final /* synthetic */ BaseWebFragment this$0;
    final /* synthetic */ String val$url;

    BaseWebFragment$1(BaseWebFragment baseWebFragment, String str) {
        this.this$0 = baseWebFragment;
        this.val$url = str;
    }

    public void onRequestPermissionSuccess() {
        this.this$0.getActivity().runOnUiThread(new -$$Lambda$BaseWebFragment$1$cOrNx7Xqvj7uhK43iLTLIbuTqGQ(this, this.val$url));
    }

    public /* synthetic */ void lambda$onRequestPermissionSuccess$0$BaseWebFragment$1(String str) {
        Glide.with(this.this$0.getContext()).load(str).into(new BaseWebFragment$1$1(this));
    }

    public void onRequestPermissionFailure(List<String> list) {
        BaseWebFragment.access$000(this.this$0, "存储权限缺失，无法保存到相册");
    }
}
