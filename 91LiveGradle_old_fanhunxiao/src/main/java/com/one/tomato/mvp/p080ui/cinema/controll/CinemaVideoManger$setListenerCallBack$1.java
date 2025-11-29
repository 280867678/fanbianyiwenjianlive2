package com.one.tomato.mvp.p080ui.cinema.controll;

import com.one.tomato.entity.PostList;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.PostUtils;
import java.io.PrintStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$setListenerCallBack$1 */
/* compiled from: CinemaVideoManger.kt */
public final class CinemaVideoManger$setListenerCallBack$1 extends Lambda implements Function3<Long, Long, Integer, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoManger$setListenerCallBack$1(CinemaVideoManger cinemaVideoManger) {
        super(3);
        this.this$0 = cinemaVideoManger;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num) {
        invoke(l.longValue(), l2.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, long j2, int i) {
        PostList postList;
        PostList postList2;
        if (!(this.this$0.isReviewPost)) {
            long j3 = (long) 1000;
            long j4 = j2 / j3;
            long j5 = j / j3;
            int i2 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
            if (i2 > 0 && j5 > j4 / ((long) 2) && !(this.this$0.isAlreadyUpVideoHalf) && (postList2 = this.this$0.postList) != null && !postList2.isAd()) {
                this.this$0.isAlreadyUpVideoHalf = true;
                PostList postList3 = this.this$0.postList;
                DataUploadUtil.uploadVideoPlayHalf(postList3 != null ? postList3.getId() : 0);
            }
            if (i2 > 0 && j5 > j4 - ((long) 2) && (postList = this.this$0.postList) != null && !postList.isAd() && !(this.this$0.isAlreadyUpVideoCom)) {
                this.this$0.isAlreadyUpVideoCom = true;
                PostList postList4 = this.this$0.postList;
                DataUploadUtil.uploadVideoPlayWhole(postList4 != null ? postList4.getId() : 0);
            }
            if (j > ((long) 3)) {
                PostList postList5 = this.this$0.postList;
                if (postList5 != null && !postList5.isAlreadyPaid()) {
                    PostList postList6 = this.this$0.postList;
                    if ((postList6 != null ? postList6.getPrice() : 0) > 0) {
                        if (j4 <= ((long) 600)) {
                            if (i >= 15 && (this.this$0.isPostPay)) {
                                this.this$0.isPostPay = false;
                                this.this$0.showNeedPayView();
                            }
                        } else if (i >= 60 && (this.this$0.isPostPay)) {
                            this.this$0.isPostPay = false;
                            this.this$0.showNeedPayView();
                        }
                        if (!(this.this$0.isAlreadyUpData)) {
                            PrintStream printStream = System.out;
                            printStream.println("播放的角标---------" + i);
                            PostUtils.INSTANCE.updatePostBrowse(this.this$0.postList);
                            this.this$0.isAlreadyUpData = true;
                        }
                        this.this$0.payPostDeductionLookTime();
                        return;
                    }
                }
                PostList postList7 = this.this$0.postList;
                if (postList7 == null || !postList7.isAlreadyPaid()) {
                    if (this.this$0.subLookTime) {
                        this.this$0.subLookTime = false;
                        this.this$0.checkLookTimeIsEnd();
                    }
                } else if (!(this.this$0.isAlreadyUpData)) {
                    PrintStream printStream2 = System.out;
                    printStream2.println("播放的角标---------" + i);
                    PostUtils.INSTANCE.updatePostBrowse(this.this$0.postList);
                    this.this$0.isAlreadyUpData = true;
                }
            }
        }
    }
}
