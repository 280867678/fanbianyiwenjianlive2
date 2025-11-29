package com.slzhibo.library.utils.live;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.ui.interfaces.OnAnimPlayListener;
import com.slzhibo.library.ui.view.custom.LeftAnimView;
import com.zzz.ipfssdk.CodeState;
import java.util.concurrent.ConcurrentLinkedQueue;

public class LeftAnimManager implements OnAnimPlayListener {
    private ConcurrentLinkedQueue<LeftAnimEntity> leftAnimMsgQueue;
    private LinearLayout llAnimParent;
    private int mAnimLayoutMaxNums = 2;
    private Context mContext;
    private Handler mainHandler;

    public void onStart() {
    }

    public void addLeftAnim(LeftAnimEntity leftAnimEntity) {
        synchronized (LeftAnimManager.class) {
            if (this.leftAnimMsgQueue == null) {
                this.leftAnimMsgQueue = new ConcurrentLinkedQueue();
            }
            if (this.leftAnimMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.leftAnimMsgQueue.poll();
            }
            this.leftAnimMsgQueue.offer(leftAnimEntity);
        }
        handlerMainPost(new -$$Lambda$LeftAnimManager$BToXYWQL_z223rxAjXRNqRKoEOk());
    }

    public /* synthetic */ void lambda$addLeftAnim$0$LeftAnimManager() {
        getAnim();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getAnim() {
        /*
        r7 = this;
        r0 = r7.hasAnim();
        if (r0 == 0) goto L_0x01f6;
    L_0x0006:
        r0 = r7.leftAnimMsgQueue;
        r0 = r0.poll();
        r0 = (com.slzhibo.library.model.LeftAnimEntity) r0;
        r1 = r7.llAnimParent;
        r1 = r1.getChildCount();
        r2 = 0;
        if (r1 != 0) goto L_0x0041;
    L_0x0017:
        r1 = r0.leftAnimType;
        switch(r1) {
            case 2308: goto L_0x002d;
            case 2309: goto L_0x0025;
            case 2310: goto L_0x001d;
            default: goto L_0x001c;
        };
    L_0x001c:
        goto L_0x0034;
    L_0x001d:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x0034;
    L_0x0025:
        r2 = new com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x0034;
    L_0x002d:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
    L_0x0034:
        r2.setOnAnimPlayListener(r7);
        r1 = r7.llAnimParent;
        r1.addView(r2);
        r2.addItemInfo(r0);
        goto L_0x01f6;
    L_0x0041:
        r3 = r7.mAnimLayoutMaxNums;
        r4 = 2310; // 0x906 float:3.237E-42 double:1.1413E-320;
        r5 = 0;
        if (r1 >= r3) goto L_0x00a7;
    L_0x0048:
        r3 = r0.leftAnimType;
        switch(r3) {
            case 2308: goto L_0x0093;
            case 2309: goto L_0x008b;
            case 2310: goto L_0x004e;
            default: goto L_0x004d;
        };
    L_0x004d:
        goto L_0x009a;
    L_0x004e:
        if (r5 >= r1) goto L_0x0083;
    L_0x0050:
        r2 = r7.llAnimParent;
        r2 = r2.getChildAt(r5);
        r2 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r2;
        r3 = r2.animType;
        if (r3 != r4) goto L_0x0080;
    L_0x005c:
        r1 = r0.isLocalAnim();
        if (r1 == 0) goto L_0x007a;
    L_0x0062:
        r1 = r7.llAnimParent;
        r1.removeView(r2);
        r1 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r2 = r7.mContext;
        r1.<init>(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        goto L_0x007f;
    L_0x007a:
        r1 = r7.leftAnimMsgQueue;
        r1.offer(r0);
    L_0x007f:
        return;
    L_0x0080:
        r5 = r5 + 1;
        goto L_0x004e;
    L_0x0083:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x009a;
    L_0x008b:
        r2 = new com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x009a;
    L_0x0093:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
    L_0x009a:
        r2.setOnAnimPlayListener(r7);
        r1 = r7.llAnimParent;
        r1.addView(r2);
        r2.addItemInfo(r0);
        goto L_0x01f6;
    L_0x00a7:
        r3 = r0.isLocalAnim();
        if (r3 == 0) goto L_0x0106;
    L_0x00ad:
        r3 = r0.leftAnimType;
        switch(r3) {
            case 2308: goto L_0x00ed;
            case 2309: goto L_0x00e5;
            case 2310: goto L_0x00b3;
            default: goto L_0x00b2;
        };
    L_0x00b2:
        goto L_0x00f4;
    L_0x00b3:
        r2 = 0;
    L_0x00b4:
        if (r2 >= r1) goto L_0x00dd;
    L_0x00b6:
        r3 = r7.llAnimParent;
        r3 = r3.getChildAt(r2);
        r3 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r3;
        r6 = r3.animType;
        if (r6 != r4) goto L_0x00da;
    L_0x00c2:
        r1 = r7.llAnimParent;
        r1.removeView(r3);
        r1 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r2 = r7.mContext;
        r1.<init>(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x00da:
        r2 = r2 + 1;
        goto L_0x00b4;
    L_0x00dd:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x00f4;
    L_0x00e5:
        r2 = new com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
        goto L_0x00f4;
    L_0x00ed:
        r2 = new com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
        r1 = r7.mContext;
        r2.<init>(r1);
    L_0x00f4:
        r1 = r7.llAnimParent;
        r1.removeViewAt(r5);
        r2.setOnAnimPlayListener(r7);
        r1 = r7.llAnimParent;
        r1.addView(r2);
        r2.addItemInfo(r0);
        goto L_0x01f6;
    L_0x0106:
        r2 = r0.leftAnimType;
        switch(r2) {
            case 2308: goto L_0x01a3;
            case 2309: goto L_0x0146;
            case 2310: goto L_0x010d;
            default: goto L_0x010b;
        };
    L_0x010b:
        goto L_0x01f6;
    L_0x010d:
        if (r5 >= r1) goto L_0x01f6;
    L_0x010f:
        r2 = r7.llAnimParent;
        r2 = r2.getChildAt(r5);
        r2 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r2;
        r3 = r2.animType;
        if (r3 != r4) goto L_0x0143;
    L_0x011b:
        r3 = r2.leftAnimEntity;
        r3 = r3.isLocalAnim();
        if (r3 != 0) goto L_0x0143;
    L_0x0123:
        r3 = r2.leftAnimEntity;
        r3 = r3.nobilityType;
        r6 = r0.nobilityType;
        if (r3 >= r6) goto L_0x0143;
    L_0x012b:
        r1 = r7.llAnimParent;
        r1.removeView(r2);
        r1 = new com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
        r2 = r7.mContext;
        r1.<init>(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x0143:
        r5 = r5 + 1;
        goto L_0x010d;
    L_0x0146:
        if (r5 >= r1) goto L_0x01f6;
    L_0x0148:
        r2 = r7.llAnimParent;
        r2 = r2.getChildAt(r5);
        r2 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r2;
        r3 = r2.leftAnimEntity;
        r3 = r3.isLocalAnim();
        if (r3 != 0) goto L_0x01a0;
    L_0x0158:
        r3 = r2.animType;
        if (r3 != r4) goto L_0x0174;
    L_0x015c:
        r1 = new com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
        r3 = r7.mContext;
        r1.<init>(r3);
        r3 = r7.llAnimParent;
        r3.removeView(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x0174:
        r6 = 2309; // 0x905 float:3.236E-42 double:1.141E-320;
        if (r3 != r6) goto L_0x01a0;
    L_0x0178:
        r3 = r0.guardType;
        r3 = com.slzhibo.library.utils.NumberUtils.string2int(r3);
        r6 = r2.leftAnimEntity;
        r6 = r6.guardType;
        r6 = com.slzhibo.library.utils.NumberUtils.string2int(r6);
        if (r3 <= r6) goto L_0x01a0;
    L_0x0188:
        r1 = new com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
        r3 = r7.mContext;
        r1.<init>(r3);
        r3 = r7.llAnimParent;
        r3.removeView(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x01a0:
        r5 = r5 + 1;
        goto L_0x0146;
    L_0x01a3:
        if (r5 >= r1) goto L_0x01f6;
    L_0x01a5:
        r2 = r7.llAnimParent;
        r2 = r2.getChildAt(r5);
        r2 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r2;
        r3 = r2.leftAnimEntity;
        r3 = r3.isLocalAnim();
        if (r3 != 0) goto L_0x01f3;
    L_0x01b5:
        r3 = r2.animType;
        r4 = 2308; // 0x904 float:3.234E-42 double:1.1403E-320;
        if (r3 != r4) goto L_0x01db;
    L_0x01bb:
        r3 = r0.nobilityType;
        r4 = r2.leftAnimEntity;
        r4 = r4.nobilityType;
        if (r3 <= r4) goto L_0x01f3;
    L_0x01c3:
        r1 = new com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
        r3 = r7.mContext;
        r1.<init>(r3);
        r3 = r7.llAnimParent;
        r3.removeView(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x01db:
        r1 = new com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
        r3 = r7.mContext;
        r1.<init>(r3);
        r3 = r7.llAnimParent;
        r3.removeView(r2);
        r1.setOnAnimPlayListener(r7);
        r2 = r7.llAnimParent;
        r2.addView(r1);
        r1.addItemInfo(r0);
        return;
    L_0x01f3:
        r5 = r5 + 1;
        goto L_0x01a3;
    L_0x01f6:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.LeftAnimManager.getAnim():void");
    }

    private synchronized boolean hasAnim() {
        boolean z;
        z = (this.leftAnimMsgQueue == null || this.leftAnimMsgQueue.isEmpty()) ? false : true;
        return z;
    }

    public LeftAnimManager(Context context) {
        this.mContext = context;
        this.leftAnimMsgQueue = new ConcurrentLinkedQueue();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public LeftAnimManager setAnimLayoutMaxNum(int i) {
        this.mAnimLayoutMaxNums = i;
        return this;
    }

    public LeftAnimManager setAnimLayout(LinearLayout linearLayout) {
        this.llAnimParent = linearLayout;
        linearLayout = new LayoutTransition();
        linearLayout.setAnimator(0, linearLayout.getAnimator(0));
        linearLayout.setAnimator(2, linearLayout.getAnimator(2));
        linearLayout.setAnimator(3, linearLayout.getAnimator(0));
        linearLayout.setAnimator(1, linearLayout.getAnimator(3));
        this.llAnimParent.setLayoutTransition(linearLayout);
        return this;
    }

    public void onEnd(LeftAnimView leftAnimView) {
        handlerMainPost(new -$$Lambda$LeftAnimManager$fZmTnDt2dVB0u9sUG3r8yb5gJjY(this, leftAnimView));
    }

    public /* synthetic */ void lambda$onEnd$1$LeftAnimManager(LeftAnimView leftAnimView) {
        this.llAnimParent.removeView(leftAnimView);
        getAnim();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void cleanAll() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.llAnimParent;	 Catch:{ all -> 0x003c }
        if (r0 != 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r3);
        return;
    L_0x0007:
        r0 = r3.leftAnimMsgQueue;	 Catch:{ all -> 0x003c }
        if (r0 == 0) goto L_0x0010;
    L_0x000b:
        r0 = r3.leftAnimMsgQueue;	 Catch:{ all -> 0x003c }
        r0.clear();	 Catch:{ all -> 0x003c }
    L_0x0010:
        r0 = 0;
    L_0x0011:
        r1 = r3.llAnimParent;	 Catch:{ all -> 0x003c }
        r1 = r1.getChildCount();	 Catch:{ all -> 0x003c }
        if (r0 >= r1) goto L_0x002b;
    L_0x0019:
        r1 = r3.llAnimParent;	 Catch:{ all -> 0x003c }
        r1 = r1.getChildAt(r0);	 Catch:{ all -> 0x003c }
        r2 = r1 instanceof com.slzhibo.library.ui.view.custom.LeftAnimView;	 Catch:{ all -> 0x003c }
        if (r2 == 0) goto L_0x0028;
    L_0x0023:
        r1 = (com.slzhibo.library.ui.view.custom.LeftAnimView) r1;	 Catch:{ all -> 0x003c }
        r1.onRelease();	 Catch:{ all -> 0x003c }
    L_0x0028:
        r0 = r0 + 1;
        goto L_0x0011;
    L_0x002b:
        r0 = r3.llAnimParent;	 Catch:{ all -> 0x003c }
        r0.removeAllViews();	 Catch:{ all -> 0x003c }
        r0 = r3.mainHandler;	 Catch:{ all -> 0x003c }
        if (r0 == 0) goto L_0x003a;
    L_0x0034:
        r0 = r3.mainHandler;	 Catch:{ all -> 0x003c }
        r1 = 0;
        r0.removeCallbacksAndMessages(r1);	 Catch:{ all -> 0x003c }
    L_0x003a:
        monitor-exit(r3);
        return;
    L_0x003c:
        r0 = move-exception;
        monitor-exit(r3);
        goto L_0x0040;
    L_0x003f:
        throw r0;
    L_0x0040:
        goto L_0x003f;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.LeftAnimManager.cleanAll():void");
    }

    private void handlerMainPost(Runnable runnable) {
        Handler handler = this.mainHandler;
        if (handler != null && runnable != null) {
            handler.post(runnable);
        }
    }
}
