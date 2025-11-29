package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.facebook.common.util.UriUtil;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010 \u001a\u00020\u000bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0014J\b\u0010\"\u001a\u00020\u000bH\u0014J\b\u0010#\u001a\u00020\u000bH\u0014J\n\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020'H\u0014J\u0012\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\"\u0010+\u001a\u00020'2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\u001bR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006."}, m104d2 = {"Lcom/seven/movie/dialog/view/NoticeView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "noticeInfo", "Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "(Landroid/content/Context;Lcom/seven/movie/commonservice/im/bean/NoticeInfo;)V", "(Landroid/content/Context;)V", UriUtil.LOCAL_CONTENT_SCHEME, "", "icon", "", "isMoveDismiss", "", "()Z", "setMoveDismiss", "(Z)V", "lastX", "getLastX", "()I", "setLastX", "(I)V", "lastY", "getLastY", "setLastY", "name", "onMClickListener", "Landroid/view/View$OnClickListener;", "getOnMClickListener", "()Landroid/view/View$OnClickListener;", "setOnMClickListener", "(Landroid/view/View$OnClickListener;)V", "getAnimationDuration", "getImplLayoutId", "getMaxHeight", "getMaxWidth", "getPopupAnimator", "Lcom/lxj/xpopup/animator/PopupAnimator;", "init", "", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "setData", "setmOnClickListener", "onClickListener", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class NoticeView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private String content;
    private int icon;
    private boolean isMoveDismiss;
    private int lastX;
    private int lastY;
    private String name;
    @Nullable
    private View.OnClickListener onMClickListener;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 650;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final View.OnClickListener getOnMClickListener() {
        return this.onMClickListener;
    }

    public final void setOnMClickListener(@Nullable View.OnClickListener onClickListener) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoticeView(@NotNull Context context, @NotNull NoticeInfo noticeInfo) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noticeInfo, "noticeInfo");
        this.icon = noticeInfo.getIcon();
        this.name = noticeInfo.getName();
        this.content = noticeInfo.getContent();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_notice_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        setData(this.icon, this.name, this.content);
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_bg)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.NoticeView$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoticeView.this.dismiss();
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_layout)).setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.dialog.view.NoticeView$init$2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
                Integer num;
                Integer num2 = null;
                Integer valueOf = motionEvent != null ? Integer.valueOf((int) motionEvent.getX()) : null;
                if (motionEvent != null) {
                    num = Integer.valueOf((int) motionEvent.getY());
                } else {
                    num = null;
                }
                if (motionEvent != null) {
                    num2 = Integer.valueOf(motionEvent.getAction());
                }
                int i = 0;
                if (num2 != null && num2.intValue() == 0) {
                    NoticeView.this.setLastX(valueOf != null ? valueOf.intValue() : 0);
                    NoticeView noticeView = NoticeView.this;
                    if (num != null) {
                        i = num.intValue();
                    }
                    noticeView.setLastY(i);
                } else if (num2 != null && num2.intValue() == 2) {
                    if (valueOf != null) {
                        valueOf.intValue();
                    } else {
                        NoticeView.this.getLastX();
                    }
                    if (Math.abs(num != null ? num.intValue() : 0 - NoticeView.this.getLastY()) > 50) {
                        NoticeView.this.setLastX(0);
                        NoticeView.this.setLastY(0);
                        NoticeView.this.setMoveDismiss(true);
                        NoticeView.this.dismiss();
                    }
                } else if (num2 != null && num2.intValue() == 1) {
                    if (!NoticeView.this.isMoveDismiss()) {
                        View.OnClickListener onMClickListener = NoticeView.this.getOnMClickListener();
                        if (onMClickListener != null) {
                            onMClickListener.onClick(view);
                        }
                    } else {
                        NoticeView.this.setMoveDismiss(false);
                    }
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return XPopupUtils.getWindowHeight(getContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }

    public final void setData(int i, @Nullable String str, @Nullable String str2) {
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.iv_icon)).setImageResource(i);
        TextView tv_name = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_name);
        Intrinsics.checkNotNullExpressionValue(tv_name, "tv_name");
        tv_name.setText(str);
        TextView tv_content = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_content);
        Intrinsics.checkNotNullExpressionValue(tv_content, "tv_content");
        tv_content.setText(str2);
    }

    public final void setmOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onMClickListener = onClickListener;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    @Nullable
    protected PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromTop);
    }
}
