package com.slzhibo.library.ui.view.gift;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout.LeftGiftAnimDismissListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GiftAnimManage implements LeftGiftAnimDismissListener {
    private static final int FROM_BOTTOM_TO_TOP = 0;
    private static final int FROM_TOP_TO_BOTTOM = 1;
    private static final String TAG = "GiftAnimManage";
    private int curDisplayMode = 1;
    private ICustomAnim custormAnim;
    private boolean isHideMode;
    private Context mContext;
    private int mGiftLayoutMaxNums;
    private LinearLayout mGiftLayoutParent;
    private final ArrayList<GiftAnimModel> mGiftQueue;
    private OnLeftGiftAnimListener onDeleteGiftAnimListener;

    public interface OnLeftGiftAnimListener {
        void onClick(GiftAnimModel giftAnimModel);

        void onDelete(GiftAnimModel giftAnimModel);
    }

    public GiftAnimManage(Context context) {
        this.mContext = context;
        this.mGiftQueue = new ArrayList();
    }

    public GiftAnimManage setCustomAnim(ICustomAnim iCustomAnim) {
        this.custormAnim = iCustomAnim;
        return this;
    }

    public GiftAnimManage setHideMode(boolean z) {
        this.isHideMode = z;
        return this;
    }

    public GiftAnimManage setDisplayMode(int i) {
        this.curDisplayMode = i;
        return this;
    }

    public void loadGift(GiftAnimModel giftAnimModel) {
        loadGift(giftAnimModel, true);
    }

    public void loadReceiveGift(GiftAnimModel giftAnimModel) {
        loadReceiveGift(giftAnimModel, true);
    }

    private void loadGift(GiftAnimModel giftAnimModel, boolean z) {
        if (this.mGiftQueue != null) {
            if (z) {
                if (this.mGiftLayoutParent != null) {
                    for (int i = 0; i < this.mGiftLayoutParent.getChildCount(); i++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i);
                        if (giftFrameLayout.isShowing() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), giftAnimModel.getGiftId()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), giftAnimModel.getSendUserId())) {
                            if (giftAnimModel.getJumpCombo() <= false) {
                                giftFrameLayout.setGiftAddCount(giftAnimModel.getJumpCombo());
                            } else {
                                giftFrameLayout.setGiftCount(giftAnimModel.getGiftCount());
                                giftFrameLayout.setJumpCombo(0);
                            }
                            giftFrameLayout.setSendGiftTime(giftAnimModel.getSendGiftTime().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            addGiftQueue(giftAnimModel, z);
        }
    }

    private void loadReceiveGift(GiftAnimModel giftAnimModel, boolean z) {
        if (this.mGiftQueue != null) {
            if (z) {
                if (this.mGiftLayoutParent != null) {
                    for (int i = 0; i < this.mGiftLayoutParent.getChildCount(); i++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i);
                        if (giftFrameLayout.isShowing() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), giftAnimModel.getGiftId()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), giftAnimModel.getSendUserId())) {
                            giftFrameLayout.setGiftCount(giftAnimModel.getGiftCount());
                            giftFrameLayout.setJumpCombo(0);
                            giftFrameLayout.setSendGiftTime(giftAnimModel.getSendGiftTime().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            addGiftQueue(giftAnimModel, z);
        }
    }

    private void addGiftQueue(GiftAnimModel giftAnimModel, boolean z) {
        ArrayList arrayList = this.mGiftQueue;
        if (arrayList == null || arrayList.size() != 0) {
            if (z) {
                z = false;
                Iterator it = this.mGiftQueue.iterator();
                while (it.hasNext()) {
                    GiftAnimModel giftAnimModel2 = (GiftAnimModel) it.next();
                    if (TextUtils.equals(giftAnimModel2.getGiftId(), giftAnimModel.getGiftId()) && TextUtils.equals(giftAnimModel2.getSendUserId(), giftAnimModel.getSendUserId())) {
                        giftAnimModel2.setGiftCount(giftAnimModel2.getGiftCount() + giftAnimModel.getGiftCount());
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    z = this.mGiftQueue;
                    if (z) {
                        z.add(giftAnimModel);
                        showGift(null);
                    }
                }
            } else {
                z = this.mGiftQueue;
                if (z) {
                    z.add(giftAnimModel);
                    showGift(null);
                }
            }
            return;
        }
        this.mGiftQueue.add(giftAnimModel);
        showGift(null);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void showGift(com.slzhibo.library.ui.view.gift.GiftAnimModel r6) {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        if (r0 != 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r5);
        return;
    L_0x0007:
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0 = r0.getChildCount();	 Catch:{ all -> 0x0126 }
        r1 = r5.mGiftLayoutMaxNums;	 Catch:{ all -> 0x0126 }
        r2 = 1;
        r3 = 0;
        if (r0 >= r1) goto L_0x0079;
    L_0x0013:
        r0 = new com.slzhibo.library.ui.view.gift.GiftFrameLayout;	 Catch:{ all -> 0x0126 }
        r1 = r5.mContext;	 Catch:{ all -> 0x0126 }
        r0.<init>(r1);	 Catch:{ all -> 0x0126 }
        r0.setIndex(r3);	 Catch:{ all -> 0x0126 }
        r0.setGiftAnimationListener(r5);	 Catch:{ all -> 0x0126 }
        r1 = r5.isHideMode;	 Catch:{ all -> 0x0126 }
        r0.setHideMode(r1);	 Catch:{ all -> 0x0126 }
        r1 = r5.curDisplayMode;	 Catch:{ all -> 0x0126 }
        r4 = 12;
        if (r1 != 0) goto L_0x003c;
    L_0x002b:
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1 = r1.getLayoutParams();	 Catch:{ all -> 0x0126 }
        r1 = (android.widget.RelativeLayout.LayoutParams) r1;	 Catch:{ all -> 0x0126 }
        r1.addRule(r4);	 Catch:{ all -> 0x0126 }
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1.addView(r0);	 Catch:{ all -> 0x0126 }
        goto L_0x0061;
    L_0x003c:
        r1 = r5.curDisplayMode;	 Catch:{ all -> 0x0126 }
        if (r1 != r2) goto L_0x0051;
    L_0x0040:
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1 = r1.getLayoutParams();	 Catch:{ all -> 0x0126 }
        r1 = (android.widget.RelativeLayout.LayoutParams) r1;	 Catch:{ all -> 0x0126 }
        r1.addRule(r4, r3);	 Catch:{ all -> 0x0126 }
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1.addView(r0, r3);	 Catch:{ all -> 0x0126 }
        goto L_0x0061;
    L_0x0051:
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1 = r1.getLayoutParams();	 Catch:{ all -> 0x0126 }
        r1 = (android.widget.RelativeLayout.LayoutParams) r1;	 Catch:{ all -> 0x0126 }
        r1.addRule(r4);	 Catch:{ all -> 0x0126 }
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1.addView(r0);	 Catch:{ all -> 0x0126 }
    L_0x0061:
        if (r6 == 0) goto L_0x0068;
    L_0x0063:
        r6 = r0.setGift(r6);	 Catch:{ all -> 0x0126 }
        goto L_0x0070;
    L_0x0068:
        r6 = r5.getGift();	 Catch:{ all -> 0x0126 }
        r6 = r0.setGift(r6);	 Catch:{ all -> 0x0126 }
    L_0x0070:
        if (r6 == 0) goto L_0x0124;
    L_0x0072:
        r6 = r5.custormAnim;	 Catch:{ all -> 0x0126 }
        r0.startAnimation(r6);	 Catch:{ all -> 0x0126 }
        goto L_0x0124;
    L_0x0079:
        r6 = r5.getGift();	 Catch:{ all -> 0x0126 }
        if (r6 != 0) goto L_0x0081;
    L_0x007f:
        monitor-exit(r5);
        return;
    L_0x0081:
        r0 = r6.getSendUserId();	 Catch:{ all -> 0x0126 }
        r1 = com.slzhibo.library.utils.UserInfoManager.getInstance();	 Catch:{ all -> 0x0126 }
        r1 = r1.getUserId();	 Catch:{ all -> 0x0126 }
        r0 = android.text.TextUtils.equals(r0, r1);	 Catch:{ all -> 0x0126 }
        if (r0 == 0) goto L_0x00b9;
    L_0x0093:
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0 = r0.getChildAt(r3);	 Catch:{ all -> 0x0126 }
        r0 = (com.slzhibo.library.ui.view.gift.GiftFrameLayout) r0;	 Catch:{ all -> 0x0126 }
        r0.setDelete(r2);	 Catch:{ all -> 0x0126 }
        r1 = r0.getGift();	 Catch:{ all -> 0x0126 }
        r2 = r5.onDeleteGiftAnimListener;	 Catch:{ all -> 0x0126 }
        r2 = r2 instanceof com.slzhibo.library.ui.view.gift.GiftAnimManage.OnLeftGiftAnimListener;	 Catch:{ all -> 0x0126 }
        if (r2 == 0) goto L_0x00ad;
    L_0x00a8:
        r2 = r5.onDeleteGiftAnimListener;	 Catch:{ all -> 0x0126 }
        r2.onDelete(r1);	 Catch:{ all -> 0x0126 }
    L_0x00ad:
        r0.onRelease();	 Catch:{ all -> 0x0126 }
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0.removeViewAt(r3);	 Catch:{ all -> 0x0126 }
        r5.showGift(r6);	 Catch:{ all -> 0x0126 }
        goto L_0x0124;
    L_0x00b9:
        r0 = r6.getEffectType();	 Catch:{ all -> 0x0126 }
        r1 = "2";
        r0 = android.text.TextUtils.equals(r0, r1);	 Catch:{ all -> 0x0126 }
        if (r0 == 0) goto L_0x0124;
    L_0x00c5:
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0 = r0.getChildCount();	 Catch:{ all -> 0x0126 }
        if (r3 >= r0) goto L_0x0124;
    L_0x00cd:
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0 = r0.getChildAt(r3);	 Catch:{ all -> 0x0126 }
        r0 = (com.slzhibo.library.ui.view.gift.GiftFrameLayout) r0;	 Catch:{ all -> 0x0126 }
        r0 = r0.getGift();	 Catch:{ all -> 0x0126 }
        r1 = r0.getSendUserId();	 Catch:{ all -> 0x0126 }
        r4 = com.slzhibo.library.utils.UserInfoManager.getInstance();	 Catch:{ all -> 0x0126 }
        r4 = r4.getUserId();	 Catch:{ all -> 0x0126 }
        r1 = android.text.TextUtils.equals(r1, r4);	 Catch:{ all -> 0x0126 }
        if (r1 != 0) goto L_0x0121;
    L_0x00eb:
        r1 = r0.getEffectType();	 Catch:{ all -> 0x0126 }
        r4 = "1";
        r1 = android.text.TextUtils.equals(r1, r4);	 Catch:{ all -> 0x0126 }
        if (r1 == 0) goto L_0x0121;
    L_0x00f7:
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1 = r1.getChildAt(r3);	 Catch:{ all -> 0x0126 }
        r1 = (com.slzhibo.library.ui.view.gift.GiftFrameLayout) r1;	 Catch:{ all -> 0x0126 }
        r1.setDelete(r2);	 Catch:{ all -> 0x0126 }
        r1 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r1 = r1.getChildAt(r3);	 Catch:{ all -> 0x0126 }
        r1 = (com.slzhibo.library.ui.view.gift.GiftFrameLayout) r1;	 Catch:{ all -> 0x0126 }
        r1.onRelease();	 Catch:{ all -> 0x0126 }
        r1 = r5.onDeleteGiftAnimListener;	 Catch:{ all -> 0x0126 }
        r1 = r1 instanceof com.slzhibo.library.ui.view.gift.GiftAnimManage.OnLeftGiftAnimListener;	 Catch:{ all -> 0x0126 }
        if (r1 == 0) goto L_0x0118;
    L_0x0113:
        r1 = r5.onDeleteGiftAnimListener;	 Catch:{ all -> 0x0126 }
        r1.onDelete(r0);	 Catch:{ all -> 0x0126 }
    L_0x0118:
        r0 = r5.mGiftLayoutParent;	 Catch:{ all -> 0x0126 }
        r0.removeViewAt(r3);	 Catch:{ all -> 0x0126 }
        r5.showGift(r6);	 Catch:{ all -> 0x0126 }
        goto L_0x0124;
    L_0x0121:
        r3 = r3 + 1;
        goto L_0x00c5;
    L_0x0124:
        monitor-exit(r5);
        return;
    L_0x0126:
        r6 = move-exception;
        monitor-exit(r5);
        goto L_0x012a;
    L_0x0129:
        throw r6;
    L_0x012a:
        goto L_0x0129;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.gift.GiftAnimManage.showGift(com.slzhibo.library.ui.view.gift.GiftAnimModel):void");
    }

    public GiftAnimManage setOnLeftGiftAnimListener(OnLeftGiftAnimListener onLeftGiftAnimListener) {
        this.onDeleteGiftAnimListener = onLeftGiftAnimListener;
        return this;
    }

    private synchronized GiftAnimModel getGift() {
        GiftAnimModel giftAnimModel;
        giftAnimModel = null;
        if (this.mGiftQueue.size() != 0) {
            giftAnimModel = (GiftAnimModel) this.mGiftQueue.get(0);
            this.mGiftQueue.remove(0);
        }
        return giftAnimModel;
    }

    public int getCurGiftCountByUserId(String str, String str2) {
        int i = 0;
        for (int i2 = 0; i2 < this.mGiftLayoutParent.getChildCount(); i2++) {
            GiftAnimModel gift = ((GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i2)).getGift();
            if (gift == null || !gift.getGiftId().equals(str) || !gift.getSendUserId().equals(str2)) {
                Iterator it = this.mGiftQueue.iterator();
                while (it.hasNext()) {
                    GiftAnimModel giftAnimModel = (GiftAnimModel) it.next();
                    if (giftAnimModel.getGiftId().equals(str) && giftAnimModel.getSendUserId().equals(str2)) {
                        i = giftAnimModel.getGiftCount();
                        break;
                    }
                }
            } else {
                i = gift.getGiftCount();
            }
        }
        return i;
    }

    public int getShowingGiftLayoutCount() {
        int i = 0;
        for (int i2 = 0; i2 < this.mGiftLayoutParent.getChildCount(); i2++) {
            if (((GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i2)).isShowing()) {
                i++;
            }
        }
        return i;
    }

    public List<GiftFrameLayout> getShowingGiftLayouts() {
        List<GiftFrameLayout> arrayList = new ArrayList();
        for (int i = 0; i < this.mGiftLayoutParent.getChildCount(); i++) {
            GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i);
            if (giftFrameLayout.isShowing()) {
                arrayList.add(giftFrameLayout);
            }
        }
        return arrayList;
    }

    public void dismiss(GiftFrameLayout giftFrameLayout) {
        reStartAnimation(giftFrameLayout, giftFrameLayout.getIndex());
    }

    public void onClick(GiftAnimModel giftAnimModel) {
        OnLeftGiftAnimListener onLeftGiftAnimListener = this.onDeleteGiftAnimListener;
        if (onLeftGiftAnimListener != null) {
            onLeftGiftAnimListener.onClick(giftAnimModel);
        }
    }

    private void reStartAnimation(final GiftFrameLayout giftFrameLayout, int i) {
        giftFrameLayout.setCurrentShowStatus(0);
        i = giftFrameLayout.endAnimation(this.custormAnim);
        if (i != 0) {
            i.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                    giftFrameLayout.CurrentEndStatus(true);
                    giftFrameLayout.setGiftViewEndVisibility(GiftAnimManage.this.isEmpty());
                    GiftAnimManage.this.mGiftLayoutParent.removeView(giftFrameLayout);
                    if (GiftAnimManage.this.isEmpty() == null) {
                        GiftAnimManage.this.showGift(null);
                    }
                }
            });
        }
    }

    public GiftAnimManage reSetGiftLayout(LinearLayout linearLayout, @NonNull int i) {
        return setGiftLayout(linearLayout, i);
    }

    public GiftAnimManage setGiftLayout(LinearLayout linearLayout, @NonNull int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("GiftFrameLayout数量必须大于0");
        } else if (linearLayout.getChildCount() > 0) {
            return this;
        } else {
            this.mGiftLayoutParent = linearLayout;
            this.mGiftLayoutMaxNums = i;
            linearLayout = new LayoutTransition();
            linearLayout.setAnimator(0, linearLayout.getAnimator(0));
            linearLayout.setAnimator(2, linearLayout.getAnimator(2));
            linearLayout.setAnimator(3, linearLayout.getAnimator(0));
            linearLayout.setAnimator(1, linearLayout.getAnimator(3));
            this.mGiftLayoutParent.setLayoutTransition(linearLayout);
            return this;
        }
    }

    public synchronized void cleanAll() {
        if (this.mGiftLayoutParent != null) {
            if (this.mGiftQueue != null) {
                this.mGiftQueue.clear();
            }
            for (int i = 0; i < this.mGiftLayoutParent.getChildCount(); i++) {
                GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.mGiftLayoutParent.getChildAt(i);
                if (giftFrameLayout != null) {
                    if (giftFrameLayout.getGift() != null) {
                        giftFrameLayout.getGift().setAnimationListener(null);
                    }
                    giftFrameLayout.clearHandler();
                    giftFrameLayout.firstHideLayout();
                }
            }
            this.mGiftLayoutParent.removeAllViews();
        }
    }

    private synchronized boolean isEmpty() {
        boolean z;
        if (this.mGiftQueue != null) {
            if (!this.mGiftQueue.isEmpty()) {
                z = false;
            }
        }
        z = true;
        return z;
    }
}
