package com.seven.movie.share.mvp.ui.fragment;

import android.net.Uri;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import java.io.File;
import java.util.List;

class BaseWebViewFragment$4 implements RequestPermission {
    final /* synthetic */ BaseWebViewFragment this$0;

    BaseWebViewFragment$4(BaseWebViewFragment baseWebViewFragment) {
        this.this$0 = baseWebViewFragment;
    }

    public void onRequestPermissionSuccess() {
        BaseWebViewFragment.access$400(this.this$0).selectPic(Boolean.valueOf(false), true, new SelectPicCallBack() {
            public void getPicPath(String str) {
                File file = new File(str);
                str = new Uri[]{Uri.fromFile(file)};
                if (BaseWebViewFragment.access$100(BaseWebViewFragment$4.this.this$0) != null) {
                    BaseWebViewFragment.access$100(BaseWebViewFragment$4.this.this$0).onReceiveValue(str);
                    BaseWebViewFragment.access$102(BaseWebViewFragment$4.this.this$0, null);
                }
            }

            public void cancel() {
                if (BaseWebViewFragment.access$100(BaseWebViewFragment$4.this.this$0) != null) {
                    BaseWebViewFragment.access$100(BaseWebViewFragment$4.this.this$0).onReceiveValue(null);
                    BaseWebViewFragment.access$102(BaseWebViewFragment$4.this.this$0, null);
                }
            }
        });
    }

    public void onRequestPermissionFailure(List<String> list) {
        ToastUtils.showShort("请开启对应权限");
        if (BaseWebViewFragment.access$100(this.this$0) != null) {
            BaseWebViewFragment.access$100(this.this$0).onReceiveValue(null);
            BaseWebViewFragment.access$102(this.this$0, null);
        }
    }
}
