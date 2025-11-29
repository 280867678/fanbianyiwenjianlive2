package com.seven.movie.cachemovie.cache;

class CacheMovieManager$2 extends Thread {
    final /* synthetic */ CacheMovieManager this$0;

    CacheMovieManager$2(CacheMovieManager cacheMovieManager) {
        this.this$0 = cacheMovieManager;
    }

    public void run() {
        try {
            Thread.sleep(3000);
            if (CacheMovieManager.access$200(this.this$0) != null) {
                CacheMovieManager.access$300(this.this$0).stopService(CacheMovieManager.access$200(this.this$0));
            }
            CacheMovieManager.access$202(this.this$0, null);
            this.this$0.stopServiceLock = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
            this.this$0.stopServiceLock = false;
        }
    }
}
