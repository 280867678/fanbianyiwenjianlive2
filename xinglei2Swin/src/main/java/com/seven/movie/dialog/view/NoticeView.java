package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010 \u001a\u00020\u000bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0014J\b\u0010\"\u001a\u00020\u000bH\u0014J\b\u0010#\u001a\u00020\u000bH\u0014J\n\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020'H\u0014J\u0012\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\"\u0010+\u001a\u00020'2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\u001bR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/seven/movie/dialog/view/NoticeView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "noticeInfo", "Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "(Landroid/content/Context;Lcom/seven/movie/commonservice/im/bean/NoticeInfo;)V", "(Landroid/content/Context;)V", "content", "", "icon", "", "isMoveDismiss", "", "()Z", "setMoveDismiss", "(Z)V", "lastX", "getLastX", "()I", "setLastX", "(I)V", "lastY", "getLastY", "setLastY", "name", "onMClickListener", "Landroid/view/View$OnClickListener;", "getOnMClickListener", "()Landroid/view/View$OnClickListener;", "setOnMClickListener", "(Landroid/view/View$OnClickListener;)V", "getAnimationDuration", "getImplLayoutId", "getMaxHeight", "getMaxWidth", "getPopupAnimator", "Lcom/lxj/xpopup/animator/PopupAnimator;", "init", "", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setData", "setmOnClickListener", "onClickListener", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class NoticeView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private String content;
    private int icon;
    private boolean isMoveDismiss;
    private int lastX;
    private int lastY;
    private String name;
    @Nullable
    private OnClickListener onMClickListener;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public int getAnimationDuration() {
        return 650;
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public NoticeView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    @Nullable
    public final OnClickListener getOnMClickListener() {
        return this.onMClickListener;
    }

    public final void setOnMClickListener(@Nullable OnClickListener onClickListener) {
        this.onMClickListener = onClickListener;
    }

    public final int getLastX() {
        return this.lastX;
    }

    public final void setLastX(int i) {
        this.lastX = i;
    }

    public final int getLastY() {
        return this.lastY;
    }

    public final void setLastY(int i) {
        this.lastY = i;
    }

    public final boolean isMoveDismiss() {
        return this.isMoveDismiss;
    }

    public final void setMoveDismiss(boolean z) {
        this.isMoveDismiss = z;
    }

    public NoticeView(@NotNull Context context, @NotNull NoticeInfo noticeInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noticeInfo, "noticeInfo");
        this(context);
        this.icon = noticeInfo.getIcon();
        this.name = noticeInfo.getName();
        this.content = noticeInfo.getContent();
    }

    protected int getImplLayoutId() {
        return R.layout.m_notice_view;
    }

    protected void init() {
        super.init();
        setData(this.icon, this.name, this.content);
        ((LinearLayout) _$_findCachedViewById(R.id.ll_bg)).setOnClickListener(new NoticeView$init$1(this));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_layout)).setOnTouchListener(new NoticeView$init$2(this));
    }

    protected int getMaxHeight() {
        return XPopupUtils.getWindowHeight(getContext());
    }

    protected int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }

    public final void setData(int i, @Nullable String str, @Nullable String str2) {
        ((ImageView) _$_findCachedViewById(R.id.iv_icon)).setImageResource(i);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_name");
        textView.setText(str);
        textView = (TextView) _$_findCachedViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_content");
        textView.setText(str2);
    }

    public final void setmOnClickListener(@Nullable OnClickListener onClickListener) {
        this.onMClickListener = onClickListener;
    }

    @Nullable
    protected PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromTop);
    }
}
