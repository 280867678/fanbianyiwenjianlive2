package com.ms.banner;

class Banner$1 implements Runnable {
    final /* synthetic */ Banner this$0;

    Banner$1(Banner banner) {
        this.this$0 = banner;
    }

    public void run() {
        if (Banner.access$100(this.this$0) > 1) {
            Banner banner = this.this$0;
            Banner.access$202(banner, Banner.access$300(banner).getCurrentItem() + 1);
            if (Banner.access$400(this.this$0)) {
                if (Banner.access$200(this.this$0) == Banner.access$500(this.this$0).getCount() - 1) {
                    Banner.access$202(this.this$0, 0);
                    Banner.access$300(this.this$0).setCurrentItem(Banner.access$200(this.this$0), false);
                    Banner.access$700(this.this$0).post(Banner.access$600(this.this$0));
                    return;
                }
                Banner.access$300(this.this$0).setCurrentItem(Banner.access$200(this.this$0));
                Banner.access$700(this.this$0).postDelayed(Banner.access$600(this.this$0), (long) Banner.access$800(this.this$0));
            } else if (Banner.access$200(this.this$0) >= Banner.access$500(this.this$0).getCount()) {
                this.this$0.stopAutoPlay();
            } else {
                Banner.access$300(this.this$0).setCurrentItem(Banner.access$200(this.this$0));
                Banner.access$700(this.this$0).postDelayed(Banner.access$600(this.this$0), (long) Banner.access$800(this.this$0));
            }
        }
    }
}
