package com.okdl.movie.download.api;

class SDCardSpaceCheck$1$1 extends Thread {
    final /* synthetic */ SDCardSpaceCheck$1 this$1;

    SDCardSpaceCheck$1$1(SDCardSpaceCheck$1 sDCardSpaceCheck$1) {
        this.this$1 = sDCardSpaceCheck$1;
    }

    public void run() {
        super.run();
        this.this$1.this$0.checkAllTaskSpace();
    }
}
