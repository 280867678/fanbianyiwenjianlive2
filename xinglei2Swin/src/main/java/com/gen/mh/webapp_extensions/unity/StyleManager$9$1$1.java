package com.gen.mh.webapp_extensions.unity;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
import com.alipay.sdk.widget.j;

class StyleManager$9$1$1 implements OnRefreshListener {
    final /* synthetic */ StyleManager$9$1 this$2;

    StyleManager$9$1$1(StyleManager$9$1 styleManager$9$1) {
        this.this$2 = styleManager$9$1;
    }

    public void onRefresh() {
        this.this$2.this$1.this$0.event(j.l, null, new Object[]{"success"});
    }
}
