package com.ms.banner;

class BannerNew$1 implements Runnable {
    final /* synthetic */ BannerNew this$0;

    BannerNew$1(BannerNew bannerNew) {
        this.this$0 = bannerNew;
    }

    public void run() {
        if (BannerNew.access$100(this.this$0) > 1) {
            BannerNew bannerNew = this.this$0;
            BannerNew.access$202(bannerNew, BannerNew.access$300(bannerNew).getCurrentItem() + 1);
            if (BannerNew.access$400(this.this$0)) {
                if (BannerNew.access$200(this.this$0) == BannerNew.access$500(this.this$0).getCount() - 1) {
                    BannerNew.access$202(this.this$0, 0);
                    BannerNew.access$300(this.this$0).setCurrentItem(BannerNew.access$200(this.this$0), false);
                    BannerNew.access$700(this.this$0).post(BannerNew.access$600(this.this$0));
                    return;
                }
                BannerNew.access$300(this.this$0).setCurrentItem(BannerNew.access$200(this.this$0));
                BannerNew.access$700(this.this$0).postDelayed(BannerNew.access$600(this.this$0), (long) BannerNew.access$800(this.this$0));
            } else if (BannerNew.access$200(this.this$0) >= BannerNew.access$500(this.this$0).getCount()) {
                this.this$0.stopAutoPlay();
            } else {
                BannerNew.access$300(this.this$0).setCurrentItem(BannerNew.access$200(this.this$0));
                BannerNew.access$700(this.this$0).postDelayed(BannerNew.access$600(this.this$0), (long) BannerNew.access$800(this.this$0));
            }
        }
    }
}
