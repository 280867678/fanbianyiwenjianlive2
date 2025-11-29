package com.seven.movie.lvideo.mvp.mgr;

import com.seven.movie.commonres.viewpager.OnViewPagerListener;
import com.seven.movie.commonservice.CacheManager;
import timber.log.Timber;
import timber.log.Timber.Tree;

class LVideoPageManager$1 implements OnViewPagerListener {
    boolean isFirstLoad = null;
    final /* synthetic */ LVideoPageManager this$0;

    LVideoPageManager$1(LVideoPageManager lVideoPageManager) {
        this.this$0 = lVideoPageManager;
    }

    public void onInitComplete() {
        Timber.tag("LLL").i("onInitComplete", new Object[0]);
        this.isFirstLoad = true;
        if (LVideoPageManager.access$000(this.this$0) >= 0) {
            this.this$0.pageSelected();
        }
    }

    public void onPageRelease(boolean z, int i) {
        Tree tag = Timber.tag("LLL");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPageRelease isNext:");
        stringBuilder.append(z);
        stringBuilder.append(" position:");
        stringBuilder.append(i);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (i == LVideoPageManager.access$000(this.this$0)) {
            if ((z || i != 0) && LVideoPageManager.access$100(this.this$0)) {
                LVideoPageManager.access$100(this.this$0).onPageDestroy();
            }
        }
    }

    public void onPageSelected(int i, boolean z) {
        String str = "LLL";
        Tree tag = Timber.tag(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPageSelected isBottom:");
        stringBuilder.append(z);
        stringBuilder.append(" position:");
        stringBuilder.append(i);
        tag.i(stringBuilder.toString(), new Object[0]);
        CacheManager.INSTANCE.cleanPlayUserLine();
        if (LVideoPageManager.access$000(this.this$0) != i) {
            z = Timber.tag(str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("onPageSelected currentVideoPosition:");
            stringBuilder2.append(LVideoPageManager.access$000(this.this$0));
            z.i(stringBuilder2.toString(), new Object[0]);
            LVideoPageManager.access$002(this.this$0, i);
            this.this$0.pageSelected();
        }
    }
}
